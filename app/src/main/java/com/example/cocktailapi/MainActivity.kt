package com.example.cocktailapi

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.cocktailapi.states.DrinksResult
import com.example.ui.adapter.CocktailAdapter
import com.example.ui.databinding.ActivityMainBinding
import com.example.ui.viewModel.CocktailViewModel
import com.google.android.material.progressindicator.CircularProgressIndicator
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private lateinit var binding : ActivityMainBinding
    private lateinit var viewModel : CocktailViewModel
    private lateinit var adapter : CocktailAdapter


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupViewModel()
//        observeData()

        binding.submitButton.setOnClickListener {
            viewModel.fetchCocktails(binding.editText.text.toString())
            binding.editText.text.clear()
        }


//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
//            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
//            insets
//        }
    }



    private fun setupViewModel() {
        viewModel = ViewModelProvider(this)[CocktailViewModel::class.java]
    }

    private fun setupRecyclerView() {
        binding.cocktailRecyclerView.layoutManager = LinearLayoutManager(this@MainActivity)
    }
}