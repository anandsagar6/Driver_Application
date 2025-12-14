package com.example.driver;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class SetupYourAccountActivity extends AppCompatActivity {

    Button setupButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_setup_your_account);

        setupButton = findViewById(R.id.setupButton);

        setupButton.setOnClickListener(view -> {
            Intent i = new Intent(SetupYourAccountActivity.this, RegistrationActivity.class);
            startActivity(i);
            overridePendingTransition(android.R.anim.fade_out, android.R.anim.fade_in);
            finish();
        });
    }

    @Override
    public void finish() {
        super.finish();
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
    }
}
