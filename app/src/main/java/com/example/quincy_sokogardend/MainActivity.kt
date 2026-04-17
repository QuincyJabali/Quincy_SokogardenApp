package com.example.quincy_sokogardend

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.MobileAds

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //Code comes here
        MobileAds.initialize(applicationContext)

        val adview : AdView = findViewById(R.id.adView)
        val adRequest = AdRequest.Builder().build()
        adview.loadAd(adRequest)

        // signup btn

        val signUpBtn : Button = findViewById(R.id.signup)
        signUpBtn.setOnClickListener {
            val intent = Intent(applicationContext, SignUpActivity::class.java)
            startActivity(intent)
        }
        //end of sign up btn

        // signin btn

        val signInBtn: Button = findViewById(R.id.signin)
        signInBtn.setOnClickListener {
            val intent = Intent(applicationContext, SignInActivity::class.java)
            startActivity(intent)
        }
        // end of singin btn

        // contact btn start
        val contactUsBtn : Button = findViewById(R.id.contact)
        contactUsBtn.setOnClickListener {
            val intent = Intent(applicationContext, ContactUsActivity::class.java)
            startActivity(intent)
        }
        // end of contact

        // start of about

        val aboutBtn : Button = findViewById(R.id.about)
        aboutBtn.setOnClickListener {
            val intent = Intent(applicationContext, AboutUsActivity::class.java)
            startActivity(intent)
        }
        // end of about btn

        //log out btn
        val logOutBtn: Button =findViewById(R.id.logout)
        logOutBtn.setOnClickListener {
            getSharedPreferences("user_session",MODE_PRIVATE).edit().clear().apply()
            recreate()
        }
        // end of logout

        val usernameTxt: TextView = findViewById(R.id.username_txt)

        // check if use is logged in
        val prefs = getSharedPreferences("user_session",MODE_PRIVATE)
        val username = prefs.getString("username","")

        if (username == ""){
            logOutBtn.visibility = View.GONE
            usernameTxt.visibility = View.GONE

        }else{
            signInBtn.visibility = View.GONE
            signUpBtn.visibility = View.GONE
            logOutBtn.visibility = View.VISIBLE
            usernameTxt.visibility =View.VISIBLE
            usernameTxt.text = "welcome $username"
        }


        // get the views
        val progressBar: ProgressBar = findViewById(R.id.progress_bar)
        val recyclerView: RecyclerView = findViewById(R.id.recycler_view)

        // api end point for get products
        val api = "https://quincyj.alwaysdata.net/api/get_products"

        // get helper to fetch products
        val helper = ApiHelper(applicationContext)
        helper.loadProducts(api,recyclerView,progressBar)


    }
}