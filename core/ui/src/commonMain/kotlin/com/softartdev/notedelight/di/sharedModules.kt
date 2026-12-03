package com.softartdev.notedelight.di

import com.softartdev.notedelight.db.NoteDAO
import com.softartdev.notedelight.presentation.console.ConsoleViewModel
import com.softartdev.notedelight.presentation.files.FilesViewModel
import com.softartdev.notedelight.presentation.main.MainViewModel
import com.softartdev.notedelight.presentation.note.DeleteViewModel
import com.softartdev.notedelight.presentation.note.NoteViewModel
import com.softartdev.notedelight.presentation.note.SaveViewModel
import com.softartdev.notedelight.presentation.settings.LanguageViewModel
import com.softartdev.notedelight.presentation.settings.SettingsCategoriesViewModel
import com.softartdev.notedelight.presentation.settings.SettingsViewModel
import com.softartdev.notedelight.presentation.settings.security.biometric.BiometricDisableViewModel
import com.softartdev.notedelight.presentation.settings.security.biometric.BiometricEnrollViewModel
import com.softartdev.notedelight.presentation.settings.security.change.ChangeViewModel
import com.softartdev.notedelight.presentation.settings.security.confirm.ConfirmViewModel
import com.softartdev.notedelight.presentation.settings.security.enter.EnterViewModel
import com.softartdev.notedelight.presentation.signin.SignInViewModel
import com.softartdev.notedelight.presentation.splash.SplashViewModel
import com.softartdev.notedelight.presentation.title.EditTitleViewModel
import com.softartdev.notedelight.repository.FileRepo
import com.softartdev.notedelight.repository.PreferencesRepo
import com.softartdev.notedelight.repository.PreferencesRepoImpl
import com.softartdev.notedelight.repository.SafeRepo
import com.softartdev.notedelight.usecase.console.ConsoleUseCase
import com.softartdev.notedelight.usecase.crypt.ChangePasswordUseCase
import com.softartdev.notedelight.usecase.crypt.CheckPasswordUseCase
import com.softartdev.notedelight.usecase.crypt.CheckSqlCipherVersionUseCase
import com.softartdev.notedelight.usecase.note.CreateNoteUseCase
import com.softartdev.notedelight.usecase.note.DeleteNoteUseCase
import com.softartdev.notedelight.usecase.note.NoteSortUseCase
import com.softartdev.notedelight.usecase.note.SaveNoteUseCase
import com.softartdev.notedelight.usecase.note.UpdateTitleUseCase
import com.softartdev.notedelight.usecase.settings.AppVersionUseCase
import com.softartdev.notedelight.usecase.settings.ExportDatabaseUseCase
import com.softartdev.notedelight.usecase.settings.ImportDatabaseUseCase
import com.softartdev.notedelight.usecase.settings.RevealFileListUseCase
import org.koin.core.definition.KoinDefinition
import org.koin.core.module.Module
import org.koin.core.module.dsl.viewModel
import org.koin.core.parameter.ParametersHolder
import org.koin.dsl.module
import org.koin.plugin.module.dsl.factory
import org.koin.plugin.module.dsl.viewModel

val sharedModules: List<Module>
    get() = repoModule + daoModule + preferencesModule + useCaseModule + viewModelModule

/**
Provide the [SafeRepo] and [FileRepo]
 */
expect val repoModule: Module

val preferencesModule: Module = module {
    single<PreferencesRepo> { PreferencesRepoImpl() }
}

val daoModule: Module = module {
    single<NoteDAO> { get<SafeRepo>().noteDAO }
}

val useCaseModule: Module = module {
    factory<ChangePasswordUseCase>()
    factory<CheckPasswordUseCase>()
    factory<CheckSqlCipherVersionUseCase>()
    factory<CreateNoteUseCase>()
    factory<NoteSortUseCase>()
    factory<SaveNoteUseCase>()
    factory<DeleteNoteUseCase>()
    factory<UpdateTitleUseCase>()
    factory<RevealFileListUseCase>()
    factory<ExportDatabaseUseCase>()
    factory<ImportDatabaseUseCase>()
    factoryOfAppVersionUseCase()
    factory<ConsoleUseCase>()
}

val viewModelModule: Module = module {
    viewModel<SplashViewModel>()
    viewModel<SignInViewModel>()
    viewModel<MainViewModel>()
    viewModel<NoteViewModel>()
    viewModel<SaveViewModel>()
    viewModel<DeleteViewModel>()
    viewModel { params: ParametersHolder -> EditTitleViewModel(noteId = params.get(), noteDAO = get(), updateTitleUseCase = get(), snackbarInteractor = get(), router = get()) }
    viewModel<SettingsCategoriesViewModel>()
    viewModel<SettingsViewModel>()
    viewModel<EnterViewModel>()
    viewModel<ConfirmViewModel>()
    viewModel<ChangeViewModel>()
    viewModel<BiometricEnrollViewModel>()
    viewModel<BiometricDisableViewModel>()
    viewModel<LanguageViewModel>()
    viewModel<FilesViewModel>()
    viewModel<ConsoleViewModel>()
}

expect fun Module.factoryOfAppVersionUseCase(): KoinDefinition<AppVersionUseCase>
