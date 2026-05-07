package com.keerthana.lostandfound;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "lostandfound.db";
    private static final int DATABASE_VERSION = 1;

    // Table and column names
    public static final String TABLE_NAME       = "items";
    public static final String COL_ID           = "id";
    public static final String COL_POST_TYPE    = "post_type";
    public static final String COL_NAME         = "name";
    public static final String COL_PHONE        = "phone";
    public static final String COL_DESCRIPTION  = "description";
    public static final String COL_DATE         = "date";
    public static final String COL_LOCATION     = "location";
    public static final String COL_CATEGORY     = "category";
    public static final String COL_IMAGE_PATH   = "image_path";
    public static final String COL_TIMESTAMP    = "date_time_stamp";

    private static final String CREATE_TABLE =
            "CREATE TABLE " + TABLE_NAME + " (" +
                    COL_ID          + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COL_POST_TYPE   + " TEXT, " +
                    COL_NAME        + " TEXT, " +
                    COL_PHONE       + " TEXT, " +
                    COL_DESCRIPTION + " TEXT, " +
                    COL_DATE        + " TEXT, " +
                    COL_LOCATION    + " TEXT, " +
                    COL_CATEGORY    + " TEXT, " +
                    COL_IMAGE_PATH  + " TEXT, " +
                    COL_TIMESTAMP   + " TEXT)";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    // INSERT a new item
    public boolean insertItem(LostFoundItem item) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_POST_TYPE,   item.getPostType());
        values.put(COL_NAME,        item.getName());
        values.put(COL_PHONE,       item.getPhone());
        values.put(COL_DESCRIPTION, item.getDescription());
        values.put(COL_DATE,        item.getDate());
        values.put(COL_LOCATION,    item.getLocation());
        values.put(COL_CATEGORY,    item.getCategory());
        values.put(COL_IMAGE_PATH,  item.getImagePath());
        values.put(COL_TIMESTAMP,   item.getDateTimeStamp());
        long result = db.insert(TABLE_NAME, null, values);
        db.close();
        return result != -1;
    }

    // GET all items
    public List<LostFoundItem> getAllItems() {
        List<LostFoundItem> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_NAME + " ORDER BY " + COL_ID + " DESC", null);
        if (cursor.moveToFirst()) {
            do {
                list.add(cursorToItem(cursor));
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return list;
    }

    // GET items filtered by category
    public List<LostFoundItem> getItemsByCategory(String category) {
        List<LostFoundItem> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT * FROM " + TABLE_NAME + " WHERE " + COL_CATEGORY + " = ? ORDER BY " + COL_ID + " DESC",
                new String[]{category}
        );
        if (cursor.moveToFirst()) {
            do {
                list.add(cursorToItem(cursor));
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return list;
    }

    // DELETE an item by id
    public void deleteItem(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_NAME, COL_ID + " = ?", new String[]{String.valueOf(id)});
        db.close();
    }

    // Helper: convert cursor row → LostFoundItem object
    private LostFoundItem cursorToItem(Cursor cursor) {
        return new LostFoundItem(
                cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID)),
                cursor.getString(cursor.getColumnIndexOrThrow(COL_POST_TYPE)),
                cursor.getString(cursor.getColumnIndexOrThrow(COL_NAME)),
                cursor.getString(cursor.getColumnIndexOrThrow(COL_PHONE)),
                cursor.getString(cursor.getColumnIndexOrThrow(COL_DESCRIPTION)),
                cursor.getString(cursor.getColumnIndexOrThrow(COL_DATE)),
                cursor.getString(cursor.getColumnIndexOrThrow(COL_LOCATION)),
                cursor.getString(cursor.getColumnIndexOrThrow(COL_CATEGORY)),
                cursor.getString(cursor.getColumnIndexOrThrow(COL_IMAGE_PATH)),
                cursor.getString(cursor.getColumnIndexOrThrow(COL_TIMESTAMP))
        );
    }
}