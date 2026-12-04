package isimm.ing1.tp4moussa

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class WorldActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_world)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val spinnerContinents = findViewById<Spinner>(R.id.spinnerContinents)
        val spinnerCountries = findViewById<Spinner>(R.id.spinnerCountries)
        val tvSelection = findViewById<TextView>(R.id.tvSelection)
        val btnWiki = findViewById<Button>(R.id.btnWiki)

        val btnNavCities = findViewById<Button>(R.id.btnNavCities)
        val btnNavGrid = findViewById<Button>(R.id.btnNavGrid)

        btnNavCities.setOnClickListener {
            startActivity(Intent(this, CitiesActivity::class.java))
        }

        btnNavGrid.setOnClickListener {
            startActivity(Intent(this, GridActivity::class.java))
        }

        val continentsAdapter = ArrayAdapter.createFromResource(
            this,
            R.array.Continents,
            android.R.layout.simple_spinner_item
        ).apply {
            setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        }
        spinnerContinents.adapter = continentsAdapter

        spinnerContinents.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                val countriesArrayResId = when (position) {
                    0 -> R.array.PaysAfr
                    1 -> R.array.PaysEur
                    2 -> R.array.PaysAsie
                    3 -> R.array.PaysOc
                    4 -> R.array.PaysAm
                    else -> R.array.PaysAfr
                }

                val countriesAdapter = ArrayAdapter.createFromResource(
                    this@WorldActivity,
                    countriesArrayResId,
                    android.R.layout.simple_spinner_item
                ).apply {
                    setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
                }
                spinnerCountries.adapter = countriesAdapter
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        spinnerCountries.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                val selectedContinent = spinnerContinents.selectedItem?.toString() ?: ""
                val selectedCountry = spinnerCountries.selectedItem?.toString() ?: ""

                val message = getString(R.string.selection_fmt, selectedContinent, selectedCountry)
                tvSelection.text = message
                Toast.makeText(this@WorldActivity, message, Toast.LENGTH_SHORT).show()
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        btnWiki.setOnClickListener {
            val selectedCountry = spinnerCountries.selectedItem?.toString() ?: ""
            if (selectedCountry.isNotEmpty()) {
                openWikipedia(selectedCountry)
            }
        }
    }

    private fun openWikipedia(countryName: String) {
        val url = "https://fr.wikipedia.org/wiki/" + Uri.encode(countryName)
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        startActivity(intent)
    }
}
