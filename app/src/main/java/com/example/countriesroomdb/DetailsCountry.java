package com.example.countriesroomdb;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.countriesroomdb.databinding.ActivityDetailsCountryBinding;
import com.example.countriesroomdb.databinding.DialogEditCountryBinding;

public class DetailsCountry extends AppCompatActivity {

    private ActivityDetailsCountryBinding binding;
    private CountryRoomDB db;
    private Country country;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDetailsCountryBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        db = CountryRoomDB.getDatabase(this);

        // استلام id
        int id = getIntent().getIntExtra("id", -1);

        if (id != -1) {
            new Thread(() -> {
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


        // ✅ زر الرجوع يوضع هنا في onCreate مباشرة
        binding.btnBack.setOnClickListener(view -> {
            finish(); // يغلق الصفحة ويرجع للشاشة السابقة
        });

        // زر الحذف
        binding.btnDeleteDetail.setOnClickListener(v -> showDeleteDialog());

        // زر التعديل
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
            new Thread(() -> {
                db.countryDao().DeleteCountry(country);
                runOnUiThread(() -> {
                    Toast.makeText(this, "Country deleted successfully ✅", Toast.LENGTH_SHORT).show();
                    finish();
                });
            }).start();
        }



    }


    private void showEditDialog() {
        DialogEditCountryBinding dialogBinding = DialogEditCountryBinding.inflate(getLayoutInflater());

        // تعبئة القيم الحالية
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

        // تغيير الزر Save ليتأكد قبل الإغلاق
        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
            // تحديث القيم
            country.setNameCountry(dialogBinding.etNameEdit.getText().toString().trim());
            country.setCapitalCountry(dialogBinding.etCapitalEdit.getText().toString().trim());
            country.setDescription(dialogBinding.etDescEdit.getText().toString().trim());

            // تحديث في قاعدة البيانات
            new Thread(() -> {
                db.countryDao().EditCountry(country);
                runOnUiThread(() -> {
                    // تحديث شاشة التفاصيل مباشرة
                    binding.tvNameDetail.setText(country.getNameCountry());
                    binding.tvCapitalDetail.setText(country.getCapitalCountry());
                    binding.tvDescriptionDetail.setText(country.getDescription());

                    Toast.makeText(this, "Country updated successfully ✅", Toast.LENGTH_SHORT).show();
                    dialog.dismiss();
                });
            }).start();
        });
    }
}
