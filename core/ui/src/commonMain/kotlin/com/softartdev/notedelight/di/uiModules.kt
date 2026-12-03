package com.softartdev.notedelight.di

import com.softartdev.notedelight.navigation.Router
import com.softartdev.notedelight.navigation.RouterImpl
import com.softartdev.notedelight.util.CoroutineDispatchers
import com.softartdev.notedelight.util.CoroutineDispatchersImpl
import org.koin.core.module.Module
import org.koin.dsl.bind
import org.koin.dsl.module
import org.koin.plugin.module.dsl.single

val uiModules: List<Module>
    get() = listOf(navigationModule, interactorModule, utilModule)

val navigationModule = module {
    single<RouterImpl>() bind Router::class
}

expect val interactorModule: Module

val utilModule = module {
    single<CoroutineDispatchersImpl>() bind CoroutineDispatchers::class
}