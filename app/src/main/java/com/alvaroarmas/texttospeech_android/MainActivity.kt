package com.alvaroarmas.texttospeech_android

import android.os.Bundle
import android.speech.tts.TextToSpeech
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.alvaroarmas.texttospeech_android.databinding.ActivityMainBinding
import java.util.Locale


class MainActivity : AppCompatActivity() {
    private lateinit var ttobj: TextToSpeech
    lateinit var binding : ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        ttobj = TextToSpeech(this) { status ->
            val locSpanish = Locale("es", "ES")
            ttobj.language = locSpanish

        }

        binding.speakButton.setOnClickListener {
            val ttsText = binding.ttsText.text.toString()
            ttobj.speak(ttsText,TextToSpeech.QUEUE_FLUSH,null, null)
        }


    }
}