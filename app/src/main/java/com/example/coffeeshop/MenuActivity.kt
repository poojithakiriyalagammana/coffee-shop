package com.example.coffeeshop

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MenuActivity : AppCompatActivity() {

    private lateinit var hotCoffeeSection: LinearLayout
    private lateinit var coldCoffeeSection: LinearLayout
    private lateinit var snacksSection: LinearLayout

    // Cart items list
    private val cartItems = mutableListOf<CartItem>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        // Initialize views
        hotCoffeeSection = findViewById(R.id.hotCoffeeSection)
        coldCoffeeSection = findViewById(R.id.coldCoffeeSection)
        snacksSection = findViewById(R.id.snacksSection)

        // Set up category filters
        setupCategoryFilters()

        // Show all categories by default
        showAllCategories()
    }

    private fun setupCategoryFilters() {
        // FIXED: Added null checks for optional UI elements
        val hotCoffeeButton = findViewById<View?>(R.id.hotCoffeeButton)
        val coldCoffeeButton = findViewById<View?>(R.id.coldCoffeeButton)
        val snacksButton = findViewById<View?>(R.id.snacksButton)

        hotCoffeeButton?.setOnClickListener { filterByCategory("hot_coffee") }
        coldCoffeeButton?.setOnClickListener { filterByCategory("cold_coffee") }
        snacksButton?.setOnClickListener { filterByCategory("snacks") }
    }

    private fun filterByCategory(category: String) {
        when (category) {
            "hot_coffee" -> {
                hotCoffeeSection.visibility = View.VISIBLE
                coldCoffeeSection.visibility = View.GONE
                snacksSection.visibility = View.GONE
            }
            "cold_coffee" -> {
                hotCoffeeSection.visibility = View.GONE
                coldCoffeeSection.visibility = View.VISIBLE
                snacksSection.visibility = View.GONE
            }
            "snacks" -> {
                hotCoffeeSection.visibility = View.GONE
                coldCoffeeSection.visibility = View.GONE
                snacksSection.visibility = View.VISIBLE
            }
            else -> {
                showAllCategories()
            }
        }
    }

    private fun showAllCategories() {
        hotCoffeeSection.visibility = View.VISIBLE
        coldCoffeeSection.visibility = View.VISIBLE
        snacksSection.visibility = View.VISIBLE
    }

    // Function to add items to cart
    fun addToCart(name: String, price: Double, quantity: Int = 1) {
        // Check if item already exists in cart
        val existingItem = cartItems.find { it.name == name }

        if (existingItem != null) {
            // Update quantity if item exists
            existingItem.quantity += quantity
        } else {
            // Add new item to cart
            cartItems.add(CartItem(name, price, quantity))
        }

        // Show toast message
        Toast.makeText(this, "$name added to cart", Toast.LENGTH_SHORT).show()
    }

    // Function to go to cart activity
    private fun goToCart() {
        val intent = Intent(this, CartActivity::class.java)
        // Pass cart items to CartActivity
        intent.putExtra("cartItems", ArrayList(cartItems))
        startActivity(intent)
    }

    // Function to handle menu item clicks (call this from your layout buttons)
    fun onMenuItemClick(view: View) {
        when (view.id) {
            R.id.espressoButton -> addToCart("Espresso", 3.50)
            R.id.latteButton -> addToCart("Latte", 4.50)
            R.id.cappuccinoButton -> addToCart("Cappuccino", 4.00)
            R.id.americanoButton -> addToCart("Americano", 3.00)
            R.id.icedCoffeeButton -> addToCart("Iced Coffee", 3.75)
            R.id.frappuccinoButton -> addToCart("Frappuccino", 5.50)
            R.id.croissantButton -> addToCart("Croissant", 2.50)
            R.id.muffinButton -> addToCart("Muffin", 3.25)
            R.id.cartButton -> goToCart()
        }
    }
}