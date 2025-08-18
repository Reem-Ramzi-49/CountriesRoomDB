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

        // 1- إعداد الأدابتر والـ RecyclerView
        adapter = new CountryAdapter(this);
        binding.rvCountries.setLayoutManager(new LinearLayoutManager(this));
        binding.rvCountries.setAdapter(adapter);

        // 2- إعداد الـ ViewModel
        viewModel = new ViewModelProvider(this).get(CountryViewModel.class);

        // 3- مراقبة البيانات من Room
        viewModel.getAllCountry().observe(this, countries -> {
            adapter.submitList(countries); // يتحدث الرسايكل مباشرة

         });

        // 4- إدخال بيانات افتراضية مرة واحدة فقط (لو قاعدة البيانات فاضية)
        viewModel.getAllCountry().observe(this, countries -> {
//            if (countries.isEmpty()) {
//                insertInitialData();
//            }
        });
    }

//    private void insertInitialData() {
//        List<Country> initialCountries = new ArrayList<>();
//        initialCountries.add(new Country("Palestine", "Jerusalem",  "The heart of the world." ,R.drawable.palestine));
//        initialCountries.add(new Country("Jordan", "Amman",  "Hashemite Kingdom of Jordan." ,  R.drawable.jordan));
//        initialCountries.add(new Country("Egypt", "Cairo",  "Land of the Pharaohs.",   R.drawable.egypt));
//
//        for (Country c : initialCountries) {
//            viewModel.insertCountry(c);
//        }
//    }
}
