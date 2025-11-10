package com.example.checklist

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var fab: FloatingActionButton
    private lateinit var adapter: ChecklistAdapter
    private val items = mutableListOf<ChecklistItem>()

    private val addItemLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val data: Intent? = result.data
            val item = data?.getSerializableExtra("newItem") as? ChecklistItem
            item?.let {
                items.add(it)
                adapter.submitList(items.toList()) // Usa toList() para criar uma nova lista, notificando o adapter
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)
        fab = findViewById(R.id.fab)

        adapter = ChecklistAdapter(
            onDeleteClick = { itemToDelete ->
                items.remove(itemToDelete)
                adapter.submitList(items.toList())
            },
            onCompletedClick = { updatedItem ->
                val index = items.indexOfFirst { it.id == updatedItem.id }
                if (index != -1) {
                    items[index] = updatedItem
                    // Não é necessário chamar submitList aqui, pois o conteúdo do item não afeta a DiffUtil da forma como está
                }
            }
        )

        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(this)

        fab.setOnClickListener {
            val intent = Intent(this, AddItemActivity::class.java)
            addItemLauncher.launch(intent)
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_change_language -> {
                showLanguageSelectionDialog()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun showLanguageSelectionDialog() {
        val languages = arrayOf("Português", "English", "Español")
        val currentLocale = resources.configuration.locales[0]
        val currentLanguageIndex = when (currentLocale.language) {
            "pt" -> 0
            "en" -> 1
            "es" -> 2
            else -> 0
        }

        AlertDialog.Builder(this)
            .setTitle(R.string.change_language)
            .setSingleChoiceItems(languages, currentLanguageIndex) { dialog, which ->
                val languageCode = when (which) {
                    0 -> "pt"
                    1 -> "en"
                    2 -> "es"
                    else -> "pt"
                }
                setLocale(languageCode)
                dialog.dismiss()
            }
            .create()
            .show()
    }

    private fun setLocale(languageCode: String) {
        val currentLocale = resources.configuration.locales[0]
        if (currentLocale.language == languageCode) {
            return
        }

        val locale = Locale(languageCode)
        Locale.setDefault(locale)
        val config = resources.configuration
        config.setLocale(locale)
        resources.updateConfiguration(config, resources.displayMetrics)
        recreate()
    }
}
