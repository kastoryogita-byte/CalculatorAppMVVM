package com.example.mymvvm.view

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.mymvvm.databinding.ActivityMainBinding
import com.example.mymvvm.viewmodel.CalculatorViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var calculatorViewModel: CalculatorViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        calculatorViewModel = ViewModelProvider(this)[CalculatorViewModel::class.java]
        binding.calculateButton.setOnClickListener {
            val num1 = binding.editTextNum1.text.toString().toInt()
            val num2 = binding.editTextNum2.text.toString().toInt()
            val result = calculatorViewModel.calculateSum(num1, num2)

            binding.resultTextView.text = "${result.sum}"
        }
    }
}
