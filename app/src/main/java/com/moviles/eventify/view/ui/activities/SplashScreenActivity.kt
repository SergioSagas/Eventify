package com.moviles.eventify.view.ui.activities

import android.content.Intent
import android.os.Bundle
import android.os.PersistableBundle
import android.view.animation.Animation
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.view.animation.AnimationUtils
import com.moviles.eventify.R
import com.moviles.eventify.databinding.ActivitySplashScreenBinding

class SplashScreenActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySplashScreenBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding= ActivitySplashScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val animacion= AnimationUtils.loadAnimation(this,R.anim.animacion)
        binding.ivlogoeventify.startAnimation(animacion)

        val intent= Intent(this, MainActivity::class.java)
        animacion.setAnimationListener(object : Animation.AnimationListener{
            override fun onAnimationStart(p0: Animation?) {

            }

            override fun onAnimationRepeat(p0: Animation?) {

            }

            override fun onAnimationEnd(p0: Animation?) {
                startActivity(intent)
                finish()
            }
        })
    }
}