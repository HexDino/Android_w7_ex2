package com.example.caculator

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.Gravity
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.sqrt

class NumberListActivity : AppCompatActivity() {

    private lateinit var editTextNumber: EditText
    private lateinit var radioGroupNumberType: RadioGroup
    private lateinit var scrollViewNumberList: ScrollView
    private lateinit var linearLayoutNumberList: LinearLayout
    private lateinit var textViewEmpty: TextView

    private lateinit var radioOdd: RadioButton
    private lateinit var radioPrime: RadioButton
    private lateinit var radioPerfect: RadioButton
    private lateinit var radioEven: RadioButton
    private lateinit var radioSquare: RadioButton
    private lateinit var radioFibonacci: RadioButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_number_list)

        initViews()
        setupListeners()

        // Set default selection
        radioOdd.isChecked = true
        updateNumberList()
    }

    private fun initViews() {
        editTextNumber = findViewById(R.id.editTextNumber)
        radioGroupNumberType = findViewById(R.id.radioGroupNumberType)
        scrollViewNumberList = findViewById(R.id.scrollViewNumberList)
        linearLayoutNumberList = findViewById(R.id.linearLayoutNumberList)
        textViewEmpty = findViewById(R.id.textViewEmpty)

        radioOdd = findViewById(R.id.radioOdd)
        radioPrime = findViewById(R.id.radioPrime)
        radioPerfect = findViewById(R.id.radioPerfect)
        radioEven = findViewById(R.id.radioEven)
        radioSquare = findViewById(R.id.radioSquare)
        radioFibonacci = findViewById(R.id.radioFibonacci)
    }

    private fun setupListeners() {
        editTextNumber.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}

            override fun afterTextChanged(s: Editable?) {
                updateNumberList()
            }
        })

        // Setup individual radio button listeners to ensure only one is selected
        val radioButtons = listOf(radioOdd, radioPrime, radioPerfect, radioEven, radioSquare, radioFibonacci)
        
        for (radioButton in radioButtons) {
            radioButton.setOnClickListener {
                // Uncheck all other radio buttons
                for (rb in radioButtons) {
                    if (rb != radioButton) {
                        rb.isChecked = false
                    }
                }
                updateNumberList()
            }
        }
    }

    private fun updateNumberList() {
        linearLayoutNumberList.removeAllViews()

        val inputText = editTextNumber.text.toString()
        if (inputText.isEmpty()) {
            showEmptyMessage()
            return
        }

        try {
            val limit = inputText.toInt()
            if (limit <= 0) {
                showEmptyMessage()
                return
            }

            // Check which radio button is selected manually
            val numbers = when {
                radioOdd.isChecked -> getOddNumbers(limit)
                radioPrime.isChecked -> getPrimeNumbers(limit)
                radioPerfect.isChecked -> getPerfectNumbers(limit)
                radioEven.isChecked -> getEvenNumbers(limit)
                radioSquare.isChecked -> getSquareNumbers(limit)
                radioFibonacci.isChecked -> getFibonacciNumbers(limit)
                else -> emptyList()
            }

            if (numbers.isEmpty()) {
                showEmptyMessage()
            } else {
                hideEmptyMessage()
                displayNumbers(numbers)
            }
        } catch (e: NumberFormatException) {
            showEmptyMessage()
        }
    }

    private fun displayNumbers(numbers: List<Int>) {
        for (number in numbers) {
            val textView = TextView(this).apply {
                text = number.toString()
                textSize = 18f
                setTextColor(resources.getColor(android.R.color.black, null))
                setPadding(16, 16, 16, 16)
                gravity = Gravity.START
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                )
            }
            linearLayoutNumberList.addView(textView)

            // Add separator
            if (number != numbers.last()) {
                val separator = android.view.View(this).apply {
                    layoutParams = LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        1
                    )
                    setBackgroundColor(resources.getColor(android.R.color.darker_gray, null))
                }
                linearLayoutNumberList.addView(separator)
            }
        }
    }

    private fun showEmptyMessage() {
        textViewEmpty.visibility = android.view.View.VISIBLE
        scrollViewNumberList.visibility = android.view.View.GONE
    }

    private fun hideEmptyMessage() {
        textViewEmpty.visibility = android.view.View.GONE
        scrollViewNumberList.visibility = android.view.View.VISIBLE
    }

    // Number type checking functions
    private fun getOddNumbers(limit: Int): List<Int> {
        return (1 until limit).filter { it % 2 != 0 }
    }

    private fun getEvenNumbers(limit: Int): List<Int> {
        return (2 until limit).filter { it % 2 == 0 }
    }

    private fun getPrimeNumbers(limit: Int): List<Int> {
        return (2 until limit).filter { isPrime(it) }
    }

    private fun isPrime(n: Int): Boolean {
        if (n < 2) return false
        if (n == 2) return true
        if (n % 2 == 0) return false

        val sqrtN = sqrt(n.toDouble()).toInt()
        for (i in 3..sqrtN step 2) {
            if (n % i == 0) return false
        }
        return true
    }

    private fun getPerfectNumbers(limit: Int): List<Int> {
        return (1 until limit).filter { isPerfect(it) }
    }

    private fun isPerfect(n: Int): Boolean {
        if (n < 2) return false
        var sum = 1
        val sqrtN = sqrt(n.toDouble()).toInt()

        for (i in 2..sqrtN) {
            if (n % i == 0) {
                sum += i
                if (i != n / i) {
                    sum += n / i
                }
            }
        }
        return sum == n
    }

    private fun getSquareNumbers(limit: Int): List<Int> {
        val numbers = mutableListOf<Int>()
        var i = 1
        while (i * i < limit) {
            numbers.add(i * i)
            i++
        }
        return numbers
    }

    private fun getFibonacciNumbers(limit: Int): List<Int> {
        val numbers = mutableListOf<Int>()
        var a = 1
        var b = 1

        while (a < limit) {
            numbers.add(a)
            val temp = a + b
            a = b
            b = temp
        }

        return numbers
    }
}

