package com.example.barterhelper.activities;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.barterhelper.R;
import com.example.barterhelper.database.DatabaseHelper;
import com.example.barterhelper.models.Offer;

public class OfferDetailActivity extends AppCompatActivity {
    private TextView textViewDetailOfferTitle, textViewDetailOfferDescription;
    private TextView textViewDetailWantTitle, textViewDetailWantDescription;
    private TextView textViewDetailAuthorName, textViewDetailAuthorContact;
    private Button buttonContact;
    private DatabaseHelper databaseHelper;
    private Offer currentOffer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_offer_detail);

        databaseHelper = new DatabaseHelper(this);

        textViewDetailOfferTitle = findViewById(R.id.textViewDetailOfferTitle);
        textViewDetailOfferDescription = findViewById(R.id.textViewDetailOfferDescription);
        textViewDetailWantTitle = findViewById(R.id.textViewDetailWantTitle);
        textViewDetailWantDescription = findViewById(R.id.textViewDetailWantDescription);
        textViewDetailAuthorName = findViewById(R.id.textViewDetailAuthorName);
        textViewDetailAuthorContact = findViewById(R.id.textViewDetailAuthorContact);
        buttonContact = findViewById(R.id.buttonContact);

        Intent intent = getIntent();
        int offerId = intent.getIntExtra("OFFER_ID", -1);

        if (offerId != -1) {
            currentOffer = databaseHelper.getOfferById(offerId);

            if (currentOffer != null) {
                displayOfferDetails();
            } else {
                Toast.makeText(this, "Предложение не найдено", Toast.LENGTH_SHORT).show();
                finish();
            }
        } else {
            Toast.makeText(this, "Ошибка загрузки данных", Toast.LENGTH_SHORT).show();
            finish();
        }

        buttonContact.setOnClickListener(v -> contactAuthor());
    }

    private void displayOfferDetails() {
        textViewDetailOfferTitle.setText(currentOffer.getOfferTitle());
        textViewDetailOfferDescription.setText(currentOffer.getOfferDescription());
        textViewDetailWantTitle.setText(currentOffer.getWantTitle());
        textViewDetailWantDescription.setText(currentOffer.getWantDescription());
        textViewDetailAuthorName.setText(currentOffer.getAuthorName());
        textViewDetailAuthorContact.setText(currentOffer.getAuthorContact());
    }

    private void contactAuthor() {
        if (currentOffer != null) {
            String contactInfo = currentOffer.getAuthorContact();

            Intent intent;
            if (contactInfo.contains("@")) {
                intent = new Intent(Intent.ACTION_SENDTO);
                intent.setData(Uri.parse("mailto:" + contactInfo));
                intent.putExtra(Intent.EXTRA_SUBJECT, "Предложение обмена: " + currentOffer.getOfferTitle());
            } else if (contactInfo.matches(".*\\d.*")) {
                intent = new Intent(Intent.ACTION_DIAL);
                intent.setData(Uri.parse("tel:" + contactInfo));
            } else {
                Toast.makeText(this, "Контактная информация: " + contactInfo, Toast.LENGTH_LONG).show();
                return;
            }

            if (intent.resolveActivity(getPackageManager()) != null) {
                startActivity(intent);
            } else {
                Toast.makeText(this, "Нет приложения для обработки этого контакта", Toast.LENGTH_SHORT).show();
            }
        }
    }
}