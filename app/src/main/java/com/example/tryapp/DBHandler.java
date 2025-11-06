package com.example.tryapp;


import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class DBHandler extends SQLiteOpenHelper {
    public DBHandler(Context context) {
        super(context, "android", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS students (id INTEGER PRIMARY KEY AUTOINCREMENT , name VARCHAR(100), city VARCHAR(100), number VARCHAR(20));");
    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {

    }

    public void addstudents(String name, String city, String number) {
        SQLiteDatabase db = getWritableDatabase();
        db.execSQL("insert into  students(name,city,number) values('"+name+"','"+city+"','"+number+"')");
    }

    public Cursor getstudents() {
        SQLiteDatabase db = getWritableDatabase();
        return db.rawQuery("select * from students",null);
// db.query("table_name");
    }

    public void updatestudents(int id,String name, String city, String number) {
        SQLiteDatabase db = getWritableDatabase();
        db.execSQL("update  students set name='"+name+"',city='"+city+"',number=' "+number+"' where id="+id);
    }

    public void removestudents(int id){
        SQLiteDatabase db = getWritableDatabase();
        db.execSQL("delete from students where id="+id);
    }

}

