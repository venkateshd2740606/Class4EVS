package com.class4evs.di

import com.class4evs.data.repository.ChallengeRepositoryImpl
import com.class4evs.data.repository.GameRepositoryImpl
import com.class4evs.data.repository.PreferencesRepositoryImpl
import com.class4evs.data.repository.ProgressionRepositoryImpl
import com.class4evs.domain.repository.ChallengeRepository
import com.class4evs.domain.repository.GameRepository
import com.class4evs.domain.repository.PreferencesRepository
import com.class4evs.domain.repository.ProgressionRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds @Singleton abstract fun bindGameRepository(impl: GameRepositoryImpl): GameRepository
    @Binds @Singleton abstract fun bindChallengeRepository(impl: ChallengeRepositoryImpl): ChallengeRepository
    @Binds @Singleton abstract fun bindProgressionRepository(impl: ProgressionRepositoryImpl): ProgressionRepository
    @Binds @Singleton abstract fun bindPreferencesRepository(impl: PreferencesRepositoryImpl): PreferencesRepository
}
