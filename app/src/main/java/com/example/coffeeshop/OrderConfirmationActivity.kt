package com.example.coffeeshop

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class OrderConfirmationActivity : AppCompatActivity() {

    private lateinit var orderNumberTextView: TextView
    private lateinit var orderItemsLayout: LinearLayout
    private lateinit var totalAmountTextView: TextView
    private lateinit var backToHomeButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order_confirmation)

        initViews()
        displayOrderDetails()
        setupClickListeners()
    }

    private fun initViews() {
        orderNumberTextView = findViewById(R.id.orderNumberTextView)
        orderItemsLayout = findViewById(R.id.orderItemsLayout)
        totalAmountTextView = findViewById(R.id.totalAmountTextView)
        backToHomeButton = findViewById(R.id.backToHomeButton)
    }

    private fun displayOrderDetails() {
        // Generate random order number
        val orderNumber = Random.nextInt(10000, 99999)
        orderNumberTextView.text = "${getString(R.string.order_number)}$orderNumber"

        // Get cart items and total from intent
        val cartItems = intent.getSerializableExtra("cartItems") as? ArrayList<CartItem>
        val total = intent.getDoubleExtra("total", 0.0)

        cartItems?.let { items ->
            displayOrderItems(items)
        }

        totalAmountTextView.text = "Total: ${String.format("%.2f", total)}"
    }

    private fun displayOrderItems(items: List<CartItem>) {
        for (item in items) {
            val itemView = layoutInflater.inflate(R.layout.order_item_layout, orderItemsLayout, false)

            val nameTextView = itemView.findViewById<TextView>(R.id.orderItemNameTextView)
            val quantityPriceTextView = itemView.findViewById<TextView>(R.id.orderItemQuantityPriceTextView)

            nameTextView.text = item.name
            quantityPriceTextView.text = "${item.quantity} x ${String.format("%.2f", item.price)}"

            orderItemsLayout.addView(itemView)
        }
    }

    private fun setupClickListeners() {
        backToHomeButton.setOnClickListener {
            // Clear back stack and go to main activity
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }
    }
}