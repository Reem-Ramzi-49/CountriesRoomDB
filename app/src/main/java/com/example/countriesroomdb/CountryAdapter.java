package com.example.countriesroomdb;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import com.example.countriesroomdb.databinding.ItemCountryBinding;

public class CountryAdapter extends ListAdapter<Country, CountryAdapter.MyHolder> {

    private final Context context;

    public CountryAdapter(Context context) {
        super(DIFF_CALLBACK);
        this.context = context;
    }

    @NonNull
    @Override
    public MyHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemCountryBinding binding = ItemCountryBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false
        );
        return new MyHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull MyHolder holder, int position) {
        Country country = getItem(position);

        holder.binding.tvName.setText(country.getNameCountry());
        holder.binding.tvCapital.setText(country.getCapitalCountry());
//        holder.binding.tvDescription.setText(country.getDescription());
        holder.binding.imgFlag.setImageResource(country.getImgFlag());

        // فتح صفحة التفاصيل فقط
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, DetailsCountry.class);
            intent.putExtra("id", country.getId());
            intent.putExtra("name", country.getNameCountry());
            intent.putExtra("capital", country.getCapitalCountry());
            intent.putExtra("flag", country.getImgFlag());
            intent.putExtra("description", country.getDescription());
            context.startActivity(intent);
        });
    }

    public static final DiffUtil.ItemCallback<Country> DIFF_CALLBACK =
            new DiffUtil.ItemCallback<Country>() {
                @Override
                public boolean areItemsTheSame(@NonNull Country oldItem, @NonNull Country newItem) {
                    return oldItem.getId() == newItem.getId();
                }

                @Override
                public boolean areContentsTheSame(@NonNull Country oldItem, @NonNull Country newItem) {
                    return oldItem.equals(newItem);
                }
            };

    static class MyHolder extends RecyclerView.ViewHolder {

        ItemCountryBinding binding;

        public MyHolder(ItemCountryBinding binding) {
            super(binding.getRoot());
            this.binding =binding ;
//            tvName=binding.tvName ;
//            tvCapital=binding.tvCapital;
//            imgFlag=binding.imgFlag;


        }
    }
}
