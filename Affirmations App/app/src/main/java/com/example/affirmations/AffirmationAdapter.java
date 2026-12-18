package com.example.affirmations;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AffirmationAdapter extends RecyclerView.Adapter<AffirmationAdapter.AffirmationViewHolder> {

    private final List<Affirmation> affirmations;

    public AffirmationAdapter(List<Affirmation> affirmations) {
        this.affirmations = affirmations;
    }

    @NonNull
    @Override
    public AffirmationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.affirmation_item, parent, false);
        return new AffirmationViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AffirmationViewHolder holder, int position) {
        Affirmation affirmation = affirmations.get(position);
        holder.image.setImageResource(affirmation.getImageResId());
        holder.text.setText(affirmation.getText());
    }

    @Override
    public int getItemCount() {
        return affirmations.size();
    }

    public static class AffirmationViewHolder extends RecyclerView.ViewHolder {
        ImageView image;
        TextView text;

        public AffirmationViewHolder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.image);
            text = itemView.findViewById(R.id.text);
        }
    }
}