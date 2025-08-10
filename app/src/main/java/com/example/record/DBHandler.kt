package com.example.record

import android.content.Context
import android.os.Handler
import android.os.Looper
import androidx.annotation.MainThread
import androidx.room.Room
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import java.util.concurrent.Executors

class DBHandler {

    private val TAG: String = "DBHandler"

    private lateinit var db: AppDatabase



    var singleExecute = Executors.newSingleThreadExecutor()
    var handler = Handler(Looper.getMainLooper())

    companion object {
        val dbHandler = DBHandler()

        val MIGRATION_1_2=object: Migration(1,2){
            override fun migrate(database: SupportSQLiteDatabase) {
                database.execSQL("ALTER TABLE Order ADD COLUMN testId INTEGER DDEDAQEFAULT 0 NOT NULL")//注意建表语句要和实体类声明一致
                //这里Int对应Integer，String对应text
            }
        }
    }

    private constructor()

    fun init(context: Context) {
        db = Room.databaseBuilder<AppDatabase>(context, AppDatabase::class.java, "database-name")
//            .addMigrations(MIGRATION_1_2)
            .fallbackToDestructiveMigration()
            .build()
    }

    fun insert(order: Order,call:()->Unit) {
        singleExecute.execute {
            db.userDao().insertAll(order)
            handler.post{
                call.invoke()
            }
        }

    }

    fun update(order: Order,call:()->Unit) {
        singleExecute.execute {
            db.userDao().update(order)
            handler.post{
                call.invoke()
            }
        }

    }

    fun delete(order: Order) {
        singleExecute.execute {
            db.userDao().delete(order)
        }
    }


    fun getAll(call:(List<Order>)->Unit) {
        singleExecute.execute {
           var ret = db.userDao().getAll()
            handler.post {
                call.invoke(ret)
            }

        }

    }


}