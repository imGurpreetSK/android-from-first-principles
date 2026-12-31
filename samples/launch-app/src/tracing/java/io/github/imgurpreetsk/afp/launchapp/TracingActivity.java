package io.github.imgurpreetsk.afp.launchapp;

import android.app.Activity;
import android.os.Bundle;
import android.os.Trace;
import android.widget.TextView;

import java.util.concurrent.CountDownLatch;

// The tracing chapter traces the cold start of this Activity.
public class TracingActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // The two latches make the order of the breaking test: main begins, worker begins, main ends, worker ends.
        CountDownLatch workerBegan = new CountDownLatch(1);
        CountDownLatch mainEnded = new CountDownLatch(1);
        Trace.beginSection("afp.main");
        // An async section can end on a different thread. The cookie 1 pairs its begin and its end.
        Trace.beginAsyncSection("afp.load", 1);
        Trace.setCounter("afp.items", 1);
        new Thread(() -> {
            Trace.beginSection("afp.worker");
            workerBegan.countDown();
            await(mainEnded);
            Trace.setCounter("afp.items", 2);
            Trace.endAsyncSection("afp.load", 1);
            Trace.endSection();
            // The thread sleeps for longer than the 10 s trace, so that it is alive during the whole trace.
            sleep(15_000);
        }, "afp-worker").start();
        await(workerBegan);
        Trace.endSection();
        mainEnded.countDown();
        TextView text = new TextView(this);
        text.setText(R.string.app_name);
        setContentView(text);
    }

    private static void await(CountDownLatch latch) {
        try {
            latch.await();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private static void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
