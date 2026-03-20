package com.example.faculdade;

import android.content.Intent;
import android.icu.util.BuddhistCalendar;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements View.OnClickListener{


    //onStop
    //onPause
    //onStop
    //onDestroy


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Button botaoConfig = (Button) findViewById(R.id.configuracao);
        Button botaoSobre = (Button) findViewById(R.id.sobre);
        Button botaoSair = (Button) findViewById(R.id.sair);
        botaoConfig.setOnClickListener(this);
        botaoSair.setOnClickListener(this);
        botaoSobre.setOnClickListener(this);
    }

    @Override
    protected void onStart() {
        super.onStart();
        Toast.makeText(this,"olá mundo", Toast.LENGTH_SHORT).show();
    }

    protected void onPause(){
        super.onPause();
        Toast.makeText(this, "está pausado", Toast.LENGTH_SHORT).show();
    }

    protected void onStop(){
        super.onStop();
        Toast.makeText(this, "Está cancelado", Toast.LENGTH_SHORT).show();
    }

    protected void onDestroy(){
        super.onDestroy();
        Toast.makeText(this, "Foi destruido", Toast.LENGTH_SHORT).show();
    }


    @Override
    public void onClick(View view) {
        int id = view.getId();
        if(view.getId()==R.id.configuracao){
            //acao associada a configuração
        }

        if(view.getId()==R.id.sobre){
            //acao associada a configuração

            //Associação do botao a nova Activity
            Intent i = new Intent(this, SobreActivity.class);
            startActivity(i);

        }

        if(view.getId()==R.id.sair){
            finish();
            //acao associada a configuração
        }

    }
}