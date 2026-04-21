package com.example.job_2.viewModel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.job_2.AppDatabase
import com.example.job_2.User
import com.example.job_2.UserRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
class UserViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: UserRepository
    val usersLiveData = MutableLiveData<List<User>>()

    init {

        val dao = AppDatabase.getDatabase(application).userDao()
        repository = UserRepository(dao)
        loadUsersFromViewModel()
    }

    fun loadUsersFromViewModel() {
        viewModelScope.launch(Dispatchers.IO) {
            val users = repository.getAllUsersFromRepo()
            withContext(Dispatchers.Main) {
                usersLiveData.value = users
            }
        }
    }

    //INSERT

    fun insertFromViewModel(user: User) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.insert(user)
            loadUsersFromViewModel()
        }
    }

    //Update
    fun updateFromViewModel(user: User) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.update(user)
            loadUsersFromViewModel()
        }
    }

    // DELETE
    fun deleteFromViewModel(user: User) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.delete(user)
            loadUsersFromViewModel()
        }

    }


}