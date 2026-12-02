package com.robert.latihancloudstorage

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.Firebase
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.firestore

class MainActivity : AppCompatActivity() {

    private lateinit var etProvinsi: EditText
    private lateinit var etIbukota: EditText
    private lateinit var btSimpan: Button
    private lateinit var lvData: ListView

    var dataProvinsi = ArrayList<dtProvinsi>()
    lateinit var lvAdapter: ArrayAdapter<dtProvinsi>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val db = Firebase.firestore
        etProvinsi = findViewById(R.id.etProvinsi)
        etIbukota = findViewById(R.id.etIbukota)
        btSimpan = findViewById(R.id.btSimpan)
        lvData = findViewById(R.id.lvData)

        lvAdapter = ArrayAdapter<dtProvinsi>(this, android.R.layout.simple_list_item_1, dataProvinsi)
        lvData.adapter = lvAdapter
    }
}