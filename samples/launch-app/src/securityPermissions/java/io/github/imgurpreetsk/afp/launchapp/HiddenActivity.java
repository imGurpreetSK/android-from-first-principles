package io.github.imgurpreetsk.afp.launchapp;

import android.app.Activity;

// The security-permissions chapter starts this Activity from adb. Its manifest entry sets android:exported to false, so the start fails with a SecurityException.
public class HiddenActivity extends Activity {
}
