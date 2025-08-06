package com.linkdev.permissions.ui.profilepicture

import android.graphics.Bitmap

sealed class States{
   object IsLoading : States()
    data class PhotoAdded(val bitmap: Bitmap) : States()
    data class OnError(val message: Int): States()
}

sealed class Events{
    data class OnClick(val bitmap: Bitmap) : Events()
    data class OnPermissionResult(val isGranted: Boolean) : Events()
}