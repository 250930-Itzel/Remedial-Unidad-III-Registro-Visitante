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

    private val preferencias by lazy {
        getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    }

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

        if (!correo.contains("@") || !correo.substringAfter("@", "").contains(".")) {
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
                .setTitle(R.string.dialogo_error_titulo)
                .setMessage(errores.joinToString("\n\n"))
                .setPositiveButton(R.string.boton_aceptar, null)
                .show()
            return
        }

        val motivo = when (opcionId) {
            R.id.opcionA -> getString(R.string.opcion_a)
            R.id.opcionB -> getString(R.string.opcion_b)
            else -> return
        }

        guardarDatos(nombre, correo, numeroTexto, opcionId)
        mostrarResumen(nombre, correo, numeroTexto, motivo)
        Toast.makeText(this, R.string.mensaje_guardado, Toast.LENGTH_SHORT).show()
    }

    private fun guardarDatos(nombre: String, correo: String, numero: String, opcionId: Int) {
        preferencias.edit()
            .putString(KEY_NOMBRE, nombre)
            .putString(KEY_CORREO, correo)
            .putString(KEY_NUMERO, numero)
            .putInt(KEY_OPCION, opcionId)
            .apply()
    }

    private fun recuperarDatos() {
        val nombre = preferencias.getString(KEY_NOMBRE, "").orEmpty()
        val correo = preferencias.getString(KEY_CORREO, "").orEmpty()
        val numero = preferencias.getString(KEY_NUMERO, "").orEmpty()
        val opcionId = preferencias.getInt(KEY_OPCION, -1)

        txtNombre.setText(nombre)
        txtCorreo.setText(correo)
        txtNumero.setText(numero)

        if (opcionId != -1) {
            grpOpcion.check(opcionId)
        }

        if (nombre.isNotBlank() && correo.isNotBlank() && numero.isNotBlank()) {
            val motivo = when (opcionId) {
                R.id.opcionA -> getString(R.string.opcion_a)
                R.id.opcionB -> getString(R.string.opcion_b)
                else -> null
            }
            if (motivo != null) {
                mostrarResumen(nombre, correo, numero, motivo)
            }
        }
    }

    private fun mostrarResumen(nombre: String, correo: String, numero: String, motivo: String) {
        txtResultado.text = getString(R.string.resumen_titulo) + "\n\n" + getString(
            R.string.resumen_datos,
            nombre,
            correo,
            numero,
            motivo
        )
        txtResultado.visibility = View.VISIBLE
    }

    private fun limpiarCampos() {
        txtNombre.text?.clear()
        txtCorreo.text?.clear()
        txtNumero.text?.clear()
        grpOpcion.clearCheck()
        txtResultado.text = ""
        txtResultado.visibility = View.GONE
        preferencias.edit().clear().apply()
        Toast.makeText(this, R.string.mensaje_limpiado, Toast.LENGTH_SHORT).show()
    }

    private fun mostrarAcercaDe() {
        AlertDialog.Builder(this)
            .setTitle(R.string.acerca_titulo)
            .setMessage(R.string.acerca_texto)
            .setPositiveButton(R.string.boton_aceptar, null)
            .show()
    }

    companion object {
        private const val PREFS_NAME = "datos"
        private const val KEY_NOMBRE = "nombre"
        private const val KEY_CORREO = "correo"
        private const val KEY_NUMERO = "numero"
        private const val KEY_OPCION = "opcion"
    }
}
