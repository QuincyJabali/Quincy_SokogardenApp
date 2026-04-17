package com.example.quincy_sokogardend

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams

class SignUpActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_up)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // code comes here

        // variables for our views
        val usernameEditText: EditText = findViewById(R.id.username)
        val emailEditText : EditText = findViewById(R.id.email)
        val phoneEditText : EditText = findViewById(R.id.phone)
        val passwordEditText: EditText = findViewById(R.id.password)
        val signUpBtn : Button = findViewById(R.id.signup_btn)
        val signInTxt: TextView = findViewById(R.id.signin_txt)

        // intent to go to sign in activity
        signInTxt.setOnClickListener {
            val intent = Intent(applicationContext, SignInActivity::class.java)
            startActivity(intent)
        }
        // end of signin activity intent

        // handle signup
        signUpBtn.setOnClickListener {
            val userData = RequestParams()

            // retrieve data from the views
            val username = usernameEditText.text.toString()
            val email = emailEditText.text.toString()
            val phone = phoneEditText.text.toString()
            val password = passwordEditText.text.toString()

            // add data to the container (userdata)
           if(username != "" && email != ""&& phone != "" && password != ""){
               userData.put("username",username)
               userData.put("email",email)
               userData.put("phone",phone)
               userData.put("password",password)

               // api signup end point
               val api = "https://quincyj.alwaysdata.net/api/signup"

               // call the api helper to send the data
               val helper = ApiHelper(applicationContext)
               helper.post(api,userData)
           }else {
               Toast.makeText(applicationContext,"please fill out the form", Toast.LENGTH_SHORT)
           }
        }
    }
}