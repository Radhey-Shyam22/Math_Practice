package com.radiumix.mathpractice

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    lateinit var addition : Button
    lateinit var subtraction : Button
    lateinit var multi: Button

    lateinit var division: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        addition = findViewById(R.id.buttonAdd)
        subtraction = findViewById(R.id.buttonSub)
        multi = findViewById(R.id.buttonMulti)
        division = findViewById(R.id.buttonDivide)

        addition.setOnClickListener {

            val intent = Intent(this@MainActivity, GameActivity::class.java)
            startActivity(intent)

        }

        subtraction.setOnClickListener {
            val subIntent = Intent(this@MainActivity, SubtractionActivity::class.java)
            startActivity(subIntent)
        }

        multi.setOnClickListener {
            val multiIntent = Intent(this@MainActivity, MultiplicationActivity::class.java)
            startActivity(multiIntent)
        }

        division.setOnClickListener {
            val divIntent = Intent(this@MainActivity, DivisionActivity::class.java)
            startActivity(divIntent)
        }


    }
}