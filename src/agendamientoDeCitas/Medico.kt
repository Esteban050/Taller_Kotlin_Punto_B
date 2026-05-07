package agendamientoDeCitas

data class Medico(
    val nombre: String,
    val especialidad: String,
    val horariosDisponibles: MutableList<Int> = mutableListOf(8, 9, 10, 11, 12, 13, 14, 15, 16, 17)
)
