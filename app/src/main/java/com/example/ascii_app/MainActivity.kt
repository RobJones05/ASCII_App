package com.example.ascii_app

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.TextView
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        //declare variables
        val textview = findViewById<TextView>(R.id.artTxt)
        var asciiArt = ""
        var i = 1
        val rows = 7

        //while loop to create pattern
        while ( i <= rows){
            var j = 1
            while (j <= i){
                asciiArt +="*"
                j++
            }
            asciiArt += "\n"
            i++
        }

        //display the art
        textview.text = asciiArt

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}