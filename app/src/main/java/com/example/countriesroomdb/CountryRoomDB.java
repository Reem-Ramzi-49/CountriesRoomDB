package com.example.countriesroomdb;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
@Database(entities = {Country.class}, version = 1, exportSchema = false)
public abstract class CountryRoomDB extends RoomDatabase {

    public abstract CountryDao countryDao();

    private static volatile CountryRoomDB INSTANCE;
    private static final int NUMBER_OF_THREADS = 4 ;
    static final ExecutorService databaseWriteExecutor =
            Executors.newFixedThreadPool(NUMBER_OF_THREADS);

    public static CountryRoomDB getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (CountryRoomDB.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    CountryRoomDB.class, "Country_RoomDB")
                            .fallbackToDestructiveMigration()
                            .addCallback(sRoomDatabaseCallback)
                            .build();
                }
            }
        }
        return INSTANCE;
    }

    private static final RoomDatabase.Callback sRoomDatabaseCallback =
            new RoomDatabase.Callback() {
                @Override public void onCreate(@NonNull SupportSQLiteDatabase db) {
                    databaseWriteExecutor.execute(() -> {
                        CountryDao dao = INSTANCE.countryDao();
                        dao.DeleteAll();
                        dao.insertCountry(new Country("Palestine","Jerusalem","The land of peace, rich with history and culture.", R.drawable.palestine));
                        dao.insertCountry(new Country("Jordan","Amman","Famous for Petra and the Dead Sea.", R.drawable.jordan));
                        dao.insertCountry(new Country("Egypt","Cairo","Home of the pyramids and the Nile river.", R.drawable.egypt));
                        dao.insertCountry(new Country("Saudi Arabia","Riyadh","Known for Mecca and Medina, the holy cities of Islam.", R.drawable.saudi));
                        dao.insertCountry(new Country("Lebanon","Beirut","Famous for its Mediterranean coast and cedars.", R.drawable.lebanon));
                        dao.insertCountry(new Country("Syria","Damascus","One of the oldest continuously inhabited cities in the world.", R.drawable.syria));
                        dao.insertCountry(new Country("Iraq","Baghdad","Rich in Mesopotamian history and culture.", R.drawable.iraq));
                        dao.insertCountry(new Country("Morocco","Rabat","Known for Marrakesh and the Sahara desert.", R.drawable.morocco));
                        dao.insertCountry(new Country("Tunisia","Tunis","Famous for Carthage ruins and Mediterranean beaches.", R.drawable.tunisia));
                        dao.insertCountry(new Country("Turkey", "Ankara", "A country that bridges Europe and Asia, rich in Ottoman history.", R.drawable.turkey));
                         dao.insertCountry(new Country("Indonesia", "Jakarta", "The world's largest island country and home to diverse cultures.", R.drawable.indonesia));
                        dao.insertCountry(new Country("Malaysia", "Kuala Lumpur", "Known for its modern cities, rainforests, and multicultural society.", R.drawable.malaysia));

                    });
                }
            };
}





