package com.maxultrax.ogtop;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;
import android.view.Gravity;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        TextView pantalla = new TextView(this);
        pantalla.setText("MAX ULTRA X\n\nAplicación iniciada correctamente");
        pantalla.setTextSize(24);
        pantalla.setGravity(Gravity.CENTER);

        setContentView(pantalla);
    }
}
