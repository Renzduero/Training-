package com.example.trainingarc

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.Toast
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.Button
import android.widget.ImageView
import android.widget.ListView
import android.widget.Spinner
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class InformationActivity4 : AppCompatActivity() {

    private lateinit var firstNameEditText: EditText
    private lateinit var lastNameEditText: EditText
    private lateinit var birthDateEditText: EditText
    private lateinit var phoneNumberEditText: EditText
    private lateinit var genderSpinner: Spinner
    private lateinit var selectionTextView: TextView
    private lateinit var addButton: Button
    private lateinit var messageListView: ListView
    private lateinit var backButton: ImageView

    private val userList = mutableListOf<String>()
    private lateinit var listAdapter: ArrayAdapter<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_information4)

        initializeViews()
        setupListeners()
        setupListView()
        setupButtonListener()
        setupBackButton()

    }
    private fun initializeViews() {
        firstNameEditText = findViewById(R.id.firstName)
        lastNameEditText = findViewById(R.id.lastName)
        birthDateEditText = findViewById(R.id.birthDate)
        phoneNumberEditText = findViewById(R.id.phoneNumber)
        genderSpinner = findViewById(R.id.genderSpinner)
        selectionTextView = findViewById(R.id.selectionTextView)
        addButton = findViewById(R.id.addButton)
        messageListView = findViewById(R.id.messageListView)
        backButton = findViewById(R.id.backButton)
    }
    private fun setupListeners() {
        val genderOptions = arrayOf("Male", "Female", "Others")
        val spinnerAdapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            genderOptions)

        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        genderSpinner.adapter = spinnerAdapter
        genderSpinner.setSelection(0)

        genderSpinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {

                if (position == 0) {
                    selectionTextView.visibility = View.GONE
                } else {
                    selectionTextView.visibility = View.VISIBLE
                }
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
                selectionTextView.visibility = View.GONE
            }
        }
    }
    private fun setupListView() {
        listAdapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            userList
        )

        messageListView.adapter = listAdapter
    }
    private fun setupButtonListener() {
        addButton.setOnClickListener {
            addUserToList()
            }
        }

    private fun setupBackButton() {
        backButton.setOnClickListener {
            finish()
        }
    }

    private fun addUserToList() {
        val firstName = firstNameEditText.text.toString()
        val lastName = lastNameEditText.text.toString()
        val birthDate = birthDateEditText.text.toString()
        val phoneNumber = phoneNumberEditText.text.toString()
        val gender = genderSpinner.selectedItem.toString()

        if (firstName.isEmpty()) {
            firstNameEditText.error = "Please enter first name"
            return
        }

        if (lastName.isEmpty()) {
            lastNameEditText.error = "Please enter last name"
            return
        }

        if (birthDate.isEmpty()) {
            birthDateEditText.error = "Please enter birth date"
            return
        }

        if (phoneNumber.isEmpty()) {
            phoneNumberEditText.error = "Please enter phone number"
            return
        }

        val userEntry = "Name: $firstName $lastName\nBirth Date: $birthDate\nPhone Number: $phoneNumber\nGender: $gender"

        userList.add(userEntry)
        listAdapter.notifyDataSetChanged()
        clearInputFields()
        Toast.makeText(this, "User added successfully!", Toast.LENGTH_SHORT).show()
    }
        private fun clearInputFields() {
            firstNameEditText.text.clear()
            lastNameEditText.text.clear()
            birthDateEditText.text.clear()
            phoneNumberEditText.text.clear()
            genderSpinner.setSelection(0)
            selectionTextView.visibility = View.GONE
        }
    }


