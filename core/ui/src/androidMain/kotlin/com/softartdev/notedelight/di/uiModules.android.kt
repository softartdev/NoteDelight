package com.softartdev.notedelight.di

import com.softartdev.notedelight.interactor.AdaptiveInteractor
import com.softartdev.notedelight.interactor.AndroidBiometricInteractor
import com.softartdev.notedelight.interactor.AndroidShareInteractor
import com.softartdev.notedelight.interactor.AutofillInteractor
import com.softartdev.notedelight.interactor.AutofillInteractorImpl
import com.softartdev.notedelight.interactor.BiometricInteractor
import com.softartdev.notedelight.interactor.LocaleInteractor
import com.softartdev.notedelight.interactor.ShareInteractor
import com.softartdev.notedelight.interactor.SnackbarInteractor
import com.softartdev.notedelight.interactor.SnackbarInteractorImpl
import org.koin.core.module.Module
import org.koin.dsl.bind
import org.koin.dsl.module
import org.koin.plugin.module.dsl.factory
import org.koin.plugin.module.dsl.single

actual val interactorModule: Module = module {
    single<AdaptiveInteractor>()
    factory<AutofillInteractorImpl>() bind AutofillInteractor::class
    single<SnackbarInteractorImpl>() bind SnackbarInteractor::class
    single<AndroidShareInteractor>() bind ShareInteractor::class
    single<LocaleInteractor>()
    single<AndroidBiometricInteractor>() bind BiometricInteractor::class
}
