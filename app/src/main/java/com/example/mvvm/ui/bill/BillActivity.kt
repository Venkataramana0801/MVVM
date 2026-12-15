package com.example.mvvm.ui.bill

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.mvvm.R
import kotlinx.coroutines.launch

class BillActivity : AppCompatActivity() {

    private val viewModel: BillViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_bill)

        observeBill()

        viewModel.fetchBill()

    }


    private fun observeBill() {

        lifecycleScope.launch {

            repeatOnLifecycle(Lifecycle.State.STARTED) {

                launch {
                    viewModel.bill.collect { bill ->

                        if (bill != null) {
                            Log.i(
                                TAG,
                                "Bill Type: ${bill.billType}"
                            )

                            Log.i(
                                TAG,
                                "Customer: ${bill.customerName}"
                            )

                            Log.i(
                                TAG,
                                "Amount: ${bill.amount}"
                            )
                        }
                    }
                }

                launch {
                    viewModel.isLoading.collect { loading ->
                        Log.i(TAG, "Loading: $loading")
                    }
                }

                launch {
                    viewModel.error.collect { error ->
                        if (error != null) {
                            Log.e(TAG, "Error: $error")
                        }
                    }
                }
            }
        }
    }

    companion object {
        private const val TAG = "BillActivity"
    }
}