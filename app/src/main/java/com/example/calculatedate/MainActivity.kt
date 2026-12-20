package com.example.calculatedate

import android.app.DatePickerDialog
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.*
import java.util.concurrent.TimeUnit

class MainActivity : AppCompatActivity() {

    private lateinit var etStartDate: EditText
    private lateinit var etEndDate: EditText
    private lateinit var tvDaysDifference: TextView
    private lateinit var tvWeeksDifference: TextView
    private lateinit var tvMonthsDifference: TextView
    private lateinit var tvYearsDifference: TextView
    private lateinit var btnCalculate: Button
    private val calendar = Calendar.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etStartDate = findViewById(R.id.et_start_date)
        etEndDate = findViewById(R.id.et_end_date)
        tvDaysDifference = findViewById(R.id.tv_days_difference)
        tvWeeksDifference = findViewById(R.id.tv_weeks_difference)
        tvMonthsDifference = findViewById(R.id.tv_months_difference)
        tvYearsDifference = findViewById(R.id.tv_years_difference)
        btnCalculate = findViewById(R.id.btn_calculate)

        etStartDate.setOnClickListener { showDatePicker(etStartDate) }
        etEndDate.setOnClickListener { showDatePicker(etEndDate) }

        btnCalculate.setOnClickListener { calculateDateDifferences() }
    }

    private fun showDatePicker(editText: EditText) {
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)

        val datePickerDialog = DatePickerDialog(this, { _, year, monthOfYear, dayOfMonth ->
            calendar.set(year, monthOfYear, dayOfMonth)
            val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
            editText.setText(sdf.format(calendar.time))
        }, year, month, day)

        datePickerDialog.show()
    }

    private fun calculateDateDifferences() {
        val startDateStr = etStartDate.text.toString()
        val endDateStr = etEndDate.text.toString()

        if (startDateStr.isEmpty() || endDateStr.isEmpty()) {
            Toast.makeText(this, "Harap isi kedua tanggal", Toast.LENGTH_SHORT).show()
            return
        }

        val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())

        try {
            val startDate = sdf.parse(startDateStr)
            val endDate = sdf.parse(endDateStr)

            if (startDate != null && endDate != null) {
                val differenceInMillis = endDate.time - startDate.time
                val daysDifference = TimeUnit.MILLISECONDS.toDays(differenceInMillis)
                val weeksDifference = daysDifference / 7
                val monthsDifference = daysDifference / 30
                val yearsDifference = daysDifference / 365

                tvDaysDifference.text = "Jumlah Hari: $daysDifference"
                tvWeeksDifference.text = "Jumlah Minggu: $weeksDifference"
                tvMonthsDifference.text = "Jumlah Bulan: $monthsDifference"
                tvYearsDifference.text = "Jumlah Tahun: $yearsDifference"

                tvDaysDifference.visibility = View.VISIBLE
                tvWeeksDifference.visibility = View.VISIBLE
                tvMonthsDifference.visibility = View.VISIBLE
                tvYearsDifference.visibility = View.VISIBLE
            }
        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(this, "Format tanggal salah", Toast.LENGTH_SHORT).show()
        }
    }
}
