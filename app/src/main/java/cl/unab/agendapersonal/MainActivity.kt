package cl.unab.agendapersonal

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import cl.unab.agendapersonal.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    lateinit var binding: ActivityMainBinding
    val eventManager = EventManager()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        // Inicializacion de binding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        // Se añaden eventos a la lista de eventos
        eventManager.createEvent("Entregar proyecto", "30-09-2025", null)
        eventManager.createEvent("Cumpleaños", "1-10-2025", "Comprar regalo")
        eventManager.createEvent("Medico", "2-10-2025", "Ir en ayuno")

        binding.add.setOnClickListener{
            val title = binding.title.text.toString()
            val date = binding.date.text.toString()
            val description = binding.description.text.toString()

            if(title.isNotEmpty() && date.isNotEmpty()){
                val event = eventManager.createEvent(title, date, description)

                Toast.makeText(this, "Evento agregado: ${event.title}", Toast.LENGTH_LONG).show()

                binding.title.text.clear()
                binding.date.text.clear()
                binding.description.text.clear()
            }
        }

        // Funcion para imprimir lista de eventos
        fun List<Event>.toPrettyString(): String{
            return this.joinToString(separator = "\n\n"){ event ->
                """                    
                 Evento #${event.id}: ${event.title}
                 Fecha: ${event.date}
                 Descripcion: ${event.description?: "Sin descripcion"}
                """.trimIndent()
            }
        }

        // Listar eventos
        binding.list.setOnClickListener{
            println("\n==== Lista de eventos ====")
            println(eventManager.listEvent().toPrettyString())
        }

        // Ordenar eventos por titulo
        binding.sort.setOnClickListener{
            println("\n==== Lista de eventos ordenados por titulo ====")
            println(eventManager.sortByTitle().toPrettyString())
        }
    }
}