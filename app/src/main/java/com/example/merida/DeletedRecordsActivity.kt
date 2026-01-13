package com.example.merida

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DeletedRecordsActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_deleted_records)

        val tvRegistrosDeletados: TextView = findViewById(R.id.tvRegistrosDeletados)

        val registrosDeletados = intent.getStringArrayListExtra("registrosDeletados") ?: arrayListOf()

        if (registrosDeletados.isEmpty()) {
            tvRegistrosDeletados.text = "Nenhum registro deletado até agora."
        } else {
            tvRegistrosDeletados.text = "Registros deletados:\n\n" + registrosDeletados.joinToString("\n\n") { "🗑️ $it" }
        }
    }
}
