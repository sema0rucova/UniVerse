package com.example.universe;

import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.widget.VideoView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.example.universe.ui.forgot_password.ForgotPasswordFragment;
import com.example.universe.ui.login.LoginFragment;
import com.example.universe.ui.register.RegisterFragment;

public class AuthActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // Karanlık mod devre dışı
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_auth);

        // VideoView'i başlat
        VideoView backgroundVideo = findViewById(R.id.background_video);

        // Video kaynağını tanımlayın
        Uri videoUri = Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.midboxbg);
        backgroundVideo.setVideoURI(videoUri);

        // Video bittiğinde otomatik olarak başlatmak için listener ekleyin
        backgroundVideo.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
            @Override
            public void onCompletion(MediaPlayer mp) {
                // Video bitince hemen başa sar ve tekrar başlat
                backgroundVideo.start();
            }
        });

        // Video döngüsü için MediaPlayer'ı kullanın
        backgroundVideo.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
            @Override
            public void onPrepared(MediaPlayer mp) {
                mp.setLooping(true); // Döngüye al
            }
        });

        // Video başlasın
        backgroundVideo.start();

        // Eğer activity ilk kez başlatılıyorsa, LoginFragment'i göster
        if (savedInstanceState == null) {
            loadFragment(new LoginFragment());
        }
    }

    // Fragment'i değiştirmek için kullanılacak yardımcı metod
    private void loadFragment(Fragment fragment) {
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.auth_fragment_container, fragment); // Fragment'leri container'a yerleştir
        transaction.addToBackStack(null); // Geri tuşuna basıldığında önceki fragment'e geri dönmesini sağlar
        transaction.commit();
    }

    // Kayıt sayfasına geçiş yap
    public void navigateToRegister() {
        loadFragment(new RegisterFragment());
    }

    // Şifremi unuttum sayfasına geçiş yap
    public void navigateToForgotPassword() {
        loadFragment(new ForgotPasswordFragment());
    }

    // Giriş yap sayfasına geçiş yap
    public void navigateToLogin() {
        loadFragment(new LoginFragment());
    }
}
