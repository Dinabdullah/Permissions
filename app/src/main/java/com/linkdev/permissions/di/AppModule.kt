package com.linkdev.permissions.di

import android.content.Context
import com.linkdev.permissions.utils.ImageDecoderHelper
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class AppModule {
    @Provides
    @Singleton
    fun provideMyHelperClass(@ApplicationContext context: Context): ImageDecoderHelper {
        return ImageDecoderHelper(context)
    }
}