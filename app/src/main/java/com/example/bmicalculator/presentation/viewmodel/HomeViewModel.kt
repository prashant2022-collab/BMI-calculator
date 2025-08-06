package com.example.bmicalculator.presentation.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class HomeViewModel : ViewModel() {

    //uistate
    private val _height = MutableLiveData(0f)
    val height: LiveData<Float> = _height

    private val _weight = MutableLiveData(0)
    val weight: LiveData<Int> = _weight

    private val _age = MutableLiveData(0)
    val age: LiveData<Int> = _age

    private val _selectedGender = MutableLiveData<Gender?>(null)
    val selectedGender: LiveData<Gender?> = _selectedGender

    fun setHeight(value: Float) {
        _height.value = value
    }

    fun incrementWeight() {
        _weight.value = (_weight.value ?: 0) + 1
    }

    fun decrementWeight() {
        _weight.value = (_weight.value ?: 0) - 1
    }

    fun incrementAge() {
        _age.value = (_age.value ?: 0) + 1
    }

    fun decrementAge() {
        _age.value = (_age.value ?: 0) - 1
    }

    fun selectGender(gender: Gender) {
        _selectedGender.value = gender
    }
}

enum class Gender {
    MALE, FEMALE
}