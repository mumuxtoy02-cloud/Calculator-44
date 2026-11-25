package com.example.calculator_44

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var display: TextView//แสดงผลลัพธ์ตัวแรก
    private var current = ""//ค่าที่กำลังพิมพ์อยู่
    private var operator = "" //เครื่องหมายที่เลือก
    private var firstNumber = 0.0 //ตัวแรกของงเลข
    private var secondNumber = 0.0 //ตัวเลขสอง
    private var result = 0.0 //เก็บผลลัพธ์ในการคำนวณ
    private var isNewOperation = true// ใช้รีเซ็ตหน้าจอ เมื่อรเิ่มการคำนวณ

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //เชื่อม textView เข้ากับ layout
        display = findViewById(R.id.textDisplay)
        val numberButton = listOf(
            R.id.btnNum0,
            R.id.btnNum1,
            R.id.btnNum2,
            R.id.btnNum3,
            R.id.btnNum4,
            R.id.btnNum5,
            R.id.btnNum6,
            R.id.btnNum7,
            R.id.btnNum8,
            R.id.btnNum9,
        )
        //กำหนด event
        for (id in numberButton) {
            findViewById<Button>(id).setOnClickListener {
                numberClicked((it as Button).text.toString())
            }
        }
        //เชื่อมโยงแุ่ม
        findViewById<Button>(R.id.btnPl).setOnClickListener { operatorClicked("+") }
        findViewById<Button>(R.id.btnDl).setOnClickListener { operatorClicked("-") }
        findViewById<Button>(R.id.btnMulti).setOnClickListener { operatorClicked("*") }
        findViewById<Button>(R.id.btnDiv).setOnClickListener { operatorClicked("/") }
        findViewById<Button>(R.id.btnMod).setOnClickListener { operatorClicked("%") }


        //เชื่อมโยงปุ่ม
        findViewById<Button>(R.id.btnEq).setOnClickListener { calculateResult() }
        findViewById<Button>(R.id.btnAC).setOnClickListener { clearAll() }
        findViewById<Button>(R.id.btnDel).setOnClickListener { backspace() }
        findViewById<Button>(R.id.btnDot).setOnClickListener { addDot() }
        findViewById<Button>(R.id.btnMp).setOnClickListener { toggleSign() }
    }

    //เมื่อกดปุ่มตัวเลข
    private fun numberClicked(value: String) {
        if (isNewOperation) {
            display.text = ""
            isNewOperation = false
        }
        current += value
        display.text = current
    }

    private fun operatorClicked(op: String) {
        if (current.isNotEmpty()) {
            firstNumber = current.toDouble()
            operator = op
            current = ""
        }
    }

    private fun calculateResult() {
        if (current.isNotEmpty()) {
            secondNumber = current.toDouble()
            result = when (operator) {
                "+" -> firstNumber + secondNumber
                "-" -> firstNumber - secondNumber
                "*" -> firstNumber * secondNumber
                "/" -> if (secondNumber != 0.0) firstNumber / secondNumber else Double.NaN
                "%" -> if (secondNumber != 0.0) firstNumber % secondNumber else Double.NaN
                else -> 0.0
            }
            display.text = if (result.isNaN()) "Cannot divied by zero" else result.toString()
            current = result.toString()
            isNewOperation = true
        }
    }

    private fun clearAll() {
        current = ""
        operator = ""
        firstNumber = 0.0
        secondNumber = 0.0
        result = 0.0
        display.text = "0"
        isNewOperation = true
    }

    //ฟังก์ชั่นเพิ่ม dot
    private fun addDot() {
        if (!current.contains(".")) {
            if (current.isEmpty()) current = "0" //ถ้ายังไม่มีเลข ให้ขึ้นด้วย 0
            current += "."
            display.text = current
        }

    }
    private fun toggleSign(){
        if (current.isNotEmpty() && current != "0"){
            current = if (current.startsWith("-")){
                current.substring(1)
            }else{
                "-$current"
            }
            display.text = current
        }
    }
    private fun backspace(){
        if (current.isNotEmpty()){

            if (current.isNotEmpty()){
                current = current.dropLast(1)

                if (current == "-"|| current.isEmpty()){
                    current = ""
                    display.text ="0"
                }else{
                    display.text = current
                }
            }
        }
    }
}
