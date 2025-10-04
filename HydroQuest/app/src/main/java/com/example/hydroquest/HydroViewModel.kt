package com.example.hydroquest

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class HydroViewModel : ViewModel() {
    private val _isLoggedIn = MutableLiveData(false)
    val isLoggedIn: LiveData<Boolean> get() = _isLoggedIn

    private val _waterIntake = MutableLiveData(1200)
    val waterIntake: LiveData<Int> get() = _waterIntake

    private val _dailyGoal = MutableLiveData(2000)
    val dailyGoal: LiveData<Int> get() = _dailyGoal

    fun setLoggedIn(isLoggedIn: Boolean) {
        _isLoggedIn.value = isLoggedIn
    }

    fun addWater(amount: Int) {
        _waterIntake.value = (_waterIntake.value ?: 0) + amount
    }

    fun setDailyGoal(goal: Int) {
        _dailyGoal.value = goal
    }
}