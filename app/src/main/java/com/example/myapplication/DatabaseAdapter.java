package com.example.myapplication;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;
public class DatabaseAdapter {
    private DatabaseHelper dbHelper;
    private SQLiteDatabase database;
    public DatabaseAdapter(Context context){
        dbHelper = new DatabaseHelper(context.getApplicationContext());
    }
    public DatabaseAdapter open(){
        database = dbHelper.getWritableDatabase();
        return this;
    }
    public void close(){
        dbHelper.close();
    }
    public List<User> getUsers(){
        List<User> users = new ArrayList<>();
        Cursor cursor=database.query(
                DatabaseHelper.TABLE,
                new String[]{DatabaseHelper.COLUMN_ID,
                DatabaseHelper.COLUMN_NAME,DatabaseHelper.COLUMN_YEAR},
        null,null,null,null,null
 );
        while(cursor.moveToNext()){
            long id=
                    cursor.getLong(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_ID));
            String name=
                    cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_NAME));
            int year=
                    cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_YEAR));
            users.add(new User(id,name,year));
        }
        cursor.close();
        return users;
    }
    public long insert(User user){
        ContentValues cv = new ContentValues();
        cv.put(DatabaseHelper.COLUMN_NAME,user.getName());
        cv.put(DatabaseHelper.COLUMN_YEAR,user.getYear());
        return database.insert(DatabaseHelper.TABLE,null,cv);
    }
    public long update(User user){
        ContentValues cv = new ContentValues();
        cv.put(DatabaseHelper.COLUMN_NAME,user.getName());
        cv.put(DatabaseHelper.COLUMN_YEAR,user.getYear());
        return database.update(
                DatabaseHelper.TABLE,
                cv,
                DatabaseHelper.COLUMN_ID+"=?",
                new String[]{String.valueOf(user.getId())}
 );
    }
    public long delete(long id){
        return database.delete(
                DatabaseHelper.TABLE,
                DatabaseHelper.COLUMN_ID+"=?",
                new String[]{String.valueOf(id)}
 );
    }
    public User getUser(long id){
        Cursor cursor=database.query(
                DatabaseHelper.TABLE,
                null,
                DatabaseHelper.COLUMN_ID+"=?",
                new String[]{String.valueOf(id)},
        null,null,null
 );
        User user = null;
        if(cursor.moveToFirst()){
            String name=
                    cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_NAME));
            int year=
                    cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_YEAR));
            user = new User(id,name,year);
        }
        cursor.close();
        return user;
    }
}
