package com.example.tipcalculator;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.tipcalculator.databinding.ActivityMainBinding;

import android.text.Editable;
import android.text.TextWatcher;

import java.text.NumberFormat;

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

        TextWatcher textWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                calculateTip();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        };
        mainBinding.editTextBill.addTextChangedListener(textWatcher);
        mainBinding.editTextTipPercent.addTextChangedListener(textWatcher);
        mainBinding.switchRoundUp.setOnCheckedChangeListener((buttonView, isChecked) -> calculateTip());
        calculateTip();
    }

    public void calculateTip() {
        String billText = mainBinding.editTextBill.getText().toString();
        String percentText = mainBinding.editTextTipPercent.getText().toString();
        double bill = billText.isEmpty() ? 0 : Double.parseDouble(billText);
        double percent = percentText.isEmpty() ? 0 : Double.parseDouble(percentText);
        double tip = bill * percent / 100;
        if (mainBinding.switchRoundUp.isChecked()) {
            tip = Math.ceil(tip);
        }
        String formattedTip = NumberFormat.getCurrencyInstance().format(tip);
        mainBinding.textTipAmount.setText(getString(R.string.tip_amount, formattedTip));
    }
}
