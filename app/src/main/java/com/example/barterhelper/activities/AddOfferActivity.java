package com.example.barterhelper.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.barterhelper.R;
import com.example.barterhelper.database.DatabaseHelper;
import com.example.barterhelper.models.Offer;

public class AddOfferActivity extends AppCompatActivity {
    private EditText editTextOfferTitle, editTextOfferDescription;
    private EditText editTextWantTitle, editTextWantDescription;
    private EditText editTextAuthorName, editTextAuthorContact;
    private Button buttonAddOffer;
    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_offer);

        databaseHelper = new DatabaseHelper(this);

        editTextOfferTitle = findViewById(R.id.editTextOfferTitle);
        editTextOfferDescription = findViewById(R.id.editTextOfferDescription);
        editTextWantTitle = findViewById(R.id.editTextWantTitle);
        editTextWantDescription = findViewById(R.id.editTextWantDescription);
        editTextAuthorName = findViewById(R.id.editTextAuthorName);
        editTextAuthorContact = findViewById(R.id.editTextAuthorContact);
        buttonAddOffer = findViewById(R.id.buttonAddOffer);

        buttonAddOffer.setOnClickListener(v -> addNewOffer());
    }

    private void addNewOffer() {
        String offerTitle = editTextOfferTitle.getText().toString().trim();
        String offerDescription = editTextOfferDescription.getText().toString().trim();
        String wantTitle = editTextWantTitle.getText().toString().trim();
        String wantDescription = editTextWantDescription.getText().toString().trim();
        String authorName = editTextAuthorName.getText().toString().trim();
        String authorContact = editTextAuthorContact.getText().toString().trim();

        if (offerTitle.isEmpty() || wantTitle.isEmpty() || authorName.isEmpty() || authorContact.isEmpty()) {
            Toast.makeText(this, "Заполните все обязательные поля", Toast.LENGTH_SHORT).show();
            return;
        }

        Offer newOffer = new Offer(offerTitle, offerDescription, wantTitle, wantDescription, authorName, authorContact);

        databaseHelper.addOffer(newOffer);

        Toast.makeText(this, "Предложение добавлено!", Toast.LENGTH_SHORT).show();

        clearInputFields();

        finish();
    }

    private void clearInputFields() {
        editTextOfferTitle.setText("");
        editTextOfferDescription.setText("");
        editTextWantTitle.setText("");
        editTextWantDescription.setText("");
        editTextAuthorName.setText("");
        editTextAuthorContact.setText("");
    }
}