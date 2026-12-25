package io.github.imgurpreetsk.afp.launchapp;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.util.Log;
import android.util.LruCache;
import android.widget.TextView;

import java.io.ByteArrayOutputStream;

// The images-and-memory chapter decodes one PNG in four ways, reads the pixel memory with dumpsys meminfo and logs the trim levels.
public class ImagesAndMemoryActivity extends Activity {

    private static final String TAG = "ImagesAndMemory";

    // The budget is in bytes, because sizeOf returns bytes. It is larger than the sum of the three software bitmaps.
    private final LruCache<String, Bitmap> cache = new LruCache<String, Bitmap>(80_000_000) {
        @Override
        protected int sizeOf(String key, Bitmap value) {
            return value.getAllocationByteCount();
        }

        @Override
        protected void entryRemoved(boolean evicted, String key, Bitmap oldValue, Bitmap newValue) {
            // No View draws these bitmaps, so recycle() is safe here.
            oldValue.recycle();
        }
    };

    // A HARDWARE bitmap keeps its pixels in graphics memory, not in the native heap.
    private Bitmap hardware;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        byte[] png = makePng();
        Log.i(TAG, "png bytes=" + png.length);

        cache.put("argb8888", decode(png, "ARGB_8888", Bitmap.Config.ARGB_8888, 1));
        cache.put("rgb565", decode(png, "RGB_565", Bitmap.Config.RGB_565, 1));
        cache.put("sample16", decode(png, "inSampleSize=16", Bitmap.Config.ARGB_8888, 16));
        hardware = decode(png, "HARDWARE", Bitmap.Config.HARDWARE, 1);

        TextView text = new TextView(this);
        text.setText(R.string.app_name);
        setContentView(text);
    }

    // The bitmap has no alpha, so the PNG is opaque, and an RGB_565 decode can use 2 bytes for each pixel.
    private static byte[] makePng() {
        Bitmap source = Bitmap.createBitmap(4000, 3000, Bitmap.Config.ARGB_8888, false);
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        source.compress(Bitmap.CompressFormat.PNG, 100, out);
        source.recycle();
        return out.toByteArray();
    }

    private static Bitmap decode(byte[] png, String name, Bitmap.Config config, int sampleSize) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferredConfig = config;
        options.inSampleSize = sampleSize;
        Bitmap bitmap = BitmapFactory.decodeByteArray(png, 0, png.length, options);
        Log.i(TAG, name + " " + bitmap.getWidth() + "x" + bitmap.getHeight()
                + " bytes=" + bitmap.getAllocationByteCount());
        return bitmap;
    }

    @Override
    public void onTrimMemory(int level) {
        super.onTrimMemory(level);
        Log.i(TAG, "onTrimMemory(" + level + ")");
        if (level >= TRIM_MEMORY_BACKGROUND) {
            // entryRemoved recycles each bitmap, so the native heap frees the pixels at once.
            cache.evictAll();
        }
    }
}
