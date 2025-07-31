package com.example.civet;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class WildAnimalReportActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_wild_animal_report);

        EditText etDescription = findViewById(R.id.etDescription);
        Button btnUploadMedia = findViewById(R.id.btnUploadMedia);
        Button btnSendReport = findViewById(R.id.btnSendReport);

        btnUploadMedia.setOnClickListener(view -> {
            // TODO: Add photo/video picker
            Toast.makeText(this, "Media upload clicked", Toast.LENGTH_SHORT).show();
        });

        btnSendReport.setOnClickListener(view -> {
            String description = etDescription.getText().toString().trim();
            if (description.isEmpty()) {
                Toast.makeText(this, "Please enter a description", Toast.LENGTH_SHORT).show();
            } else {
                // TODO: Send report logic (Firebase or backend)
                Toast.makeText(this, "Report Sent Successfully!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
