package com.example.tourguideapp;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        Place place = (Place) getIntent().getSerializableExtra("place");

        if (place != null) {
            ImageView imageView = findViewById(R.id.detailImage);
            TextView nameTextView = findViewById(R.id.detailName);
            TextView locationTextView = findViewById(R.id.detailLocation);
            TextView descriptionTextView = findViewById(R.id.detailDescription);
            TextView bestTimeTextView = findViewById(R.id.detailBestTime);

            imageView.setImageResource(place.getImageResourceId());
            nameTextView.setText(place.getName());
            locationTextView.setText(place.getLocation());
            descriptionTextView.setText(place.getDescription());
            bestTimeTextView.setText("Best Time to Visit: " + place.getBestTime());
        }
    }
}
