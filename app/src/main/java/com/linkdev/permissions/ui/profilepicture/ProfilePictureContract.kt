package com.linkdev.permissions.ui.profilepicture

import android.graphics.Bitmap
import android.net.Uri

sealed class States {
    object IsLoading : States()
    data class PhotoAdded(val bitmap: Bitmap) : States()
    data class OnError(val message: Int) : States()
    data object ReadyToCapture : States()
}

sealed class Events {
    data class OnChooseImg(val uri: Uri) : Events()
    data class OnPermissionResult(val isGranted: Boolean) : Events()
}