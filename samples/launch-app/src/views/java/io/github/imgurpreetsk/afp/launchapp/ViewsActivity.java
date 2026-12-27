package io.github.imgurpreetsk.afp.launchapp;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.TextView;

// The views chapter reads the measure specs and the layout calls of this Activity, and the second layout pass that its frame starts.
public class ViewsActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // With no title, the decor layout is screen_simple, which has no action bar.
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        LoggingFrame frame = new LoggingFrame(this);
        TextView text = new TextView(this);
        text.setText(R.string.app_name);
        frame.addView(text);
        setContentView(frame, new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
    }

    // A FrameLayout that logs each measure and layout call. In its first layout, it requests layout of its child.
    static class LoggingFrame extends FrameLayout {
        private static final String TAG = "ViewsDemo";
        private boolean childLayoutRequested;

        LoggingFrame(Context context) {
            super(context);
        }

        @Override
        protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            Log.i(TAG, "onMeasure width " + MeasureSpec.toString(widthMeasureSpec)
                    + ", height " + MeasureSpec.toString(heightMeasureSpec));
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }

        @Override
        protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
            Log.i(TAG, "onLayout " + left + "," + top + "-" + right + "," + bottom);
            super.onLayout(changed, left, top, right, bottom);
            // The guard stops a loop: each layout pass would start a new request.
            if (childLayoutRequested) return;
            childLayoutRequested = true;
            // super.onLayout() laid out the child, so this request comes after the layout of the child.
            getChildAt(0).requestLayout();
        }
    }
}
