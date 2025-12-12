package com.radiumix.mathpractice

import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.Locale
import kotlin.random.Random
import java.math.RoundingMode
import java.text.DecimalFormat

class DivisionActivity : AppCompatActivity() {

    lateinit var divTextScore: TextView
    lateinit var divTextLife: TextView
    lateinit var divTextTime: TextView

    lateinit var divTextQuestion: TextView
    lateinit var divEditTextAnswer: EditText

    lateinit var divButtonOk: Button
    lateinit var divButtonNext: Button

    var divCorrectAnswer = 0
    var divUserScore = 0
    var divUserLife = 3

    lateinit var divTimer: CountDownTimer //timer object creation for counting down timer
    private val divStartTimerInMills: Long = 60000
    var divTimeLeftInMills: Long = divStartTimerInMills

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_division)

        divTextScore = findViewById(R.id.divTextViewScore)
        divTextLife = findViewById(R.id.divTextViewLife)
        divTextTime = findViewById(R.id.divTextViewTime)

        divTextQuestion = findViewById(R.id.divTextViewQuestion)
        divEditTextAnswer = findViewById(R.id.divEditTextAnswer)

        divButtonOk = findViewById(R.id.divButtonOk)
        divButtonNext = findViewById(R.id.divButtonNext)

        divisionQues()

        divButtonOk.setOnClickListener {

            val divInput = divEditTextAnswer.text.toString()

            if (divInput == "") {
                Toast.makeText(
                    applicationContext,
                    "Please Write an Answer OR Click the NEXT Button",
                    Toast.LENGTH_LONG
                ).show()
            } else {
                divPauseTimer()
                val userAnswer = divInput.toInt()
                if (userAnswer == divCorrectAnswer) {
                    divUserScore = divUserScore + 1
                    divTextQuestion.text = "Correct Answer 👍"
                    divTextScore.text = divUserScore.toString()
                    divButtonOk.isEnabled = false
                } else {     //old code
//                    userLife--
//                    textQuestion.text = "Wrong Answer 😒"
//                    textLife.text = userLife.toString()

                    if (divUserLife > 0) { // Add this check
                        divUserLife--
                        divTextLife.text = divUserLife.toString()
                        divTextQuestion.text = "Wrong Answer 😒"

                        if (divUserLife == 0) {
                            // Game Over logic immediately after life becomes 0
                            Toast.makeText(applicationContext, "Game Over", Toast.LENGTH_LONG)
                                .show()
                            val intent = Intent(this@DivisionActivity, ResultActivity::class.java)
                            intent.putExtra("score", divUserScore)
                            startActivity(intent)
                            finish()
                            return@setOnClickListener // Important: exit the listener to prevent further actions
                        }
                    }
                    // You might want to disable the OK button here as well,
                    // or let them try again on the same question (but only decrement life once per attempt on this question).
                    // For now, let's assume one attempt per question before needing to click "Next".
                    divButtonOk.isEnabled = false

                }
            }

        }

        divButtonNext.setOnClickListener {
            divPauseTimer()
            divResetTimer()
            divEditTextAnswer.setText("")
            divButtonOk.isEnabled = true
            if(divUserLife == 0)
            {
                Toast.makeText(applicationContext, "Game Over", Toast.LENGTH_LONG).show()
                val intent = Intent(this@DivisionActivity, ResultActivity::class.java)
                intent.putExtra("score", divUserScore)
                startActivity(intent)
                finish()
            }
            else
            {
                divisionQues()
            }
        }
    }

        fun divisionQues() { //name = gameContinue
            val divNumber1 = Random.nextInt(0, 100)
            val divNumber2 = Random.nextInt(0, 100)

            divTextQuestion.text = "$divNumber1 / $divNumber2"

            divCorrectAnswer = divNumber1 / divNumber2

            divStartTimer()

        }

        fun divStartTimer() {
            divTimer = object : CountDownTimer(divTimeLeftInMills, 1000) {
                override fun onTick(millisUntilFinished: Long) {
                    divTimeLeftInMills = millisUntilFinished
                    divUpdateText()
                }

                override fun onFinish() {

                    divPauseTimer()
                    divResetTimer()
                    divUpdateText()
                    divUserLife--
                    divTextLife.text = divUserLife.toString()
                    divTextQuestion.text = "Time Off ⌛"


                }

            }.start()
        }

        fun divUpdateText() {
            val remainingTime: Int = (divTimeLeftInMills / 1000).toInt()
            divTextTime.text = String.format(Locale.getDefault(), "%02d", remainingTime)
        }

        fun divPauseTimer() {
            divTimer.cancel()
        }

        fun divResetTimer() {
            divTimeLeftInMills = divStartTimerInMills
            divUpdateText()
        }
}