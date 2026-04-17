package com.example.quincy_sokogardend

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.speech.RecognizerIntent
import android.speech.tts.TextToSpeech
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.Locale

class AboutUsActivity : AppCompatActivity() {

    lateinit var tts : TextToSpeech
    lateinit var speechTxt: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_about_us)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // code comes here

        //create variables for the views
        val aboutTxt: TextView = findViewById(R.id.aboutTxt)
        val listerBtn: Button = findViewById(R.id.listenBtn)

        // initialise the tts / create the tts object
        tts = TextToSpeech(this){
            if(it == TextToSpeech.SUCCESS){
                tts.language = Locale.US
            }
        }
        // end of tts initialisation

        // set on click listerner for listenBtn
        listerBtn.setOnClickListener {
            val text = aboutTxt.text.toString()
            tts.speak(text, TextToSpeech.QUEUE_FLUSH,null,null)
        }
        // end of on click listerner for listen btn

            // find views for speech to text
        val speakBtn : Button = findViewById(R.id.speakBtn)
        speechTxt = findViewById(R.id.speechTxt)

        // on click listerner for speak btn

        speakBtn.setOnClickListener {
            speakNow()
        }
        // end of speakbtn listener
    }

    // clean up function for tts
    override fun onDestroy() {
        tts.stop()
        tts.shutdown()
        super.onDestroy()
    }

    //speak now function for speech to text
    private fun speakNow(){
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH)
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE, Locale.getDefault())
        intent.putExtra(RecognizerIntent.EXTRA_PROMPT,"Speak Now...")
        try {
            startActivityForResult(intent,100)
        } catch (e: Exception){
            Toast.makeText(applicationContext,"Speech to text is not supported", Toast.LENGTH_LONG).show()
        }

    }
    // end of speak now function

    // function to capture the result
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?){
        super.onActivityResult(requestCode, resultCode, data)

        if(requestCode == 100 && resultCode == Activity.RESULT_OK && data != null){
            val result = data.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
            speechTxt.text= result?.get(0) ?: "Could not understand what you said"
        }
    }
}