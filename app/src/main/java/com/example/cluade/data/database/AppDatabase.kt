package com.example.cluade.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.cluade.data.database.dao.*
import com.example.cluade.data.database.entities.*

@Database(
    entities = [
        UsuarioEntity::class,
        RegistroDiarioEntity::class,
        PublicacionEntity::class,
        ResultadoTestEntity::class,
        EjercicioCompletadoEntity::class,
        PsicologoEntity::class,
        CitaEntity::class,
        ReporteAnonimoEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun usuarioDao(): UsuarioDao
    abstract fun registroDiarioDao(): RegistroDiarioDao
    abstract fun publicacionDao(): PublicacionDao
    abstract fun resultadoTestDao(): ResultadoTestDao
    abstract fun ejercicioCompletadoDao(): EjercicioCompletadoDao
    abstract fun psicologoDao(): PsicologoDao
    abstract fun citaDao(): CitaDao
    abstract fun reporteAnonimoDao(): ReporteAnonimoDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "sonrie_campeche_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
