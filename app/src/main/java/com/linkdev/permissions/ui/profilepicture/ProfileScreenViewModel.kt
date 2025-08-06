package com.linkdev.permissions.ui.profilepicture

import android.graphics.Bitmap
import androidx.lifecycle.ViewModel
import com.linkdev.permissions.R
import com.linkdev.permissions.utils.ImageDecoderHelper
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import javax.inject.Inject

@HiltViewModel
class ProfileScreenViewModel @Inject constructor(
    private val imageDecoderHelper: ImageDecoderHelper
) : ViewModel() {

    private val _uiState: MutableStateFlow<States> = MutableStateFlow(States.IsLoading)
    val uiState = _uiState

    fun onEvent(event: Events) {
        when (event) {
            is Events.OnChooseImg -> addPhoto(imageDecoderHelper.decodeBitmapFromUri(event.uri))

            is Events.OnPermissionResult -> handlePermission(event)

            else -> {}
        }
    }

    private fun handlePermission(event: Events.OnPermissionResult) {
        if (event.isGranted) {
            _uiState.value = States.ReadyToCapture
        } else {
            _uiState.value = States.OnError(R.string.permission_denied)
        }
    }

    private fun addPhoto(bitmap: Bitmap) {
        _uiState.value = States.PhotoAdded(bitmap)
    }

}
