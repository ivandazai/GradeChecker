package com.example.gradechecker

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class MainActivity : AppCompatActivity() {

    private lateinit var etMark: EditText
    private lateinit var tvGrade: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etMark = findViewById(R.id.etMark)
        tvGrade = findViewById(R.id.tvGrade)

        val btnCheck = findViewById<Button>(R.id.btnCheck)
        val btnClear = findViewById<Button>(R.id.btnClear)

        Log.d(TAG, "Main onCreate")

        btnCheck.setOnClickListener {
            val text = etMark.text.toString()

            if (text.isEmpty()) {
                etMark.error = "Enter a mark"
                return@setOnClickListener
            }

            val mark = text.toInt()
            Log.d(TAG, "mark = $mark")

            val wait: AlertDialog = MaterialAlertDialogBuilder(this)
                .setView(R.layout.dialog_wait)
                .setCancelable(false)
                .show()

            Handler(Looper.getMainLooper()).postDelayed({
                wait.dismiss()
                tvGrade.text = "Grade: ${toGrade(mark)}"
            }, 1500)
        }

        btnClear.setOnClickListener {
            MaterialAlertDialogBuilder(this)
                .setTitle("Clear the mark?")
                .setMessage("The box will be emptied.")
                .setPositiveButton("Clear") { _, _ ->
                    etMark.setText("")
                    tvGrade.text = ""
                }
                .setNegativeButton("Cancel", null)
                .show()
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "Main onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "Main onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "Main onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "Main onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "Main onDestroy")
    }

    private fun toGrade(mark: Int): String {
        return when {
            mark >= 80 -> "A"
            mark >= 65 -> "B"
            mark >= 50 -> "C"
            mark >= 40 -> "D"
            else -> "F (fail)"
        }
    }

    companion object {
        private const val TAG = "GradeChecker"
    }
}