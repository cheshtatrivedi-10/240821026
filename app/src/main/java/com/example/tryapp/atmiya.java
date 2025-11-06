package com.example.tryapp;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class atmiya extends SQLiteOpenHelper {
    public atmiya(@Nullable Context context) {
        super(context, "ddb", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("create table abc (id Primary key AUTO-INCREMENT VARCHAR,GENDER VARCHAR);");

    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {
        on create(db);

    }
    public void insert(){
        SQLiteDatabase db=this.get Writeable Database();
        Content values cv=new content values();
        cv.put("name",nm);
        cv.put("department",dept);
        cv.gender("gender",gen);
        db.insert("data",null,cv);
        db.close();
    }
    public void view(){
        SQLiteDatabase db=this.getWritetable();
        db.execSQL("select*from ddb"null);
    }
}
