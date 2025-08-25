package com.example.apptiente;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.NumberFormat;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private EditText edtUSD;
    private TextView txtVND;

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
        edtUSD = findViewById(R.id.edtUSD);
        txtVND = findViewById(R.id.txtVND);
    }
    public void chuyendoi (View view){
        String sUSD = edtUSD.getText().toString();
        if (sUSD.isEmpty()){
            Toast.makeText(this, "Chưa nhập USD", Toast.LENGTH_SHORT).show();
            return;
        }
        Double usd = Double.parseDouble(sUSD);
        Double vnd = usd * 26000;
        NumberFormat vn =  NumberFormat.getCurrencyInstance(new Locale("vi", "VN"));
        txtVND.setText(vn.format(vnd));
    }
    public void lammoi (View view){
        edtUSD.setText("");
        txtVND.setText("");
        edtUSD.requestFocus();
    }
}