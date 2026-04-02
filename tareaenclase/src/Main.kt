
fun main() {
    val inventario = Inventario()

    val laptop = Producto("Laptop Lenovo", 5500.00, 10, 3)
    val mouse = Producto("Mouse Logitech", 150.00, 2, 5)
    val teclado = Producto("Teclado Genius", 200.00, 4, 4)

    inventario.agregarProducto(laptop)
    inventario.agregarProducto(mouse)
    inventario.agregarProducto(teclado)

    println("--- Realizando ventas ---")
    var resultado = laptop.vender(8)
    println("Vender 8 laptops: ${if (resultado) "OK" else "Sin stock"}")

    resultado = mouse.vender(1)
    println("Vender 1 mouse: ${if (resultado) "OK" else "Sin stock"}")

    resultado = teclado.vender(10)
    println("Vender 10 teclados: ${if (resultado) "OK" else "Sin stock"}")

    println("\n--- Realizando abastecimientos ---")
    mouse.abastecer(20)
    println("Se abastecieron 20 unidades de mouse")

    println()
    inventario.reportar()
}