package com.example.icetask1

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Declaring screen control variables

        val edtNum = findViewById<EditText>(R.id.edtNum)
        val txtDisplay = findViewById<TextView>(R.id.txtDisplay)
        val btnCompute = findViewById<Button>(R.id.btnCompute)
        val btnClear = findViewById<Button>(R.id.btnClear)


        btnCompute.setOnClickListener()
        {

            val eggs = edtNum.text.toString().toIntOrNull()
                if (eggs !=null) {
                    val dozens = eggs / 12
                    val looseEggs = eggs % 12
                    val total = dozens * 16 + looseEggs * 1.5


                    txtDisplay.text = "Your order $eggs eggs. That's $dozens dozen at R16 per dozen and $looseEggs loose eggs at R1.50 each for a total of R$total."
                }

                else {
                    txtDisplay.text = "Please enter a valid number."
                }

        }

        btnClear.setOnClickListener()
        {

            edtNum.text.clear()
            txtDisplay.text = ""

        }




        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}