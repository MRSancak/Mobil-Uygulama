package com.kmtal.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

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
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    private final String Tag = "etiket";

    public void islemyap(View view){
        Tag.i(Tag, "Düğme tıklandı");
        EditText editText=(EditText) findViewById(R.id.MetinBelgesi);
        Tag.i(Tag, "edit text tanımlanmadı");
        String s1 = editText.getText().toString();
        Tag.i(Tag, "edit text içindeki yazı alındı");

    }
    public void topla(View view){
        EditText txtsayi1 =(EditText) findViewById(R.id.txtsayi1);
        int sayi1 = Integer.parseInt(txtsayi1.getText().toString());
        EditText txtsayi2 =(EditText) findViewById(R.id.txtsayi2);
        int sayi2 = Integer.parseInt(txtsayi2.getText().toString());
        int sonuc= sayi1+sayi2;
        TextView labelSonuc= (TextView) findViewById(R.id.labelSonuc);
        labelSonuc.setText("sonuc: "+ sonuc);
    }
}
