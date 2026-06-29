package com.class4evs.di

import android.content.Context
import androidx.room.Room
import com.class4evs.data.local.database.Class4EVSDatabase
import com.class4evs.data.local.database.dao.AchievementDao
import com.class4evs.data.local.database.dao.ChallengeDao
import com.class4evs.data.local.database.dao.EconomyDao
import com.class4evs.data.local.database.dao.GameDao
import com.class4evs.data.local.database.dao.ProfileDao
import com.class4evs.data.local.database.dao.StatsDao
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
    fun provideDatabase(@ApplicationContext context: Context): Class4EVSDatabase =
        Room.databaseBuilder(context, Class4EVSDatabase::class.java, "class4evs.db")
            .fallbackToDestructiveMigration()
            .build()

    @Provides fun provideGameDao(db: Class4EVSDatabase): GameDao = db.gameDao()
    @Provides fun provideStatsDao(db: Class4EVSDatabase): StatsDao = db.statsDao()
    @Provides fun provideAchievementDao(db: Class4EVSDatabase): AchievementDao = db.achievementDao()
    @Provides fun provideChallengeDao(db: Class4EVSDatabase): ChallengeDao = db.challengeDao()
    @Provides fun provideEconomyDao(db: Class4EVSDatabase): EconomyDao = db.economyDao()
    @Provides fun provideProfileDao(db: Class4EVSDatabase): ProfileDao = db.profileDao()
}
