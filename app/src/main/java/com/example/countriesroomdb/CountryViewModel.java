package com.example.countriesroomdb;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import java.util.List;

public class CountryViewModel extends AndroidViewModel {
    private CountryRepository countryRepository;
//    private LiveData<List<Country>> allCountry ;

    public CountryViewModel(@NonNull Application application) {
        super(application);
        countryRepository =new CountryRepository(application);
//        allCountry = countryRepository.getAllCountry();
    }

    void insertCountry(Country country){
        countryRepository.insertCountry(country);
    }

   void EditCountry(Country country){
        countryRepository.EditCountry(country);
    }

   void DeleteCountry(Country country){
        countryRepository.DeleteCountry(country);
    }

    LiveData<List<Country>> getAllCountry  (){
        return countryRepository.getAllCountry();
    }

}
