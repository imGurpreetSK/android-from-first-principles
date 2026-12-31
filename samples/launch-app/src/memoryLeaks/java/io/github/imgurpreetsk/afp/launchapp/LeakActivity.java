package io.github.imgurpreetsk.afp.launchapp;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

// The memory-leaks chapter leaks each instance of this activity on purpose, in two ways.
public class LeakActivity extends Activity {

    // The leak: this static list keeps each activity after its destroy.
    private static final List<Activity> LEAKED = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        LEAKED.add(this);
        // TIME_TICK is a protected broadcast, so the receiver needs no RECEIVER_EXPORTED or RECEIVER_NOT_EXPORTED flag. The activity never unregisters the receiver.
        registerReceiver(new TickReceiver(), new IntentFilter(Intent.ACTION_TIME_TICK));

        TextView text = new TextView(this);
        text.setText(R.string.app_name);
        setContentView(text);
    }

    private static class TickReceiver extends BroadcastReceiver {
        @Override
        public void onReceive(Context context, Intent intent) {
        }
    }
}
