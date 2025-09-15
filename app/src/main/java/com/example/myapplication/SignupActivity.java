package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

public class SignupActivity extends AppCompatActivity {

    private EditText etUsername, etSignupEmail, etSignupPassword;
    private ImageView ivShowSignupPassword;
    private Button btnSignupSubmit, btnLoginFromSignup, btnFacebookSignup, btnGoogleSignup;
    private boolean isPasswordVisible = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        initViews();
        setClickListeners();
    }

    private void initViews() {
        etUsername = findViewById(R.id.etUsername);
        etSignupEmail = findViewById(R.id.etSignupEmail);
        etSignupPassword = findViewById(R.id.etSignupPassword);
        ivShowSignupPassword = findViewById(R.id.ivShowSignupPassword);
        btnSignupSubmit = findViewById(R.id.btnSignupSubmit);
        btnLoginFromSignup = findViewById(R.id.btnLoginFromSignup);
        btnFacebookSignup = findViewById(R.id.btnFacebookSignup);
        btnGoogleSignup = findViewById(R.id.btnGoogleSignup);
    }

    private void setClickListeners() {
        // Signup button
        btnSignupSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = etUsername.getText().toString().trim();
                String email = etSignupEmail.getText().toString().trim();
                String password = etSignupPassword.getText().toString().trim();

                if (username.isEmpty() || email.isEmpty() || password.isEmpty()) {
                    Toast.makeText(SignupActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(SignupActivity.this, "Account created successfully!", Toast.LENGTH_SHORT).show();
                    // Add your signup logic here
                }
            }
        });

        // Go to login
        btnLoginFromSignup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(SignupActivity.this, LoginActivity.class);
                startActivity(intent);
            }
        });

        // Facebook signup
        btnFacebookSignup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(SignupActivity.this, "Facebook signup clicked", Toast.LENGTH_SHORT).show();
            }
        });

        // Google signup
        btnGoogleSignup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(SignupActivity.this, "Google signup clicked", Toast.LENGTH_SHORT).show();
            }
        });

        // Show/hide password
        ivShowSignupPassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isPasswordVisible) {
                    etSignupPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
                    ivShowSignupPassword.setImageResource(R.drawable.ic_eye);
                    isPasswordVisible = false;
                } else {
                    etSignupPassword.setInputType(InputType.TYPE_CLASS_TEXT);
                    ivShowSignupPassword.setImageResource(R.drawable.ic_eye);
                    isPasswordVisible = true;
                }
                etSignupPassword.setSelection(etSignupPassword.getText().length());
            }
        });
    }
}