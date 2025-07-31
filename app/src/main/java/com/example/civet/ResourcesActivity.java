package com.example.civet;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class ResourcesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resources);

        // First Aid Snake Bite
        Button btnFirstAidSnakeBite = findViewById(R.id.btnFirstAidSnakeBite);
        btnFirstAidSnakeBite.setOnClickListener(view -> {
            Intent firstAidInfo = new Intent(Intent.ACTION_VIEW,
                    Uri.parse("https://www.msdmanuals.com/en-in/home/injuries-and-poisoning/bites-and-stings/snakebites"));
            startActivity(firstAidInfo);
        });

        // Nearby Hospitals
        Button btnNearbyHospitals = findViewById(R.id.btnNearbyHospitals);
        btnNearbyHospitals.setOnClickListener(view -> {
            Intent mapsIntent = new Intent(Intent.ACTION_VIEW,
                    Uri.parse("geo:0,0?q=hospitals near me"));
            startActivity(mapsIntent);
        });

        // Alert Hospital
        Button btnAlertHospital = findViewById(R.id.btnAlertHospital);
        btnAlertHospital.setOnClickListener(view -> {
            Intent smsIntent = new Intent(Intent.ACTION_SENDTO);
            smsIntent.setData(Uri.parse("smsto:")); // Only SMS apps should handle this
            smsIntent.putExtra("sms_body", "Emergency: A snake bite victim is on the way to your hospital. Please be ready.");
            startActivity(smsIntent);
        });
    }
}
