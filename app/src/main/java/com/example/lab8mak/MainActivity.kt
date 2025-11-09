package com.example.lab8mak // Замініть на ваш пакет

import android.graphics.Color
import android.os.Bundle
import android.view.ContextMenu
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.AbsListView
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.PopupMenu
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var textViewForContext: TextView
    private lateinit var listViewForCAM: ListView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // --- Завдання 3: Налаштування Context Menu ---
        textViewForContext = findViewById(R.id.textViewForContext)
        registerForContextMenu(textViewForContext) // Реєструємо View для Context Menu

        // --- Завдання 4: Налаштування Contextual Action Mode (CAM) ---
        listViewForCAM = findViewById(R.id.listViewForCAM)
        setupListView()
    }

    // ===================================================================
    // ЗАВДАННЯ 1: OPTIONS MENU (Меню опцій)
    // ===================================================================

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.options_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.opt_save -> {
                showToast("Натиснуто: Зберегти")
                true
            }
            R.id.opt_share -> {
                showToast("Натиснуто: Поділитися")
                true
            }
            R.id.opt_delete -> {
                showToast("Натиснуто: Видалити")
                true
            }
            R.id.opt_settings -> {
                showToast("Натиснуто: Налаштування")
                true
            }
            R.id.opt_sort -> {
                // --- ЗАВДАННЯ 2: POPUP MENU ---
                val anchorView = findViewById<View>(R.id.opt_sort) ?: textViewForContext
                showPopupMenu(anchorView)
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    // ===================================================================
    // ЗАВДАННЯ 2: POPUP MENU (Підменю)
    // ===================================================================

    private fun showPopupMenu(anchorView: View) {
        val popup = PopupMenu(this, anchorView)
        popup.menuInflater.inflate(R.menu.popup_menu, popup.menu)

        popup.setOnMenuItemClickListener { item ->
            when (item.itemId) {
                R.id.popup_sort_az -> showToast("Сортування: A-Z")
                R.id.popup_sort_za -> showToast("Сортування: Z-A")
                R.id.popup_sort_date -> showToast("Сортування: за датою")
                R.id.popup_sort_size -> showToast("Сортування: за розміром")
                R.id.popup_sort_default -> showToast("Сортування: за замовчуванням")
            }
            true
        }
        popup.show()
    }

    // ===================================================================
    // ЗАВДАННЯ 3: CONTEXT MENU (Контекстне меню)
    // ===================================================================

    override fun onCreateContextMenu(
        menu: ContextMenu?,
        v: View?,
        menuInfo: ContextMenu.ContextMenuInfo?
    ) {
        super.onCreateContextMenu(menu, v, menuInfo)
        if (v?.id == R.id.textViewForContext) {
            menuInflater.inflate(R.menu.context_menu, menu)
            menu?.setHeaderTitle("Виберіть колір тексту")
        }
    }

    override fun onContextItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.ctx_color_red -> textViewForContext.setTextColor(Color.RED)
            R.id.ctx_color_green -> textViewForContext.setTextColor(Color.GREEN)
            R.id.ctx_color_blue -> textViewForContext.setTextColor(Color.BLUE)
            R.id.ctx_color_yellow -> textViewForContext.setTextColor(Color.YELLOW)
            R.id.ctx_color_black -> textViewForContext.setTextColor(Color.BLACK)
            else -> return super.onContextItemSelected(item)
        }
        return true
    }

    // ===================================================================
    // ЗАВДАННЯ 4: CONTEXTUAL ACTION MODE (Контекстний режим дій)
    // ===================================================================

    private fun setupListView() {
        val items = (1..20).map { "Елемент списку $it" }
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_activated_1, items)
        listViewForCAM.adapter = adapter

        listViewForCAM.choiceMode = ListView.CHOICE_MODE_MULTIPLE_MODAL

        listViewForCAM.setMultiChoiceModeListener(object : AbsListView.MultiChoiceModeListener {

            override fun onCreateActionMode(mode: android.view.ActionMode?, menu: Menu?): Boolean {
                mode?.menuInflater?.inflate(R.menu.cam_menu, menu)
                mode?.title = "Вибрано"
                return true
            }

            override fun onPrepareActionMode(mode: android.view.ActionMode?, menu: Menu?): Boolean {
                return false
            }

            override fun onActionItemClicked(mode: android.view.ActionMode?, item: MenuItem?): Boolean {
                when (item?.itemId) {
                    R.id.cam_delete -> showToast("Видалення... (імітація)")
                    R.id.cam_share -> showToast("Поширення... (імітація)")
                    R.id.cam_copy -> showToast("Копіювання... (імітація)")
                    R.id.cam_select_all -> {
                        for (i in 0 until listViewForCAM.count) {
                            listViewForCAM.setItemChecked(i, true)
                        }
                    }
                    R.id.cam_archive -> showToast("Архівування... (імітація)")
                }
                return true
            }

            override fun onDestroyActionMode(mode: android.view.ActionMode?) {
            }

            override fun onItemCheckedStateChanged(
                mode: android.view.ActionMode?,
                position: Int,
                id: Long,
                checked: Boolean
            ) {
                val checkedCount = listViewForCAM.checkedItemCount
                mode?.title = "$checkedCount вибрано"
            }
        })
    }


    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}