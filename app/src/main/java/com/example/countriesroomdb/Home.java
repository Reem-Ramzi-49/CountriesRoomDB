package com.example.countriesroomdb;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.countriesroomdb.databinding.ActivityHomeBinding;
import com.example.countriesroomdb.databinding.ActivityMainBinding;

import java.util.ArrayList;

public class Home extends AppCompatActivity {
ActivityHomeBinding binding ;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding= ActivityHomeBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });



        ArrayList<Country> countryArrayList =new ArrayList<>();
//        countryArrayList.add(new Country("Palestin","Qudes", android.R.drawable.presence_audio_busy));
//        countryArrayList.add(new Country("Palestin","Qudes", android.R.drawable.checkbox_on_background));

        binding.rvCountries.setAdapter(new CountryAdapter(this , countryArrayList));
        binding.rvCountries.setLayoutManager(new LinearLayoutManager(this));

    }
}