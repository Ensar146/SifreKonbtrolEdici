package com.example.sifrekontroledici;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText giris;
    TextView sonucc;
    Button btn;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        sonucc=findViewById(R.id.sonuc);
        btn=findViewById(R.id.onay);
        giris=findViewById(R.id.sifre);



        btn.setOnClickListener(view ->{
            String gsifre=giris.getText().toString();
            int sayac=0;
            boolean BuyukHarf = gsifre.matches(".*[A-Z].*");
            boolean SayiVar = gsifre.matches(".*[0-9].*");

            if(gsifre.length()>=8){
                sayac += 1;
            }
            if(BuyukHarf==true){
                sayac += 1;
            }
            if(SayiVar==true){
                sayac +=1;
            }

            try {
                switch (sayac) {
                    case 0:
                        sonucc.setText("Çok güçsüz şifre...");
                        break;
                    case 1:
                        sonucc.setText("Güçsüz şifre");
                        break;
                    case 2:
                        sonucc.setText("Orta seviye şifre!");
                        break;
                    case 3:
                        sonucc.setText("Güçlü şifre!");
                }
            }
            catch (Exception e){
                sonucc.setText("Boş bırakmayın");
            }


        });







    }
}