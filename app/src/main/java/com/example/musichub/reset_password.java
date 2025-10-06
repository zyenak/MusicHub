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
import com.google.firebase.auth.FirebaseUser;

public class reset_password extends AppCompatActivity {

    FirebaseAuth mAuth;
    EditText newPassEditText, reenterPassEditText;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reset_password);
        ImageView goBackView = findViewById(R.id.back_button);
        Button resetPassword = findViewById(R.id.resetpwd);
        reenterPassEditText = findViewById(R.id.reenterPassEditText);
        newPassEditText = findViewById(R.id.newPassEditText);
        TextView login = findViewById(R.id.login);

        goBackView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Close the current activity and return to the previous activity
                finish();
            }
        });
        resetPassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if(TextUtils.isEmpty(newPassEditText.getText().toString())){
                    Toast.makeText(reset_password.this, "New Password is needed", Toast.LENGTH_SHORT).show();
                    newPassEditText.setError("Please enter your new password");
                    newPassEditText.requestFocus();
                }else if(TextUtils.isEmpty(reenterPassEditText.getText().toString())){
                    Toast.makeText(reset_password.this, "Please confirm your new password", Toast.LENGTH_SHORT).show();
                    reenterPassEditText.setError("Please confirm your new password");
                    reenterPassEditText.requestFocus();
                }else if(!(newPassEditText.getText().toString()).matches(reenterPassEditText.getText().toString())){
                    Toast.makeText(reset_password.this, "Password did not match", Toast.LENGTH_SHORT).show();
                    reenterPassEditText.setError("Please re-enter the same password");
                    reenterPassEditText.requestFocus();
                }else {
                    mAuth = FirebaseAuth.getInstance();
                    FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
                    currentUser.updatePassword(newPassEditText.getText().toString())
                            .addOnSuccessListener(new OnSuccessListener<Void>() {
                                @Override
                                public void onSuccess(Void unused) {
                                    Toast.makeText(reset_password.this, "Password changed successfully", Toast.LENGTH_SHORT).show();
                                    finish();
                                }
                            })
                            .addOnFailureListener(new OnFailureListener() {
                                @Override
                                public void onFailure(@NonNull Exception e) {
                                    Toast.makeText(reset_password.this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                                    finish();
                                }
                            });
                }

            }
        });
        login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Create an Intent to navigate to the login activity
                Intent intent = new Intent(reset_password.this, login.class);
                startActivity(intent);
            }
        });
    }
}