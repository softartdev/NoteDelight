package com.softartdev.notedelight.di

import com.softartdev.notedelight.repository.AndroidFileRepo
import com.softartdev.notedelight.repository.AndroidSafeRepo
import com.softartdev.notedelight.repository.FileRepo
import com.softartdev.notedelight.repository.SafeRepo
import com.softartdev.notedelight.usecase.settings.AppVersionUseCase
import org.koin.core.definition.KoinDefinition
import org.koin.core.module.Module
import org.koin.dsl.bind
import org.koin.dsl.module
import org.koin.plugin.module.dsl.factory
import org.koin.plugin.module.dsl.single

actual val repoModule: Module = module {
    single<AndroidSafeRepo>() bind SafeRepo::class
    single<AndroidFileRepo>() bind FileRepo::class
}

actual fun Module.factoryOfAppVersionUseCase(): KoinDefinition<AppVersionUseCase> = factory<AppVersionUseCase>()
