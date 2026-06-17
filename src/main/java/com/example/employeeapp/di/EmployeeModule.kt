package com.example.employeeapp.di

import com.example.employeeapp.data.repository.FirebaseRepositoryImpl
import com.example.employeeapp.data.repository.RoomRepositoryImpl
import com.example.employeeapp.domain.repository.IEmployeeRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@InstallIn(SingletonComponent::class)
@Module
class EmployeeModule {

    @RoomQualifier
    @Provides
    fun providesRoomRepository(roomRepositoryImpl: RoomRepositoryImpl): IEmployeeRepository {
        return roomRepositoryImpl
    }

    @FirebaseQualifier
    @Provides
    fun providesFirebaseRepository(firebaseRepositoryImpl: FirebaseRepositoryImpl): IEmployeeRepository {
        return firebaseRepositoryImpl
    }
}