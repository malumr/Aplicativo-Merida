package com.example.merida

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.merida.data.RegistroDatabase
import kotlinx.coroutines.launch

class HistoricoActivity : AppCompatActivity() {

    private lateinit var tvHistorico: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_historico)

        tvHistorico = findViewById(R.id.tvHistorico)

        val db = RegistroDatabase.getDatabase(this)

        lifecycleScope.launch {
            val registros = db.registroDao().getTodos()
            val texto = registros.joinToString("\n\n") { "🗑️ ${it.conteudo}" }
            tvHistorico.text = if (texto.isBlank()) "Nada foi deletado ainda." else texto
        }
    }
}
