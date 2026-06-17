package com.example.employeeapp.di

import android.content.Context
import com.example.employeeapp.data.room.EmployeeDAO
import com.example.employeeapp.data.room.EmployeeDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@InstallIn(SingletonComponent::class)
@Module
class DatabaseModule {

    @Singleton
    @Provides
    fun provideDatabase(@ApplicationContext context: Context): EmployeeDatabase {
        return EmployeeDatabase.getDatabase(context)
    }

    @Singleton
    @Provides
    fun providesDao(@ApplicationContext context: Context): EmployeeDAO {
        return EmployeeDatabase.getDatabase(context).employeeDao()
    }
}