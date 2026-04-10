package com.example.lab7.adapter;

import android.app.AlertDialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.*;
import android.widget.*;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;
import com.example.lab7.R;
import com.example.lab7.beans.Star;
import com.example.lab7.service.StarService;
import java.util.ArrayList;
import java.util.List;

public class StarAdapter extends RecyclerView.Adapter<StarAdapter.StarViewHolder> implements Filterable {
    private List<Star> stars;
    private List<Star> starsFilter;
    private Context context;
    private NewFilter mfilter;

    public StarAdapter(Context context, List<Star> stars) {
        this.context = context;
        this.stars = stars;
        this.starsFilter = new ArrayList<>(stars);
        this.mfilter = new NewFilter(this);
    }

    @NonNull
    @Override
    public StarViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.star_item, parent, false);
        final StarViewHolder holder = new StarViewHolder(v);
        holder.itemView.setOnClickListener(view -> {
            View popup = LayoutInflater.from(context).inflate(R.layout.star_edit_item, null);
            ImageView img = popup.findViewById(R.id.img);
            RatingBar bar = popup.findViewById(R.id.ratingBar);
            TextView idss = popup.findViewById(R.id.idss);

            Star s = starsFilter.get(holder.getAdapterPosition());
            Glide.with(context).load(s.getImg()).into(img);
            bar.setRating(s.getStar());
            idss.setText(String.valueOf(s.getId()));

            new AlertDialog.Builder(context)
                    .setTitle("Notez l'acteur :")
                    .setView(popup)
                    .setPositiveButton("Valider", (dialog, which) -> {
                        s.setStar(bar.getRating());
                        StarService.getInstance().update(s);
                        notifyItemChanged(holder.getAdapterPosition());
                    })
                    .setNegativeButton("Annuler", null)
                    .show();
        });
        return holder;
    }

    @Override
    public void onBindViewHolder(@NonNull StarViewHolder holder, int position) {
        Star s = starsFilter.get(position);
        holder.name.setText(s.getName().toUpperCase());
        holder.stars.setRating(s.getStar());
        holder.idss.setText(String.valueOf(s.getId()));
        Glide.with(context).load(s.getImg()).apply(new RequestOptions().override(100, 100)).into(holder.img);
    }

    @Override public int getItemCount() { return starsFilter.size(); }
    @Override public Filter getFilter() { return mfilter; }

    public class StarViewHolder extends RecyclerView.ViewHolder {
        TextView idss, name;
        ImageView img;
        RatingBar stars;
        public StarViewHolder(@NonNull View itemView) {
            super(itemView);
            idss = itemView.findViewById(R.id.ids);
            img = itemView.findViewById(R.id.img);
            name = itemView.findViewById(R.id.name);
            stars = itemView.findViewById(R.id.stars);
        }
    }

    public class NewFilter extends Filter {
        public RecyclerView.Adapter mAdapter;
        public NewFilter(RecyclerView.Adapter mAdapter) { this.mAdapter = mAdapter; }
        @Override
        protected FilterResults performFiltering(CharSequence charSequence) {
            List<Star> filtered = new ArrayList<>();
            if (charSequence == null || charSequence.length() == 0) {
                filtered.addAll(stars);
            } else {
                String pattern = charSequence.toString().toLowerCase().trim();
                for (Star p : stars) {
                    if (p.getName().toLowerCase().startsWith(pattern)) filtered.add(p);
                }
            }
            FilterResults results = new FilterResults();
            results.values = filtered;
            return results;
        }
        @Override
        protected void publishResults(CharSequence charSequence, FilterResults filterResults) {
            starsFilter = (List<Star>) filterResults.values;
            mAdapter.notifyDataSetChanged();
        }
    }
}