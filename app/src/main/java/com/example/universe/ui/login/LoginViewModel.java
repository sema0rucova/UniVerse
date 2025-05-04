package com.example.universe.ui.login;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.widget.Toast;

import androidx.lifecycle.ViewModel;

import com.example.universe.AuthActivity;
import com.example.universe.MainActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class LoginViewModel extends ViewModel {

    private FirebaseAuth auth;
    private DatabaseReference usersRef;
    private SharedPreferences sharedPreferences;

    public LoginViewModel() {
        auth = FirebaseAuth.getInstance();
        usersRef = FirebaseDatabase.getInstance().getReference("Users");
    }

    public void loginUser(String email, String password, String selectedUniversity, Context context) {
        auth.signInWithEmailAndPassword(email, password)
                .addOnSuccessListener(authResult -> {
                    // Check if user is registered with the selected university
                    String userId = auth.getCurrentUser().getUid();
                    usersRef.child(userId).get().addOnSuccessListener(dataSnapshot -> {
                        if (dataSnapshot.exists()) {
                            String storedUniversity = dataSnapshot.child("university").getValue(String.class);
                            // Yorum satırına aldık
                            // if (storedUniversity != null && storedUniversity.equals(selectedUniversity)) {
                            //     // Successful login
                            if (sharedPreferences == null) {
                                sharedPreferences = context.getSharedPreferences("UserPrefs", Context.MODE_PRIVATE);
                            }
                            SharedPreferences.Editor editor = sharedPreferences.edit();
                            editor.putBoolean("remember_me", true);
                            editor.putString("email", email);
                            editor.putString("password", password);
                            editor.apply();

                            Toast.makeText(context, "Giriş başarılı!", Toast.LENGTH_SHORT).show();
                            context.startActivity(new Intent(context, MainActivity.class));

                            // AuthActivity'yi kapat
                            if (context instanceof AuthActivity) {
                                ((AuthActivity) context).finish();
                            }
                            // } else {
                            //     Toast.makeText(context, "Seçilen üniversite ile eşleşen kullanıcı bulunamadı.", Toast.LENGTH_SHORT).show();
                            // }
                        }
                    });
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(context, "Giriş başarısız: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }
}
