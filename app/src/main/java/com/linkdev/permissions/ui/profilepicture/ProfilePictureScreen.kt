package com.linkdev.permissions.ui.profilepicture

import android.Manifest
import android.content.pm.PackageManager
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.core.content.ContextCompat
import com.linkdev.permissions.R
import com.linkdev.permissions.utils.createImageUri

@Composable
fun ProfilePictureScreen(
    modifier: Modifier = Modifier,
    state: States,
    onEvent: (Events) -> Unit,
) {
    val context = LocalContext.current
    var imageUri by remember { mutableStateOf<Uri?>(null) }
    //  var bitmap by remember { mutableStateOf<Bitmap?>(null) }


    //camera is in another activity
    //send logic to view model (send event from result)
    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture(),
        onResult = { success ->
            if (success) {
                imageUri?.let { uri ->
                    onEvent(Events.OnChooseImg(uri))
                }
            }
        }

    )

    LaunchedEffect(state) {
        if (state is States.ReadyToCapture) {
            imageUri = createImageUri(context)
            imageUri?.let {
                cameraLauncher.launch(it)
            }
        }
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission(),
        onResult = { isGranted ->
            onEvent(Events.OnPermissionResult(isGranted))
        }
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(dimensionResource(id = R.dimen.dp_16)),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        when (state) {
            States.IsLoading -> Image(
                painter = painterResource(id = R.drawable.ic_launcher_foreground),
                contentDescription = stringResource(R.string.placeholder_profile_picture),
                modifier = Modifier
                    .size(dimensionResource(id = R.dimen.dp_150))
                    .clip(CircleShape),
                contentScale = ContentScale.Crop
            )

            is States.OnError -> Text(
                text = stringResource(id = state.message)
            )


            is States.PhotoAdded -> Image(
                state.bitmap.asImageBitmap(),
                contentDescription = stringResource(R.string.profile_picture),
                modifier = Modifier
                    .size(dimensionResource(id = R.dimen.dp_150))
                    .clip(CircleShape),
                contentScale = ContentScale.Crop
            )

            States.ReadyToCapture -> {}
        }

        Spacer(modifier = Modifier.height(dimensionResource(id = R.dimen.dp_20)))

        Button(onClick = {
            when (PackageManager.PERMISSION_GRANTED) {
                ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) -> {
                    //I call it when I have a valid location to save the photo
                    imageUri = createImageUri(context)
                    imageUri?.let {
                        cameraLauncher.launch(it)
                    }
                }

                else -> {
                    permissionLauncher.launch(Manifest.permission.CAMERA)
                }
            }
        }) {
            Text(stringResource(R.string.capture_profile_picture))
        }
    }
}

