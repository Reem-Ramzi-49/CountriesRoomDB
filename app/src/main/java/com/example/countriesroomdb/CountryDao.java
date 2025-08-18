package com.example.countriesroomdb;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface CountryDao {
    @Insert
    void insertCountry (Country country);
    @Update
    void EditCountry (Country country);
    @Delete
    void DeleteCountry (Country country);

    @Query("DELETE FROM CountryTable")
    void DeleteAll ();


    @Query("Select * from CountryTable")
    LiveData<List<Country>> getAllCountry ();

    @Query("SELECT * FROM countrytable WHERE id = :id LIMIT 1")
    Country getCountryById(int id);


}
