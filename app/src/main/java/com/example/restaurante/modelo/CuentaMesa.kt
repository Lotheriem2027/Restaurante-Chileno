package com.example.restaurante.modelo

// Clase que gestiona la cuenta de la mesa
class CuentaMesa(val mesa: Int) {

    private val items = mutableListOf<ItemMesa>()
    var aceptaPropina: Boolean = true

    // Agrega un platillo y su cantidad
    fun agregarItem(itemMenu: ItemMenu, cantidad: Int) {
        items.add(ItemMesa(itemMenu, cantidad))
    }

    // Agrega un pedido a la lista
    fun agregarItem(itemMesa: ItemMesa) {
        items.add(itemMesa)
    }

    // Calcula el total de la comida
    fun calcularTotalSinPropina(): Int {
        var total = 0

        for (item in items) {
            total += item.calcularSubtotal()
        }

        return total
    }

    // Calcula la propina del 10%
    fun calcularPropina(): Int {
        if (aceptaPropina) {
            return calcularTotalSinPropina() / 10
        } else {
            return 0
        }
    }

    // Calcula el monto final a pagar
    fun calcularTotalConPropina(): Int {
        return calcularTotalSinPropina() + calcularPropina()
    }
}