package com.example.myapplication2

import android.graphics.Color
import android.graphics.drawable.Drawable
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import android.widget.Toast
import com.example.myapplication2.databinding.ActivityMainBinding
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class MainActivity : AppCompatActivity() {

    // Sử dụng View Binding để tương tác với các thành phần giao diện
    private lateinit var binding: ActivityMainBinding

    // Dùng để lưu lại màu nền mặc định của các View
    private val defaultBackgrounds: MutableMap<View, Drawable?> = mutableMapOf()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Lưu lại background mặc định của các View cần kiểm tra ngay khi ứng dụng khởi động
        saveDefaultBackgrounds()

        // Thiết lập các trình lắng nghe sự kiện (click, chọn ngày...)
        setupListeners()
    }

    /**
     * Hàm này lưu lại background gốc của các View để có thể khôi phục lại sau khi báo lỗi.
     */
    private fun saveDefaultBackgrounds() {
        defaultBackgrounds[binding.etFirstName] = binding.etFirstName.background
        defaultBackgrounds[binding.etLastName] = binding.etLastName.background
        defaultBackgrounds[binding.rgGender] = binding.rgGender.background
        defaultBackgrounds[binding.etBirthday] = binding.etBirthday.background
        defaultBackgrounds[binding.etAddress] = binding.etAddress.background
        defaultBackgrounds[binding.etEmail] = binding.etEmail.background
        defaultBackgrounds[binding.cbTerms] = binding.cbTerms.background
    }

    /**
     * Thiết lập tất cả các trình lắng nghe sự kiện cho các nút và view.
     */
    private fun setupListeners() {
        // 1. Xử lý sự kiện nhấn nút "Select" để ẩn/hiện CalendarView
        binding.btnSelectDate.setOnClickListener {
            if (binding.calendarView.visibility == View.GONE) {
                binding.calendarView.visibility = View.VISIBLE
            } else {
                binding.calendarView.visibility = View.GONE
            }
        }

        // 2. Lắng nghe sự kiện khi người dùng chọn một ngày trên CalendarView
        binding.calendarView.setOnDateChangeListener { view, year, month, dayOfMonth ->
            val calendar = Calendar.getInstance()
            calendar.set(year, month, dayOfMonth)

            val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
            val selectedDate = dateFormat.format(calendar.time)

            binding.etBirthday.setText(selectedDate)
            binding.calendarView.visibility = View.GONE // Tự động ẩn lịch sau khi chọn
        }

        // 3. Xử lý sự kiện nhấn nút "Register"
        binding.btnRegister.setOnClickListener {
            if (validateInputs()) {
                Toast.makeText(this, "Registration Successful!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Please fill all required fields.", Toast.LENGTH_SHORT).show()
            }
        }
    }

    /**
     * Kiểm tra tất cả các trường nhập liệu.
     * @return Trả về true nếu tất cả thông tin hợp lệ, ngược lại trả về false.
     */
    private fun validateInputs(): Boolean {
        var isValid = true

        // Khôi phục lại màu nền mặc định trước mỗi lần kiểm tra
        resetBackgrounds()

        // Kiểm tra First Name
        if (binding.etFirstName.text.isBlank()) {
            binding.etFirstName.setBackgroundColor(Color.RED)
            isValid = false
        }

        // Kiểm tra Last Name
        if (binding.etLastName.text.isBlank()) {
              binding.etLastName.setBackgroundColor(Color.RED)
            isValid = false
        }

        // Kiểm tra Gender
        if (binding.rgGender.checkedRadioButtonId == -1) {
            binding.rgGender.setBackgroundColor(Color.parseColor("#FFCDD2")) // Màu đỏ nhạt
            isValid = false
        }

        // Kiểm tra Birthday
        if (binding.etBirthday.text.isBlank()) {
            binding.etBirthday.setBackgroundColor(Color.RED)
            isValid = false
        }

        // Kiểm tra Address
        if (binding.etAddress.text.isBlank()) {
            binding.etAddress.setBackgroundColor(Color.RED)
            isValid = false
        }

        // Kiểm tra Email
        if (binding.etEmail.text.isBlank()) {
            binding.etEmail.setBackgroundColor(Color.RED)
            isValid = false
        }

        // Kiểm tra Terms of Use
        if (!binding.cbTerms.isChecked) {
            binding.cbTerms.setBackgroundColor(Color.parseColor("#FFCDD2")) // Màu đỏ nhạt
            isValid = false
        }

        return isValid
    }

    /**
     * Khôi phục lại màu nền mặc định cho tất cả các View đã được lưu.
     */
    private fun resetBackgrounds() {
        for ((view, background) in defaultBackgrounds) {
            view.background = background
        }
    }
}