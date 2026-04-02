class Inventario {
    private val productos = mutableListOf<Producto>()

    fun agregarProducto(producto: Producto) {
        productos.add(producto)
    }

    fun productosEnAlerta(): List<Producto> {
        return productos.filter { it.estaEnStockCritico() }
    }

    fun valorTotalInventario(): Double {
        return productos.sumOf { it.calcularValorTotal() }
    }

    fun reportar() {
        println("REPORTE DE INVENTARIO")
        for (p in productos) {
            println("Producto  : ${p.nombre}")
            println("Precio    : Q${String.format("%.2f", p.precio)}")
            println("Cantidad  : ${p.cantidad}")
            println("Min. alerta: ${p.cantidadMinima}")
            println("Stock critico: ${if (p.estaEnStockCritico()) "SI" else "NO"}")
            println("Valor total: Q${String.format("%.2f", p.calcularValorTotal())}")
        }

        val enAlerta = productosEnAlerta()
        if (enAlerta.isNotEmpty()) {
            println("PRODUCTOS EN ALERTA:")
            for (p in enAlerta) {
                println("  - ${p.nombre} (quedan ${p.cantidad} unidades)")
            }
        } else {
            println("Ningun producto en stock critico")
        }

        println("Valor total del inventario: Q${String.format("%.2f", valorTotalInventario())}")
    }
}

