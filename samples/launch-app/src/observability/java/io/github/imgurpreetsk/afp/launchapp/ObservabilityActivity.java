package io.github.imgurpreetsk.afp.launchapp;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.os.Bundle;
import android.os.Process;
import android.view.View;
import android.widget.TextView;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;

// The observability chapter shows the newest exit record of the app, crashes the app on a click and gets an ANR on a long click.
// These APIs need API level 30. The device prompts run on the emulator of the checked stamp, API level 37.
public class ObservabilityActivity extends Activity
        implements View.OnClickListener, View.OnLongClickListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityManager am = getSystemService(ActivityManager.class);
        // system_server attaches this summary to the exit record of this process.
        am.setProcessStateSummary(("pid " + Process.myPid()).getBytes(StandardCharsets.UTF_8));
        TextView text = new TextView(this);
        text.setText(describe(am.getHistoricalProcessExitReasons(null, 0, 1)));
        text.setOnClickListener(this);
        text.setOnLongClickListener(this);
        setContentView(text);
    }

    private static String describe(List<ApplicationExitInfo> exits) {
        if (exits.isEmpty()) {
            return "no exit record";
        }
        ApplicationExitInfo exit = exits.get(0);
        byte[] summary = exit.getProcessStateSummary();
        return "reason=" + exit.getReason()
                + "\nstatus=" + exit.getStatus()
                + "\ndescription=" + exit.getDescription()
                + "\nsummary=" + (summary == null ? null : new String(summary, StandardCharsets.UTF_8))
                + "\ntrace=" + firstTraceLine(exit);
    }

    // For an ANR, the trace is the first section of the ANR trace file.
    private static String firstTraceLine(ApplicationExitInfo exit) {
        try (InputStream in = exit.getTraceInputStream()) {
            if (in == null) {
                return null;
            }
            return new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8)).readLine();
        } catch (IOException e) {
            return e.toString();
        }
    }

    @Override
    public void onClick(View view) {
        // No code catches this exception, so the default uncaught exception handler gets it.
        throw new IllegalStateException("crash from the observability chapter");
    }

    @Override
    public boolean onLongClick(View view) {
        try {
            // The long click handler blocks the main thread for 60 s.
            Thread.sleep(60_000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return true;
    }
}
