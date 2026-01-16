package com.project.d2.core

import com.project.d2.data.repository.ProductsRepository
import com.project.d2.data.repository.ProductsRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    abstract fun providesRepository(
        repositoryImpl: ProductsRepositoryImpl
    ): ProductsRepository

}