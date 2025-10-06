package com.example.musichub;

import static android.app.Activity.RESULT_OK;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;
import com.squareup.picasso.Picasso;
<<<<<<< Updated upstream
=======

import java.util.ArrayList;
>>>>>>> Stashed changes

public class profile extends Fragment {

    View view;
    FirebaseAuth mAuth;
    EditText name, email, dateOfBirth, country;
    ImageView profilePic;
    String userId;
    TextView changeDp, resetPassword;
    private static final int DP_REQUEST_CODE = 110; // Request code for image picker
<<<<<<< Updated upstream
=======
    ArrayList<AlbumModel> albums = new ArrayList<>();
    ArrayList<SongModel> allSongs = new ArrayList<>();
>>>>>>> Stashed changes

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.activity_profile, container, false);

        //get allsongs and all albums from intent if passed
        Bundle args = getArguments();
        if (args != null) {
            albums = args.<AlbumModel>getParcelableArrayList("allAlbums");
            allSongs = args.<SongModel>getParcelableArrayList("allSongs");

        }

        mAuth = FirebaseAuth.getInstance();

        ImageView logout = view.findViewById(R.id.logout);
        ImageView doneButton = view.findViewById(R.id.done_button);
        changeDp = view.findViewById(R.id.changedp);
        name = view.findViewById(R.id.name);
        email = view.findViewById(R.id.email);
        dateOfBirth = view.findViewById(R.id.dateOfBirth);
        country = view.findViewById(R.id.country);
        profilePic = view.findViewById(R.id.dp);
        resetPassword = view.findViewById(R.id.resetPassword);


        //get data from db and load
        mAuth = FirebaseAuth.getInstance();
        FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
        userId = currentUser.getUid();
        FirebaseDatabase dbRef = FirebaseDatabase.getInstance();
        DatabaseReference itemsRef = dbRef.getReference("Users");

        itemsRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {

                for (DataSnapshot snapshot : dataSnapshot.getChildren()) {
                    User newUser = snapshot.getValue(User.class);

                    if(newUser.getUserId().equals(userId))
                    {
                        // add to xml file
                        name.setText(newUser.getName());
                        email.setText(newUser.getEmail());
                        dateOfBirth.setText(newUser.getDateOfBirth());
                        country.setText(newUser.getCountry());

                        String dpUrl = newUser.getDisplayUrl();
                        Picasso.get().load(dpUrl).into(profilePic);

                    }
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }


        });

        changeDp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent();
                intent.setType("image/*");
                intent.setAction(Intent.ACTION_GET_CONTENT);
                startActivityForResult(intent, DP_REQUEST_CODE);
            }
        });

        resetPassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getContext(), reset_password.class);
                startActivity(intent);
            }
        });

        doneButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                //set all changes made
                //get data from db
                mAuth = FirebaseAuth.getInstance();
                FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
                userId = currentUser.getUid();
                FirebaseDatabase dbRef = FirebaseDatabase.getInstance();
                DatabaseReference itemsRef = dbRef.getReference("Users");


                // Check if the user has an existing item
                Query query = itemsRef.orderByChild("userId").equalTo(userId);
                query.addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                        if (dataSnapshot.exists()) {
                            // Update the existing item
                            for (DataSnapshot itemSnapshot : dataSnapshot.getChildren()) {

                                User user = itemSnapshot.getValue(User.class);

                                if(user.getUserId().equals(userId))
                                {
                                    // Update the item's fields with new data
                                    user.setName(name.getText().toString());
<<<<<<< Updated upstream
                                    user.setEmail(email.getText().toString());
=======
                                    if (!user.getEmail().equals(email.getText().toString()))
                                    {

                                        currentUser.updateEmail(email.getText().toString())
                                                .addOnSuccessListener(new OnSuccessListener<Void>() {
                                                    @Override
                                                    public void onSuccess(Void unused) {
                                                        Toast.makeText(getContext(),"Registered email has been changed", Toast.LENGTH_SHORT).show();
                                                        user.setEmail(email.getText().toString());
                                                    }
                                                })
                                                .addOnFailureListener(new OnFailureListener() {
                                                    @Override
                                                    public void onFailure(@NonNull Exception e) {
                                                        Toast.makeText(getContext(),"Could not change registered email: " + e.getMessage(), Toast.LENGTH_LONG).show();
                                                    }
                                                });
                                    }

>>>>>>> Stashed changes
                                    user.setDateOfBirth(dateOfBirth.getText().toString());
                                    user.setCountry(country.getText().toString());

                                    // Save the updated item back to the database
                                    itemsRef.child(userId).setValue(user);
                                }


                            }
                        }
                    }
                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        // Handle errors
                    }

                });


                Toast.makeText(getContext(),"Changes saved successfully", Toast.LENGTH_LONG).show();

<<<<<<< Updated upstream
                //finish();
                replaceFragment(new HomeScreen());
=======
                Bundle dataBundle = new Bundle();
                dataBundle.putParcelableArrayList("allAlbums", (ArrayList<? extends Parcelable>) new ArrayList<>(albums));
                dataBundle.putParcelableArrayList("allSongs", (ArrayList<? extends Parcelable>) new ArrayList<>(allSongs));

                replaceFragment(new HomeScreen(), dataBundle);
>>>>>>> Stashed changes
            }
        });
        logout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                mAuth.signOut();
                startActivity(new Intent(getContext(), MainActivity.class));
            }
        });



        return view;

    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == DP_REQUEST_CODE && resultCode == RESULT_OK) {
            Uri selectedImg = data.getData();
            String photoUrl = selectedImg.toString();

            //set dp
            Picasso.get().load(photoUrl).into(profilePic);

            //get data from db
            mAuth = FirebaseAuth.getInstance();
            FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
            userId = currentUser.getUid();
            FirebaseDatabase dbRef = FirebaseDatabase.getInstance();
            DatabaseReference itemsRef = dbRef.getReference("Users");

            // Check if the user has an existing item
            Query query = itemsRef.orderByChild("userId").equalTo(userId);
            query.addListenerForSingleValueEvent(new ValueEventListener() {
                @Override
                public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                    if (dataSnapshot.exists()) {
                        // Update the existing item
                        for (DataSnapshot itemSnapshot : dataSnapshot.getChildren()) {

                            User user = itemSnapshot.getValue(User.class);
                            if(user.getUserId().equals(userId))
                            {
                                // Update the item's fields with new data
                                user.setDisplayUrl(photoUrl);
                                // Save the updated item back to the database
                                itemsRef.child(userId).setValue(user);
                            }
                        }
                    }
                }
                @Override
                public void onCancelled(@NonNull DatabaseError error) {
                    // Handle errors
                }

            });

            }

    }

<<<<<<< Updated upstream
    private void replaceFragment(Fragment fragment) {
        FragmentTransaction transaction = getParentFragmentManager().beginTransaction();
        transaction.replace(R.id.frameFragment, fragment);
        transaction.addToBackStack(null); // Add to back stack for back navigation
=======
    private void replaceFragment (Fragment fragment, Bundle dataBundle){
        // Attach the data bundle to the fragment
        fragment.setArguments(dataBundle);

        // Begin the fragment transaction
        FragmentTransaction transaction = getParentFragmentManager().beginTransaction();

        // Replace the current fragment with the new one
        transaction.replace(R.id.frameFragment, fragment);


        // Commit the transaction
>>>>>>> Stashed changes
        transaction.commit();
    }
}