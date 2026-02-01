package com.example.barterhelper.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.example.barterhelper.models.Offer;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "barter.db";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_OFFERS = "offers";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_OFFER_TITLE = "offer_title";
    private static final String COLUMN_OFFER_DESCRIPTION = "offer_description";
    private static final String COLUMN_WANT_TITLE = "want_title";
    private static final String COLUMN_WANT_DESCRIPTION = "want_description";
    private static final String COLUMN_AUTHOR_NAME = "author_name";
    private static final String COLUMN_AUTHOR_CONTACT = "author_contact";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_OFFERS_TABLE = "CREATE TABLE " + TABLE_OFFERS + "("
                + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_OFFER_TITLE + " TEXT,"
                + COLUMN_OFFER_DESCRIPTION + " TEXT,"
                + COLUMN_WANT_TITLE + " TEXT,"
                + COLUMN_WANT_DESCRIPTION + " TEXT,"
                + COLUMN_AUTHOR_NAME + " TEXT,"
                + COLUMN_AUTHOR_CONTACT + " TEXT"
                + ")";
        db.execSQL(CREATE_OFFERS_TABLE);

        addSampleData(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_OFFERS);
        onCreate(db);
    }

    private void addSampleData(SQLiteDatabase db) {
        ContentValues values = new ContentValues();
        values.put(COLUMN_OFFER_TITLE, "Книга 'Мастер и Маргарита'");
        values.put(COLUMN_OFFER_DESCRIPTION, "Книга в отличном состоянии, твердый переплет");
        values.put(COLUMN_WANT_TITLE, "Комнатное растение");
        values.put(COLUMN_WANT_DESCRIPTION, "Любое неприхотливое растение в горшке");
        values.put(COLUMN_AUTHOR_NAME, "Иван");
        values.put(COLUMN_AUTHOR_CONTACT, "ivan@mail.ru");
        db.insert(TABLE_OFFERS, null, values);

        values.clear();
        values.put(COLUMN_OFFER_TITLE, "Услуги репетитора по математике");
        values.put(COLUMN_OFFER_DESCRIPTION, "Помощь школьникам 5-9 класс, 2 часа в неделю");
        values.put(COLUMN_WANT_TITLE, "Велосипед");
        values.put(COLUMN_WANT_DESCRIPTION, "Городской велосипед, любой размер");
        values.put(COLUMN_AUTHOR_NAME, "Анна");
        values.put(COLUMN_AUTHOR_CONTACT, "+7-900-123-45-67");
        db.insert(TABLE_OFFERS, null, values);

        values.clear();
        values.put(COLUMN_OFFER_TITLE, "Набор инструментов");
        values.put(COLUMN_OFFER_DESCRIPTION, "Молоток, отвертки, пассатижи - все новое");
        values.put(COLUMN_WANT_TITLE, "Портативная колонка");
        values.put(COLUMN_WANT_DESCRIPTION, "Bluetooth колонка, любая модель");
        values.put(COLUMN_AUTHOR_NAME, "Петр");
        values.put(COLUMN_AUTHOR_CONTACT, "petr_work@gmail.com");
        db.insert(TABLE_OFFERS, null, values);
    }

    public void addOffer(Offer offer) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_OFFER_TITLE, offer.getOfferTitle());
        values.put(COLUMN_OFFER_DESCRIPTION, offer.getOfferDescription());
        values.put(COLUMN_WANT_TITLE, offer.getWantTitle());
        values.put(COLUMN_WANT_DESCRIPTION, offer.getWantDescription());
        values.put(COLUMN_AUTHOR_NAME, offer.getAuthorName());
        values.put(COLUMN_AUTHOR_CONTACT, offer.getAuthorContact());

        db.insert(TABLE_OFFERS, null, values);
        db.close();
    }

    public List<Offer> getAllOffers() {
        List<Offer> offerList = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_OFFERS + " ORDER BY id DESC";

        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                Offer offer = new Offer();
                offer.setId(cursor.getInt(0));
                offer.setOfferTitle(cursor.getString(1));
                offer.setOfferDescription(cursor.getString(2));
                offer.setWantTitle(cursor.getString(3));
                offer.setWantDescription(cursor.getString(4));
                offer.setAuthorName(cursor.getString(5));
                offer.setAuthorContact(cursor.getString(6));

                offerList.add(offer);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return offerList;
    }

    public Offer getOfferById(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_OFFERS,
                new String[] {COLUMN_ID, COLUMN_OFFER_TITLE, COLUMN_OFFER_DESCRIPTION,
                        COLUMN_WANT_TITLE, COLUMN_WANT_DESCRIPTION, COLUMN_AUTHOR_NAME, COLUMN_AUTHOR_CONTACT},
                COLUMN_ID + "=?",
                new String[] {String.valueOf(id)}, null, null, null, null);

        if (cursor != null)
            cursor.moveToFirst();

        Offer offer = new Offer(
                cursor.getString(1),
                cursor.getString(2),
                cursor.getString(3),
                cursor.getString(4),
                cursor.getString(5),
                cursor.getString(6)
        );
        offer.setId(cursor.getInt(0));

        cursor.close();
        return offer;
    }
}