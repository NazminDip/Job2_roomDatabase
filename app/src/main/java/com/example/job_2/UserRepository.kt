package com.example.job_2

import com.example.job_2.Dao.UserDao

class UserRepository(private val userDao: UserDao) {

    suspend fun getAllUsersFromRepo(): List<User> {
        return userDao.getAllUsers()
    }

    suspend fun insert(user: User) {
        userDao.insert(user)
    }

    suspend fun update(user: User) {
        userDao.update(user)
    }

    suspend fun delete(user: User) {
        userDao.delete(user)
    }


}