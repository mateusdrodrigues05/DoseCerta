package com.example.dosecertaproject;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.dosecertaproject.Models.SingletonManagerRestaurant;
import com.example.dosecertaproject.databinding.ActivityRegisterBinding;
import com.google.android.material.snackbar.Snackbar;

public class RegisterActivity extends AppCompatActivity {

    private ActivityRegisterBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityRegisterBinding.inflate(getLayoutInflater());
        EdgeToEdge.enable(this);
        setContentView(binding.getRoot());
        SingletonManagerRestaurant singleton = SingletonManagerRestaurant.getInstance(this);
        SharedPreferences preferences = getSharedPreferences("auth", MODE_PRIVATE);


        ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        binding.registerButton.setOnClickListener(v->{
            String username = binding.registerUsernameInput.getText().toString();
            String email = binding.registerEmailInput.getText().toString();
            String password = binding.registerPasswordInput.getText().toString();

            if (username.isEmpty() || email.isEmpty() || password.length() < 5) {
                Snackbar.make(binding.getRoot(), "Preencha todos os campos (password mínimo 5)", Snackbar.LENGTH_LONG).show();
                return;
            }

            singleton.register(username, email, password, new SingletonManagerRestaurant.AuthCallback() {
                @Override
                public void onSuccess(String token) {
                    preferences.edit().putString("token", token).apply();
                    Intent intent = new Intent(RegisterActivity.this, MenuMainActivity.class);
                    startActivity(intent);
                    finish();
                }

                @Override
                public void onError(String message) {
                    Snackbar.make(binding.getRoot(), message, Snackbar.LENGTH_LONG).show();
                }
            });
        });

        binding.loginButton.setOnClickListener(v->{
            Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
            startActivity(intent);
        });
    }
}