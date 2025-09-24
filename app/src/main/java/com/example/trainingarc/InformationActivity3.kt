package com.example.trainingarc

import android.os.Bundle
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class InformationActivity3 : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_information3)

        val imagePiece = findViewById<LinearLayout>(R.id.imagePiece)
        val imageResource = arrayOf(
            R.drawable.one_piece,
            R.drawable.one_piece1,
            R.drawable.one_piece2
        )

        for (resourceId in imageResource) {
            val imageView = ImageView(this)
            imageView.setImageResource(resourceId)

            imageView.scaleType = ImageView.ScaleType.FIT_CENTER

            val layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
            layoutParams.setMargins(0, 0, 0, 0)
            imageView.layoutParams = layoutParams

            imageView.setPadding(0, 0, 0, 0)

            imagePiece.addView(imageView)

        }
    }
}

