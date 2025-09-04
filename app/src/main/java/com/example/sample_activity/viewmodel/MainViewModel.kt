package com.example.sample_activity.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.sample_activity.dataclasses.RandomUserResponse
import com.example.sample_activity.dataclasses.Result
import com.example.sample_activity.network.RetrofitClient
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MainViewModel: ViewModel() {
    val retrofit = RetrofitClient().apiService()

    private val _allUserSharedFlow: MutableStateFlow<List<Result>?> = MutableStateFlow(value = null)
    val allUserSharedFlow = _allUserSharedFlow.asStateFlow()


    fun getAllUsers(users: Int) {
         viewModelScope.launch {
             try {
                 val response = retrofit.getUsers(users)
                 _allUserSharedFlow.emit(response.results)
             } catch (e: Exception) {
                 Log.e("Viewmodel", "getAllUsers error: ${e.message}")
             }
         }
    }
}