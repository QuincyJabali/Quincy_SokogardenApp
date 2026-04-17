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

class SignInActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_in)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // code comes here

        // variables for all the views we have
        val emailEditText: EditText = findViewById(R.id.email)
        val passwordEditText = findViewById<EditText>(R.id.password)
        val logInBtn = findViewById(R.id.login_btn) as Button
        val signUpTxt = findViewById<TextView>(R.id.signup_txt)

        // intent to go to sign up
        signUpTxt.setOnClickListener {
            val intent = Intent(applicationContext, SignUpActivity::class.java)
            startActivity(intent)
        }
        // end of sign up intent


        // handle login

        logInBtn.setOnClickListener {
            // create user data
            val userData = RequestParams()

            // retrieve data ie email and password from the views
            val email = emailEditText.text.toString()
            val password = passwordEditText.text.toString()

            // add email and password to the userData
          if (email != "" && password != ""){
              userData.put("email",email)
              userData.put("password",password)

              // API signIn end point
              val api = "https://quincyj.alwaysdata.net/api/signin"

              // send data to api
              val helper = ApiHelper(applicationContext)
              helper.post_login(api,userData)
          }else{
              Toast.makeText(applicationContext,"Please fill out the form", Toast.LENGTH_SHORT)
          }

        }

    }
}