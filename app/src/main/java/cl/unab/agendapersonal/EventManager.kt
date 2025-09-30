package cl.unab.agendapersonal

// Gestor de eventos: Contiene la lista mutable y funciones para crear y listar
class EventManager {
    private val events = mutableListOf<Event>()

    // Lambda para crear un evento
    val createEvent: (String, String, String?) -> Event = {title, dateString, description ->
        val event = Event.create(title, dateString, description)

        // Agrega a la lista de eventos
        event.also { events.add(it) }
    }

    // Devuelve todos los eventos registrados
    fun listEvent(): List<Event> = events.toList()

    // Ordena los eventos por el titulo
    fun sortByTitle(): List<Event> = events.sortedBy { it.title.lowercase() }
}