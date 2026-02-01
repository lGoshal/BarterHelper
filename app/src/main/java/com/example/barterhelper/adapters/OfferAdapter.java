package com.example.barterhelper.adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.barterhelper.R;
import com.example.barterhelper.activities.OfferDetailActivity;
import com.example.barterhelper.models.Offer;
import java.util.List;

public class OfferAdapter extends RecyclerView.Adapter<OfferAdapter.ViewHolder> {
    private List<Offer> offerList;
    private Context context;

    public OfferAdapter(Context context, List<Offer> offerList) {
        this.context = context;
        this.offerList = offerList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_offer, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Offer offer = offerList.get(position);

        holder.textViewOfferTitle.setText("Предлагаю: " + offer.getOfferTitle());
        holder.textViewOfferDescription.setText(offer.getOfferDescription());
        holder.textViewWantTitle.setText("Хочу получить: " + offer.getWantTitle());
        holder.textViewWantDescription.setText(offer.getWantDescription());
        holder.textViewAuthorName.setText(offer.getAuthorName());

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, OfferDetailActivity.class);
            intent.putExtra("OFFER_ID", offer.getId());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return offerList.size();
    }

    public void updateData(List<Offer> newOfferList) {
        offerList.clear();
        offerList.addAll(newOfferList);
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView textViewOfferTitle;
        TextView textViewOfferDescription;
        TextView textViewWantTitle;
        TextView textViewWantDescription;
        TextView textViewAuthorName;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            textViewOfferTitle = itemView.findViewById(R.id.textViewOfferTitle);
            textViewOfferDescription = itemView.findViewById(R.id.textViewOfferDescription);
            textViewWantTitle = itemView.findViewById(R.id.textViewWantTitle);
            textViewWantDescription = itemView.findViewById(R.id.textViewWantDescription);
            textViewAuthorName = itemView.findViewById(R.id.textViewAuthorName);
        }
    }
}