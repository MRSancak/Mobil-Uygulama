
package com.kmtal.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText txtsayi1, txtsayi2;
    TextView labelSonuc;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtsayi1 = findViewById(R.id.txtsayi1);
        txtsayi2 = findViewById(R.id.txtsayi2);
        labelSonuc = findViewById(R.id.label);
    }

    public void topla(View view) {
        int sayi1 = Integer.parseInt(txtsayi1.getText().toString());
        int sayi2 = Integer.parseInt(txtsayi2.getText().toString());

        int sonuc = sayi1 + sayi2;
        labelSonuc.setText("Sonuç: " + sonuc);
    }

    public void cikar(View view) {
        int sayi1 = Integer.parseInt(txtsayi1.getText().toString());
        int sayi2 = Integer.parseInt(txtsayi2.getText().toString());

        int sonuc = sayi1 - sayi2;
        labelSonuc.setText("Sonuç: " + sonuc);
    }

    public void carp(View view) {
        int sayi1 = Integer.parseInt(txtsayi1.getText().toString());
        int sayi2 = Integer.parseInt(txtsayi2.getText().toString());

        int sonuc = sayi1 * sayi2;
        labelSonuc.setText("Sonuç: " + sonuc);
    }

    public void bol(View view) {
        int sayi1 = Integer.parseInt(txtsayi1.getText().toString());
        int sayi2 = Integer.parseInt(txtsayi2.getText().toString());

        if (sayi2 == 0) {
            labelSonuc.setText("Sıfıra bölünemez!");
        } else {
            int sonuc = sayi1 / sayi2;
            labelSonuc.setText("Sonuç: " + sonuc);
        }
    }
}
