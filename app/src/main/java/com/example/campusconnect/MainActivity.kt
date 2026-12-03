package com.example.campusconnect

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val universityButton = findViewById<Button>(R.id.universityButton)
        val eventButton = findViewById<Button>(R.id.eventButton)
        val searchBar = findViewById<EditText>(R.id.searchBar)

        val homeContent = findViewById<LinearLayout>(R.id.homeContent)
        val eventsContent = findViewById<LinearLayout>(R.id.eventsContent)
        val orgsContent = findViewById<LinearLayout>(R.id.orgsContent)
        val savedContent = findViewById<LinearLayout>(R.id.savedContent)
        val profileContent = findViewById<LinearLayout>(R.id.profileContent)

        val homeTab = findViewById<Button>(R.id.homeTab)
        val eventsTab = findViewById<Button>(R.id.eventsTab)
        val orgsTab = findViewById<Button>(R.id.orgsTab)
        val savedTab = findViewById<Button>(R.id.savedTab)
        val profileTab = findViewById<Button>(R.id.profileTab)

        val eventCard = findViewById<LinearLayout>(R.id.eventCard)
        val orgCard1 = findViewById<TextView>(R.id.orgCard1)
        val orgCard2 = findViewById<TextView>(R.id.orgCard2)

        val profileName = findViewById<EditText>(R.id.profileName)
        val profileMajor = findViewById<EditText>(R.id.profileMajor)
        val saveProfileButton = findViewById<Button>(R.id.saveProfileButton)

        // Navigation
        fun showScreen(screen: String) {
            homeContent.visibility = if (screen == "home") View.VISIBLE else View.GONE
            eventsContent.visibility = if (screen == "events") View.VISIBLE else View.GONE
            orgsContent.visibility = if (screen == "clubs") View.VISIBLE else View.GONE
            savedContent.visibility = if (screen == "saved") View.VISIBLE else View.GONE
            profileContent.visibility = if (screen == "profile") View.VISIBLE else View.GONE

            searchBar.setText("")
            searchBar.visibility =
                if (screen == "home" || screen == "events" || screen == "clubs")
                    View.VISIBLE else View.GONE
        }

        homeTab.setOnClickListener { showScreen("home") }
        eventsTab.setOnClickListener { showScreen("events") }
        orgsTab.setOnClickListener { showScreen("clubs") }
        savedTab.setOnClickListener { showScreen("saved") }
        profileTab.setOnClickListener { showScreen("profile") }

        // University selection
        universityButton.setOnClickListener {
            val universities = arrayOf(
                "Florida A&M University",
                "Florida State University",
                "University of Florida",
                "University of Central Florida",
                "University of South Florida",
                "Other University"
            )

            AlertDialog.Builder(this)
                .setTitle("Select Your University")
                .setItems(universities) { _, which ->
                    universityButton.text = universities[which]
                }
                .show()
        }

        // Event details
        eventButton.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Welcome Back Student Mixer")
                .setMessage(
                    "Category: Campus Social\n\n" +
                            "Time: Friday at 6:00 PM\n\n" +
                            "Location: Student Union\n\n" +
                            "Connect with other students and meet new people!"
                )
                .setPositiveButton("Close", null)
                .show()
        }

        // Search
        searchBar.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(
                s: CharSequence?, start: Int, count: Int, after: Int
            ) {}

            override fun onTextChanged(
                s: CharSequence?, start: Int, before: Int, count: Int
            ) {
                val query = s.toString().trim()

                eventCard.visibility =
                    if ("Welcome Back Student Mixer".contains(query, true))
                        View.VISIBLE else View.GONE

                orgCard1.visibility =
                    if ("Computer Science Club".contains(query, true))
                        View.VISIBLE else View.GONE

                orgCard2.visibility =
                    if ("Student Government Association".contains(query, true))
                        View.VISIBLE else View.GONE
            }

            override fun afterTextChanged(s: Editable?) {}
        })

        // Save profile
        val preferences = getSharedPreferences("CampusConnect", MODE_PRIVATE)

        profileName.setText(preferences.getString("name", ""))
        profileMajor.setText(preferences.getString("major", ""))

        saveProfileButton.setOnClickListener {
            preferences.edit()
                .putString("name", profileName.text.toString())
                .putString("major", profileMajor.text.toString())
                .apply()

            Toast.makeText(this, "Profile saved!", Toast.LENGTH_SHORT).show()
        }
    }
}
