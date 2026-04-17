package com.example.quincy_sokogardend

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import org.json.JSONArray

//Define individual product varaibles


class ProductAdapter(private val productList: List<Product>) :
    RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {
    //Find Views by ID from  Single Item XML Layout
    class ProductViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val txtName: TextView = itemView.findViewById(R.id.product_name)
        val txtDesc: TextView = itemView.findViewById(R.id.product_description)
        val txtPrice: TextView = itemView.findViewById(R.id.product_cost)
        val imgProduct: ImageView = itemView.findViewById(R.id.product_photo)
        val btnPurchase: Button = itemView.findViewById(R.id.purchase)
    }
    //Access the Layout - Single Item
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.single_item, parent, false)
        return ProductViewHolder(view)
    }

    //Access Views in Single Item XML and Bind Data
    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val product = productList[position]
        holder.txtName.text = product.product_name
        holder.txtDesc.text = product.product_description ?: "No description"
        holder.txtPrice.text = "Ksh ${product.product_cost}"
        //Change/Replace modcom2 below to your Python Anywhere username
        val imageUrl = "https://quincyj.alwaysdata.net/static/images/${product.product_image}"

        //Load image using Glide, Load Faster with Glide
        Glide.with(holder.itemView.context)
            .load(imageUrl )
            .placeholder(R.mipmap.ic_launcher) // Make sure you have a placeholder image
            .into(holder.imgProduct)

        //Handle Purchase Button Listener
        holder.btnPurchase.setOnClickListener {
            val context = holder.itemView.context
            val intent = android.content.Intent(context, PaymentActivity::class.java).apply {
                putExtra("product_id", product.product_id)
                putExtra("product_name", product.product_name)
                putExtra("product_description", product.product_description)
                putExtra("product_cost", product.product_cost)
                putExtra("product_image", product.product_image)
            }
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = productList.size
   //Return all products Details as a LIST
    companion object {
        fun fromJsonArray(jsonArray: JSONArray): List<Product> {
            val list = mutableListOf<Product>()
            for (i in 0 until jsonArray.length()) {
                val obj = jsonArray.getJSONObject(i)
                list.add(
                    Product(
                        product_id = obj.getInt("product_id"),
                        product_name = obj.getString("product_name"),
                        product_description = obj.optString("product_description", ""),
                        product_cost = obj.getInt("product_cost"),
                        product_image = obj.optString("product_image", "")
                    )
                )
            }
            return list
        }
    }
}