package io.github.imgurpreetsk.afp.launchapp;

import android.app.Application;
import android.os.StrictMode;

// The memory-leaks chapter reads the StrictMode leak logs of this app.
public class LeakApplication extends Application {

    @Override
    public void onCreate() {
        super.onCreate();
        // ActivityThread counts a new activity for StrictMode only if the policy detects activity leaks, so set the policy before the first activity starts.
        StrictMode.setVmPolicy(new StrictMode.VmPolicy.Builder()
                .detectActivityLeaks()
                .detectLeakedRegistrationObjects()
                .penaltyLog()
                .build());
    }
}
