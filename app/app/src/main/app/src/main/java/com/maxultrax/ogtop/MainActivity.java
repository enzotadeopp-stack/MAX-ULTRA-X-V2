package com.maxultrax.ogtop;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(1);
        layout.setPadding(30, 40, 30, 30);
        layout.setGravity(Gravity.CENTER);
        layout.setBackgroundColor(Color.rgb(8, 12, 25));

        TextView titulo = new TextView(this);
        titulo.setText("MAX ULTRA X");
        titulo.setTextSize(32);
        titulo.setTextColor(Color.CYAN);
        titulo.setGravity(Gravity.CENTER);

        layout.addView(titulo);

        TextView subtitulo = new TextView(this);
        subtitulo.setText("SENSITIVITY PANEL V2");
        subtitulo.setTextColor(Color.WHITE);
        subtitulo.setTextSize(15);
        subtitulo.setGravity(Gravity.CENTER);

        layout.addView(subtitulo);

        for (int i = 1; i <= 6; i++) {
            Button boton = new Button(this);
            boton.setText("PRESET " + i);

            final int numero = i;

            boton.setOnClickListener(v ->
                Toast.makeText(this,
                    "Preset " + numero + " seleccionado",
                    Toast.LENGTH_SHORT).show()
            );

            layout.addView(boton);
        }

        setContentView(layout);
    }
}
