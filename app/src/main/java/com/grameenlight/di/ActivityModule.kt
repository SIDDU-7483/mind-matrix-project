package com.grameenlight.di

import android.app.Activity
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

interface ActivityProvider {
    var activity: Activity?
}

@Module
@InstallIn(SingletonComponent::class)
object ActivityModule {

    @Provides
    @Singleton
    fun provideActivityProvider(): ActivityProvider {
        return object : ActivityProvider {
            override var activity: Activity? = null
        }
    }
}
