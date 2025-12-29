package com.example.s70543_soalan1;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        EditText etBill= findViewById(R.id.etBillAmount);
        RadioGroup rgTip = findViewById(R.id.rgTipPercent);
        Button btnCalc = findViewById(R.id.btnCalculate);
        btnCalc.setOnClickListener(v ->{

                String billStr = etBill.getText().toString();
                int selectedId = rgTip.getCheckedRadioButtonId();

        if (billStr.isEmpty()) {
            Toast.makeText(this, "Bill amount must not be empty", Toast.LENGTH_SHORT).show();
            return;
        }
        double bill= Double.parseDouble(billStr);
        if (bill <= 0) {
            Toast.makeText(this,"Bill amount must be greater than 0", Toast.LENGTH_SHORT).show();
            return;
        }
        else if(selectedId==-1) {
            Toast.makeText(this,"A tip percentage must be selected", Toast.LENGTH_SHORT).show();
            return;
        }

        double percent = (selectedId == R.id.rb5)?5:  (selectedId == R.id.rb10)?10:15;
        double tip = bill * (percent/100);

        Toast.makeText(this,String.format("Tip Amount: RM%.2f",tip),Toast.LENGTH_SHORT).show();

    });

}
    }
