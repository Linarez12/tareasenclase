class Producto(
    val nombre: String,
    val precio: Double,
    var cantidad: Int,
    val cantidadMinima: Int
) {
    fun estaEnStockCritico(): Boolean {
        return cantidad <= cantidadMinima
    }

    fun calcularValorTotal(): Double {
        return precio * cantidad
    }

    fun abastecer(unidades: Int) {
        cantidad += unidades
    }

    fun vender(unidades: Int): Boolean {
        if (unidades > cantidad) return false
        cantidad -= unidades
        return true
    }
}

