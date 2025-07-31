package com.example.civet;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import com.example.civet.R;
import com.google.firebase.FirebaseApp;


public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Initialize Firebase
        FirebaseApp.initializeApp(this);

        setContentView(R.layout.activity_main);

        // Wild Animal Report
        CardView cardWildAnimalReport = findViewById(R.id.cardWildAnimalReport);
        cardWildAnimalReport.setOnClickListener(view -> {
            startActivity(new Intent(MainActivity.this, WildAnimalReportActivity.class));
            Toast.makeText(MainActivity.this, "Wild Animal Report", Toast.LENGTH_SHORT).show();
        });

        // Street Animal Report
        CardView cardStreetAnimalReport = findViewById(R.id.cardStreetAnimalReport);
        cardStreetAnimalReport.setOnClickListener(view -> {
            startActivity(new Intent(MainActivity.this, StreetAnimalReportActivity.class));
            Toast.makeText(MainActivity.this, "Street Animal Report", Toast.LENGTH_SHORT).show();
        });

        // Contact Helpers
        CardView cardContactHelpers = findViewById(R.id.cardContactHelpers);
        cardContactHelpers.setOnClickListener(view -> {
            startActivity(new Intent(MainActivity.this, ContactHelpersActivity.class));
            Toast.makeText(MainActivity.this, "Contact Helpers", Toast.LENGTH_SHORT).show();
        });

        // Resources
        CardView cardResources = findViewById(R.id.cardResources);
        cardResources.setOnClickListener(view -> {
            startActivity(new Intent(MainActivity.this, ResourcesActivity.class));
            Toast.makeText(MainActivity.this, "Resources", Toast.LENGTH_SHORT).show();
        });

        // Volunteer
        CardView cardVolunteer = findViewById(R.id.cardVolunteer);
        cardVolunteer.setOnClickListener(view -> {
            startActivity(new Intent(MainActivity.this, VolunteerActivity.class));
            Toast.makeText(MainActivity.this, "Volunteer", Toast.LENGTH_SHORT).show();
        });
    }
}
