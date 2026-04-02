fun main() {
    val curso = Curso("Programacion 3")

    val ana = Estudiante("Ana Garcia")
    ana.agregarNota(95.0)
    ana.agregarNota(88.0)
    ana.agregarNota(92.0)
    ana.agregarNota(110.0)

    val carlos = Estudiante("Carlos Lopez")
    carlos.agregarNota(55.0)
    carlos.agregarNota(48.0)
    carlos.agregarNota(61.0)
    carlos.agregarNota(52.0)

    val maria = Estudiante("Maria Torres")
    maria.agregarNota(78.0)
    maria.agregarNota(82.0)
    maria.agregarNota(75.0)
    maria.agregarNota(80.0)

    val luis = Estudiante("Luis Ramirez")
    luis.agregarNota(100.0)
    luis.agregarNota(98.0)
    luis.agregarNota(95.0)
    luis.agregarNota(99.0)

    curso.estudiantes.add(ana)
    curso.estudiantes.add(carlos)
    curso.estudiantes.add(maria)
    curso.estudiantes.add(luis)

    println()
    curso.generarReporte()
}