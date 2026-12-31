package com.example.restaurante

import android.os.Bundle
import android.widget.EditText
import android.widget.TextView
import android.widget.Switch
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.doAfterTextChanged
import com.example.restaurante.modelo.ItemMenu
import com.example.restaurante.modelo.ItemMesa
import com.example.restaurante.modelo.CuentaMesa
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())

            v.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )

            insets
        }

        // Creación de los platillos del menú
        val pastel = ItemMenu("Pastel de choclo", 12000)
        val cazuela = ItemMenu("Cazuela", 10000)

        // Creación de los pedidos de la mesa
        val pedidoPastel = ItemMesa(pastel, 0)
        val pedidoCazuela = ItemMesa(cazuela, 0)

        // Creación de la cuenta de la mesa
        val cuentaMesa = CuentaMesa(1)

        // Incorporación de los pedidos a la cuenta
        cuentaMesa.agregarItem(pedidoPastel)
        cuentaMesa.agregarItem(pedidoCazuela)

        // Campos de ingreso de cantidades
        val etCantidadPastel = findViewById<EditText>(R.id.etCantidadPastel)
        val etCantidadCazuela = findViewById<EditText>(R.id.etCantidadCazuela)

        // Subtotales de los platillos
        val txtSubtotalPastel = findViewById<TextView>(R.id.txtSubtotalPastel)
        val txtSubtotalCazuela = findViewById<TextView>(R.id.txtSubtotalCazuela)

        // Montos de la cuenta
        val txtTotalComida = findViewById<TextView>(R.id.txtTotalComida)
        val txtPropina = findViewById<TextView>(R.id.txtPropina)
        val txtTotalFinal = findViewById<TextView>(R.id.txtTotalFinal)

        // Interruptor de propina
        val swPropina = findViewById<Switch>(R.id.swPropina)

        // Formato monetario en pesos chilenos
        val formatoMoneda = NumberFormat.getCurrencyInstance(
            Locale.forLanguageTag("es-CL")
        )

        formatoMoneda.maximumFractionDigits = 0

        // Obtiene y valida la cantidad ingresada
        fun obtenerCantidad(campo: EditText): Int {
            val texto = campo.text.toString()

            if (texto == "") {
                campo.error = null
                return 0
            }

            try {
                val cantidad = texto.toInt()

                if (cantidad in 0..9999) {
                    campo.error = null
                    return cantidad
                }
            } catch (e: NumberFormatException) {
                // La cantidad ingresada no es válida
            }

            campo.error = "Ingrese una cantidad entre 0 y 9999"
            return 0
        }

        // Actualiza los montos de la cuenta
        fun actualizarCuenta() {

            pedidoPastel.cantidad = obtenerCantidad(etCantidadPastel)
            pedidoCazuela.cantidad = obtenerCantidad(etCantidadCazuela)

            cuentaMesa.aceptaPropina = swPropina.isChecked

            // Actualización de subtotales
            txtSubtotalPastel.text = "Subtotal: " +
                    formatoMoneda.format(pedidoPastel.calcularSubtotal())

            txtSubtotalCazuela.text = "Subtotal: " +
                    formatoMoneda.format(pedidoCazuela.calcularSubtotal())

            // Actualización de los montos de la cuenta
            txtTotalComida.text = "Comida: " +
                    formatoMoneda.format(cuentaMesa.calcularTotalSinPropina())

            txtPropina.text = "Propina: " +
                    formatoMoneda.format(cuentaMesa.calcularPropina())

            txtTotalFinal.text = "TOTAL: " +
                    formatoMoneda.format(cuentaMesa.calcularTotalConPropina())
        }

        // Evento de cambio en la cantidad de pastel
        etCantidadPastel.doAfterTextChanged {
            actualizarCuenta()
        }

        // Evento de cambio en la cantidad de cazuelas
        etCantidadCazuela.doAfterTextChanged {
            actualizarCuenta()
        }

        // Evento de cambio en el interruptor de propina
        swPropina.setOnCheckedChangeListener { _, _ ->
            actualizarCuenta()
        }

        // Actualización inicial de la cuenta
        actualizarCuenta()
    }
}