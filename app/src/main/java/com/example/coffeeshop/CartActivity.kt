package com.example.coffeeshop

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Button
import android.view.LayoutInflater
import java.util.Locale

// Data class for cart items
data class CartItem(
    val name: String,
    val price: Double,
    var quantity: Int = 1
) : java.io.Serializable

class CartActivity : AppCompatActivity() {

    private lateinit var cartItemsLayout: LinearLayout
    private lateinit var totalTextView: TextView
    private lateinit var emptyCartTextView: TextView
    private lateinit var checkoutButton: Button
    private lateinit var continueShoppingButton: Button
    private val cartItems = mutableListOf<CartItem>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        // Initialize views
        cartItemsLayout = findViewById(R.id.cartItemsLayout)
        totalTextView = findViewById(R.id.totalTextView)
        emptyCartTextView = findViewById(R.id.emptyCartTextView)
        checkoutButton = findViewById(R.id.checkoutButton)
        continueShoppingButton = findViewById(R.id.continueShoppingButton)

        // Set button click listeners
        checkoutButton.setOnClickListener {
            // Handle checkout
            proceedToCheckout()
        }

        continueShoppingButton.setOnClickListener {
            // Go back to main activity
            finish()
        }

        // Load cart items from intent or use sample data
        val receivedCartItems = intent.getSerializableExtra("cartItems") as? ArrayList<CartItem>
        if (receivedCartItems != null) {
            cartItems.clear()
            cartItems.addAll(receivedCartItems)
        } else {
            loadCartItems() // fallback to sample data
        }

        showCartItems()
    }

    private fun loadCartItems() {
        // Sample data - replace with your actual cart data loading logic
        cartItems.add(CartItem("Espresso", 3.50, 2))
        cartItems.add(CartItem("Cappuccino", 4.25, 1))
        cartItems.add(CartItem("Latte", 4.75, 1))
    }

    private fun showCartItems() {
        if (cartItems.isEmpty()) {
            showEmptyCart()
        } else {
            showCartWithItems()
        }
    }

    private fun showEmptyCart() {
        cartItemsLayout.removeAllViews()
        emptyCartTextView.visibility = android.view.View.VISIBLE
        totalTextView.text = getString(R.string.total) + ": $0.00"
        checkoutButton.isEnabled = false
    }

    private fun showCartWithItems() {
        emptyCartTextView.visibility = android.view.View.GONE
        checkoutButton.isEnabled = true
        populateCartItems()
        updateTotal()
    }

    private fun populateCartItems() {
        cartItemsLayout.removeAllViews()

        for ((index, item) in cartItems.withIndex()) {
            // Use your existing cart_item layout file
            val itemView = LayoutInflater.from(this).inflate(R.layout.cart_item, cartItemsLayout, false)

            // Find views - these IDs match the cart_item.xml we created
            val nameTextView = itemView.findViewById<TextView>(R.id.itemName)
            val priceTextView = itemView.findViewById<TextView>(R.id.itemPrice)
            val quantityTextView = itemView.findViewById<TextView>(R.id.itemQuantity)
            val removeButton = itemView.findViewById<Button>(R.id.btnRemove)

            // Set the text values
            nameTextView?.text = item.name
            priceTextView?.text = String.format(Locale.getDefault(), "$%.2f", item.price * item.quantity)
            quantityTextView?.text = getString(R.string.quantity_format, item.quantity)

            // Set remove button click listener
            removeButton?.setOnClickListener {
                removeItem(index)
            }

            cartItemsLayout.addView(itemView)
        }
    }

    private fun removeItem(index: Int) {
        if (index < cartItems.size) {
            cartItems.removeAt(index)
            showCartItems() // Refresh the display
        }
    }

    private fun updateTotal() {
        val total = cartItems.sumOf { it.price * it.quantity }
        totalTextView.text = getString(R.string.total) + ": " + String.format(Locale.getDefault(), "$%.2f", total)
    }

    private fun proceedToCheckout() {
        // Add your checkout logic here
        val intent = Intent(this, OrderConfirmationActivity::class.java)
        intent.putExtra("cartItems", ArrayList(cartItems))
        val total = cartItems.sumOf { it.price * it.quantity }
        intent.putExtra("total", total)
        startActivity(intent)
        finish()
    }
}