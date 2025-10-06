package com.example.musichub;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.FirebaseAuth;

public class forgot_password extends AppCompatActivity {
    TextView login;
    EditText email;
    Button resetpwd;
    ImageView goBackView;
    FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        login = findViewById(R.id.login);
        resetpwd = findViewById(R.id.send);
        email = findViewById(R.id.email);
        goBackView = findViewById(R.id.back_button);

        mAuth = FirebaseAuth.getInstance();


        resetpwd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String strEmail = email.getText().toString();
                if(!TextUtils.isEmpty(strEmail)){
                    mAuth.sendPasswordResetEmail(strEmail)
                            .addOnSuccessListener(new OnSuccessListener<Void>() {
                                @Override
                                public void onSuccess(Void unused) {
                                    Toast.makeText(forgot_password.this, "Reset password link sent to the registered email", Toast.LENGTH_LONG).show();
                                    finish();
                                }
                            })
                            .addOnFailureListener(new OnFailureListener() {
                                @Override
                                public void onFailure(@NonNull Exception e) {
                                    Toast.makeText(forgot_password.this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
                                }
                            });
                }
                else {
                    email.setError("Email field can't be empty");
                }

            }
        });
        goBackView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Close the current activity and return to the previous activity
                finish();
            }
        });
        login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(forgot_password.this, login.class);
                startActivity(intent);
            }
        });



    }
}