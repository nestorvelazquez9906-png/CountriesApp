package com.example.countriesapp

data class Country(
    val name: Name,
    val capital: List<String>?,
    val flags: Flags,
    val population: Long,
    val region: String
)

data class Name(val common: String)
data class Flags(val png: String)