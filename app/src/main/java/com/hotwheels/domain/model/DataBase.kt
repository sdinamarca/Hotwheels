package com.hotwheels.domain.model

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.hotwheels.domain.data.AutoDao

@Database(entities = [AutosModel::class], version = 1, exportSchema = false)
abstract class HotwheelsDb : RoomDatabase() {
    abstract fun autoDao(): AutoDao

    companion object {
        @Volatile
        private var INSTANCE: HotwheelsDb? = null

        fun getDatabase(context: Context): HotwheelsDb {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    HotwheelsDb::class.java,
                    "hotwheels_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}

