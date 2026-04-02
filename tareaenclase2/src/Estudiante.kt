class Estudiante(
    val nombre: String,
    val notas: MutableList<Double> = mutableListOf()
) {
    fun promedio(): Double {
        if (notas.isEmpty()) return 0.0
        return notas.sum() / notas.size
    }

    fun notaMasAlta(): Double {
        return notas.max()
    }

    fun notaMasBaja(): Double {
        return notas.min()
    }

    fun obtenerNivel(): String {
        return when {
            promedio() >= 90 -> "Excelente"
            promedio() >= 60 -> "Aprobado"
            else             -> "Reprobado"
        }
    }

    fun agregarNota(nota: Double) {
        if (nota < 0 || nota > 100) {
            println("Nota invalida: $nota (debe estar entre 0 y 100)")
            return
        }
        notas.add(nota)
    }
}