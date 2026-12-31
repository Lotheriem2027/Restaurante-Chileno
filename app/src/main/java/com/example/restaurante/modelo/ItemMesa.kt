package com.example.restaurante.modelo

// Clase que representa un platillo solicitado por la mesa
class ItemMesa(val itemMenu: ItemMenu, var cantidad: Int) {

    // Calcula el subtotal del platillo
    fun calcularSubtotal(): Int {
        return itemMenu.precio * cantidad
    }
}