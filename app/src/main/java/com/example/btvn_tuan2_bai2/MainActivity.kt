package com.example.btvn_tuan2_bai2
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // lateinit giúp tránh gán Null ngay từ đầu
    lateinit var edtNumber1: EditText
    lateinit var edtNumber2: EditText
    lateinit var txtResult: TextView
    lateinit var btnAdd: Button
    lateinit var btnSub: Button
    lateinit var btnMul: Button
    lateinit var btnDiv: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Ánh xạ View
        edtNumber1 = findViewById(R.id.edtNumber1)
        edtNumber2 = findViewById(R.id.edtNumber2)
        txtResult = findViewById(R.id.txtResult)
        btnAdd = findViewById(R.id.btnAdd)
        btnSub = findViewById(R.id.btnSub)
        btnMul = findViewById(R.id.btnMul)
        btnDiv = findViewById(R.id.btnDiv)

        // Gán sự kiện
        btnAdd.setOnClickListener { xuLyPhepTinh("+") }
        btnSub.setOnClickListener { xuLyPhepTinh("-") }
        btnMul.setOnClickListener { xuLyPhepTinh("*") }
        btnDiv.setOnClickListener { xuLyPhepTinh("/") }
    }

    private fun xuLyPhepTinh(phepTinh: String) {
        val str1 = edtNumber1.text.toString()
        val str2 = edtNumber2.text.toString()

        if (str1.isEmpty() || str2.isEmpty()) {
            txtResult.text = "Vui lòng nhập đủ 2 số"
            return
        }

        val num1 = str1.toDouble()
        val num2 = str2.toDouble()
        var ketQua = 0.0

        when (phepTinh) {
            "+" -> ketQua = num1 + num2
            "-" -> ketQua = num1 - num2
            "*" -> ketQua = num1 * num2
            "/" -> {
                if (num2 == 0.0) {
                    txtResult.text = "Không thể chia cho 0"
                    return
                }
                ketQua = num1 / num2
            }
        }

        txtResult.text = "Kết quả: $ketQua"
    }
}