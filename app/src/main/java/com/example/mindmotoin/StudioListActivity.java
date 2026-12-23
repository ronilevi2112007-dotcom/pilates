package com.example.mindmotoin;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Gravity;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.card.MaterialCardView;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class StudioListActivity extends AppCompatActivity {

    private static class StudioOption {
        final String name;
        final String city;
        final String address;
        final String rating;
        final String availability;

        StudioOption(
                String name,
                String city,
                String address,
                String rating,
                String availability
        ) {
            this.name = name;
            this.city = city;
            this.address = address;
            this.rating = rating;
            this.availability = availability;
        }
    }

    private final List<StudioOption> studios = new ArrayList<>();
    private LinearLayout studiosContainer;
    private String lessonTitle;
    private String workoutLevel;
    private String workoutDuration;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_studio_list);

        lessonTitle = getIntent().getStringExtra("WORKOUT_TITLE");
        workoutLevel = getIntent().getStringExtra("WORKOUT_LEVEL");
        workoutDuration = getIntent().getStringExtra("WORKOUT_DURATION");

        if (lessonTitle == null || lessonTitle.isEmpty()) {
            lessonTitle = "פילאטיס מזרן";
        }
        if (workoutLevel == null) {
            workoutLevel = "מתחילה";
        }
        if (workoutDuration == null) {
            workoutDuration = "20 דקות";
        }

        TextView btnBack = findViewById(R.id.btnBackStudioList);
        TextView tvHeader = findViewById(R.id.tvStudioHeader);
        TextView tvSubHeader = findViewById(R.id.tvStudioSubHeader);
        EditText inputSearch = findViewById(R.id.inputStudioSearch);
        studiosContainer = findViewById(R.id.studiosContainer);

        btnBack.setOnClickListener(v -> finish());

        tvHeader.setText("סטודיואים עבור " + lessonTitle);
        tvSubHeader.setText(
                workoutLevel + " • " + workoutDuration + " • בחרי סטודיו"
        );

        studios.add(new StudioOption(
                "Studio Pilates TLV",
                "תל אביב",
                "רחוב בן יהודה 12",
                "4.9",
                "3 מקומות פנויים היום"
        ));
        studios.add(new StudioOption(
                "Pilates Center",
                "תל אביב",
                "רחוב דיזנגוף 45",
                "4.7",
                "2 מקומות פנויים היום"
        ));
        studios.add(new StudioOption(
                "Move Studio",
                "ראשון לציון",
                "רחוב הרצל 20",
                "4.9",
                "מקום אחרון היום"
        ));

        showStudios("");

        inputSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(
                    CharSequence text,
                    int start,
                    int count,
                    int after
            ) {
                // אין צורך בפעולה לפני שינוי הטקסט.
            }

            @Override
            public void onTextChanged(
                    CharSequence text,
                    int start,
                    int before,
                    int count
            ) {
                showStudios(text.toString());
            }

            @Override
            public void afterTextChanged(Editable editable) {
                // אין צורך בפעולה אחרי שינוי הטקסט.
            }
        });
    }

    private void showStudios(String searchText) {
        studiosContainer.removeAllViews();

        String query = searchText.trim().toLowerCase(Locale.ROOT);
        int shownCount = 0;

        for (StudioOption studio : studios) {
            String searchableText =
                    (studio.name + " " + studio.city + " " + studio.address)
                            .toLowerCase(Locale.ROOT);

            if (!searchableText.contains(query)) {
                continue;
            }

            studiosContainer.addView(createStudioCard(studio));
            shownCount++;
        }

        if (shownCount == 0) {
            TextView emptyMessage = new TextView(this);
            emptyMessage.setText("לא נמצאו סטודיואים מתאימים");
            emptyMessage.setTextColor(Color.parseColor("#8C6A73"));
            emptyMessage.setTextSize(16);
            emptyMessage.setGravity(Gravity.CENTER);
            emptyMessage.setPadding(12, 32, 12, 32);
            studiosContainer.addView(emptyMessage);
        }
    }

    private MaterialCardView createStudioCard(StudioOption studio) {
        MaterialCardView card = new MaterialCardView(this);

        LinearLayout.LayoutParams cardParams =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );
        cardParams.setMargins(0, 0, 0, dp(16));
        card.setLayoutParams(cardParams);
        card.setRadius(dp(22));
        card.setCardElevation(dp(3));
        card.setCardBackgroundColor(Color.parseColor("#FFF7F9"));
        card.setStrokeColor(Color.parseColor("#F2CBD6"));
        card.setStrokeWidth(dp(1));
        card.setClickable(true);
        card.setFocusable(true);

        LinearLayout content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(dp(18), dp(16), dp(18), dp(16));

        TextView studioIcon = new TextView(this);
        studioIcon.setText("🧘‍♀️");
        studioIcon.setTextSize(30);
        studioIcon.setGravity(Gravity.CENTER);
        studioIcon.setBackgroundColor(Color.parseColor("#F9DCE5"));
        studioIcon.setPadding(0, dp(12), 0, dp(12));
        content.addView(studioIcon);

        TextView name = new TextView(this);
        name.setText(studio.name);
        name.setTextColor(Color.parseColor("#4A2C35"));
        name.setTextSize(18);
        name.setTypeface(null, android.graphics.Typeface.BOLD);
        name.setPadding(0, dp(12), 0, 0);
        content.addView(name);

        TextView location = new TextView(this);
        location.setText(studio.city + " • " + studio.address);
        location.setTextColor(Color.parseColor("#8C6A73"));
        location.setTextSize(14);
        location.setPadding(0, dp(5), 0, 0);
        content.addView(location);

        TextView rating = new TextView(this);
        rating.setText("★ " + studio.rating + "   •   " + studio.availability);
        rating.setTextColor(Color.parseColor("#7B5360"));
        rating.setTextSize(14);
        rating.setPadding(0, dp(8), 0, 0);
        content.addView(rating);

        Button chooseButton = new Button(this);
        chooseButton.setText("בחירת סטודיו");
        chooseButton.setTextColor(Color.WHITE);
        chooseButton.setTextSize(14);
        chooseButton.setAllCaps(false);
        chooseButton.setBackgroundResource(R.drawable.pink_button);

        LinearLayout.LayoutParams buttonParams =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        dp(48)
                );
        buttonParams.setMargins(0, dp(12), 0, 0);
        chooseButton.setLayoutParams(buttonParams);
        content.addView(chooseButton);

        card.addView(content);

        card.setOnClickListener(v -> openStudioDetails(studio));
        chooseButton.setOnClickListener(v -> openStudioDetails(studio));

        return card;
    }

    private void openStudioDetails(StudioOption studio) {
        Intent intent = new Intent(this, StudioDetailActivity.class);
        intent.putExtra("STUDIO_NAME", studio.name);
        intent.putExtra("STUDIO_CITY", studio.city);
        intent.putExtra("STUDIO_ADDRESS", studio.address);
        intent.putExtra("STUDIO_RATING", studio.rating);
        intent.putExtra("STUDIO_AVAILABILITY", studio.availability);
        intent.putExtra("WORKOUT_TITLE", lessonTitle);
        intent.putExtra("WORKOUT_LEVEL", workoutLevel);
        intent.putExtra("WORKOUT_DURATION", workoutDuration);
        startActivity(intent);
    }

    private int dp(int value) {
        return Math.round(
                value * getResources().getDisplayMetrics().density
        );
    }
}