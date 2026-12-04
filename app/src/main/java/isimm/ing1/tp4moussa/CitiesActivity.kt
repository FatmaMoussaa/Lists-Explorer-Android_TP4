package isimm.ing1.tp4moussa

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class CitiesActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_cities)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val tvSelectedCity = findViewById<TextView>(R.id.tvSelectedCity)
        val lvCities = findViewById<ListView>(R.id.lvCities)

        val btnNavGrid = findViewById<Button>(R.id.btnNavGrid)
        val btnNavWorld = findViewById<Button>(R.id.btnNavWorld)

        btnNavGrid.setOnClickListener {
            startActivity(Intent(this, GridActivity::class.java))
        }

        btnNavWorld.setOnClickListener {
            startActivity(Intent(this, WorldActivity::class.java))
        }

        val cities = arrayOf("Tunis", "Monastir", "Sousse", "Sfax", "Bizerte", "Nabeul", "Kairouan", "Gabès", "Mahdia", "Tozeur")

        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, cities)
        lvCities.adapter = adapter

        lvCities.onItemClickListener = AdapterView.OnItemClickListener { _, _, position, _ ->
            val selectedCity = cities[position]
            tvSelectedCity.text = getString(R.string.selected_city_fmt, selectedCity)

            val url = "http://www.google.fr/search?q=" + Uri.encode(selectedCity)
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            startActivity(intent)
        }
    }
}
