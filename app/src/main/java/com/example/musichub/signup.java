package com.example.musichub;

import android.content.Intent;
import android.os.Bundle;
<<<<<<< Updated upstream
=======
import android.text.TextUtils;
>>>>>>> Stashed changes
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseException;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.PhoneAuthCredential;
import com.google.firebase.auth.PhoneAuthOptions;
import com.google.firebase.auth.PhoneAuthProvider;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;

import java.util.concurrent.TimeUnit;

public class signup extends AppCompatActivity {
    TextView login;
    EditText name, email, phoneNum, password;
    Button signup;
    FirebaseAuth mAuth;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        mAuth = FirebaseAuth.getInstance();

        login = findViewById(R.id.login);
        signup= findViewById(R.id.signUpButton);
        name = findViewById(R.id.name);
        email = findViewById(R.id.email);
        phoneNum = findViewById(R.id.phno);
        password = findViewById(R.id.password);


        // +++++++++++++ BUTTONS ++++++++++++++
        login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(signup.this, login.class);
                startActivity(intent);
            }
        });


        // Sign up with phone num
        signup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
<<<<<<< Updated upstream
                //email signup
                if(phoneNum.getText().toString().equals(""))
                {
                    //email auth
                    mAuth.createUserWithEmailAndPassword(email.getText().toString(), password.getText().toString())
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
                                                newUser.setName(name.getText().toString());
                                                newUser.setEmail(email.getText().toString());
                                                newUser.setPhoneNum(phoneNum.getText().toString());

=======

                //validation
                if(TextUtils.isEmpty(email.getText().toString())){
                    Toast.makeText(signup.this, "Email is needed", Toast.LENGTH_SHORT).show();
                    email.setError("Please enter your Email");
                    email.requestFocus();
                } else if(TextUtils.isEmpty(password.getText().toString())){
                    Toast.makeText(signup.this, "Password is needed", Toast.LENGTH_SHORT).show();
                    password.setError("Please enter your Password");
                    password.requestFocus();
                }  else if(TextUtils.isEmpty(name.getText().toString())){
                    Toast.makeText(signup.this, "Name is needed", Toast.LENGTH_SHORT).show();
                    name.setError("Please enter your Name");
                    name.requestFocus();
                }
                //email signup
                else if(phoneNum.getText().toString().equals(""))
                {
                    //email auth
                    mAuth.createUserWithEmailAndPassword(email.getText().toString(), password.getText().toString())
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
                                                newUser.setName(name.getText().toString());
                                                newUser.setEmail(email.getText().toString());
                                                newUser.setPhoneNum(phoneNum.getText().toString());

>>>>>>> Stashed changes
                                                itemsRef.child(userId).setValue(newUser);

                                            }
                                        }

                                        @Override
                                        public void onCancelled(@NonNull DatabaseError error) {

                                        }


                                    });

                                    Toast.makeText(signup.this, "Sign Up Successful", Toast.LENGTH_LONG).show();
                                    Intent intent = new Intent(signup.this, login.class);
                                    startActivity(intent);
                                }
                            })

                            .addOnFailureListener(new OnFailureListener() {
                                @Override
                                public void onFailure(@NonNull Exception e) {
                                    Toast.makeText(signup.this, "Sign Up Failed", Toast.LENGTH_SHORT).show();
                                }
                            });


                }
                else {
                    //phone authentication
                    Log.d("PHONE NUM", "phno: " + phoneNum.getText().toString().trim());

                    PhoneAuthOptions options= PhoneAuthOptions
                            .newBuilder()
                            .setActivity(signup.this)
                            .setPhoneNumber(phoneNum.getText().toString().trim())
                            .setTimeout(30L, TimeUnit.SECONDS)
                            .setCallbacks(new PhoneAuthProvider.OnVerificationStateChangedCallbacks() {
                                @Override
                                public void onCodeSent(@NonNull String s, @NonNull PhoneAuthProvider.ForceResendingToken forceResendingToken) {
                                    super.onCodeSent(s, forceResendingToken);
                                    Intent intent=new Intent(signup.this, verification.class);

                                    intent.putExtra("code", s);
                                    intent.putExtra("name", name.getText().toString());
                                    intent.putExtra("email", email.getText().toString());
                                    intent.putExtra("phoneNum", phoneNum.getText().toString());

                                    startActivity(intent);
                                    finish();
                                }

                                @Override
                                public void onVerificationCompleted(@NonNull PhoneAuthCredential phoneAuthCredential) {
                                    Toast.makeText(signup.this,"Successful Sign Up",Toast.LENGTH_LONG).show();

                                }

                                @Override
                                public void onVerificationFailed(@NonNull FirebaseException e) {
                                    Toast.makeText(signup.this,e.getMessage(),Toast.LENGTH_LONG).show();

                                }
                            })
                            .build();

                    PhoneAuthProvider.verifyPhoneNumber(options);

                }



            }
        });

    }
}