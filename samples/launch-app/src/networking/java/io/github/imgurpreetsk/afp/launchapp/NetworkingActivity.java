package io.github.imgurpreetsk.afp.launchapp;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;

import java.io.IOException;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

// The networking chapter starts this Activity with the extra mode. For main, it calls OkHttp on the main thread. For cleartext, it sends an HTTP request to an IP address.
public class NetworkingActivity extends Activity {
    static final String TAG = "Networking";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        TextView text = new TextView(this);
        text.setText(R.string.app_name);
        setContentView(text);

        OkHttpClient client = new OkHttpClient();
        String mode = getIntent().getStringExtra("mode");
        if ("main".equals(mode)) {
            // The StrictMode policy of the main thread throws NetworkOnMainThreadException. It is not an IOException, so the catch block does not get it.
            Request request = new Request.Builder().url("https://example.com/").build();
            try (Response response = client.newCall(request).execute()) {
                Log.i(TAG, "main: " + response.code());
            } catch (IOException e) {
                Log.e(TAG, "main: " + e);
            }
        } else if ("cleartext".equals(mode)) {
            // An IP address needs no DNS lookup. OkHttp calls the callback on a thread of its Dispatcher.
            Request request = new Request.Builder().url("http://1.1.1.1/").build();
            client.newCall(request).enqueue(new Callback() {
                @Override
                public void onFailure(Call call, IOException e) {
                    Log.i(TAG, "onFailure on " + Thread.currentThread().getName() + ": " + e);
                }

                @Override
                public void onResponse(Call call, Response response) {
                    Log.i(TAG, "onResponse on " + Thread.currentThread().getName() + ": " + response.code());
                    response.close();
                }
            });
        }
    }
}
