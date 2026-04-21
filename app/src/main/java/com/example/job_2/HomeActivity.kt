package com.example.job_2

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.job_2.databinding.ActivityHomeBinding
import com.example.job_2.viewModel.UserViewModel
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class HomeActivity : AppCompatActivity() {
    private lateinit var binding: ActivityHomeBinding
    private lateinit var viewModel: UserViewModel
    private lateinit var adapter: UserAdapter
    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        binding.btnAdd.setOnClickListener {
            startActivity(Intent(this, AddActivity::class.java))
        }
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        viewModel = ViewModelProvider(this)[UserViewModel::class.java]//what is viewModel Provider
        viewModel.usersLiveData.observe(this) { list ->
            binding.countTv.text = "Total users : ${list.size}"

            val adapter = UserAdapter(
                list,
                onEdit = { user ->
                    val intent = Intent(this@HomeActivity, AddActivity::class.java)
                    intent.putExtra("id", user.id)
                    intent.putExtra("name", user.name)
                    intent.putExtra("address", user.address)
                    intent.putExtra("phone", user.phone)
                    startActivity(intent)

                },
                onDelete = { user ->
                    val view = layoutInflater.inflate(R.layout.dialog_delete, null)
                    val dialog = MaterialAlertDialogBuilder(this)
                        .setView(view)
                        .create()
                    view.findViewById<Button>(R.id.btnConfirmDelete).setOnClickListener {
                        viewModel.deleteFromViewModel(user)
                        dialog.dismiss()
                    }
                    dialog.show()
                }
            )
            binding.recyclerView.adapter = adapter
        }







    }
    override fun onResume() {
        super.onResume()
        viewModel.loadUsersFromViewModel()
    }
}