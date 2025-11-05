package com.puji.staffmanagementapp.di

import com.puji.staffmanagementapp.core.util.DefaultDispatcherProvider
import com.puji.staffmanagementapp.core.util.DispatcherProvider
import com.puji.staffmanagementapp.data.remote.api.ReqResApi
import com.puji.staffmanagementapp.data.repository.AuthRepositoryImpl
import com.puji.staffmanagementapp.data.repository.StaffRepositoryImpl
import com.puji.staffmanagementapp.domain.repository.AuthRepository
import com.puji.staffmanagementapp.domain.repository.StaffRepository
import com.puji.staffmanagementapp.domain.usecase.GetStaffPageUseCase
import com.puji.staffmanagementapp.domain.usecase.LoginUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDispatcherProvider(): DispatcherProvider = DefaultDispatcherProvider()

    @Provides
    @Singleton
    fun provideAuthRepository(
        api: ReqResApi,
        dispatcherProvider: DispatcherProvider
    ): AuthRepository = AuthRepositoryImpl(api, dispatcherProvider)

    @Provides
    @Singleton
    fun provideStaffRepository(
        api: ReqResApi,
        dispatcherProvider: DispatcherProvider
    ): StaffRepository = StaffRepositoryImpl(api, dispatcherProvider)

    @Provides
    @Singleton
    fun provideLoginUseCase(
        authRepository: AuthRepository
    ): LoginUseCase = LoginUseCase(authRepository)

    @Provides
    @Singleton
    fun provideGetStaffPageUseCase(
        staffRepository: StaffRepository
    ): GetStaffPageUseCase = GetStaffPageUseCase(staffRepository)
}
