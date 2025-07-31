package com.example.civet;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class VolunteerActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_volunteer);

        Spinner spinner = findViewById(R.id.spinnerRole);
        String[] roles = {"Forest Help", "Snake Catcher Assistant", "Bee Remover Assistant", "Animal Care Helper"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, roles);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);

        Button btnSubmit = findViewById(R.id.btnSubmitVolunteer);
        btnSubmit.setOnClickListener(view -> {
            EditText etName = findViewById(R.id.etName);
            EditText etPhone = findViewById(R.id.etPhone);
            EditText etLocation = findViewById(R.id.etLocation);

            String name = etName.getText().toString();
            String phone = etPhone.getText().toString();
            String location = etLocation.getText().toString();
            String selectedRole = spinner.getSelectedItem().toString();

            if (name.isEmpty() || phone.isEmpty() || location.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Thanks for signing up as " + selectedRole + "!", Toast.LENGTH_LONG).show();
            }
        });
    }
}
