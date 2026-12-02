package com.example.mindmotoin;

// מציג סטודיואים שמציעים את השיעור שבחרה המשתמשת במסך 3 ומעביר למסך האימון
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.card.MaterialCardView;

public class StudioListActivity extends AppCompatActivity {

    private static class StudioOption {
        final String name;
        final String location;
        final String spotInfo;

        StudioOption(String name, String location, String spotInfo) {
            this.name = name;
            this.location = location;
            this.spotInfo = spotInfo;
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_studio_list);

        String lessonTitle = getIntent().getStringExtra("WORKOUT_TITLE");
        String level = getIntent().getStringExtra("WORKOUT_LEVEL");
        String duration = getIntent().getStringExtra("WORKOUT_DURATION");

        if (lessonTitle == null || lessonTitle.isEmpty()) {
            lessonTitle = "פילאטיס מזרן";
        }
        String safeLevel = level != null ? level : "מתחילה";
        String safeDuration = duration != null ? duration : "20 דקות";

        TextView btnBack = findViewById(R.id.btnBackStudioList);
        TextView tvHeader = findViewById(R.id.tvStudioHeader);
        TextView tvSubHeader = findViewById(R.id.tvStudioSubHeader);
        LinearLayout container = findViewById(R.id.studiosContainer);

        btnBack.setOnClickListener(v -> finish());
        tvHeader.setText("סטודיואים עבור: " + lessonTitle);
        tvSubHeader.setText(safeLevel + " • " + safeDuration + " • בחרי סטודיו להמשך");

        StudioOption[] studios = new StudioOption[]{
                new StudioOption("סטודיו לוטוס", "ראשון לציון • 3 מקומות פנויים", "היום ב-18:00"),
                new StudioOption("סטודיו נשימה ורודה", "תל אביב • 2 מקומות פנויים", "היום ב-19:15"),
                new StudioOption("סטודיו הרמוניה מובמנט", "רחובות • מקום אחרון", "היום ב-20:00"),
                new StudioOption("סטודיו קצב ובריאות", "נס ציונה • 5 מקומות פנויים", "מחר ב-09:30")
        };

        final String finalLesson = lessonTitle;

        for (StudioOption studio : studios) {
            MaterialCardView card = new MaterialCardView(this);
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            params.setMargins(0, 0, 0, 28);
            card.setLayoutParams(params);
            card.setRadius(44f);
            card.setCardElevation(3f);
            card.setCardBackgroundColor(Color.parseColor("#FFF7F9"));
            card.setStrokeColor(Color.parseColor("#EED0D8"));
            card.setStrokeWidth(2);
            card.setClickable(true);
            card.setFocusable(true);

            LinearLayout inner = new LinearLayout(this);
            inner.setOrientation(LinearLayout.VERTICAL);
            inner.setPadding(44, 36, 44, 36);

            TextView tvName = new TextView(this);
            tvName.setText(studio.name + " • " + finalLesson);
            tvName.setTextColor(Color.parseColor("#4A3B40"));
            tvName.setTextSize(17f);
            tvName.setTypeface(tvName.getTypeface(), android.graphics.Typeface.BOLD);

            TextView tvDetails = new TextView(this);
            tvDetails.setText(studio.location + " • " + studio.spotInfo);
            tvDetails.setTextColor(Color.parseColor("#8A7279"));
            tvDetails.setTextSize(14f);
            tvDetails.setPadding(0, 10, 0, 0);

            inner.addView(tvName);
            inner.addView(tvDetails);
            card.addView(inner);

            card.setOnClickListener(v -> {
                Intent intent = new Intent(StudioListActivity.this, WorkoutActivity.class);
                intent.putExtra("WORKOUT_TITLE", studio.name + " - " + finalLesson);
                intent.putExtra("WORKOUT_LEVEL", safeLevel);
                intent.putExtra("WORKOUT_DURATION", safeDuration);
                intent.putExtra("WORKOUT_MODE", "STUDIO");
                startActivity(intent);
            });

            container.addView(card);
        }
    }
}