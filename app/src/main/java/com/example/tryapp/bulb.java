package com.example.tryapp;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.ToggleButton;

public class bulb extends AppCompatActivity {

    ImageView img;
    ToggleButton tgbtn;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bulb);
        img = findViewById(R.id.img);
        tgbtn = findViewById(R.id.tgbtn);

        tgbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(tgbtn.getText().equals("on")){
                    img.setImageDrawable(getDrawable(R.drawable.bulbeoff));
                }
                else{
                    img.setImageDrawable(getDrawable(R.drawable.bulbon));
                }
            }
        });
    }

    public void Insert(View view) {
    }

    public void sendmsg(View view) {
    }
}