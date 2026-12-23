package com.example.mindmotoin;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class StudioDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_studio_detail);

        TextView btnBack = findViewById(R.id.btnBackStudioDetail);
        TextView tvName = findViewById(R.id.tvStudioDetailName);
        TextView tvLocation = findViewById(R.id.tvStudioDetailLocation);
        TextView tvRating = findViewById(R.id.tvStudioDetailRating);
        TextView tvAvailability = findViewById(R.id.tvStudioDetailAvailability);
        Button btnBook = findViewById(R.id.btnBookStudio);

        Intent source = getIntent();

        String studioName = valueOrDefault(
                source.getStringExtra("STUDIO_NAME"), "סטודיו"
        );
        String city = valueOrDefault(
                source.getStringExtra("STUDIO_CITY"), ""
        );
        String address = valueOrDefault(
                source.getStringExtra("STUDIO_ADDRESS"), ""
        );
        String rating = valueOrDefault(
                source.getStringExtra("STUDIO_RATING"), "4.8"
        );
        String availability = valueOrDefault(
                source.getStringExtra("STUDIO_AVAILABILITY"), "בדקי זמינות"
        );
        String lessonTitle = valueOrDefault(
                source.getStringExtra("WORKOUT_TITLE"), "פילאטיס מזרן"
        );
        String level = valueOrDefault(
                source.getStringExtra("WORKOUT_LEVEL"), "מתחילה"
        );
        String duration = valueOrDefault(
                source.getStringExtra("WORKOUT_DURATION"), "20 דקות"
        );

        tvName.setText(studioName);
        tvLocation.setText(city + " • " + address);
        tvRating.setText("★ " + rating);
        tvAvailability.setText(availability);

        btnBack.setOnClickListener(v -> finish());

        btnBook.setOnClickListener(v -> {
            Intent workoutIntent = new Intent(
                    StudioDetailActivity.this,
                    WorkoutActivity.class
            );
            workoutIntent.putExtra(
                    "WORKOUT_TITLE",
                    studioName + " - " + lessonTitle
            );
            workoutIntent.putExtra("WORKOUT_LEVEL", level);
            workoutIntent.putExtra("WORKOUT_DURATION", duration);
            workoutIntent.putExtra("WORKOUT_MODE", "STUDIO");
            startActivity(workoutIntent);
        });
    }

    private String valueOrDefault(String value, String fallback) {
        return value == null || value.trim().isEmpty() ? fallback : value;
    }
}