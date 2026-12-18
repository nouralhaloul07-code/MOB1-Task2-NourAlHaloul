package com.example.lemonade;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.lemonade.databinding.ActivityMainBinding;

import java.util.Random;

public class MainActivity extends AppCompatActivity {
    int currentStep = 1;
    int squeezeCount = 0;
    int squeezeNeeded = 0;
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

        mainBinding.imageLemon.setOnClickListener(v -> nextStep());
    }

    public void nextStep() {
        switch (currentStep) {
            case 1:
                currentStep = 2;
                squeezeCount = 0;
                squeezeNeeded = new Random().nextInt(3) + 2;
                mainBinding.imageLemon.setImageResource(R.drawable.lemon_squeeze);
                mainBinding.textInstruction.setText(R.string.squeeze_lemon);
                break;
            case 2:
                squeezeCount++;
                if (squeezeCount >= squeezeNeeded) {
                    currentStep = 3;
                    mainBinding.imageLemon.setImageResource(R.drawable.lemon_drink);
                    mainBinding.textInstruction.setText(R.string.drink_lemonade);
                }
                break;
            case 3:
                currentStep = 4;
                mainBinding.imageLemon.setImageResource(R.drawable.lemon_restart);
                mainBinding.textInstruction.setText(R.string.empty_glass);
                break;
            default:
                currentStep = 1;
                mainBinding.imageLemon.setImageResource(R.drawable.lemon_tree);
                mainBinding.textInstruction.setText(R.string.pick_lemon);
                break;
        }
    }
}
