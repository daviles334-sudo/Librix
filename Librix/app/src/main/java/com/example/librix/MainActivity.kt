package com.example.librix

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        BibliotecaDbHelper(this).writableDatabase
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val menuInferior = findViewById<BottomNavigationView>(R.id.menuInferior)

        menuInferior.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_inicio -> mostrarFragment(InicioFragment())
                R.id.nav_libros -> mostrarFragment(LibrosFragment())
                R.id.nav_agregar -> mostrarFragment(AgregarFragment())
                R.id.nav_nosotros -> mostrarFragment(NosotrosFragment())
            }
            true
        }

        if (savedInstanceState == null) {
            menuInferior.selectedItemId = R.id.nav_inicio
        }
    }

    private fun mostrarFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.contenedorFragments, fragment)
            .commit()
    }
}