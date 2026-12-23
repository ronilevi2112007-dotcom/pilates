package com.example.mindmotoin;

// ניהול מסך הבית וניתוב לאימונים בבית, סטודיו, תכנון שבועי ומאמנת AI
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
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

        // אימונים בבית -> מסך 3 במצב ביתי (ובסיום הבחירה יפתח סרטון)
        cardHomeWorkouts.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, WorkoutSelectionActivity.class);
            intent.putExtra("MODE", "HOME");
            startActivity(intent);
        });

        // סטודיו -> מסך 3 במצב סטודיו (ובסיום הבחירה יפתח רשימת סטודיואים לשיעור שבחרה)
        cardStudio.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, WorkoutSelectionActivity.class);
            intent.putExtra("MODE", "STUDIO");
            startActivity(intent);
        });

        cardProgress.setOnClickListener(v ->
                Toast.makeText(this, "ההתקדמות שלי", Toast.LENGTH_SHORT).show());

        // תכנון אימונים -> מסך תכנון שבועי נפרד
        cardSchedule.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, WeeklyScheduleActivity.class);
            startActivity(intent);
        });

        TextView tvNavProfile = findViewById(R.id.tvNavProfile);
        tvNavProfile.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, ProfileActivity.class);
            startActivity(intent);
        });

        // מאמנת AI אישית
        btnAiCoach.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, AiCoachActivity.class);
            startActivity(intent);
        });
    }
}