package com.rork.ubeats.di

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.rork.ubeats.player.PlayerViewModel

class PlayerViewModelFactory(
    private val appContext: Context
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return PlayerViewModel(appContext) as T
    }
}

@Composable
fun playerViewModel(): PlayerViewModel {
    val context = LocalContext.current
    return viewModel<PlayerViewModel>(factory = PlayerViewModelFactory(context.applicationContext))
}
