package ru.netology.nmedia.ui

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.animation.Animation
import android.view.animation.AnimationUtils
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import ru.netology.nmedia.R
import ru.netology.nmedia.databinding.ActivityAppBinding

@SuppressLint("SetTextI18n")
class AppActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        val binding = ActivityAppBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Учитываем системные отступы
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Получаем ссылку на StatsView из layout
        val view = binding.stats

        // Устанавливаем данные (4 равные доли)
        view.data = listOf(
            0.25F,
            0.25F,
            0.25F,
            0.25F,
        )

        // --- Пример анимации текстового label ---
        val label = binding.label

        // Загружаем XML-анимацию из res/anim/view_animation.xml
        val viewAnim = AnimationUtils.loadAnimation(
            this, R.anim.view_animation
        ).apply {
            setAnimationListener(object : Animation.AnimationListener {
                override fun onAnimationStart(animation: Animation?) {
                    label.text = "started"
                }

                override fun onAnimationEnd(animation: Animation?) {
                    label.text = "ended"
                }

                override fun onAnimationRepeat(animation: Animation?) {
                    label.text = "repeat"
                }
            })
        }

        // Запускаем анимацию
        label.startAnimation(viewAnim)
    }
}
