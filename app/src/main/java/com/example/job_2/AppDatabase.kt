package com.example.job_2

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.job_2.Dao.UserDao

@Database(entities = [User::class], version =  1)
abstract class AppDatabase : RoomDatabase() {
    abstract  fun userDao(): UserDao
    companion object{
  private  var INSTANCE : AppDatabase ?=null
        fun getDatabase(context: Context): AppDatabase{

            if(INSTANCE==null){
                INSTANCE= Room.databaseBuilder(context.applicationContext,
                    klass = AppDatabase:: class.java, name = "user_db"

                    ).allowMainThreadQueries()
                    .build()

            }
            return  INSTANCE!!
        }


    }
}