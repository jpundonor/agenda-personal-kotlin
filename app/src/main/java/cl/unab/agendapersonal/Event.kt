package cl.unab.agendapersonal

import java.time.LocalDate
import java.time.format.DateTimeFormatter

data class Event(
    val id: Int,
    val title: String,
    val date: String,
    val description: String?
) {
    companion object {
        // Companion Object que actua como fabrica de objetos
        fun create(title: String, dateString: String, description: String?): Event{
            // Interoperabilidad con Java: se llama a IdGenerator escrito en Java
            val id = IdGenerator.nextId()
            return Event(id, title, dateString, description)
        }

    }
}
