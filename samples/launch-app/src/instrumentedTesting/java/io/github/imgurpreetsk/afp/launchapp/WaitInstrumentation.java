package io.github.imgurpreetsk.afp.launchapp;

import android.app.Activity;
import android.app.Application;
import android.app.Instrumentation;
import android.content.Intent;
import android.os.Bundle;
import android.os.Process;

// A plain instrumentation with no library. The testing chapter runs it with am instrument.
public class WaitInstrumentation extends Instrumentation {

    // region start
    @Override
    public void onCreate(Bundle arguments) {
        // start() makes the thread "Instr: <class name>". That thread calls onStart().
        start();
    }

    @Override
    public void onStart() {
        Intent intent = new Intent(getTargetContext(), LoadingActivity.class)
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        LoadingActivity activity = (LoadingActivity) startActivitySync(intent);
        // The wait watches only the main queue. It does not see the background thread of the activity.
        waitForIdleSync();
        CharSequence[] text = new CharSequence[1];
        runOnMainSync(() -> text[0] = activity.getLabel());

        Bundle status = new Bundle();
        status.putString("pid", String.valueOf(Process.myPid()));
        status.putString("process", Application.getProcessName());
        status.putString("thread", Thread.currentThread().getName());
        status.putString("textAfterWaitForIdleSync", text[0].toString());
        sendStatus(0, status);
        finish(Activity.RESULT_OK, new Bundle());
    }
    // endregion
}
