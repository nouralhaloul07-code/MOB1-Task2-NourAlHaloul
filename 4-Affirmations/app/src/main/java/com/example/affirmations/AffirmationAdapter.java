package com.example.affirmations;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.affirmations.databinding.AffirmationItemBinding;

import java.util.ArrayList;

public class AffirmationAdapter extends RecyclerView.Adapter<AffirmationAdapter.AffirmationViewHolder> {
    Context context;
    ArrayList<Affirmation> affirmationList;

    public AffirmationAdapter(Context context, ArrayList<Affirmation> affirmationList) {
        this.context = context;
        this.affirmationList = affirmationList;
    }

    @NonNull
    @Override
    public AffirmationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        AffirmationItemBinding itemBinding = AffirmationItemBinding.inflate(LayoutInflater.from(context), parent, false);
        return new AffirmationViewHolder(itemBinding);
    }

    @Override
    public void onBindViewHolder(@NonNull AffirmationViewHolder holder, int position) {
        Affirmation affirmation = affirmationList.get(position);
        holder.itemBinding.imageAffirmation.setImageResource(affirmation.getImageResId());
        holder.itemBinding.textAffirmation.setText(affirmation.getText());
    }

    @Override
    public int getItemCount() {
        return affirmationList.size();
    }

    public static class AffirmationViewHolder extends RecyclerView.ViewHolder {
        private final AffirmationItemBinding itemBinding;

        public AffirmationViewHolder(AffirmationItemBinding itemBinding) {
            super(itemBinding.getRoot());
            this.itemBinding = itemBinding;
        }
    }
}
