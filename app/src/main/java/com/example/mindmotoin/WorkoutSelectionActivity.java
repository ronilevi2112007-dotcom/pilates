package com.example.mindmotoin;

// ניהול כרטיסיות הבחירה של רמת קושי, משך ומטרה ועדכון כרטיסיית הסיכום במסך 3
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class WorkoutSelectionActivity extends AppCompatActivity {

    private TextView tvSelectedDifficulty, tvSelectedDuration, tvSelectedGoal, tvWorkoutSummary, btnBackWorkout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_workout_selection);

        btnBackWorkout = findViewById(R.id.btnBackWorkout);
        tvSelectedDifficulty = findViewById(R.id.tvSelectedDifficulty);
        tvSelectedDuration = findViewById(R.id.tvSelectedDuration);
        tvSelectedGoal = findViewById(R.id.tvSelectedGoal);
        tvWorkoutSummary = findViewById(R.id.tvWorkoutSummary);

        updateSummary();

        btnBackWorkout.setOnClickListener(v -> finish());

        findViewById(R.id.cardDifficulty).setOnClickListener(v -> showChoiceDialog(
                "בחרי רמת קושי",
                new String[]{"מתחילה", "בינונית", "מתקדמת"},
                tvSelectedDifficulty
        ));

        findViewById(R.id.cardDuration).setOnClickListener(v -> showChoiceDialog(
                "בחרי משך אימון",
                new String[]{"15 דקות", "20 דקות", "30 דקות", "45 דקות"},
                tvSelectedDuration
        ));

        findViewById(R.id.cardGoal).setOnClickListener(v -> showChoiceDialog(
                "בחרי מטרה",
                new String[]{"חיזוק גוף", "גמישות", "יציבה וליבה", "שחרור והרגעה"},
                tvSelectedGoal
        ));
    }

    private void showChoiceDialog(String title, String[] options, TextView targetTextView) {
        new AlertDialog.Builder(this)
                .setTitle(title)
                .setItems(options, (dialog, which) -> {
                    targetTextView.setText(options[which]);
                    updateSummary();
                })
                .show();
    }

    private void updateSummary() {
        String summary = tvSelectedDifficulty.getText().toString()
                + " • " + tvSelectedDuration.getText().toString()
                + " • " + tvSelectedGoal.getText().toString();
        tvWorkoutSummary.setText(summary);
    }
}