package com.example.countriesroomdb;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.countriesroomdb.databinding.ItemCountryBinding;

import java.util.ArrayList;

public class CountryAdapter extends RecyclerView.Adapter <CountryAdapter.MyHolder> {

    Context context ;
    ArrayList<Country> countryArrayList ;
    CountryListner countryListner ;

    public CountryAdapter(Context context, ArrayList<Country> countryArrayList) {
        this.context = context;
        this.countryArrayList = countryArrayList;
    }

    public CountryAdapter(Context context, ArrayList<Country> countryArrayList, CountryListner countryListner) {
        this.context = context;
        this.countryArrayList = countryArrayList;
        this.countryListner = countryListner;
    }

    @NonNull
    @Override
    public MyHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemCountryBinding binding =ItemCountryBinding.inflate(LayoutInflater.from(parent.getContext()) , parent ,false);

        return new MyHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull MyHolder holder, int position) {
        int pos = position ;
        Country country =countryArrayList.get(pos);

        holder.NameCountry.setText(country.getNameCountry());
        holder.CapitalCountry.setText(country.getCapitalCountry());
        holder.ImgFlag.setImageResource(country.getImgFlag());

        //ميثود تعديل العنصر
        holder.Edit.setOnClickListener(view -> {
            countryListner.OnEdit(pos);
        });

        //ميثود حذف العنصر
        holder.Delete.setOnClickListener(view -> {
            countryListner.OnDelete(pos);
        });
    }

    @Override
    public int getItemCount() {
        return countryArrayList.size();
    }

    public class MyHolder extends RecyclerView.ViewHolder {
        TextView NameCountry , CapitalCountry ;
        ImageView ImgFlag  , Edit ,Delete;
        public MyHolder(ItemCountryBinding binding) {
            super(binding.getRoot());

            NameCountry =binding.tvName ;
            CapitalCountry =binding.tvCapital ;
            ImgFlag =binding.imgFlag ;
            Edit=binding.btnEdit ;
            Delete=binding.btnDelete ;


        }
    }
}
