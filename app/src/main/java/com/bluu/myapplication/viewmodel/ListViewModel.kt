package com.bluu.myapplication.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.bluu.myapplication.model.Country

class ListViewModel : ViewModel() {

    val countryList = MutableLiveData<List<Country>>()
    val loading = MutableLiveData<Boolean>()
    val countryLoadError = MutableLiveData<Boolean>()

    fun refresh() {
        fetchData();
    }

    private fun fetchData() {
        loading.value = true;

        val mockData = listOf<Country>(
            Country("Country A"),
            Country("Country B"),
            Country("Country C"),
            Country("Country D"),
            Country("Country E"),
            Country("Country F"),
            Country("Country G"),
            Country("Country H"),
            Country("Country I"),
            Country("Country J"),
            Country("Country K"),
            Country("Country L"),
            Country("Country M"),
            Country("Country N"),
        )

        countryList.value = mockData
        countryLoadError.value = false
        loading.value = false;

    }

}