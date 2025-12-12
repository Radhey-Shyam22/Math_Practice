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

class MultiplicationActivity : AppCompatActivity() {

    lateinit var mulTextScore: TextView
    lateinit var mulTextLife: TextView
    lateinit var mulTextTime: TextView

    lateinit var mulTextQuestion: TextView
    lateinit var mulEditTextAnswer: EditText

    lateinit var mulButtonOk: Button
    lateinit var mulButtonNext: Button

    var mulCorrectAnswer = 0
    var mulUserScore = 0
    var mulUserLife = 3

    lateinit var mulTimer : CountDownTimer //timer object creation for counting down timer
    private val mulStartTimerInMills: Long = 60000
    var mulTimeLeftInMills: Long = mulStartTimerInMills

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_multiplication)

        mulTextScore = findViewById(R.id.mulTextViewScore)
        mulTextLife = findViewById(R.id.mulTextViewLife)
        mulTextTime = findViewById(R.id.mulTextViewTime)

        mulTextQuestion = findViewById(R.id.mulTextViewQuestion)
        mulEditTextAnswer = findViewById(R.id.mulEditTextAnswer)

        mulButtonOk = findViewById(R.id.mulButtonOk)
        mulButtonNext = findViewById(R.id.mulButtonNext)

        multiplicationQues()

        mulButtonOk.setOnClickListener {

            val mulInput = mulEditTextAnswer.text.toString()

            if(mulInput == "")
            {
                Toast.makeText(applicationContext, "Please Write an Answer OR Click the NEXT Button", Toast.LENGTH_LONG).show()
            }
            else
            {
                mulPauseTimer()
                val userAnswer = mulInput.toInt()
                if(userAnswer == mulCorrectAnswer)
                {
                    mulUserScore = mulUserScore + 1
                    mulTextQuestion.text = "Correct Answer 👍"
                    mulTextScore.text = mulUserScore.toString()
                    mulButtonOk.isEnabled = false
                }
                else
                {     //old code
//                    userLife--
//                    textQuestion.text = "Wrong Answer 😒"
//                    textLife.text = userLife.toString()

                    if (mulUserLife > 0) { // Add this check
                        mulUserLife--
                        mulTextLife.text = mulUserLife.toString()
                        mulTextQuestion.text = "Wrong Answer 😒"

                        if (mulUserLife == 0) {
                            // Game Over logic immediately after life becomes 0
                            Toast.makeText(applicationContext, "Game Over", Toast.LENGTH_LONG).show()
                            val intent = Intent(this@MultiplicationActivity, ResultActivity::class.java)
                            intent.putExtra("score", mulUserScore)
                            startActivity(intent)
                            finish()
                            return@setOnClickListener // Important: exit the listener to prevent further actions
                        }
                    }
                    // You might want to disable the OK button here as well,
                    // or let them try again on the same question (but only decrement life once per attempt on this question).
                    // For now, let's assume one attempt per question before needing to click "Next".
                    mulButtonOk.isEnabled = false

                }
            }

        }

        mulButtonNext.setOnClickListener {
            mulPauseTimer()
            mulResetTimer()
            mulEditTextAnswer.setText("")
            mulButtonOk.isEnabled = true
            if(mulUserLife == 0)
            {
                Toast.makeText(applicationContext, "Game Over", Toast.LENGTH_LONG).show()
                val intent = Intent(this@MultiplicationActivity, ResultActivity::class.java)
                intent.putExtra("score", mulUserScore)
                startActivity(intent)
                finish()
            }
            else
            {
                multiplicationQues()
            }
        }
    }

    fun multiplicationQues() { //name = gameContinue
        val mulNumber1 = Random.nextInt(0, 100)
        val mulNumber2 = Random.nextInt(0, 100)

        mulTextQuestion.text = "$mulNumber1 * $mulNumber2"

        mulCorrectAnswer = mulNumber1 * mulNumber2

        mulStartTimer()

    }

    fun mulStartTimer()
    {
        mulTimer = object : CountDownTimer(mulTimeLeftInMills, 1000)
        {
            override fun onTick(millisUntilFinished: Long) {
                mulTimeLeftInMills = millisUntilFinished
                mulUpdateText()
            }

            override fun onFinish() {

                mulPauseTimer()
                mulResetTimer()
                mulUpdateText()
                mulUserLife--
                mulTextLife.text = mulUserLife.toString()
                mulTextQuestion.text = "Time Off ⌛"


            }

        }.start()
    }

    fun mulUpdateText()
    {
        val remainingTime : Int = (mulTimeLeftInMills/1000).toInt()
        mulTextTime.text = String.format(Locale.getDefault(), "%02d", remainingTime)
    }

    fun mulPauseTimer()
    {
        mulTimer.cancel()
    }

    fun mulResetTimer()
    {
        mulTimeLeftInMills = mulStartTimerInMills
        mulUpdateText()
    }

}