package com.example.faculdade;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SobreActivity extends AppCompatActivity implements View.OnClickListener {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sobre);


        Button botaoVoltar = (Button) findViewById(R.id.voltar);
        botaoVoltar.setOnClickListener(this);

    }


        @Override
        public void onClick(View view) {


            if(view.getId()==R.id.sobre){
            Intent i = new Intent(this, MainActivity.class);
            finish();


            }


        }




    }


