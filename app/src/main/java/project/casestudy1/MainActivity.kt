package project.casestudy1

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView

class MainActivity : AppCompatActivity() {

    // TextViews for each layout
    private lateinit var linearTextView: TextView
    private lateinit var relativeTextView: TextView
    private lateinit var constraintTextView: TextView

    // Buttons for each layout
    private lateinit var linearButton: Button
    private lateinit var relativeButton: Button
    private lateinit var constraintButton: Button

    // Track text state for each layout
    private var isLinearOriginal = true
    private var isRelativeOriginal = true
    private var isConstraintOriginal = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize TextViews
        linearTextView = findViewById(R.id.linearTextView)
        relativeTextView = findViewById(R.id.relativeTextView)
        constraintTextView = findViewById(R.id.constraintTextView)

        // Initialize Buttons
        linearButton = findViewById(R.id.linearButton)
        relativeButton = findViewById(R.id.relativeButton)
        constraintButton = findViewById(R.id.constraintButton)

        // Set click listeners for each button
        linearButton.setOnClickListener {
            toggleLinearText()
        }

        relativeButton.setOnClickListener {
            toggleRelativeText()
        }

        constraintButton.setOnClickListener {
            toggleConstraintText()
        }
    }

    private fun toggleLinearText() {
        if (isLinearOriginal) {
            linearTextView.text = getString(R.string.linear_changed_text)
            linearTextView.setTextColor(getColor(R.color.changed_text_color))
        } else {
            linearTextView.text = getString(R.string.linear_hello_world)
            linearTextView.setTextColor(getColor(R.color.original_text_color))
        }
        isLinearOriginal = !isLinearOriginal
    }

    private fun toggleRelativeText() {
        if (isRelativeOriginal) {
            relativeTextView.text = getString(R.string.relative_changed_text)
            relativeTextView.setTextColor(getColor(R.color.changed_text_color))
        } else {
            relativeTextView.text = getString(R.string.relative_hello_world)
            relativeTextView.setTextColor(getColor(R.color.original_text_color))
        }
        isRelativeOriginal = !isRelativeOriginal
    }

    private fun toggleConstraintText() {
        if (isConstraintOriginal) {
            constraintTextView.text = getString(R.string.constraint_changed_text)
            constraintTextView.setTextColor(getColor(R.color.changed_text_color))
        } else {
            constraintTextView.text = getString(R.string.constraint_hello_world)
            constraintTextView.setTextColor(getColor(R.color.original_text_color))
        }
        isConstraintOriginal = !isConstraintOriginal
    }
}