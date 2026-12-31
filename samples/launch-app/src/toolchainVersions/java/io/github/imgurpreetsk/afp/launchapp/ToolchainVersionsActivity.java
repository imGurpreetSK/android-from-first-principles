package io.github.imgurpreetsk.afp.launchapp;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;

import java.util.UUID;

// The toolchain-versions chapter starts this Activity. The compat change ENABLE_STRICT_VALIDATION decides the result of the parse.
public class ToolchainVersionsActivity extends Activity {

    private static final String TAG = "ToolchainVersions";

    // 37 characters: the first group has 9 digits, not 8.
    private static final String INPUT = "000000000-0000-0000-0000-000000000000";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        String result;
        try {
            result = UUID.fromString(INPUT).toString();
        } catch (IllegalArgumentException e) {
            result = e.toString();
        }
        Log.i(TAG, "fromString: " + result);
        TextView text = new TextView(this);
        text.setText(result);
        setContentView(text);
    }
}
