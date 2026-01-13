package com.example.merida

import android.app.DatePickerDialog
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.text.SimpleDateFormat
import java.util.*

class MainActivity : AppCompatActivity() {

    private lateinit var btnRegistrar: Button
    private lateinit var btnDeletar: Button
    private lateinit var btnVerDeletados: Button
    private lateinit var tvRegistros: TextView
    private lateinit var tvQuantidade: TextView
    private lateinit var spinnerHumor: Spinner

    private val registros = mutableListOf<String>()
    private val registrosDeletados = mutableListOf<String>()

    private val prefs by lazy { getSharedPreferences("dados", Context.MODE_PRIVATE) }
    private val gson = Gson()
    private val chaveRegistros = "registros"
    private val chaveDeletados = "registros_deletados"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        btnRegistrar = findViewById(R.id.btnRegistrar)
        btnDeletar = findViewById(R.id.btnDeletar)
        btnVerDeletados = findViewById(R.id.btnVerDeletados)
        tvRegistros = findViewById(R.id.tvRegistros)
        tvQuantidade = findViewById(R.id.tvQuantidade)
        spinnerHumor = findViewById(R.id.spinnerHumor)

        val humores = listOf(
            "😂 Feliz pra caramba", "😭 Chorando sem motivo", "😡 P da vida",
            "😴 Querendo dormir", "🍫 Querendo chocolate", "🤪 Tô doida",
            "😍 Apaixonada", "🤢 Enjoada"
        )
        val adapter = ArrayAdapter(this, R.layout.spinner_item_black, humores)
        adapter.setDropDownViewResource(R.layout.spinner_item_black)
        spinnerHumor.adapter = adapter

        carregarRegistros()

        btnRegistrar.setOnClickListener {
            mostrarDialogoRegistro()
        }

        btnDeletar.setOnClickListener {
            registrosDeletados.addAll(registros)
            registros.clear()
            salvarRegistros()
            atualizarRegistros()
            atualizarQuantidade()
        }

        btnVerDeletados.setOnClickListener {
            val intent = Intent(this, DeletedRecordsActivity::class.java)
            // Passar registros deletados via Intent
            intent.putStringArrayListExtra("registrosDeletados", ArrayList(registrosDeletados))
            startActivity(intent)
        }

        atualizarQuantidade()
        atualizarRegistros()
    }

    private fun mostrarDialogoRegistro() {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Registrar Ciclo")

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        val padding = (16 * resources.displayMetrics.density).toInt()
        layout.setPadding(padding, padding, padding, padding)

        val btnData = Button(this)
        val dataSelecionada = Calendar.getInstance()
        val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        btnData.text = "Data: ${sdf.format(dataSelecionada.time)}"
        btnData.setOnClickListener {
            val dpd = DatePickerDialog(this,
                { _, year, month, dayOfMonth ->
                    dataSelecionada.set(year, month, dayOfMonth)
                    btnData.text = "Data: ${sdf.format(dataSelecionada.time)}"
                },
                dataSelecionada.get(Calendar.YEAR),
                dataSelecionada.get(Calendar.MONTH),
                dataSelecionada.get(Calendar.DAY_OF_MONTH)
            )
            dpd.show()
        }

        val etSintomas = EditText(this)
        etSintomas.hint = "Sintomas (opcional)"

        val cbPilulaTomada = CheckBox(this)
        cbPilulaTomada.text = "Pílula tomada?"

        layout.addView(btnData)
        layout.addView(etSintomas)
        layout.addView(cbPilulaTomada)

        builder.setView(layout)

        builder.setPositiveButton("Registrar") { _, _ ->
            val dataFormatada = sdf.format(dataSelecionada.time)
            val sintomasTexto = etSintomas.text.toString()
            val humorSelecionado = spinnerHumor.selectedItem.toString()
            val pilulaTomada = cbPilulaTomada.isChecked
            val statusPilula = if (pilulaTomada) "Sim" else "Não"

            var registro = "Data: $dataFormatada"
            if (sintomasTexto.isNotBlank()) {
                registro += " | Sintomas: $sintomasTexto"
            }
            registro += " | Humor: $humorSelecionado | Pílula: $statusPilula"

            registros.add(registro)
            salvarRegistros()
            atualizarRegistros()
            atualizarQuantidade()
        }

        builder.setNegativeButton("Cancelar", null)
        builder.show()
    }

    private fun atualizarRegistros() {
        if (registros.isEmpty()) {
            tvRegistros.text = "Registros: Nenhum"
        } else {
            tvRegistros.text = "Registros:\n" + registros.joinToString("\n\n") { "❤️ $it" }
        }
    }

    private fun atualizarQuantidade() {
        tvQuantidade.text = "${registros.size} dias"
    }

    private fun salvarRegistros() {
        val editor = prefs.edit()
        editor.putString(chaveRegistros, gson.toJson(registros))
        editor.putString(chaveDeletados, gson.toJson(registrosDeletados))
        editor.apply()
    }

    private fun carregarRegistros() {
        val tipoLista = object : TypeToken<MutableList<String>>() {}.type
        prefs.getString(chaveRegistros, null)?.let {
            registros.clear()
            registros.addAll(gson.fromJson(it, tipoLista))
        }
        prefs.getString(chaveDeletados, null)?.let {
            registrosDeletados.clear()
            registrosDeletados.addAll(gson.fromJson(it, tipoLista))
        }
    }
}