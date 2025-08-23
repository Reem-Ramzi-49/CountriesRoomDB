package com.example.countriesroomdb;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.countriesroomdb.databinding.ActivityHomeBinding;

import java.util.ArrayList;
import java.util.List;

public class Home extends AppCompatActivity {

    private ActivityHomeBinding binding;
    private CountryAdapter adapter;
    private CountryViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityHomeBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

         adapter = new CountryAdapter(this);
        binding.rvCountries.setLayoutManager(new LinearLayoutManager(this));
        binding.rvCountries.setAdapter(adapter);

         viewModel = new ViewModelProvider(this).get(CountryViewModel.class);

         viewModel.getAllCountry().observe(this, countries -> {
            adapter.submitList(countries);

         });

         viewModel.getAllCountry().observe(this, countries -> {
//            if (countries.isEmpty()) {
//                insertInitialData();
//            }
        });
    }

}
