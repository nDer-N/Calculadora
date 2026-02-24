package com.example.calculadora

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btnAC = findViewById<Button>(R.id.AC)
        val btnNEG = findViewById<Button>(R.id.NEG)
        val btnDIV = findViewById<Button>(R.id.DIV)
        val btnMUL = findViewById<Button>(R.id.MUL)
        val btn7 = findViewById<Button>(R.id.seven)
        val btn8 = findViewById<Button>(R.id.eight)
        val btn9 = findViewById<Button>(R.id.nine)
        val btnMIN = findViewById<Button>(R.id.MIN)
        val btn4 = findViewById<Button>(R.id.faw)
        val btn5 = findViewById<Button>(R.id.five)
        val btn6 = findViewById<Button>(R.id.six)
        val btnADD = findViewById<Button>(R.id.ADD)
        val btn1 = findViewById<Button>(R.id.one)
        val btn2 = findViewById<Button>(R.id.two)
        val btn3 = findViewById<Button>(R.id.three)
        val btnEQ = findViewById<Button>(R.id.EQ)
        val btn0 = findViewById<Button>(R.id.zero)
        val pantalla = findViewById<TextView>(R.id.pantalla)

        btn1.setOnClickListener {
            pantalla.text=pantalla.text.toString()+"1"
        }

        btn2.setOnClickListener {
            pantalla.text=pantalla.text.toString()+"2"
        }

        btn3.setOnClickListener {
            pantalla.text=pantalla.text.toString()+"3"
        }

        btn4.setOnClickListener {
            pantalla.text=pantalla.text.toString()+"4"
        }
        btn5.setOnClickListener {
            pantalla.text=pantalla.text.toString()+"5"
        }

        btn6.setOnClickListener {
            pantalla.text=pantalla.text.toString()+"6"
        }

        btn7.setOnClickListener {
            pantalla.text=pantalla.text.toString()+"7"
        }

        btn8.setOnClickListener {
            pantalla.text=pantalla.text.toString()+"8"
        }

        btn9.setOnClickListener {
            pantalla.text=pantalla.text.toString()+"9"
        }

        btn0.setOnClickListener {
            pantalla.text=pantalla.text.toString()+"0"
        }

        btnADD.setOnClickListener {
            pantalla.text=pantalla.text.toString()+"+"
        }

        btnMIN.setOnClickListener {
            pantalla.text=pantalla.text.toString()+"-"
        }

        btnDIV.setOnClickListener {
            pantalla.text=pantalla.text.toString()+"/"
        }

        btnMUL.setOnClickListener {
            pantalla.text=pantalla.text.toString()+"*"
        }

        btnNEG.setOnClickListener {
            pantalla.text=pantalla.text.toString()+"-"
        }

        btnAC.setOnClickListener {
            pantalla.text=""
        }

        btnEQ.setOnClickListener {

            try {
                var operate = pantalla.text.toString()
                val numbers = mutableListOf<Double>()
                val operadores = mutableListOf<Char>()

                var numeroActual = ""

                for (i in operate.indices) {
                    val c = operate[i]

                    if (c.isDigit() || c == '.') {
                        numeroActual += c
                    }
                    else if (c == '+' || c == '-' || c == '*' || c == '/') {

                        // Si es un negativo y está al inicio o después de otro operador
                        if (c == '-' && (i == 0 || operate[i - 1] in "+-*/")) {
                            numeroActual += c
                        } else {
                            numbers.add(numeroActual.toDouble())
                            numeroActual = ""
                            operadores.add(c)
                        }
                    }
                }
                if (numeroActual.isNotEmpty()) {
                    numbers.add(numeroActual.toDouble())
                }
                var resultado = numbers[0]
                for (i in operadores.indices) {

                    val nextNum = numbers[i + 1].toDouble()

                   /* when (operadores[i]) {
                        '+' -> resultado += siguienteNumero
                        '-' -> resultado -= siguienteNumero
                        '*' -> resultado *= siguienteNumero
                        '/' -> resultado /= siguienteNumero
                    }*/

                    if (operadores[i]!=null){
                        if (operadores[i]=='+'){
                            resultado += nextNum
                        } else if(operadores[i]=='-'){
                            resultado -= nextNum
                        } else if(operadores[i]=='*'){
                            resultado *= nextNum
                        } else if(operadores[i]=='/'){
                            resultado /= nextNum
                        }
                    }
                }


                pantalla.text = resultado.toString()

            } catch (e: Exception) {
                pantalla.text = "Error"
            }
        }




    }







}