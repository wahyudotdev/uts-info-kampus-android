package id.ac.unsia.infokampus.presentation.common

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import id.ac.unsia.infokampus.InfoKampusApp
import id.ac.unsia.infokampus.di.AppContainer

/** Gives a ViewModel factory access to the app-wide dependencies. */
val CreationExtras.appContainer: AppContainer
    get() = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as InfoKampusApp).container
