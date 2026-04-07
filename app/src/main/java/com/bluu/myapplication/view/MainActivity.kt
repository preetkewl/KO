package com.bluu.myapplication.view

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.bluu.myapplication.R
import com.bluu.myapplication.databinding.ActivityMainBinding
import com.bluu.myapplication.viewmodel.ListViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: ListViewModel by viewModels()
    private val countryListAdapter: CountryListAdapter = CountryListAdapter(arrayListOf())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.rvCountryList.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = countryListAdapter
        }

        observeViewModel()
        viewModel.refresh()


    }

    private fun observeViewModel() {

        viewModel.countryList.observe(this) { countries ->
            countryListAdapter.updateData(countries)
        }

        viewModel.loading.observe(this) { loading ->
            binding.loading.visibility = if (loading) View.VISIBLE else View.GONE
            print("Kanwar $loading")

        }

        viewModel.countryLoadError.observe(this) { error ->
             binding.tvError.visibility =if (error) View.VISIBLE else View.GONE
            print("Kanwar $error")
        }

    }
}
