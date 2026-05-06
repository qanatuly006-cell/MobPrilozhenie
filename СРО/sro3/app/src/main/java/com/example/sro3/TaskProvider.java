package com.example.sro3;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;

public class TaskProvider extends ContentProvider {
    DBHelper dbHelper;
    @Override
    public boolean onCreate() { dbHelper = new DBHelper(getContext()); return true; }

    @Override
    public Cursor query(Uri uri, String[] projection, String selection, String[] args, String sort) {
        return dbHelper.getReadableDatabase().query("tasks", projection, selection, args, null, null, sort);
    }

    @Override
    public String getType(Uri uri) { return "vnd.android.cursor.dir/tasks"; }
    @Override
    public Uri insert(Uri uri, ContentValues values) { return null; }
    @Override
    public int delete(Uri uri, String selection, String[] args) { return 0; }
    @Override
    public int update(Uri uri, ContentValues v, String s, String[] args) { return 0; }
}