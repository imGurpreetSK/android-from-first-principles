package io.github.imgurpreetsk.afp.launchapp;

import android.app.Activity;
import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;

// The sqlite-and-room chapter reads the files, the pool and the journal mode of the database of this Activity.
public class SqliteActivity extends Activity {

    private static final String TAG = "SqliteRoom";

    // The Activity keeps the database open, so that dumpsys dbinfo shows its connection pool.
    private SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        NotesHelper helper = new NotesHelper(this);
        // The helper turns on WAL before it opens the database.
        helper.setWriteAheadLoggingEnabled(true);
        db = helper.getWritableDatabase();
        ContentValues row = new ContentValues();
        row.put("text", "hello");
        db.insert("notes", null, row);
        Log.i(TAG, "sqlite_version " + db.compileStatement("SELECT sqlite_version()").simpleQueryForString());
        Log.i(TAG, "journal_mode " + db.compileStatement("PRAGMA journal_mode").simpleQueryForString());
        TextView text = new TextView(this);
        text.setText(R.string.app_name);
        setContentView(text);
    }

    private static class NotesHelper extends SQLiteOpenHelper {
        NotesHelper(Context context) {
            super(context, "notes.db", null, 1);
        }

        @Override
        public void onCreate(SQLiteDatabase db) {
            db.execSQL("CREATE TABLE notes (id INTEGER PRIMARY KEY, text TEXT)");
        }

        @Override
        public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        }
    }
}
