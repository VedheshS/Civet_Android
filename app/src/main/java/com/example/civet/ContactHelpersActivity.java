package com.example.civet;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class ContactHelpersActivity extends AppCompatActivity {

    private final String snakeCatcherNumber = "9876543210";
    private final String beeRemoverNumber = "9876543222";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact_helpers);

        // Call Snake Catcher
        Button btnCallSnakeCatcher = findViewById(R.id.btnCallSnakeCatcher);
        btnCallSnakeCatcher.setOnClickListener(view -> {
            Intent callIntent = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + snakeCatcherNumber));
            startActivity(callIntent);
        });

        // Call Bee Remover
        Button btnCallBeeRemover = findViewById(R.id.btnCallBeeRemover);
        btnCallBeeRemover.setOnClickListener(view -> {
            Intent callIntent = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + beeRemoverNumber));
            startActivity(callIntent);
        });

        // WhatsApp Snake Catcher
        Button btnWhatsAppSnakeCatcher = findViewById(R.id.btnWhatsAppSnakeCatcher);
        btnWhatsAppSnakeCatcher.setOnClickListener(view -> openWhatsApp(snakeCatcherNumber));

        // WhatsApp Bee Remover
        Button btnWhatsAppBeeRemover = findViewById(R.id.btnWhatsAppBeeRemover);
        btnWhatsAppBeeRemover.setOnClickListener(view -> openWhatsApp(beeRemoverNumber));
    }

    private void openWhatsApp(String number) {
        Uri uri = Uri.parse("https://wa.me/" + number);
        Intent intent = new Intent(Intent.ACTION_VIEW, uri);
        startActivity(intent);
    }
}
