package com.example.mindmotoin;

// קובץ Java למסך 4: מאמנת ויועצת AI - עונה לשאלות, נותנת טיפים ומעדכנת הצעה מותאמת
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

public class AiCoachActivity extends AppCompatActivity {

    private ImageButton btnBackAiCoach;
    private MaterialButton btnQuickLight, btnQuickStrength, btnQuickFlex, btnViewWorkoutDetails;
    private TextView tvRecommendedTitle, tvRecommendedLevel, tvRecommendedDuration, tvAiNote;
    private EditText etUserMessage;
    private MaterialCardView btnSendMessage;
    private LinearLayout chatContainer;
    private ScrollView scrollViewChat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ai_coach);

        btnBackAiCoach = findViewById(R.id.btnBackAiCoach);
        btnQuickLight = findViewById(R.id.btnQuickLight);
        btnQuickStrength = findViewById(R.id.btnQuickStrength);
        btnQuickFlex = findViewById(R.id.btnQuickFlex);
        btnViewWorkoutDetails = findViewById(R.id.btnViewWorkoutDetails);

        tvRecommendedTitle = findViewById(R.id.tvRecommendedTitle);
        tvRecommendedLevel = findViewById(R.id.tvRecommendedLevel);
        tvRecommendedDuration = findViewById(R.id.tvRecommendedDuration);
        tvAiNote = findViewById(R.id.tvAiNote);

        etUserMessage = findViewById(R.id.etUserMessage);
        btnSendMessage = findViewById(R.id.btnSendMessage);
        chatContainer = findViewById(R.id.chatContainer);
        scrollViewChat = findViewById(R.id.scrollViewChat);

        String selectedLevel = getIntent().getStringExtra("LEVEL");
        String selectedDuration = getIntent().getStringExtra("DURATION");
        String selectedGoal = getIntent().getStringExtra("GOAL");

        if (selectedLevel != null) {
            tvRecommendedLevel.setText("רמה: " + selectedLevel);
        }
        if (selectedDuration != null) {
            tvRecommendedDuration.setText("משך: " + selectedDuration);
        }
        if (selectedGoal != null && selectedGoal.contains("גמישות")) {
            tvRecommendedTitle.setText("פילאטיס מתיחות וגמישות");
        }

        btnBackAiCoach.setOnClickListener(v -> finish());

        btnQuickLight.setOnClickListener(v -> {
            addUserMessageBubble("איך נושמים נכון בפילאטיס?");
            addCoachMessageBubble("שאיפה עמוקה דרך האף שממלאת את הצלעות, ונשיפה איטית דרך הפה בדיוק ברגע של המאמץ. זה עוזר גם לשליטה וגם לרוגע 🌸");
        });

        btnQuickStrength.setOnClickListener(v -> {
            addUserMessageBubble("מה עושים כשיש שרירים תפוסים?");
            tvRecommendedTitle.setText("שחרור ומתיחות עדינות");
            tvRecommendedLevel.setText("רמה: מתחילה");
            tvRecommendedDuration.setText("משך: 15 דקות");
            tvAiNote.setText("עודכן עבור התאוששות ושחרור שרירים");
            addCoachMessageBubble("שתיית מים, הליכה קלה ומתיחות עדינות עושים פלאים! עדכנתי לך למעלה אימון שחרור מתאים ✨");
        });

        btnQuickFlex.setOnClickListener(v -> {
            addUserMessageBubble("תני לי טיפ ליומיום");
            addCoachMessageBubble("טיפ קטן וגדול: כל שעה שאת יושבת, קחי 30 שניות להוריד כתפיים למטה ולהאריך את העורף. הגוף שלך יודה לך על זה 💕");
        });

        btnSendMessage.setOnClickListener(v -> {
            String messageText = etUserMessage.getText().toString().trim();
            if (!messageText.isEmpty()) {
                addUserMessageBubble(messageText);
                etUserMessage.setText("");
                handleAiResponse(messageText);
            }
        });

        btnViewWorkoutDetails.setOnClickListener(v ->
                Toast.makeText(this, "פותחת פרטים עבור: " + tvRecommendedTitle.getText(), Toast.LENGTH_SHORT).show()
        );
    }

    private void handleAiResponse(String message) {
        if (message.contains("נשימ") || message.contains("לנשום") || message.contains("אוויר")) {
            addCoachMessageBubble("תנסי לנשום אל הצלעות ולא לבטן העליונה, ולהוציא אוויר לאט תוך הפעלת שרירי הליבה. לכל שאלה שיש לך אני פה 🌸");
        } else if (message.contains("תפוס") || message.contains("כואב") || message.contains("כאב") || message.contains("עייפ")) {
            tvRecommendedTitle.setText("פילאטיס מזרן משחרר");
            tvRecommendedLevel.setText("רמה: מתחילה");
            tvRecommendedDuration.setText("משך: 15 דקות");
            tvAiNote.setText("מותאם ליום רגוע ומשחרר");
            addCoachMessageBubble("אם משהו מרגיש עמוס או תפוס, מורידים עומס ומתמקדים בתנועה רכה. עדכנתי לך הצעה משחררת למעלה ✨");
        } else if (message.contains("חיזוק") || message.contains("בטן") || message.contains("ליבה") || message.contains("קשה")) {
            tvRecommendedTitle.setText("פילאטיס חיזוק ליבה");
            tvRecommendedLevel.setText("רמה: בינונית");
            tvRecommendedDuration.setText("משך: 25 דקות");
            tvAiNote.setText("מותאם לחיזוק ושליטה");
            addCoachMessageBubble("התאמתי לך למעלה אימון ממוקד לחיזוק! תרגישי חופשי לשאול כל דבר על תרגיל או טכניקה 💪");
        } else if (message.contains("היי") || message.contains("שלום") || message.contains("מה נשמע")) {
            addCoachMessageBubble("היי אהובה! אני כאן לכל שאלה שיש לך, לטיפים, או להתאמה של מה שמתאים לך בדיוק עכשיו 💕");
        } else {
            addCoachMessageBubble("רשמתי לעצמי! אני פה לכל שאלה שתעלה לך — אם תרצי שאכוון אותך למשהו ספציפי, פשוט תגידי ✨");
        }
    }

    private void addUserMessageBubble(String text) {
        TextView tv = new TextView(this);
        tv.setText(text);
        tv.setTextColor(Color.WHITE);
        tv.setTextSize(14f);
        tv.setPadding(36, 24, 36, 24);
        tv.setBackground(createRoundedBubble("#C97B90"));

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.gravity = Gravity.END;
        params.setMargins(60, 8, 0, 10);
        tv.setLayoutParams(params);

        chatContainer.addView(tv);
        scrollToBottom();
    }

    private void addCoachMessageBubble(String text) {
        TextView tv = new TextView(this);
        tv.setText(text);
        tv.setTextColor(Color.parseColor("#4A3B40"));
        tv.setTextSize(14f);
        tv.setLineSpacing(6f, 1.0f);
        tv.setPadding(36, 24, 36, 24);
        tv.setBackground(createRoundedBubble("#FFFFFF"));

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.gravity = Gravity.START;
        params.setMargins(0, 8, 60, 10);
        tv.setLayoutParams(params);

        chatContainer.addView(tv);
        scrollToBottom();
    }

    private GradientDrawable createRoundedBubble(String hexColor) {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setColor(Color.parseColor(hexColor));
        drawable.setCornerRadius(42f);
        drawable.setStroke(2, Color.parseColor("#E8C5CE"));
        return drawable;
    }

    private void scrollToBottom() {
        scrollViewChat.post(() -> scrollViewChat.fullScroll(View.FOCUS_DOWN));
    }
}
