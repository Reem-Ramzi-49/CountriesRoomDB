package com.example.countriesroomdb;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Database(entities = {Country.class} ,version = 1 , exportSchema = false)
public abstract class CountryRoomDB  extends RoomDatabase {
    public abstract  CountryDao countryDao ();


    private static volatile CountryRoomDB INSTANCE;
    private static final int NUMBER_OF_THREADS = 4;
    static final ExecutorService databaseWriteExecutor =
            Executors.newFixedThreadPool(NUMBER_OF_THREADS);

    static CountryRoomDB getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (CountryRoomDB.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    CountryRoomDB.class, "Country_RoomDB")
                            .addCallback(sRoomDatabaseCallback)
                            .build();
                }
            }
        }
        return INSTANCE;
    }


    private static RoomDatabase.Callback sRoomDatabaseCallback = new RoomDatabase.Callback() {
        @Override
        public void onCreate(@NonNull SupportSQLiteDatabase db) {
            super.onCreate(db);

            // If you want to keep data through app restarts,
            // comment out the following block
            databaseWriteExecutor.execute(() -> {
                // Populate the database in the background.
                // If you want to start with more words, just add them.
                CountryDao dao = INSTANCE.countryDao();
                dao.DeleteAll();

                Country country = new Country("Palestine" , "Jerusalem", android.R.drawable.sym_call_missed);
                dao.insertCountry(country);
                 country = new Country("Baljem" , "Brocel", android.R.drawable.star_big_on);
                dao.insertCountry(country );
            });
        }
    };



}

