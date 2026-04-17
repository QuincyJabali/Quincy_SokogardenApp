package com.example.quincy_sokogardend

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.loopj.android.http.RequestParams

class PaymentActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_payment)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // code come here

        // create a variable for our views
        val productNameTxt : TextView = findViewById(R.id.product_name)
        val productDescTxt : TextView = findViewById(R.id.product_description)
        val productCostTxt : TextView = findViewById(R.id.product_cost)
        val productImgView: ImageView = findViewById(R.id.product_photo)

        // retrieve product inf from intent
        val productName = intent.getStringExtra("product_name")
        val productCost = intent.getIntExtra("product_cost",0)
        val productDescription = intent.getStringExtra("product_description")
        val productImg = intent.getStringExtra("product_image")

        //
         productNameTxt.text = productName
        productCostTxt.text = "Ksh $productCost"
        productDescTxt.text = productDescription

        // for the image - we define the base url
        val imageUrl = "https://quincyj.alwaysdata.net/static/images/$productImg"

        // Use glide to load image from url above
        Glide.with(applicationContext)
            .load(imageUrl)
            .placeholder(R.mipmap.ic_launcher)
            .into(productImgView)
        // end of picture

        // handle pay now

        // find views
        val phoneEditText : EditText = findViewById(R.id.phoneTxt)
        val payBtn : Button = findViewById(R.id.payBtn)

        // on click listener foe pay btn
        payBtn.setOnClickListener {
            // create the data container to server
            val data = RequestParams()

            // retrieve the data from the view
            val phone = phoneEditText.text.toString()

            if (phone.length != 12){
                Toast.makeText(applicationContext,"Enter valid Number", Toast.LENGTH_SHORT).show()

            }else{
                data.put("phone",phone)
                data.put("amount",productCost)

                // define api end point
                val api = "https://quincyj.alwaysdata.net/api/make_payment"

                // get the helper to send the data to the api
                val helper = ApiHelper(applicationContext)
                helper.post(api,data)
            }
        }

    }
}