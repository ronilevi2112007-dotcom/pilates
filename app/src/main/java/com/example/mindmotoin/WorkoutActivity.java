package com.example.mindmotoin;

// קובץ Java למסך 5: מנגן את הסרטון מ-res/raw/workout_video בלופ ומנהל טיימר, סרגל התקדמות והשהיה
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.VideoView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.progressindicator.LinearProgressIndicator;

import java.util.Locale;

public class WorkoutActivity extends AppCompatActivity {

    private ImageButton btnBackWorkout, btnPauseResume;
    private TextView tvWorkoutTitle, tvWorkoutTimer, tvWorkoutSubInfo;
    private VideoView vvWorkoutVideo;
    private LinearProgressIndicator progressWorkout;
    private MaterialButton btnFinishWorkout;

    private final Handler timerHandler = new Handler(Looper.getMainLooper());
    private int secondsElapsed = 0;
    private boolean isRunning = true;

    private final Runnable timerRunnable = new Runnable() {
        @Override
        public void run() {
            if (isRunning) {
                secondsElapsed++;
                int minutes = secondsElapsed / 60;
                int seconds = secondsElapsed % 60;
                tvWorkoutTimer.setText(String.format(Locale.getDefault(), "%02d:%02d", minutes, seconds));

                int progress = Math.min(100, 10 + (secondsElapsed / 3));
                progressWorkout.setProgress(progress);
            }
            timerHandler.postDelayed(this, 1000);
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_workout);

        btnBackWorkout = findViewById(R.id.btnBackWorkout);
        btnPauseResume = findViewById(R.id.btnPauseResume);
        tvWorkoutTitle = findViewById(R.id.tvWorkoutTitle);
        tvWorkoutTimer = findViewById(R.id.tvWorkoutTimer);
        tvWorkoutSubInfo = findViewById(R.id.tvWorkoutSubInfo);
        vvWorkoutVideo = findViewById(R.id.vvWorkoutVideo);
        progressWorkout = findViewById(R.id.progressWorkout);
        btnFinishWorkout = findViewById(R.id.btnFinishWorkout);

        String title = getIntent().getStringExtra("WORKOUT_TITLE");
        String duration = getIntent().getStringExtra("WORKOUT_DURATION");
        String level = getIntent().getStringExtra("WORKOUT_LEVEL");

        if (title != null && !title.isEmpty()) {
            tvWorkoutTitle.setText("🤸‍♀️ " + title);
        }
        if (level != null || duration != null) {
            String safeLevel = level != null ? level : "מתחילה";
            String safeDuration = duration != null ? duration : "20 דקות";
            tvWorkoutSubInfo.setText(safeLevel + " • " + safeDuration);
        }

        // הפעלת הסרטון מתוך res/raw/workout_video.mp4 בלופ אוטומטי
        Uri videoUri = Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.workout_video);
        vvWorkoutVideo.setVideoURI(videoUri);
        vvWorkoutVideo.setOnPreparedListener(mp -> {
            mp.setLooping(true);
            mp.setVolume(0f, 0f);
            vvWorkoutVideo.start();
        });

        btnBackWorkout.setOnClickListener(v -> finish());

        // כפתור השהיה / המשך לסרטון ולטיימר יחד
        btnPauseResume.setOnClickListener(v -> {
            isRunning = !isRunning;
            if (isRunning) {
                vvWorkoutVideo.start();
                btnPauseResume.setImageResource(android.R.drawable.ic_media_pause);
                Toast.makeText(this, "האימון ממשיך ✨", Toast.LENGTH_SHORT).show();
            } else {
                vvWorkoutVideo.pause();
                btnPauseResume.setImageResource(android.R.drawable.ic_media_play);
                Toast.makeText(this, "האימון מושהה", Toast.LENGTH_SHORT).show();
            }
        });

        btnFinishWorkout.setOnClickListener(v -> {
            isRunning = false;
            vvWorkoutVideo.pause();
            int minutesCompleted = Math.max(1, secondsElapsed / 60);
            Toast.makeText(this, "כל הכבוד! סיימת אימון (" + minutesCompleted + " דק') 🌸", Toast.LENGTH_SHORT).show();
            finish();
        });

        timerHandler.postDelayed(timerRunnable, 1000);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        timerHandler.removeCallbacks(timerRunnable);
        if (vvWorkoutVideo != null) {
            vvWorkoutVideo.stopPlayback();
        }
    }
}