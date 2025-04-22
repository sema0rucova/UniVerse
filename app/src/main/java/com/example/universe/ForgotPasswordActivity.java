package com.example.universe;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.EmailAuthProvider; 
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class ForgotPasswordActivity extends AppCompatActivity {

    private static final String TAG = "ForgotPasswordActivity";

    EditText emailInput, oldPasswordInput, newPasswordInput;
    Button resetButton;
    TextView backToLoginTextView;


    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);


        mAuth = FirebaseAuth.getInstance();


        emailInput = findViewById(R.id.email_input);
        oldPasswordInput = findViewById(R.id.old_password_input);

        newPasswordInput = findViewById(R.id.new_password_input);
        resetButton = findViewById(R.id.reset_button);
        backToLoginTextView = findViewById(R.id.back_to_login);


        resetButton.setOnClickListener(v -> {
            String email = emailInput.getText().toString().trim();
            String oldPassword = oldPasswordInput.getText().toString().trim();
            String newPassword = newPasswordInput.getText().toString().trim();
            // String studentNumber = studentNumberInput.getText().toString().trim(); // Şimdilik devre dışı


            if (email.isEmpty() || oldPassword.isEmpty() || newPassword.isEmpty()) {
                Toast.makeText(ForgotPasswordActivity.this, "Lütfen e-posta, eski şifre ve yeni şifre alanlarını doldurun.", Toast.LENGTH_SHORT).show();
                return;
            }

            if (newPassword.length() < 6) {
                Toast.makeText(ForgotPasswordActivity.this, "Yeni şifre en az 6 karakter olmalıdır.", Toast.LENGTH_SHORT).show();
                return; //
            }


            resetPasswordWithFirebase(email, oldPassword, newPassword);
        });


        backToLoginTextView.setOnClickListener(v -> {

            Intent intent = new Intent(ForgotPasswordActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        });
    }

    /**
     * Kullanıcıyı eski şifresiyle yeniden doğrular ve başarılı olursa yeni şifreyi ayarlar.
     * @param email Kullanıcının e-posta adresi
     * @param oldPassword Kullanıcının mevcut (eski) şifresi
     * @param newPassword Kullanıcının ayarlamak istediği yeni şifre
     */
    private void resetPasswordWithFirebase(String email, String oldPassword, final String newPassword) {
        FirebaseUser user = mAuth.getCurrentUser();

        if (user == null) {
            Toast.makeText(this, "Şifre değiştirmek için önce giriş yapmış olmalısınız.", Toast.LENGTH_LONG).show();
            Log.w(TAG, "User is not logged in, cannot change password this way.");

             Intent intent = new Intent(ForgotPasswordActivity.this, LoginActivity.class);
             startActivity(intent);
             finish();
            return;
        }



        AuthCredential credential = EmailAuthProvider.getCredential(email, oldPassword);


        user.reauthenticate(credential)
                .addOnCompleteListener(new OnCompleteListener<Void>() {
                    @Override
                    public void onComplete(@NonNull Task<Void> task) {
                        if (task.isSuccessful()) {
                            Log.d(TAG, "User re-authenticated successfully.");
                            // Yeniden doğrulama başarılıysa, şifreyi güncelle
                            user.updatePassword(newPassword)
                                    .addOnCompleteListener(new OnCompleteListener<Void>() {
                                        @Override
                                        public void onComplete(@NonNull Task<Void> updateTask) {
                                            if (updateTask.isSuccessful()) {
                                                Log.d(TAG, "User password updated successfully.");
                                                Toast.makeText(ForgotPasswordActivity.this, "Şifre başarıyla değiştirildi!", Toast.LENGTH_SHORT).show();
                                                finish();
                                            } else {
                                                Log.e(TAG, "Error updating password.", updateTask.getException());
                                                Toast.makeText(ForgotPasswordActivity.this, "Şifre güncellenemedi: " + getFirebaseErrorMessage(updateTask.getException()), Toast.LENGTH_LONG).show();
                                            }
                                        }
                                    });
                        } else {
                            Log.e(TAG, "Error re-authenticating user.", task.getException());
                            Toast.makeText(ForgotPasswordActivity.this, "Eski şifre yanlış veya doğrulama başarısız: " + getFirebaseErrorMessage(task.getException()), Toast.LENGTH_LONG).show();
                        }
                    }
                });
    }
    private String getFirebaseErrorMessage(Exception exception) {
        if (exception != null) {
            return exception.getLocalizedMessage();
        }
        return "Bilinmeyen bir hata oluştu.";
    }
}