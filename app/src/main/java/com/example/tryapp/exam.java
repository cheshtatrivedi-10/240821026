package com.example.tryapp;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class exam extends SQLiteOpenHelper {
    public exam(@Nullable Context context) {
        super(context, "my database", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase sl) {
        sl.execSQL();

    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {

    }
}
