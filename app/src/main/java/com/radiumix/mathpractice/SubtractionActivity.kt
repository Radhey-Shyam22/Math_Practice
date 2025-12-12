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

class SubtractionActivity : AppCompatActivity() {

    lateinit var subTextScore: TextView
    lateinit var subTextLife: TextView
    lateinit var subTextTime: TextView

    lateinit var subTextQuestion: TextView
    lateinit var subEditTextAnswer: EditText

    lateinit var subButtonOk: Button
    lateinit var subButtonNext: Button

    var subCorrectAnswer = 0
    var subUserScore = 0
    var subUserLife = 3

    lateinit var subTimer : CountDownTimer //timer object creation for counting down timer
    private val subStartTimerInMills: Long = 60000
    var subTimeLeftInMills: Long = subStartTimerInMills

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_subtraction)

        subTextScore = findViewById(R.id.subTextViewScore)
        subTextLife = findViewById(R.id.subTextViewLife)
        subTextTime = findViewById(R.id.subTextViewTime)

        subTextQuestion = findViewById(R.id.subTextViewQuestion)
        subEditTextAnswer = findViewById(R.id.subEditTextAnswer)

        subButtonOk = findViewById(R.id.subButtonOk)
        subButtonNext = findViewById(R.id.subButtonNext)

        subtractionQues()

        subButtonOk.setOnClickListener {

            val subInput = subEditTextAnswer.text.toString()

            if(subInput == "")
            {
                Toast.makeText(applicationContext, "Please Write an Answer OR Click the NEXT Button", Toast.LENGTH_LONG).show()
            }
            else
            {
                subPauseTimer()
                val userAnswer = subInput.toInt()
                if(userAnswer == subCorrectAnswer)
                {
                    subUserScore = subUserScore + 1
                    subTextQuestion.text = "Correct Answer 👍"
                    subTextScore.text = subUserScore.toString()
                    subButtonOk.isEnabled = false
                }
                else
                {     //old code
//                    userLife--
//                    textQuestion.text = "Wrong Answer 😒"
//                    textLife.text = userLife.toString()

                    if (subUserLife > 0) { // Add this check
                        subUserLife--
                        subTextLife.text = subUserLife.toString()
                        subTextQuestion.text = "Wrong Answer 😒"

                        if (subUserLife == 0) {
                            // Game Over logic immediately after life becomes 0
                            Toast.makeText(applicationContext, "Game Over", Toast.LENGTH_LONG).show()
                            val intent = Intent(this@SubtractionActivity, ResultActivity::class.java)
                            intent.putExtra("score", subUserScore)
                            startActivity(intent)
                            finish()
                            return@setOnClickListener // Important: exit the listener to prevent further actions
                        }
                    }
                    // You might want to disable the OK button here as well,
                    // or let them try again on the same question (but only decrement life once per attempt on this question).
                    // For now, let's assume one attempt per question before needing to click "Next".
                    subButtonOk.isEnabled = false

                }
            }

        }

        subButtonNext.setOnClickListener {
            subPauseTimer()
            subResetTimer()
            subEditTextAnswer.setText("")
            subButtonOk.isEnabled = true
            if(subUserLife == 0)
            {
                Toast.makeText(applicationContext, "Game Over", Toast.LENGTH_LONG).show()
                val intent = Intent(this@SubtractionActivity, ResultActivity::class.java)
                intent.putExtra("score", subUserScore)
                startActivity(intent)
                finish()
            }
            else
            {
                subtractionQues()
            }

        }

    }

    fun subtractionQues() { //name = gameContinue
        val subNumber1 = Random.nextInt(0, 1000)
        val subNumber2 = Random.nextInt(0, 1000)

        subTextQuestion.text = "$subNumber1 - $subNumber2"

        subCorrectAnswer = subNumber1 - subNumber2

        subStartTimer()

    }

    fun subStartTimer()
    {
        subTimer = object : CountDownTimer(subTimeLeftInMills, 1000)
        {
            override fun onTick(millisUntilFinished: Long) {
                subTimeLeftInMills = millisUntilFinished
                subUpdateText()
            }

            override fun onFinish() {

                subPauseTimer()
                subResetTimer()
                subUpdateText()
                subUserLife--
                subTextLife.text = subUserLife.toString()
                subTextQuestion.text = "Time Off ⌛"


            }

        }.start()
    }

    fun subUpdateText()
    {
        val remainingTime : Int = (subTimeLeftInMills/1000).toInt()
        subTextTime.text = String.format(Locale.getDefault(), "%02d", remainingTime)
    }

    fun subPauseTimer()
    {
        subTimer.cancel()
    }

    fun subResetTimer()
    {
        subTimeLeftInMills = subStartTimerInMills
        subUpdateText()
    }

}