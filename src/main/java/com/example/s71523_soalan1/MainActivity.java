package com.example.s71523_soalan1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;


public class MainActivity extends AppCompatActivity {

    EditText editBill;
    RadioGroup rg;
    Button btnCalculate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        editBill = findViewById(editBill);
        rg = findViewById(rg.getCheckedRadioButtonId());

        btnCalculate.setOnClickListener(view -> onClick());
        }

    private EditText findViewById(EditText editBill) {
        return editBill;
    }

    public void onClick() {
        String billText = editBill.getText().toString();
        if (billText.isEmpty()) {
            Toast.makeText(MainActivity.this,
                    "Please enter bill amount",
                    Toast.LENGTH_SHORT).show();
        }
        double bill = Double.parseDouble(billText);
        if (bill <= 0) {
            Toast.makeText(MainActivity.this, "Bill amount must greater than 0", Toast.LENGTH_SHORT).show();
            return;
        }
        int selectedId = rg.getCheckedRadioButtonId();
        if (selectedId == -1) {
            Toast.makeText(MainActivity.this, "Select tip %", Toast.LENGTH_SHORT).show();
            return;
        }
        RadioButton selectedRadio = findViewById(selectedId);
        int tipPercent = Integer.parseInt(selectedRadio.getText().toString().replace("%", "")
        );
        double tip = bill * tipPercent / 100;
        Toast.makeText(MainActivity.this, "Tip Amount: RM" + String.format("%.2f", tip), Toast.LENGTH_LONG).show();
    }

}

