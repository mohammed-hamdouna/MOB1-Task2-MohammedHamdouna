package com.example.tipcalculator;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.materialswitch.MaterialSwitch;
import com.google.android.material.textfield.TextInputEditText;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private TextInputEditText billEditText;
    private TextInputEditText tipEditText;
    private MaterialSwitch roundUpSwitch;
    private TextView tipResultText;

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

        billEditText = findViewById(R.id.bill_edit_text);
        tipEditText = findViewById(R.id.tip_edit_text);
        roundUpSwitch = findViewById(R.id.round_up_switch);
        tipResultText = findViewById(R.id.tip_result_text);

        TextWatcher watcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                calculateTip();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        };

        billEditText.addTextChangedListener(watcher);
        tipEditText.addTextChangedListener(watcher);

        roundUpSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> calculateTip());
    }

    private void calculateTip() {
        String billStr = billEditText.getText() != null ? billEditText.getText().toString().trim() : "";
        String tipStr = tipEditText.getText() != null ? tipEditText.getText().toString().trim() : "";

        if (billStr.isEmpty() || tipStr.isEmpty()) {
            tipResultText.setText("Tip Amount: $0.00");
            return;
        }

        try {
            double bill = Double.parseDouble(billStr);
            double tipPercent = Double.parseDouble(tipStr);

            double tip = bill * (tipPercent / 100.0);

            if (roundUpSwitch.isChecked()) {
                tip = Math.ceil(tip);
            }

            tipResultText.setText(String.format(Locale.US, "Tip Amount: $%.2f", tip));
        } catch (NumberFormatException e) {
            tipResultText.setText("Tip Amount: $0.00");
        }
    }
}