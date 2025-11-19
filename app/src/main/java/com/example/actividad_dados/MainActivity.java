package com.example.actividad_dados;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    Button rollButton;
    Random random;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rollButton = findViewById(R.id.rollButton);
        random = new Random();

        rollButton.setOnClickListener(v -> {
            int roll = rollDice();

            Intent intent = new Intent(MainActivity.this, ResultActivity.class);
            String resultText;

            if (roll < 20) {
                resultText = "You Died";
            } else if (roll <= 39) {
                resultText = "Victory!";
            } else {
                resultText = "Victory! You can share your roll: " + roll;
            }

            boolean shareable = roll > 40;

            intent.putExtra("rollValue", roll);
            intent.putExtra("resultMessage", resultText);
            intent.putExtra("shareable", shareable);

            startActivity(intent);
        });
    }

    private int rollDice() {
        int d12 = random.nextInt(12) + 1;
        int d4 = random.nextInt(4) + 1;
        int d20 = random.nextInt(20) + 1;
        int d8 = random.nextInt(8) + 1;
        return d12 + d4 + d20 + d8;
    }
}
