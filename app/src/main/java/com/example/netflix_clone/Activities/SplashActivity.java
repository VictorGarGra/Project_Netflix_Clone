package com.example.netflix_clone.Activities;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.graphics.Color;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

import com.example.netflix_clone.R;
import com.example.netflix_clone.Utils.FullScreenVideoView;

import maes.tech.intentanim.CustomIntent;

public class SplashActivity extends AppCompatActivity {
    private FullScreenVideoView videoBG;
    MediaPlayer mMediaPlayer;
    int mCurrentVideoPosition;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);


        if (Build.VERSION.SDK_INT>=19 && Build.VERSION.SDK_INT<21){
            SetWindowsFlag(this, WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS, true);
        }

        if (Build.VERSION.SDK_INT>=19){
            getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LAYOUT_STABLE | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN);
        }

        if (Build.VERSION.SDK_INT>=21){
            SetWindowsFlag(this, WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS, false);
            getWindow().setStatusBarColor(Color.TRANSPARENT);
        }

        videoBG=findViewById(R.id.videoView);

        Uri uri= Uri.parse("android.resource://"+getPackageName()+"/"+R.raw.netflix_animation_splash_red);

        videoBG.setVideoURI(uri);
        videoBG.start();

        videoBG.setOnPreparedListener(mediaPlayer -> {
            mMediaPlayer=mediaPlayer;
            mMediaPlayer.setLooping(true);

            if (mCurrentVideoPosition!=0){
mMediaPlayer.seekTo(mCurrentVideoPosition);
mMediaPlayer.start();
    }
        });

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                startActivity(new Intent(SplashActivity.this,LoginActivity.class));
                CustomIntent.customType(SplashActivity.this,"fadein-to-fadeout");
                finish();
            }
        },2000);

    }

    private void SetWindowsFlag(SplashActivity activity, final int Bits, boolean on) {

        Window win=activity.getWindow();
        WindowManager.LayoutParams winparams=win.getAttributes();
        if (on){
            winparams.flags |=Bits;
        }else{
            winparams.flags &=~Bits;
        }
        win.setAttributes(winparams);
    }

    @Override
    protected void onPause() {
        super.onPause();
        mCurrentVideoPosition=mMediaPlayer.getCurrentPosition();
        videoBG.pause();
    }

    @Override
    protected void onResume() {
        super.onResume();
        videoBG.start();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        mMediaPlayer.release();
        mMediaPlayer=null;

    }
}