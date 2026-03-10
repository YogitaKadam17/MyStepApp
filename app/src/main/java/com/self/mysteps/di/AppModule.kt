package com.self.mysteps.di

import android.content.Context
import androidx.room.Room
import com.self.mysteps.data.local.StepDao
import com.self.mysteps.data.local.StepDatabase
import com.self.mysteps.data.repository.StepRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext context: Context
    ): StepDatabase {
        return Room.databaseBuilder(
            context,
            StepDatabase::class.java,
            "steps_db"
        ).build()
    }


    @Provides
    fun providesStepDao(db: StepDatabase): StepDao {
        return db.stepDao()
    }

    @Provides
    @Singleton
    fun provideStepsRepository(dao: StepDao): StepRepository {
        return StepRepository(dao)
    }

}
