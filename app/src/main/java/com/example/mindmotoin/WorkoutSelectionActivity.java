package com.example.mindmotoin;

// מסך 3: בחירת רמה, משך ושיעור/מטרה - מעביר לסרטון באימון ביתי או לרשימת סטודיואים בסטודיו
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class WorkoutSelectionActivity extends AppCompatActivity {

    private TextView tvSelectedDifficulty, tvSelectedDuration, tvSelectedGoal, tvWorkoutSummary;
    private Button btnStartSelectedWorkout;

    private String selectedDifficulty = "מתחילה";
    private String selectedDuration = "20 דקות";
    private String selectedGoal = "פילאטיס מזרן";
    private String mode = "HOME";

    private final String[] difficulties = {"מתחילה", "בינונית", "מתקדמת"};
    private final String[] durations = {"15 דקות", "20 דקות", "30 דקות", "45 דקות"};
    private final String[] goals = {"פילאטיס מזרן", "חיזוק גוף", "גמישות ויוגה", "מתיחות והרגעה"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_workout_selection);

        String extraMode = getIntent().getStringExtra("MODE");
        if (extraMode != null && !extraMode.isEmpty()) {
            mode = extraMode;
        }

        TextView btnBackWorkout = findViewById(R.id.btnBackWorkout);
        LinearLayout cardDifficulty = findViewById(R.id.cardDifficulty);
        LinearLayout cardDuration = findViewById(R.id.cardDuration);
        LinearLayout cardGoal = findViewById(R.id.cardGoal);
        btnStartSelectedWorkout = findViewById(R.id.btnStartSelectedWorkout);

        tvSelectedDifficulty = findViewById(R.id.tvSelectedDifficulty);
        tvSelectedDuration = findViewById(R.id.tvSelectedDuration);
        tvSelectedGoal = findViewById(R.id.tvSelectedGoal);
        tvWorkoutSummary = findViewById(R.id.tvWorkoutSummary);

        if ("STUDIO".equals(mode)) {
            btnStartSelectedWorkout.setText("מצאי סטודיואים לשיעור 🌸");
        } else {
            btnStartSelectedWorkout.setText("התחילי אימון עם סרטון 🌸");
        }

        updateSummaryText();

        btnBackWorkout.setOnClickListener(v -> finish());

        cardDifficulty.setOnClickListener(v -> showChoiceDialog("בחרי רמת קושי", difficulties, choice -> {
            selectedDifficulty = choice;
            tvSelectedDifficulty.setText(choice);
            updateSummaryText();
        }));

        cardDuration.setOnClickListener(v -> showChoiceDialog("בחרי משך אימון", durations, choice -> {
            selectedDuration = choice;
            tvSelectedDuration.setText(choice);
            updateSummaryText();
        }));

        cardGoal.setOnClickListener(v -> showChoiceDialog("בחרי שיעור / מטרה", goals, choice -> {
            selectedGoal = choice;
            tvSelectedGoal.setText(choice);
            updateSummaryText();
        }));

        btnStartSelectedWorkout.setOnClickListener(v -> {
            if ("STUDIO".equals(mode)) {
                // פותח מסך עם סטודיואים שמציעים את השיעור שבחרה
                Intent studioIntent = new Intent(WorkoutSelectionActivity.this, StudioListActivity.class);
                studioIntent.putExtra("WORKOUT_TITLE", selectedGoal);
                studioIntent.putExtra("WORKOUT_LEVEL", selectedDifficulty);
                studioIntent.putExtra("WORKOUT_DURATION", selectedDuration);
                startActivity(studioIntent);
            } else {
                // אימון ביתי -> מעביר ישר למסך האימון עם הסרטון
                Intent workoutIntent = new Intent(WorkoutSelectionActivity.this, WorkoutActivity.class);
                workoutIntent.putExtra("WORKOUT_TITLE", selectedGoal);
                workoutIntent.putExtra("WORKOUT_LEVEL", selectedDifficulty);
                workoutIntent.putExtra("WORKOUT_DURATION", selectedDuration);
                workoutIntent.putExtra("WORKOUT_MODE", "HOME");
                String videoUrl = resolveHomeVideoUrl(selectedGoal);
                if (!videoUrl.isEmpty()) {
                    workoutIntent.putExtra("VIDEO_URL", videoUrl);
                }
                startActivity(workoutIntent);
            }
        });
    }

    private void updateSummaryText() {
        String modeLabel = "STUDIO".equals(mode) ? "סטודיו" : "אימון ביתי";
        tvWorkoutSummary.setText(modeLabel + " • " + selectedDifficulty + " • " + selectedDuration + " • " + selectedGoal);
    }

    // כאן ניתן להדביק כתובות Download URL מ-Firebase Storage לכל אימון ביתי
    private String resolveHomeVideoUrl(String goal) {
        switch (goal) {
            case "גמישות ויוגה":
                return "";
            case "מתיחות והרגעה":
                return "";
            case "חיזוק גוף":
                return "";
            case "פילאטיס מזרן":
            default:
                return "";
        }
    }

    private interface OnOptionSelected {
        void onSelect(String value);
    }

    private void showChoiceDialog(String title, String[] options, OnOptionSelected listener) {
        new AlertDialog.Builder(this)
                .setTitle(title)
                .setItems(options, (dialog, which) -> listener.onSelect(options[which]))
                .show();
    }
}