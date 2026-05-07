import agendamientoDeCitas.Cita
import agendamientoDeCitas.Menu
import agendamientoDeCitas.Paciente

fun main() {
    val pacientes: MutableList<Paciente> = mutableListOf()
    val citas: MutableList<Cita> = mutableListOf()

    var opcion: String
    do {
        println(
            """

            ===== SISTEMA DE CITAS MÉDICAS =====
            1. Registrar paciente
            2. Agendar cita
            3. Cancelar cita
            4. Ver resumen de citas
            0. Salir
            ====================================
            Seleccione una opción:
            """.
            trimIndent()
        )
        opcion = readln()
        when (opcion) {
            "1" -> Menu.registrarPaciente(pacientes)
            "2" -> Menu.agendarCita(pacientes, citas)
            "3" -> Menu.cancelarCita(citas)
            "4" -> Menu.mostrarResumen(citas)
            "0" -> println("Hasta luego.")
            else -> println("Opción inválida.")
        }
    } while (opcion != "0")
}
