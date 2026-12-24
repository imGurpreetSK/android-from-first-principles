package io.github.imgurpreetsk.afp.launchapp;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.PreferenceDataStoreFile;
import androidx.datastore.preferences.core.PreferenceDataStoreFactory;
import androidx.datastore.preferences.core.Preferences;
import androidx.datastore.preferences.core.PreferencesKeys;
import androidx.datastore.preferences.core.PreferencesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

// The activity of the files-and-datastore chapter. It writes one value with SharedPreferences and one value with a Preferences DataStore.
public class FilesAndDatastoreActivity extends Activity {
    static final String TAG = "FilesAndDatastore";
    static final Preferences.Key<String> GREETING = PreferencesKeys.stringKey("greeting");

    // The process keeps one DataStore for the file. If two DataStores are active for one file, DataStore throws an exception.
    private static DataStore<Preferences> dataStore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // commit writes shared_prefs/settings.xml before it returns.
        boolean written = getSharedPreferences("settings", MODE_PRIVATE).edit().putString("greeting", "hello").commit();
        Log.i(TAG, "SharedPreferences commit returned " + written);

        if (dataStore == null) {
            Context app = getApplicationContext();
            dataStore = PreferenceDataStoreFactory.INSTANCE.create(
                    () -> PreferenceDataStoreFile.preferencesDataStoreFile(app, "settings"));
        }
        // A compiled suspend function takes a continuation as its last parameter. The transform is a suspend lambda, so it also takes a continuation.
        LogContinuation done = new LogContinuation();
        Object result = PreferencesKt.edit(dataStore, (prefs, cont) -> {
            prefs.set(GREETING, "hello");
            return Unit.INSTANCE;
        }, done);
        // If edit returns a value and does not suspend, it does not resume the continuation. Then this call logs the line.
        if (result != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            done.resumeWith(result);
        }
    }

    // A continuation with no state machine. DataStore resumes it when the write to files/datastore/settings.preferences_pb ends.
    private static final class LogContinuation implements Continuation<Preferences> {
        @Override
        public CoroutineContext getContext() {
            return EmptyCoroutineContext.INSTANCE;
        }

        @Override
        public void resumeWith(Object result) {
            if (result instanceof Preferences) {
                Log.i(TAG, "DataStore write ended: greeting=" + ((Preferences) result).get(GREETING));
            } else {
                Log.e(TAG, "DataStore write failed: " + result);
            }
        }
    }
}
