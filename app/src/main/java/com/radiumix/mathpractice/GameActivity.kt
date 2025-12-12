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

class GameActivity : AppCompatActivity() {

    lateinit var textScore: TextView
    lateinit var textLife: TextView
    lateinit var textTime: TextView

    lateinit var textQuestion: TextView
    lateinit var editTextAnswer: EditText

    lateinit var buttonOk: Button
    lateinit var buttonNext: Button

    var correctAnswer = 0
    var userScore = 0
    var userLife = 3

    lateinit var timer : CountDownTimer //timer object creation for counting down timer
    private val startTimerInMills: Long = 60000
    var timeLeftInMills: Long = startTimerInMills

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_game)

        //supportActionBar!!.title = "Addition"

        textScore = findViewById(R.id.textViewScore)
        textLife = findViewById(R.id.textViewLife)
        textTime = findViewById(R.id.textViewTime)

        textQuestion = findViewById(R.id.textViewQuestion)
        editTextAnswer = findViewById(R.id.editTextAnswer)

        buttonOk = findViewById(R.id.buttonOk)
        buttonNext = findViewById(R.id.buttonNext)

        additionQues()

        buttonOk.setOnClickListener {

            val input = editTextAnswer.text.toString()

            if(input == "")
            {
                Toast.makeText(applicationContext, "Please Write an Answer OR Click the NEXT Button", Toast.LENGTH_LONG).show()
            }
            else
            {
                pauseTimer()
                val userAnswer = input.toInt()
                if(userAnswer == correctAnswer)
                {
                    userScore = userScore + 1
                    textQuestion.text = "Correct Answer 👍"
                    textScore.text = userScore.toString()
                    buttonOk.isEnabled = false
                }
                else
                {     //old code
//                    userLife--
//                    textQuestion.text = "Wrong Answer 😒"
//                    textLife.text = userLife.toString()

                    if (userLife > 0) { // Add this check
                        userLife--
                        textLife.text = userLife.toString()
                        textQuestion.text = "Wrong Answer 😒"

                        if (userLife == 0) {
                            // Game Over logic immediately after life becomes 0
                            Toast.makeText(applicationContext, "Game Over", Toast.LENGTH_LONG).show()
                            val intent = Intent(this@GameActivity, ResultActivity::class.java)
                            intent.putExtra("score", userScore)
                            startActivity(intent)
                            finish()
                            return@setOnClickListener // Important: exit the listener to prevent further actions
                        }
                    }
                    // You might want to disable the OK button here as well,
                    // or let them try again on the same question (but only decrement life once per attempt on this question).
                    // For now, let's assume one attempt per question before needing to click "Next".
                    buttonOk.isEnabled = false

                }
            }

        }

        buttonNext.setOnClickListener {
            pauseTimer()
            resetTimer()
            editTextAnswer.setText("")
            buttonOk.isEnabled = true
            if(userLife == 0)
            {
                Toast.makeText(applicationContext, "Game Over", Toast.LENGTH_LONG).show()
                val intent = Intent(this@GameActivity, ResultActivity::class.java)
                intent.putExtra("score", userScore)
                startActivity(intent)
                finish()
            }
            else
            {
                additionQues()
            }

        }

    }

    fun additionQues() { //name = gameContinue
        val number1 = Random.nextInt(0, 1000)
        val number2 = Random.nextInt(0, 1000)
        textQuestion.text = "$number1 + $number2"

        correctAnswer = number1 + number2

        startTimer()

    }

    fun startTimer()
    {
        timer = object : CountDownTimer(timeLeftInMills, 1000)
        {
            override fun onTick(millisUntilFinished: Long) {
                timeLeftInMills = millisUntilFinished
                updateText()
            }

            override fun onFinish() {

                pauseTimer()
                resetTimer()
                updateText()
                userLife--
                textLife.text = userLife.toString()
                textQuestion.text = "Time Off ⌛"


            }

        }.start()
    }

    fun updateText()
    {
        val remainingTime : Int = (timeLeftInMills/1000).toInt()
        textTime.text = String.format(Locale.getDefault(), "%02d", remainingTime)
    }

    fun pauseTimer()
    {
        timer.cancel()
    }

    fun resetTimer()
    {
        timeLeftInMills = startTimerInMills
        updateText()
    }

}