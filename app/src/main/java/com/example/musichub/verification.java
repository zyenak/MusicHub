package com.example.musichub;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.PhoneAuthCredential;
import com.google.firebase.auth.PhoneAuthProvider;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;

public class verification extends AppCompatActivity {
    Button verify;
    ImageView goBackView;
    FirebaseAuth mAuth;
    String otp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_verification);

        //get intent
        String code = getIntent().getStringExtra("code");
        String name = getIntent().getStringExtra("name");
        String email = getIntent().getStringExtra("email");
        String phoneNum = getIntent().getStringExtra("phoneNum");
        String password = getIntent().getStringExtra("password");


        // EDIT BUTTONS
        EditText id1 = findViewById(R.id.id1);
        EditText id2 = findViewById(R.id.id2);
        EditText id3 = findViewById(R.id.id3);
        EditText id4 = findViewById(R.id.id4);
        EditText id5 = findViewById(R.id.id5);
        EditText id6 = findViewById(R.id.id6);

        setupEditText(id1, id2);
        setupEditText(id2, id3);
        setupEditText(id3, id4);
        setupEditText(id4, id5);
        setupEditText(id5, id6);
        setupEditText(id6, null); // Pass null for the last EditText


        goBackView = findViewById(R.id.back_button);
        verify = findViewById(R.id.verify);

        mAuth = FirebaseAuth.getInstance();


        // Set an OnClickListener to navigate back to the previous activity
        goBackView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Close the current activity and return to the previous activity
                finish();
            }
        });

        verify.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Close the current activity and return to the previous activity
                //Intent intent = new Intent(verification.this, login.class);
                //startActivity(intent);
                //finish(); // Finish the splash activity so the user can't go back to it

                // Make the single digits of otp into a single string
                otp = id1.getText().toString() +
                        id2.getText().toString() +
                        id3.getText().toString() +
                        id4.getText().toString() +
                        id5.getText().toString() +
                        id6.getText().toString();


                PhoneAuthCredential credential=
                        PhoneAuthProvider.getCredential(
                                code,
                                otp
                        );

                mAuth.signInWithCredential(credential)
                        .addOnSuccessListener(new OnSuccessListener<AuthResult>() {
                            @Override
                            public void onSuccess(AuthResult authResult) {
                                //successfully phone verified, now verify email
                                //email auth
                                mAuth.createUserWithEmailAndPassword(email, password)
                                        .addOnSuccessListener(new OnSuccessListener<AuthResult>() {
                                            @Override
                                            public void onSuccess(AuthResult authResult) {
                                                mAuth = FirebaseAuth.getInstance();
                                                FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
                                                String userId = currentUser.getUid();
                                                FirebaseDatabase dbRef = FirebaseDatabase.getInstance();
                                                DatabaseReference itemsRef = dbRef.getReference("Users");

                                                // Check if the user has an existing item
                                                Query query = itemsRef.orderByChild("userId").equalTo(userId);
                                                query.addListenerForSingleValueEvent(new ValueEventListener() {
                                                    @Override
                                                    public void onDataChange(@NonNull DataSnapshot dataSnapshot) {

                                                        if (!dataSnapshot.exists()) {
                                                            User newUser = new User();
                                                            newUser.setUserId(userId);
                                                            newUser.setName(name);
                                                            newUser.setEmail(email);
                                                            newUser.setPhoneNum(phoneNum);

                                                            itemsRef.child(userId).setValue(newUser);

                                                        }
                                                    }

                                                    @Override
                                                    public void onCancelled(@NonNull DatabaseError error) {

                                                    }


                                                });

                                                Toast.makeText(verification.this, "Sign Up Successful", Toast.LENGTH_LONG).show();
                                                Intent intent = new Intent(verification.this, login.class);
                                                startActivity(intent);
                                            }
                                        })

                                        .addOnFailureListener(new OnFailureListener() {
                                            @Override
                                            public void onFailure(@NonNull Exception e) {
                                                Toast.makeText(verification.this, "Sign Up Failed", Toast.LENGTH_SHORT).show();
                                            }
                                        });

                            }
                        })
                        .addOnFailureListener(new OnFailureListener() {
                            @Override
                            public void onFailure(@NonNull Exception e) {
                                Toast.makeText(verification.this, "Sign Up Failed", Toast.LENGTH_SHORT).show();
                            }
                        });
            }
        });

    }


    private void setupEditText(final EditText currentEditText, final EditText nextEditText) {
        currentEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(Editable editable) {
                if (editable.length() == 1 && nextEditText != null) {
                    nextEditText.requestFocus();
                }
            }
        });
    }
}