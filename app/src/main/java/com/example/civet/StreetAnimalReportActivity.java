package com.example.civet;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class StreetAnimalReportActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_street_animal_report);

        EditText etDescription = findViewById(R.id.etStreetAnimalDesc);
        Button btnUpload = findViewById(R.id.btnUploadStreetAnimalPhoto);
        Button btnSubmit = findViewById(R.id.btnSubmitStreetAnimalReport);

        btnUpload.setOnClickListener(view -> {
            // TODO: Add file chooser for photo/video
            Toast.makeText(this, "Media upload clicked", Toast.LENGTH_SHORT).show();
        });

        btnSubmit.setOnClickListener(view -> {
            String desc = etDescription.getText().toString().trim();
            if (desc.isEmpty()) {
                Toast.makeText(this, "Please enter a description", Toast.LENGTH_SHORT).show();
            } else {
                // TODO: Send data to backend or show success
                Toast.makeText(this, "Street animal report submitted!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
