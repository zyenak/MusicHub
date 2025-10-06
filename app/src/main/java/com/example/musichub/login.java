package com.example.musichub;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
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

public class login extends AppCompatActivity {
    TextView signup, forgotPassword;
    FirebaseAuth mAuth;
    Button login;
    EditText email, password;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // +++++++++++++ BUTTONS ++++++++++++++
        mAuth = FirebaseAuth.getInstance();
        login = findViewById(R.id.login);
        forgotPassword= findViewById(R.id.forgotpwd);
        signup = findViewById(R.id.signup);
        email = findViewById(R.id.email);
        password = findViewById(R.id.password);


        signup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(login.this, signup.class);
                startActivity(intent);
            }

        });

        forgotPassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(login.this, forgot_password.class);
                startActivity(intent);
            }
        });

        // ADD LOGIN -> HOME PAGE !!!!!!!!!!!!!!!!!!!!!!!!!!!!!
        login.setOnClickListener(new View.OnClickListener() {


            @Override
            public void onClick(View view) {

<<<<<<< Updated upstream
                mAuth.signInWithEmailAndPassword(
                                email.getText().toString(),
                                password.getText().toString())
                        .addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                            @Override
                            public void onComplete(@NonNull Task<AuthResult> task) {
                                if (task.isSuccessful())
                                {
                                    Toast.makeText(login.this, "Sign In Successful", Toast.LENGTH_LONG).show();
                                    Intent intent = new Intent(login.this, BaseScreen.class);
                                    startActivity(intent);
                                }

                            }
                        })
                        .addOnFailureListener(new OnFailureListener() {
                            @Override
                            public void onFailure(@NonNull Exception e) {

                                Toast.makeText(login.this, "Sign Up Failed", Toast.LENGTH_SHORT).show();

                                /*
                                Toast.makeText(login.this, "Signing In With Phone Auth", Toast.LENGTH_SHORT).show();
                                //if phone auth
                                //get data from db
                                mAuth = FirebaseAuth.getInstance();
                                FirebaseDatabase dbRef = FirebaseDatabase.getInstance();
                                DatabaseReference itemsRef = dbRef.getReference("Users");

                                // Check if the user has an existing item
                                Query query = itemsRef.orderByChild("email").equalTo(email.getText().toString());
                                query.addListenerForSingleValueEvent(new ValueEventListener() {
                                    @Override
                                    public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                                        if (dataSnapshot.exists()) {
                                            // Find the existing item
                                            for (DataSnapshot itemSnapshot : dataSnapshot.getChildren()) {
                                                User user = itemSnapshot.getValue(User.class);

                                                // Check if the entered password matches the stored password
                                                if (user.getPassword().equals(password.getText().toString())) {
                                                    String phoneNum = user.getPhoneNum();
                                                    String otp = "123456";

                                                    PhoneAuthOptions options= PhoneAuthOptions
                                                            .newBuilder()
                                                            .setActivity(login.this)
                                                            .setPhoneNumber(phoneNum)
                                                            .setTimeout(30L, TimeUnit.SECONDS)
                                                            .setCallbacks(new PhoneAuthProvider.OnVerificationStateChangedCallbacks() {
                                                                @Override
                                                                public void onCodeSent(@NonNull String s, @NonNull PhoneAuthProvider.ForceResendingToken forceResendingToken) {
                                                                    super.onCodeSent(s, forceResendingToken);

                                                                    PhoneAuthCredential credential=
                                                                            PhoneAuthProvider.getCredential(
                                                                                    s,
                                                                                    otp
                                                                            );
                                                                    mAuth.signInWithCredential(credential)
                                                                            .addOnSuccessListener(new OnSuccessListener<AuthResult>() {
                                                                                @Override
                                                                                public void onSuccess(AuthResult authResult) {
                                                                                    Toast.makeText(login.this, "Sign In successful", Toast.LENGTH_SHORT).show();

                                                                                    Intent intent=new Intent(login.this, BaseScreen.class);
                                                                                    startActivity(intent);
                                                                                    finish();
                                                                                }
                                                                            })
                                                                            .addOnFailureListener(new OnFailureListener() {
                                                                                @Override
                                                                                public void onFailure(@NonNull Exception e) {
                                                                                    Toast.makeText(login.this, "Sign In Unsuccessful", Toast.LENGTH_SHORT).show();

                                                                                }
                                                                            });
                                                            }
                                                            @Override
                                                            public void onVerificationCompleted(@NonNull PhoneAuthCredential phoneAuthCredential) {

                                                            }

                                                            @Override
                                                            public void onVerificationFailed(@NonNull FirebaseException e) {

                                                            }
                                                    })
                                                    .build();

                                                    PhoneAuthProvider.verifyPhoneNumber(options);
                                                }
                                                else {
                                                    Toast.makeText(login.this, "Incorrect password", Toast.LENGTH_LONG).show();

                                                }

                                            }
                                        }
                                        else {
                                            Toast.makeText(login.this, "Incorrect email or password", Toast.LENGTH_LONG).show();

                                        }
                                    }
                                    @Override
                                    public void onCancelled(@NonNull DatabaseError error) {
                                        // Handle errors
                                    }

                                });

                                 */
                            }
                        });
=======
                //validation
                if(TextUtils.isEmpty(email.getText().toString())){
                    Toast.makeText(login.this, "Email is needed", Toast.LENGTH_SHORT).show();
                    email.setError("Please enter your Email");
                    email.requestFocus();
                } else if(TextUtils.isEmpty(password.getText().toString())){
                    Toast.makeText(login.this, "Password is needed", Toast.LENGTH_SHORT).show();
                    password.setError("Please enter your Password");
                    password.requestFocus();
                }
                else {
                    mAuth.signInWithEmailAndPassword(
                                    email.getText().toString(),
                                    password.getText().toString())
                            .addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                                @Override
                                public void onComplete(@NonNull Task<AuthResult> task) {
                                    if (task.isSuccessful())
                                    {
                                        Toast.makeText(login.this, "Sign In Successful", Toast.LENGTH_SHORT).show();
                                        Intent intent = new Intent(login.this, BaseScreen.class);
                                        startActivity(intent);
                                    }

                                }
                            })
                            .addOnFailureListener(new OnFailureListener() {
                                @Override
                                public void onFailure(@NonNull Exception e) {

                                    Toast.makeText(login.this, "Sign Up Failed", Toast.LENGTH_SHORT).show();

                                /*
                                Toast.makeText(login.this, "Signing In With Phone Auth", Toast.LENGTH_SHORT).show();
                                //if phone auth
                                //get data from db
                                mAuth = FirebaseAuth.getInstance();
                                FirebaseDatabase dbRef = FirebaseDatabase.getInstance();
                                DatabaseReference itemsRef = dbRef.getReference("Users");

                                // Check if the user has an existing item
                                Query query = itemsRef.orderByChild("email").equalTo(email.getText().toString());
                                query.addListenerForSingleValueEvent(new ValueEventListener() {
                                    @Override
                                    public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                                        if (dataSnapshot.exists()) {
                                            // Find the existing item
                                            for (DataSnapshot itemSnapshot : dataSnapshot.getChildren()) {
                                                User user = itemSnapshot.getValue(User.class);

                                                // Check if the entered password matches the stored password
                                                if (user.getPassword().equals(password.getText().toString())) {
                                                    String phoneNum = user.getPhoneNum();
                                                    String otp = "123456";

                                                    PhoneAuthOptions options= PhoneAuthOptions
                                                            .newBuilder()
                                                            .setActivity(login.this)
                                                            .setPhoneNumber(phoneNum)
                                                            .setTimeout(30L, TimeUnit.SECONDS)
                                                            .setCallbacks(new PhoneAuthProvider.OnVerificationStateChangedCallbacks() {
                                                                @Override
                                                                public void onCodeSent(@NonNull String s, @NonNull PhoneAuthProvider.ForceResendingToken forceResendingToken) {
                                                                    super.onCodeSent(s, forceResendingToken);

                                                                    PhoneAuthCredential credential=
                                                                            PhoneAuthProvider.getCredential(
                                                                                    s,
                                                                                    otp
                                                                            );
                                                                    mAuth.signInWithCredential(credential)
                                                                            .addOnSuccessListener(new OnSuccessListener<AuthResult>() {
                                                                                @Override
                                                                                public void onSuccess(AuthResult authResult) {
                                                                                    Toast.makeText(login.this, "Sign In successful", Toast.LENGTH_SHORT).show();

                                                                                    Intent intent=new Intent(login.this, BaseScreen.class);
                                                                                    startActivity(intent);
                                                                                    finish();
                                                                                }
                                                                            })
                                                                            .addOnFailureListener(new OnFailureListener() {
                                                                                @Override
                                                                                public void onFailure(@NonNull Exception e) {
                                                                                    Toast.makeText(login.this, "Sign In Unsuccessful", Toast.LENGTH_SHORT).show();

                                                                                }
                                                                            });
                                                            }
                                                            @Override
                                                            public void onVerificationCompleted(@NonNull PhoneAuthCredential phoneAuthCredential) {

                                                            }

                                                            @Override
                                                            public void onVerificationFailed(@NonNull FirebaseException e) {

                                                            }
                                                    })
                                                    .build();

                                                    PhoneAuthProvider.verifyPhoneNumber(options);
                                                }
                                                else {
                                                    Toast.makeText(login.this, "Incorrect password", Toast.LENGTH_LONG).show();

                                                }

                                            }
                                        }
                                        else {
                                            Toast.makeText(login.this, "Incorrect email or password", Toast.LENGTH_LONG).show();

                                        }
                                    }
                                    @Override
                                    public void onCancelled(@NonNull DatabaseError error) {
                                        // Handle errors
                                    }

                                });

                                 */
                                }
                            });
                }

>>>>>>> Stashed changes

            }
        });

    }
}