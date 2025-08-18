package com.example.countriesroomdb;

import android.app.Application;

import androidx.lifecycle.LiveData;

import java.util.List;

public class CountryRepository {
    private  CountryDao countryDao ;
    private LiveData<List<Country>> allCountry ;

    public CountryRepository (Application application) {
        CountryRoomDB db =CountryRoomDB.getDatabase(application);
        countryDao=db.countryDao();
        allCountry=countryDao.getAllCountry();
     }


     void  insertCountry (Country country){
        CountryRoomDB.databaseWriteExecutor.execute(new Runnable() {
            @Override
            public void run() {
                countryDao.insertCountry(country);
            }
        });
     }
         void  EditCountry (Country country){
        CountryRoomDB.databaseWriteExecutor.execute(new Runnable() {
            @Override
            public void run() {
                countryDao.EditCountry(country);
            }
        });
     }

         void  DeleteCountry (Country country){
        CountryRoomDB.databaseWriteExecutor.execute(new Runnable() {
            @Override
            public void run() {
                countryDao.DeleteCountry(country);
            }
        });
     }



    LiveData<List<Country>> getAllCountry (){
        return allCountry ;
    }

}
