package com.example.countriesroomdb;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.countriesroomdb.databinding.ActivityDetailsCountryBinding;
import com.example.countriesroomdb.databinding.DialogEditCountryBinding;

public class DetailsCountry extends AppCompatActivity {

    private ActivityDetailsCountryBinding binding;
    private CountryViewModel viewModel;
    private Country country;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDetailsCountryBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

         viewModel = new ViewModelProvider(this).get(CountryViewModel.class);

        int id = getIntent().getIntExtra("id", -1);

        if (id != -1) {
            new Thread(() -> {
                CountryRoomDB db = CountryRoomDB.getDatabase(this);
                country = db.countryDao().getCountryById(id);
                if (country != null) {
                    runOnUiThread(() -> {
                        binding.tvNameDetail.setText(country.getNameCountry());
                        binding.tvCapitalDetail.setText(country.getCapitalCountry());
                        binding.tvDescriptionDetail.setText(country.getDescription());
                        binding.imgFlagDetail.setImageResource(country.getImgFlag());
                    });
                }
            }).start();
        }

         binding.btnBack.setOnClickListener(view -> finish());

         binding.btnDeleteDetail.setOnClickListener(v -> showDeleteDialog());

         binding.btnEditDetail.setOnClickListener(v -> showEditDialog());
    }

    private void showDeleteDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Delete Confirmation")
                .setMessage("Are you sure you want to delete this country?")
                .setPositiveButton("Yes", (dialog, which) -> deleteCountry())
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void deleteCountry() {
        if (country != null) {
            viewModel.DeleteCountry(country);
            Toast.makeText(this, "Country deleted successfully ", Toast.LENGTH_SHORT).show();
            finish();
        }
    }

    private void showEditDialog() {
        DialogEditCountryBinding dialogBinding = DialogEditCountryBinding.inflate(getLayoutInflater());

         dialogBinding.etNameEdit.setText(country.getNameCountry());
        dialogBinding.etCapitalEdit.setText(country.getCapitalCountry());
        dialogBinding.etDescEdit.setText(country.getDescription());

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("Edit Country")
                .setView(dialogBinding.getRoot())
                .setPositiveButton("Save", null)
                .setNegativeButton("Cancel", (d, w) -> d.dismiss())
                .create();

        dialog.show();

        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
             country.setNameCountry(dialogBinding.etNameEdit.getText().toString().trim());
            country.setCapitalCountry(dialogBinding.etCapitalEdit.getText().toString().trim());
            country.setDescription(dialogBinding.etDescEdit.getText().toString().trim());

             viewModel.EditCountry(country);

             binding.tvNameDetail.setText(country.getNameCountry());
            binding.tvCapitalDetail.setText(country.getCapitalCountry());
            binding.tvDescriptionDetail.setText(country.getDescription());

            Toast.makeText(this, "Country updated successfully ", Toast.LENGTH_SHORT).show();
            dialog.dismiss();
        });
    }
}
