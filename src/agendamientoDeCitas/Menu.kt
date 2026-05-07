package agendamientoDeCitas

object Menu {

    fun registrarPaciente(pacientes: MutableList<Paciente>) {
        println("Nombre: ")
        val nombre = readln()
        println("Documento: ")
        val documento = readln()
        println("EPS: ")
        val eps = readln()
        pacientes.add(Paciente(nombre, documento, eps))
        println("Paciente registrado exitosamente.")
    }

    fun agendarCita(pacientes: MutableList<Paciente>, citas: MutableList<Cita>) {
        if (pacientes.isEmpty()) {
            println("No hay pacientes registrados.")
            return
        }

        // Seleccionar paciente por documento
        println("\nIngrese el documento del paciente:")
        val documento = readln()
        val paciente = pacientes.find { it.documento == documento }
        if (paciente == null) {
            println("Paciente no encontrado.")
            return
        }

        // Seleccionar especialidad
        val especialidades = Datos.medicos.map { it.especialidad }.distinct()
        println("\nEspecialidades disponibles:")
        especialidades.forEachIndexed { i, especialidad -> println("${i + 1}. $especialidad") }
        val indiceEspecialidad = readln().toIntOrNull()?.minus(1)
        if (indiceEspecialidad == null || indiceEspecialidad !in especialidades.indices) {
            println("Opción inválida.")
            return
        }
        val especialidadElegida = especialidades[indiceEspecialidad]

        // Seleccionar médico
        val medicosFiltrados = Datos.medicos.filter { it.especialidad == especialidadElegida }
        println("\nMédicos disponibles:")
        println("\nDigite el numero del medico de su preferencia:")
        medicosFiltrados.forEachIndexed { i, medico ->
            println("${i + 1}. ${medico.nombre} — Horarios: ${medico.horariosDisponibles}")
        }

        val indiceMedico = readln().toIntOrNull()?.minus(1)
        if (indiceMedico == null || indiceMedico !in medicosFiltrados.indices) {
            println("Opción inválida.")
            return
        }
        val medico = medicosFiltrados[indiceMedico]

        // Seleccionar hora
        if (medico.horariosDisponibles.isEmpty()) {
            println("El médico no tiene horarios disponibles.")
            return
        }
        println("\nHorarios disponibles: ${medico.horariosDisponibles}")
        println("Ingrese la hora:")
        val hora = readln().toIntOrNull()
        if (hora == null || hora !in medico.horariosDisponibles) {
            println("Hora inválida o no disponible.")
            return
        }

        medico.horariosDisponibles.remove(hora)
        citas.add(Cita(paciente, medico, hora))
        println("Cita agendada: ${paciente.nombre} con ${medico.nombre} a las $hora:00.")
    }

    fun cancelarCita(citas: MutableList<Cita>) {
        if (citas.isEmpty()) {
            println("No hay citas registradas.")
            return
        }

        println("\nIngrese el documento del paciente para cancelar su cita:")
        val documento = readln()
        val cita = citas.find { it.paciente.documento == documento }
        if (cita == null) {
            println("No se encontró una cita para ese documento.")
            return
        }

        cita.medico.horariosDisponibles.add(cita.hora)
        cita.medico.horariosDisponibles.sort()
        citas.remove(cita)
        println("Cita cancelada. Hora ${cita.hora}:00 liberada para ${cita.medico.nombre}.")
    }

    fun mostrarResumen(citas: MutableList<Cita>) {
        if (citas.isEmpty()) {
            println("No hay citas programadas.")
            return
        }

        println("\n===== RESUMEN DE CITAS =====")
        citas.forEach { cita ->
            println(
                """
                Paciente:    ${cita.paciente.nombre}
                Médico:      ${cita.medico.nombre}
                Especialidad:${cita.medico.especialidad}
                Hora:        ${cita.hora}:00
                ----------------------------
                """.trimIndent()
            )
        }
    }
}
