package com.example.room01

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.room.Room
import com.example.room01.database.AppDatabase
import com.example.room01.database.dao.UserDao
import com.example.room01.database.entities.User

class MainActivity : AppCompatActivity() {

    private lateinit var userDao: UserDao
    private lateinit var textoLista: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "user_database"
        )
            .allowMainThreadQueries()
            .build()

        userDao = db.userDao()

        val FirstName = findViewById<EditText>(R.id.edit_text_firstname)
        val LastName = findViewById<EditText>(R.id.edit_text_lastname)
        val Age = findViewById<EditText>(R.id.edit_text_age)
        val botaoSalvar = findViewById<Button>(R.id.botao_salvar)
        textoLista = findViewById(R.id.text_view_lista)

        botaoSalvar.setOnClickListener {
            val nome = FirstName.text.toString()
            val sobrenome = LastName.text.toString()
            val idadeStr = Age.text.toString()

            val novoUsuario = User(
                firstName = nome,
                lastName = sobrenome,
                age = idadeStr.toIntOrNull() ?: 0
            )
            userDao.inserir(novoUsuario)

            Toast.makeText(this, "Salvo!", Toast.LENGTH_SHORT).show()

            FirstName.text.clear()
            LastName.text.clear()
            Age.text.clear()

            atualizarListaDeUsuarios()
        }
    }

    override fun onResume() {
        super.onResume()
        atualizarListaDeUsuarios()
    }

    private fun atualizarListaDeUsuarios() {
        val todosUsuarios = userDao.getAll()

        if (todosUsuarios.isEmpty()) {
            textoLista.text = "Nenhum usuário salvo."
        } else {
            var textoDaLista = ""
            todosUsuarios.forEach { usuario ->
                textoDaLista += "ID: ${usuario.id} - ${usuario.firstName} ${usuario.lastName}\n"
            }
            textoLista.text = textoDaLista
        }
    }
}