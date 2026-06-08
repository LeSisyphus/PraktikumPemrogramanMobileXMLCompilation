package com.example.pemrogramanmobilemodul1xml

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.example.pemrogramanmobilemodul1xml.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    fun getDiceImage(number : Int): Int{
        return when(number) {
            1 -> R.drawable.dice_1
            2 -> R.drawable.dice_2
            3 -> R.drawable.dice_3
            4 -> R.drawable.dice_4
            5 -> R.drawable.dice_5
            else -> R.drawable.dice_6
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnRoll.setOnClickListener{
          val firstDiceNumber = (1..6).random()
          val secondDiceNumber = (1..6).random()

            val firstDiceImage = getDiceImage(firstDiceNumber)
            val secondDiceImage = getDiceImage(secondDiceNumber)

            binding.firstDice.setImageResource(firstDiceImage)
            binding.secondDice.setImageResource(secondDiceImage)

            when{
                firstDiceNumber == secondDiceNumber -> binding.tvDice.text = "Selamat, anda dapat dadu double!"
                else -> binding.tvDice.text = "Anda belum beruntung!"
            }
            binding.tvDice.visibility = View.VISIBLE
        }
    }
}