package com.example.mvvm.ui.bill

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mvvm.data.model.Bill
import com.example.mvvm.data.repository.BillRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlin.coroutines.cancellation.CancellationException

class BillViewModel  : ViewModel() {

    private val repository = BillRepository()

    private val _bill = MutableStateFlow<Bill?>(null)
    val bill: StateFlow<Bill?> = _bill.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    fun fetchBill() {

        viewModelScope.launch {

            _isLoading.value = true
            _error.value = null

            try {
                _bill.value = repository.getElectricityBill()

            } catch (e: CancellationException) {
                throw e

            } catch (e: Exception) {
                _error.value = e.message ?: "Something went wrong"

            } finally {
                _isLoading.value = false
            }
        }
    }
}