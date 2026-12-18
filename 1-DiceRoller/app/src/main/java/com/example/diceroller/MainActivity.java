package com.example.diceroller;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.diceroller.databinding.ActivityMainBinding;

import java.util.Random;

public class MainActivity extends AppCompatActivity {
    public static ActivityMainBinding mainBinding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        mainBinding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(mainBinding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(mainBinding.main, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        mainBinding.buttonRoll.setOnClickListener(v -> rollDice());
    }

    public void rollDice() {
        int diceValue = new Random().nextInt(6) + 1;
        int imageResource;
        switch (diceValue) {
            case 1:
                imageResource = R.drawable.dice_1;
                break;
            case 2:
                imageResource = R.drawable.dice_2;
                break;
            case 3:
                imageResource = R.drawable.dice_3;
                break;
            case 4:
                imageResource = R.drawable.dice_4;
                break;
            case 5:
                imageResource = R.drawable.dice_5;
                break;
            default:
                imageResource = R.drawable.dice_6;
                break;
        }
        mainBinding.imageDice.setImageResource(imageResource);
        mainBinding.imageDice.setContentDescription(String.valueOf(diceValue));
    }
}
