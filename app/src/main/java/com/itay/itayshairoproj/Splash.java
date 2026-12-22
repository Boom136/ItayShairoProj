package com.itay.itayshairoproj;

import android.content.Intent;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Splash extends AppCompatActivity {
    private ImageView myImageView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_splash);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        myImageView = (ImageView) findViewById(R.id.imageView2);
        Thread mSplashThread = new Thread(){
            @Override
            public void run(){
                try {
                    synchronized(this)
                    {
                        Animation myFadeAnimation = AnimationUtils.loadAnimation(Splash.this, R.anim.tween);
                        myImageView.startAnimation(myFadeAnimation);
                        wait(2000);
                    }
                }
                catch(InterruptedException ex){
                }
                finish();

                Intent intent = new Intent(Splash.this, SingUp.class);
                startActivity(intent);
            }
        };

        mSplashThread.start();
    }
}