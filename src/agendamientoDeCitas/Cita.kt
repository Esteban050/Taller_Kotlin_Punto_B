package agendamientoDeCitas

data class Cita(
    val paciente: Paciente,
    val medico: Medico,
    val hora: Int
)
