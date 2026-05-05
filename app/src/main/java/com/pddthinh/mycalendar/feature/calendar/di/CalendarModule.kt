package com.pddthinh.mycalendar.feature.calendar.di

import com.pddthinh.mycalendar.repository.DateTimeRepo
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class CalendarModule {
    @Provides
    @Singleton
    fun provideDateTimeRepo(): DateTimeRepo = DateTimeRepo()
}