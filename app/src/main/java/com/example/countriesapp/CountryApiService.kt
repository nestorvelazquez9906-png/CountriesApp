package com.example.countriesapp

import retrofit2.Call
import retrofit2.http.GET

interface CountryApiService {
    @GET("Countries/countries")
    fun getAllCountries(): Call<List<Country>>
}