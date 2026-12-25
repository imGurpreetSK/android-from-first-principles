package io.github.imgurpreetsk.afp.launchapp;

import android.content.Context;
import android.os.Process;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.work.Worker;
import androidx.work.WorkerParameters;

// The work of the background-work chapter. The log line shows the PID of the process that runs the work.
public class LogWorker extends Worker {

    public LogWorker(@NonNull Context context, @NonNull WorkerParameters params) {
        super(context, params);
    }

    @NonNull
    @Override
    public Result doWork() {
        Log.i("BackgroundWork", "doWork in process " + Process.myPid());
        return Result.success();
    }
}
