
package com.example.mindmotoin;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText username = findViewById(R.id.usernameInput);
        EditText password = findViewById(R.id.passwordInput);
        Button loginButton = findViewById(R.id.loginButton);

        loginButton.setOnClickListener(v -> {
            if (username.getText().toString().trim().isEmpty()) {
                username.setError("יש להזין שם משתמש");
                return;
            }

            if (password.getText().toString().isEmpty()) {
                password.setError("יש להזין סיסמה");
                return;
            }

            Toast.makeText(
                    this,
                    "נחבר את ההתחברות ל-Firebase בשלב הבא",
                    Toast.LENGTH_SHORT
            ).show();
        });
    }
}
