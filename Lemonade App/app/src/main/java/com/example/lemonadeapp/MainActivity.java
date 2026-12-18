package com.example.lemonadeapp;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private ImageView lemonImage;
    private TextView statusText;

    private int currentStage = 0;
    private int squeezesNeeded = 0;
    private int squeezesDone = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        lemonImage = findViewById(R.id.lemon_image);
        statusText = findViewById(R.id.status_text);

        lemonImage.setOnClickListener(v -> handleLemonClick());
    }

    private void handleLemonClick() {
        switch (currentStage) {
            case 0:
                currentStage = 1;
                squeezesNeeded = new Random().nextInt(3) + 2;
                squeezesDone = 0;
                lemonImage.setImageResource(R.drawable.lemon_squeeze);
                statusText.setText("Tap to squeeze! Need " + squeezesNeeded + " squeezes");
                Toast.makeText(this, "Picked a lemon!", Toast.LENGTH_SHORT).show();
                break;

            case 1:
                squeezesDone++;
                if (squeezesDone < squeezesNeeded) {
                    Toast.makeText(this, "Squeeze " + squeezesDone + " of " + squeezesNeeded, Toast.LENGTH_SHORT).show();
                } else {
                    currentStage = 2;
                    lemonImage.setImageResource(R.drawable.lemon_drink);
                    statusText.setText("Tap to drink the lemonade!");
                    Toast.makeText(this, "Juice ready!", Toast.LENGTH_SHORT).show();
                }
                break;

            case 2:
                currentStage = 3;
                lemonImage.setImageResource(R.drawable.lemon_restart);
                statusText.setText("Tap to start over!");
                Toast.makeText(this, "Yum! Glass is empty.", Toast.LENGTH_SHORT).show();
                break;

            case 3:
                currentStage = 0;
                lemonImage.setImageResource(R.drawable.lemon_tree);
                statusText.setText("Tap the lemon tree!");
                Toast.makeText(this, "Let's pick another lemon!", Toast.LENGTH_SHORT).show();
                break;
        }
    }
}
