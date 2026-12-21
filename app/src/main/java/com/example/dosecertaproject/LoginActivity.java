package com.example.dosecertaproject;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.security.crypto.EncryptedSharedPreferences;
import androidx.security.crypto.MasterKey;

import com.example.dosecertaproject.Models.SingletonManagerRestaurant;
import com.example.dosecertaproject.Models.User;
import com.example.dosecertaproject.databinding.ActivityLoginBinding;
import com.google.android.material.snackbar.Snackbar;

import java.util.concurrent.ConcurrentHashMap;

public class LoginActivity extends AppCompatActivity {

    private ActivityLoginBinding binding;
    private SingletonManagerRestaurant singleton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        //singleton.iniciarBD(this);

        singleton = SingletonManagerRestaurant.getInstance(this);

        ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });



        SharedPreferences prefs = getSharedPreferences("auth", MODE_PRIVATE);

        String savedToken = prefs.getString("token", null);
        boolean remember = prefs.getBoolean("remember", false);

        if(savedToken != null && remember){
            Intent intent = new Intent(LoginActivity.this, MenuMainActivity.class);
            startActivity(intent);
            finish();
        }else{
            prefs.edit().clear().apply();
        }


        //final SharedPreferences finalPreferences = preferences;
        binding.loginButton.setOnClickListener(v->{
            String inputEmail = binding.emailInput.getText().toString();
            String inputPass = binding.passwordInput.getText().toString();
            boolean rememberMe = binding.checkRemember.isChecked();

            singleton.login(inputEmail, inputPass, new SingletonManagerRestaurant.AuthCallback() {
                //login success
                @Override
                public void onSuccess(String token) {
                    prefs.edit()
                            .putString("token", token)
                            .putBoolean("remember", rememberMe)
                            .apply();
                    Intent intent = new Intent(LoginActivity.this, MenuMainActivity.class);
                    startActivity(intent);
                    finish();
                }
                //login failed
                @Override
                public void onError(String message) {
                    Snackbar.make(binding.getRoot(), message, Snackbar.LENGTH_LONG).show();
                }
            });
        });

        binding.registerButton.setOnClickListener(v->{
            Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
            startActivity(intent);
        });
    }
}