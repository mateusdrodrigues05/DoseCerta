package com.example.dosecertaproject;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;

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


        SharedPreferences preferences = null;
        try {
            MasterKey masterKey = new MasterKey.Builder(this)
                    .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
                    .build();

            preferences = EncryptedSharedPreferences.create(
                    this,
                    "login_data",
                    masterKey,
                    EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
                    EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
            );

        } catch (Exception e) {
            e.printStackTrace();
        }

        if(preferences.getBoolean("remember_me", false)){
            String email = preferences.getString("email", "");
            String password = preferences.getString("password", "");

            if(singleton.login(email, password)){
                Intent intent = new Intent(LoginActivity.this, MenuMainActivity.class);
                startActivity(intent);
                finish();
            }
        }


        final SharedPreferences finalPreferences = preferences;
        binding.loginButton.setOnClickListener(v->{
            String inputEmail = binding.emailInput.getText().toString();
            String inputPass = binding.passwordInput.getText().toString();
            //Log.d("DEBUG", "email " + inputEmail + " pass " + inputPass);


            if(singleton.login(inputEmail, inputPass)){
                Log.d("DEBUG", "Login bem sucedido " + singleton.getCurrentUser().getEmail());

                if(binding.checkRemember.isChecked()){

                    SharedPreferences.Editor editor = finalPreferences.edit();

                    editor.putString("email", inputEmail);
                    editor.putString("password", inputPass);
                    editor.putBoolean("remember_me", true);
                    editor.apply();
                }

                Intent intent = new Intent(LoginActivity.this, MenuMainActivity.class);
                startActivity(intent);
            }else{
                Snackbar.make(binding.getRoot(), "Login Falhou. Email ou Password incorretas", Snackbar.LENGTH_SHORT).show();
                Log.d("DEBUG", "Login falhou");
            }
        });

        binding.registerButton.setOnClickListener(v->{
            Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
            startActivity(intent);
        });
    }
}