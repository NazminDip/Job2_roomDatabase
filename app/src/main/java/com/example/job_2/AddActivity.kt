package com.example.job_2

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

import androidx.lifecycle.ViewModelProvider
import com.example.job_2.databinding.ActivityAddBinding
import com.example.job_2.viewModel.UserViewModel

class AddActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAddBinding
    private lateinit var viewModel: UserViewModel

    private var userid = -1
    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityAddBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding = ActivityAddBinding.inflate(layoutInflater)
        setContentView(binding.root)



        viewModel = ViewModelProvider(this)[UserViewModel::class.java]


        userid =intent.getIntExtra("id",-1)

        if (userid!=-1){

            binding.nameET.setText(intent.getStringExtra("name"))
            binding.addressET.setText(intent.getStringExtra("address"))
            binding.phoneET.setText(intent.getStringExtra("phone"))


        }

        binding.saveBtn.setOnClickListener {
            val name = binding.nameET.text.toString()
            val address = binding.addressET.text.toString()
            val phone =binding.phoneET.text.toString()
             //VALIDATION
            if (name.isEmpty()) {
                binding.nameET.error = "enter your name"
                binding.nameET.requestFocus()
                return@setOnClickListener
            }

            if (address.isEmpty()) {
                binding.addressET.error = "enter your address"
                binding.addressET.requestFocus()
                return@setOnClickListener
            }

            if (phone.isEmpty()) {
                binding.phoneET.error = "enter your phone Number"
                binding.phoneET.requestFocus()
                return@setOnClickListener
            }
            // --- VALIDATION END ---
            if (userid== -1){
                //insert
                viewModel.insertFromViewModel(
                    User(name = name, address = address, phone = phone)
                )

            }else{
                //Update
                viewModel.updateFromViewModel(
                    User(id = userid, name = name, address = address, phone = phone)
                )
            }
            Toast.makeText(this@AddActivity, "data saved successfully", Toast.LENGTH_SHORT).show()
            finish()


        }


    }
}