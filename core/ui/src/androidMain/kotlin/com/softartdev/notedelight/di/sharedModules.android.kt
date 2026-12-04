package com.softartdev.notedelight.di

import com.softartdev.notedelight.repository.AndroidFileRepo
import com.softartdev.notedelight.repository.AndroidSafeRepo
import com.softartdev.notedelight.repository.FileRepo
import com.softartdev.notedelight.repository.SafeRepo
import org.koin.core.module.Module
import org.koin.dsl.bind
import org.koin.dsl.module
import org.koin.plugin.module.dsl.single

actual val repoModule: Module = module {
    single<AndroidSafeRepo>() bind SafeRepo::class
    single<AndroidFileRepo>() bind FileRepo::class
}
