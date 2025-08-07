package br.com.alura.ceep.di.modules

import android.content.Context
import androidx.room.Room
import br.com.alura.ceep.database.AppDatabase
import br.com.alura.ceep.database.dao.NoteDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

private const val DATABASE_NAME= "ceep.db"

@Module // indicando que o hilt é o módulo
@InstallIn(SingletonComponent::class) // indicado onde o módulo vai ser utilizado/instalado
class DataBaseModule {

    @Provides
    fun provideNoteDao(db: AppDatabase): NoteDao {
        return db.getNoteDao()
    }

    @Singleton
    @Provides
    //instanciando NoteDao
    fun provideAppDatabse(
        @ApplicationContext context: Context
    ): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            DATABASE_NAME
        ).build()
    }
}