package com.example.starwarsplanetsapp.di

import android.content.Context
import com.example.starwarsplanetsapp.data.local.PlanetDao
import com.example.starwarsplanetsapp.data.local.StarWarsDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideStarWarsDatabase(@ApplicationContext context: Context): StarWarsDatabase {
        return StarWarsDatabase.getDatabase(context)
    }

    @Provides
    fun providePlanetDao(database: StarWarsDatabase): PlanetDao {
        return database.planetDao()
    }
}
