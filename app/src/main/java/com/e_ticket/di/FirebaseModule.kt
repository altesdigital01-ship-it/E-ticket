package com.e_ticket.di

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.messaging.FirebaseMessaging
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object FirebaseModule {

    @Provides
    @Singleton
    fun provideFirebaseAuth(): FirebaseAuth = FirebaseAuth.getInstance()

    @Provides
    @Singleton
    fun provideFirestore(): FirebaseFirestore = FirebaseFirestore.getInstance()

    @Provides
    @Singleton
    fun provideFirebaseMessaging(): FirebaseMessaging = FirebaseMessaging.getInstance()

    @Provides
    @Singleton
    fun provideAuthRepository(
        auth: FirebaseAuth,
        firestore: FirebaseFirestore
    ): com.e_ticket.domain.repository.AuthRepository = 
        com.e_ticket.data.repository.AuthRepositoryImpl(auth, firestore)

    @Provides
    @Singleton
    fun provideTripRepository(
        firestore: FirebaseFirestore
    ): com.e_ticket.domain.repository.TripRepository =
        com.e_ticket.data.repository.TripRepositoryImpl(firestore)

    @Provides
    @Singleton
    fun provideParcelRepository(
        firestore: FirebaseFirestore
    ): com.e_ticket.domain.repository.ParcelRepository =
        com.e_ticket.data.repository.ParcelRepositoryImpl(firestore)
}
