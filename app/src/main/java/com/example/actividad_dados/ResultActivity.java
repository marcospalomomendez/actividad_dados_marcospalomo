package com.example.actividad_dados;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    TextView resultText;
    Button shareButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        resultText = findViewById(R.id.resultText);
        shareButton = findViewById(R.id.shareButton);

        Intent intent = getIntent();
        int rollValue = intent.getIntExtra("rollValue", 0);
        String resultMessage = intent.getStringExtra("resultMessage");

        resultText.setText(resultMessage + "\nValor de la tirada: " + rollValue);

        if (rollValue > 40) {
            shareButton.setVisibility(View.VISIBLE);

        } else {
            shareButton.setVisibility(View.GONE);
        }
    }
}
