package com.example.lab6_bai2;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "PersonInfo.db";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_PERSON = "person";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_NAME = "name";
    private static final String COLUMN_CMND = "cmnd";
    private static final String COLUMN_EDUCATION = "education";
    private static final String COLUMN_HOBBIES = "hobbies";
    private static final String COLUMN_ADDITIONAL_INFO = "additional_info";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_PERSON + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_NAME + " TEXT NOT NULL, " +
                COLUMN_CMND + " TEXT NOT NULL, " +
                COLUMN_EDUCATION + " TEXT, " +
                COLUMN_HOBBIES + " TEXT, " +
                COLUMN_ADDITIONAL_INFO + " TEXT)";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PERSON);
        onCreate(db);
    }

    public long insertPerson(String name, String cmnd, String education, String hobbies, String additionalInfo) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NAME, name);
        values.put(COLUMN_CMND, cmnd);
        values.put(COLUMN_EDUCATION, education);
        values.put(COLUMN_HOBBIES, hobbies);
        values.put(COLUMN_ADDITIONAL_INFO, additionalInfo);

        long result = db.insert(TABLE_PERSON, null, values);
        return result;
    }

    public boolean checkPersonExists(String cmnd) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_PERSON, null, COLUMN_CMND + "=?",
                new String[] { cmnd }, null, null, null);
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    public int updatePerson(String cmnd, String name, String education, String hobbies, String additionalInfo) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NAME, name);
        values.put(COLUMN_EDUCATION, education);
        values.put(COLUMN_HOBBIES, hobbies);
        values.put(COLUMN_ADDITIONAL_INFO, additionalInfo);

        int result = db.update(TABLE_PERSON, values, COLUMN_CMND + "=?", new String[] { cmnd });
        return result;
    }

    public Person getPersonByCMND(String cmnd) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_PERSON, null, COLUMN_CMND + "=?",
                new String[] { cmnd }, null, null, null);

        Person person = null;
        if (cursor.moveToFirst()) {
            person = new Person();
            person.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)));
            person.setName(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NAME)));
            person.setCmnd(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CMND)));
            person.setEducation(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_EDUCATION)));
            person.setHobbies(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_HOBBIES)));
            person.setAdditionalInfo(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ADDITIONAL_INFO)));
        }
        cursor.close();
        return person;
    }

    public int getPersonCount() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + TABLE_PERSON, null);
        cursor.moveToFirst();
        int count = cursor.getInt(0);
        cursor.close();
        return count;
    }
}