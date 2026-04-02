class Curso(
    val nombre: String,
    val estudiantes: MutableList<Estudiante> = mutableListOf()
) {
    fun promedioGeneral(): Double {
        if (estudiantes.isEmpty()) return 0.0
        return estudiantes.sumOf { it.promedio() } / estudiantes.size
    }

    fun estudiantesAprobados(): List<Estudiante> {
        return estudiantes.filter { it.promedio() >= 60 }
    }

    fun estudiantesReprobados(): List<Estudiante> {
        return estudiantes.filter { it.promedio() < 60 }
    }

    fun mejorEstudiante(): Estudiante {
        return estudiantes.maxBy { it.promedio() }
    }

    fun generarReporte() {
        println("========================================")
        println("   REPORTE DEL CURSO: $nombre")
        println("========================================")

        for (e in estudiantes) {
            println("Estudiante : ${e.nombre}")
            println("Notas      : ${e.notas}")
            println("Promedio   : ${String.format("%.2f", e.promedio())}")
            println("Nota alta  : ${e.notaMasAlta()}")
            println("Nota baja  : ${e.notaMasBaja()}")
            println("Nivel      : ${e.obtenerNivel()}")
            println("----------------------------------------")
        }

        println("Promedio general del curso: ${String.format("%.2f", promedioGeneral())}")
        println()

        val aprobados = estudiantesAprobados()
        println("Aprobados (${aprobados.size}):")
        for (e in aprobados) {
            println("  - ${e.nombre}: ${String.format("%.2f", e.promedio())}")
        }

        val reprobados = estudiantesReprobados()
        println("Reprobados (${reprobados.size}):")
        if (reprobados.isEmpty()) {
            println("  Ninguno")
        } else {
            for (e in reprobados) {
                println("  - ${e.nombre}: ${String.format("%.2f", e.promedio())}")
            }
        }

        val mejor = mejorEstudiante()
        println()
        println("Mejor estudiante: ${mejor.nombre} con ${String.format("%.2f", mejor.promedio())}")
        println("========================================")
    }
}