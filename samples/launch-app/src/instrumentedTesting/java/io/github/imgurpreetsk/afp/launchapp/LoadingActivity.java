package io.github.imgurpreetsk.afp.launchapp;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

// WaitInstrumentation of the testing chapter starts this Activity. A background thread waits 10 s and then posts the new text to the main thread, so waitForIdleSync returns before the change.
public class LoadingActivity extends Activity {

    private TextView text;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        text = new TextView(this);
        text.setText("Loading");
        setContentView(text);
        // The thread is a stand-in for a slow load, for example from the network.
        new Thread(() -> {
            try {
                Thread.sleep(10_000);
            } catch (InterruptedException e) {
                return;
            }
            runOnUiThread(() -> text.setText("Loaded"));
        }).start();
    }

    // Call this method only on the main thread.
    CharSequence getLabel() {
        return text.getText();
    }
}
