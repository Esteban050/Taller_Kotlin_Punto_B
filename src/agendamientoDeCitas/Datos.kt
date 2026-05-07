package agendamientoDeCitas
/*
Se crea un archivo llamado Datos para la carga estatica de Medicos por buenas practicas, ya que
si se agregará a la clase Medico se rompería el principio de unica responsabilidad
*/

object Datos {
    val medicos: MutableList<Medico> = mutableListOf(
        Medico("Dr. Dieguito", "Cardiología"),
        Medico("Dra. Sam", "Pediatría"),
        Medico("Dr. Anita", "Neurología"),
        Medico("Dra. Papi Peñu", "Dermatología"),
        Medico("Dr. Arley", "Medicina General")
    )
}
