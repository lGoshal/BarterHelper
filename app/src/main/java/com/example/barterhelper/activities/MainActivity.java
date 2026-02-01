package com.example.barterhelper.activities;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.barterhelper.R;
import com.example.barterhelper.adapters.OfferAdapter;
import com.example.barterhelper.database.DatabaseHelper;
import com.example.barterhelper.models.Offer;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private RecyclerView recyclerViewOffers;
    private OfferAdapter offerAdapter;
    private DatabaseHelper databaseHelper;
    private FloatingActionButton fabAddOffer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        databaseHelper = new DatabaseHelper(this);

        recyclerViewOffers = findViewById(R.id.recyclerViewOffers);
        fabAddOffer = findViewById(R.id.fabAddOffer);

        recyclerViewOffers.setLayoutManager(new LinearLayoutManager(this));

        loadOffers();

        fabAddOffer.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddOfferActivity.class);
            startActivity(intent);
        });
    }

    private void loadOffers() {
        List<Offer> offerList = databaseHelper.getAllOffers();

        offerAdapter = new OfferAdapter(this, offerList);
        recyclerViewOffers.setAdapter(offerAdapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadOffers();
    }
}