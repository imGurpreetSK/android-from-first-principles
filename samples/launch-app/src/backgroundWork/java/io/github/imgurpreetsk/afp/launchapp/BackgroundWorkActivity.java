package io.github.imgurpreetsk.afp.launchapp;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

import androidx.work.Constraints;
import androidx.work.ExistingWorkPolicy;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;

// The background-work chapter enqueues one work request with a charging constraint and then reads the job in dumpsys jobscheduler.
public class BackgroundWorkActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Constraints constraints = new Constraints.Builder().setRequiresCharging(true).build();
        OneTimeWorkRequest request = new OneTimeWorkRequest.Builder(LogWorker.class)
                .setConstraints(constraints)
                .build();
        // REPLACE keeps one job, also if the reader opens the app many times.
        WorkManager.getInstance(this).enqueueUniqueWork("charging-log", ExistingWorkPolicy.REPLACE, request);
        TextView text = new TextView(this);
        text.setText(R.string.app_name);
        setContentView(text);
    }
}
