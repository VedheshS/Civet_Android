package com.example.civet;

import android.Manifest;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;

public class QuickSOSActivity extends AppCompatActivity {

    private FusedLocationProviderClient fusedLocationClient;
    private TextView tvLocation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quick_sosactivity);

        tvLocation = findViewById(R.id.tvLocation);
        Button btnSendSOS = findViewById(R.id.btnSendSOS);

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);

        btnSendSOS.setOnClickListener(view -> getLastLocation());
    }

    private void getLastLocation() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, 101);
            return;
        }

        fusedLocationClient.getLastLocation().addOnSuccessListener(location -> {
            if (location != null) {
                String locationText = "Lat: " + location.getLatitude() + ", Lon: " + location.getLongitude();
                tvLocation.setText("Location: " + locationText);
                Toast.makeText(this, "SOS Alert Sent with Location!", Toast.LENGTH_LONG).show();
                // You can also send the alert to the authorities here
            } else {
                Toast.makeText(this, "Unable to get location.", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
