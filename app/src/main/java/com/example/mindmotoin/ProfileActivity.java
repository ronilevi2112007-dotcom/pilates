package com.example.mindmotoin;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class ProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        TextView btnBack = findViewById(R.id.btnBackProfile);
        TextView tvName = findViewById(R.id.tvProfileName);
        TextView tvEmail = findViewById(R.id.tvProfileEmail);
        Button btnLogout = findViewById(R.id.btnLogout);

        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        if (user != null) {
            String email = user.getEmail();
            tvEmail.setText(email == null ? "" : email);

            String displayName = user.getDisplayName();
            if (displayName == null || displayName.trim().isEmpty()) {
                displayName = email == null ? "הפרופיל שלי" : email.split("@")[0];
            }
            tvName.setText(displayName);
        } else {
            tvName.setText("הפרופיל שלי");
            tvEmail.setText("");
        }

        btnBack.setOnClickListener(v -> finish());
        btnLogout.setOnClickListener(v -> {
            FirebaseAuth.getInstance().signOut();
            Intent intent = new Intent(this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });

        setComingSoonMessage(R.id.rowPersonalSettings, "הגדרות אישיות");
        setComingSoonMessage(R.id.rowNotifications, "התראות");
        setComingSoonMessage(R.id.rowLanguage, "שפה");
        setComingSoonMessage(R.id.rowHelp, "עזרה ותמיכה");
    }

    private void setComingSoonMessage(int viewId, String name) {
        TextView row = findViewById(viewId);
        row.setOnClickListener(v ->
                Toast.makeText(this, name + " — נוסיף בהמשך", Toast.LENGTH_SHORT).show()
        );
    }
}