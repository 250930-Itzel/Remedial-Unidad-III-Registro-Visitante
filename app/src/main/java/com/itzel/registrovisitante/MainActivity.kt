package com.itzel.registrovisitante

import android.content.Context
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.appbar.MaterialToolbar

class MainActivity : AppCompatActivity() {

    private lateinit var txtNombre: EditText
    private lateinit var txtCorreo: EditText
    private lateinit var txtNumero: EditText
    private lateinit var grpOpcion: RadioGroup
    private lateinit var txtResultado: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)

        txtNombre = findViewById(R.id.txtNombre)
        txtCorreo = findViewById(R.id.txtCorreo)
        txtNumero = findViewById(R.id.txtNumero)
        grpOpcion = findViewById(R.id.grpOpcion)
        txtResultado = findViewById(R.id.txtResultado)

        recuperarDatos()
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_principal, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.menu_guardar -> {
                validarYGuardar()
                true
            }
            R.id.menu_limpiar -> {
                limpiarCampos()
                true
            }
            R.id.menu_acerca -> {
                mostrarAcercaDe()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun validarYGuardar() {
        val nombre = txtNombre.text?.toString()?.trim().orEmpty()
        val correo = txtCorreo.text?.toString()?.trim().orEmpty()
        val numeroTexto = txtNumero.text?.toString()?.trim().orEmpty()
        val numero = numeroTexto.toIntOrNull()
        val opcionId = grpOpcion.checkedRadioButtonId

        val errores = mutableListOf<String>()

        if (nombre.isEmpty()) {
            errores.add(getString(R.string.error_nombre_vacio))
        } else if (nombre.length < 3) {
            errores.add(getString(R.string.error_nombre_corto))
        }

        if (!correo.contains("@") || !correo.contains(".")) {
            errores.add(getString(R.string.error_correo))
        }

        if (numero == null) {
            errores.add(getString(R.string.error_numero))
        } else if (numero !in 1..999) {
            errores.add(getString(R.string.error_rango))
        }

        if (opcionId == -1) {
            errores.add(getString(R.string.error_opcion))
        }

        if (errores.isNotEmpty()) {
            AlertDialog.Builder(this)
                .setTitle("Revisa el formulario")
                .setMessage(errores.joinToString("\n\n"))
                .setPositiveButton("Aceptar", null)
                .show()
            return
        }

        val motivo = if (opcionId == R.id.opcionA) {
            getString(R.string.opcion_a)
        } else {
            getString(R.string.opcion_b)
        }

        guardarDatos(nombre, correo, numeroTexto, opcionId)
        txtResultado.text = "${getString(R.string.resumen_titulo)}\n\nNombre: $nombre\nCorreo: $correo\nNúmero de gafete: $numeroTexto\nMotivo: $motivo"
        txtResultado.visibility = View.VISIBLE
        Toast.makeText(this, R.string.mensaje_guardado, Toast.LENGTH_SHORT).show()
    }

    private fun guardarDatos(nombre: String, correo: String, numero: String, opcionId: Int) {
        val prefs = getSharedPreferences("datos", Context.MODE_PRIVATE)
        prefs.edit()
            .putString("nombre", nombre)
            .putString("correo", correo)
            .putString("numero", numero)
            .putInt("opcion", opcionId)
            .apply()
    }

    private fun recuperarDatos() {
        val prefs = getSharedPreferences("datos", Context.MODE_PRIVATE)
        txtNombre.setText(prefs.getString("nombre", ""))
        txtCorreo.setText(prefs.getString("correo", ""))
        txtNumero.setText(prefs.getString("numero", ""))
        val opcionGuardada = prefs.getInt("opcion", -1)
        if (opcionGuardada != -1) grpOpcion.check(opcionGuardada)
    }

    private fun limpiarCampos() {
        txtNombre.text?.clear()
        txtCorreo.text?.clear()
        txtNumero.text?.clear()
        grpOpcion.clearCheck()
        txtResultado.text = ""
        txtResultado.visibility = View.GONE
        getSharedPreferences("datos", Context.MODE_PRIVATE).edit().clear().apply()
        Toast.makeText(this, R.string.mensaje_limpiado, Toast.LENGTH_SHORT).show()
    }

    private fun mostrarAcercaDe() {
        AlertDialog.Builder(this)
            .setTitle(R.string.acerca_titulo)
            .setMessage(R.string.acerca_texto)
            .setPositiveButton("Aceptar", null)
            .show()
    }
}
