package com.linkdev.permissions.ui.profilepicture

import android.graphics.Bitmap
import androidx.lifecycle.ViewModel
import com.linkdev.permissions.R
import kotlinx.coroutines.flow.MutableStateFlow

class ProfileScreenViewModel : ViewModel() {
    private val _uiState: MutableStateFlow<States> = MutableStateFlow(States.IsLoading)
    val uiState = _uiState


    fun onEvent(event: Events) {
        when (event) {
            is Events.OnClick -> addPhoto(event.bitmap)
            is Events.OnPermissionResult -> handlePermissionResult(event.isGranted)
        }

    }

    private fun addPhoto(bitmap: Bitmap) {
        _uiState.value = States.PhotoAdded(bitmap)
    }

    private fun handlePermissionResult(granted: Boolean) {
        if (!granted) {
            _uiState.value = States.OnError(R.string.permission_denied)
        }

    }


}