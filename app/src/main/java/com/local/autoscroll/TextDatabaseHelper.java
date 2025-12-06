package com.local.autoscroll;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class TextDatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "autoscroll.db";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_TEXTS = "texts";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_TITLE = "title";
    private static final String COLUMN_CONTENT = "content";
    private static final String COLUMN_TIMESTAMP = "timestamp";
    private static final String COLUMN_IS_DONE = "is_done";

    public TextDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_TEXTS + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_TITLE + " TEXT NOT NULL, " +
                COLUMN_CONTENT + " TEXT NOT NULL, " +
                COLUMN_TIMESTAMP + " INTEGER NOT NULL, " +
                COLUMN_IS_DONE + " INTEGER DEFAULT 0)";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TEXTS);
        onCreate(db);
    }

    public long insertText(TextItem item) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_TITLE, item.getTitle());
        values.put(COLUMN_CONTENT, item.getContent());
        values.put(COLUMN_TIMESTAMP, item.getTimestamp());
        values.put(COLUMN_IS_DONE, item.isDone() ? 1 : 0);
        return db.insert(TABLE_TEXTS, null, values);
    }

    public List<TextItem> getAllTexts() {
        List<TextItem> items = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_TEXTS, null, null, null, null, null, COLUMN_TIMESTAMP + " DESC");

        if (cursor.moveToFirst()) {
            do {
                TextItem item = new TextItem();
                item.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)));
                item.setTitle(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TITLE)));
                item.setContent(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CONTENT)));
                item.setTimestamp(cursor.getLong(cursor.getColumnIndexOrThrow(COLUMN_TIMESTAMP)));
                item.setDone(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_IS_DONE)) == 1);
                items.add(item);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return items;
    }

    public int updateTextDoneStatus(int id, boolean isDone) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_IS_DONE, isDone ? 1 : 0);
        return db.update(TABLE_TEXTS, values, COLUMN_ID + " = ?", new String[]{String.valueOf(id)});
    }

    public int deleteText(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete(TABLE_TEXTS, COLUMN_ID + " = ?", new String[]{String.valueOf(id)});
    }
}
