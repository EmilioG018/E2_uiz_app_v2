package com.example.quizappv1

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    // Declarar las vistas
    private lateinit var trueButton: Button
    private lateinit var falseButton: Button
    private lateinit var nextButton: Button
    private lateinit var prevButton: Button
    private lateinit var questionTextView: TextView

    // Lista de preguntas usando el modelo Question que creamos
    private val questionBank = listOf(
        Question(R.string.question_android, true),
        Question(R.string.question_ocean, true),
        Question(R.string.question_earth_shape, false), // La Tierra no es "perfectamente" redonda
        Question(R.string.question_amazon, true),
        Question(R.string.question_light_speed, true)
    )

    // Variable para rastrear la pregunta actual
    private var currentIndex = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inicializar las vistas con findViewById
        trueButton = findViewById(R.id.true_button)
        falseButton = findViewById(R.id.false_button)
        nextButton = findViewById(R.id.next_button) // AQUI SE INICIALIZA EL BOTON NEXT
        prevButton = findViewById(R.id.prev_button) // AQUI SE INICIALIZA EL BOTON PREV
        questionTextView = findViewById(R.id.question_text_view)

        // Configurar los listeners para los botones Verdadero/Falso
        trueButton.setOnClickListener {
            checkAnswer(true)
        }

        falseButton.setOnClickListener {
            checkAnswer(false)
        }

        // Configurar el listener para el botón Siguiente
        nextButton.setOnClickListener {
            currentIndex = (currentIndex + 1) % questionBank.size // Avanza al siguiente, vuelve a 0 si llega al final
            updateQuestion()
        }

        // Configurar el listener para el botón Anterior
        prevButton.setOnClickListener {
            currentIndex = (currentIndex - 1 + questionBank.size) % questionBank.size // Retrocede, vuelve al final si pasa de 0
            updateQuestion()
        }

        // Inicializar la primera pregunta
        updateQuestion()
    }

    // Función para actualizar el texto de la pregunta en el TextView
    private fun updateQuestion() {
        val questionTextResId = questionBank[currentIndex].textResId
        questionTextView.setText(questionTextResId)
    }

    // Función para verificar la respuesta del usuario
    private fun checkAnswer(userAnswer: Boolean) {
        val correctAnswer = questionBank[currentIndex].answer

        val messageResId = if (userAnswer == correctAnswer) {
            R.string.correct_toast
        } else {
            R.string.incorrect_toast
        }

        Toast.makeText(this, messageResId, Toast.LENGTH_SHORT).show()
    }
}