package com.example.pemrogramanmobilemodul2xml

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.addTextChangedListener
import com.example.pemrogramanmobilemodul2xml.databinding.ActivityMainBinding
import kotlin.math.ceil

class MainActivity : AppCompatActivity() {
    private lateinit var binding : ActivityMainBinding

    private fun calculateTip(){
        val billAmount = binding.etBill.text.toString().toDoubleOrNull() ?: 0.00
        val tipPercentage = (binding.ddTip.text.toString().replace("%", "").toDoubleOrNull() ?: 0.0) / 100
        var totalBill = billAmount * tipPercentage
        val switchRound = binding.swRound.isChecked
        if (switchRound) totalBill = ceil(totalBill)
        if (billAmount != 0.00) binding.tvTotal.text = "Tip Amount: $" + "%.2f".format(totalBill) else binding.tvTotal.text = "Tip Amount: $0.00"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val tipOptions = resources.getStringArray(R.array.tip)
        val adapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, tipOptions)
        binding.ddTip.setAdapter(adapter)

        binding.etBill.addTextChangedListener{
            calculateTip()
        }


        binding.ddTip.setOnItemClickListener(){_,_,position: Int,_ ->
            calculateTip()
        }

        binding.swRound.setOnCheckedChangeListener { _, _ -> calculateTip() }

    }
}