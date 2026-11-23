package com.example.mindmotoin;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.card.MaterialCardView;

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        MaterialCardView cardHomeWorkouts = findViewById(R.id.cardHomeWorkouts);
        MaterialCardView cardStudio = findViewById(R.id.cardStudio);
        MaterialCardView cardProgress = findViewById(R.id.cardProgress);
        MaterialCardView cardSchedule = findViewById(R.id.cardSchedule);
        Button btnAiCoach = findViewById(R.id.btnAiCoach);

        cardHomeWorkouts.setOnClickListener(v ->
                Toast.makeText(this, "אימונים בבית", Toast.LENGTH_SHORT).show());

        cardStudio.setOnClickListener(v ->
                Toast.makeText(this, "סטודיו", Toast.LENGTH_SHORT).show());

        cardProgress.setOnClickListener(v ->
                Toast.makeText(this, "ההתקדמות שלי", Toast.LENGTH_SHORT).show());

        cardSchedule.setOnClickListener(v ->
                Toast.makeText(this, "תכנון אימונים", Toast.LENGTH_SHORT).show());

        btnAiCoach.setOnClickListener(v ->
                Toast.makeText(this, "מאמנת AI אישית", Toast.LENGTH_SHORT).show());
    }
}