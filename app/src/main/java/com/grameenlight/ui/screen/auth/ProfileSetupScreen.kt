package com.grameenlight.ui.screen.auth

import android.graphics.ImageDecoder
import android.os.Build
import android.provider.MediaStore
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.grameenlight.ui.components.AvatarImage
import com.grameenlight.ui.components.LoadingOverlay
import com.grameenlight.util.IndianStates

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileSetupScreen(
    onNavigateToMap: () -> Unit,
    viewModel: ProfileSetupViewModel = hiltViewModel()
) {
    // Disable back navigation
    BackHandler { }

    var displayName by remember { mutableStateOf(viewModel.currentDisplayName) }
    var villageName by remember { mutableStateOf("") }
    var selectedState by remember { mutableStateOf("") }
    var stateExpanded by remember { mutableStateOf(false) }
    var nameError by remember { mutableStateOf<String?>(null) }
    var villageError by remember { mutableStateOf<String?>(null) }
    var stateError by remember { mutableStateOf<String?>(null) }

    val uiState by viewModel.uiState.collectAsState()
    val avatarBase64 by viewModel.avatarBase64.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }
    val context = LocalContext.current

    val imagePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri ->
        uri?.let {
            try {
                val bitmap = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                    ImageDecoder.decodeBitmap(
                        ImageDecoder.createSource(context.contentResolver, it)
                    ) { decoder, _, _ ->
                        decoder.allocator = ImageDecoder.ALLOCATOR_SOFTWARE
                        decoder.isMutableRequired = true
                    }
                } else {
                    @Suppress("DEPRECATION")
                    MediaStore.Images.Media.getBitmap(context.contentResolver, it)
                }
                viewModel.setAvatarBitmap(bitmap)
            } catch (_: Exception) { }
        }
    }

    LaunchedEffect(uiState) {
        when (uiState) {
            is ProfileSetupUiState.Success -> onNavigateToMap()
            is ProfileSetupUiState.Error -> {
                snackbarHostState.showSnackbar((uiState as ProfileSetupUiState.Error).message)
                viewModel.resetState()
            }
            else -> {}
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Set Up Your Profile") })
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(horizontal = 24.dp)
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "Almost there!",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Tell us about yourself",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(32.dp))

                AvatarImage(
                    base64String = avatarBase64,
                    size = 100.dp
                )

                Spacer(modifier = Modifier.height(8.dp))

                TextButton(onClick = { imagePickerLauncher.launch("image/*") }) {
                    Text("Change Photo")
                }

                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = displayName,
                    onValueChange = { displayName = it; nameError = null },
                    label = { Text("Display Name") },
                    isError = nameError != null,
                    supportingText = nameError?.let { { Text(it) } },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = villageName,
                    onValueChange = { villageName = it; villageError = null },
                    label = { Text("Village Name") },
                    isError = villageError != null,
                    supportingText = villageError?.let { { Text(it) } },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(12.dp))

                ExposedDropdownMenuBox(
                    expanded = stateExpanded,
                    onExpandedChange = { stateExpanded = it }
                ) {
                    OutlinedTextField(
                        value = selectedState,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("State") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = stateExpanded) },
                        isError = stateError != null,
                        supportingText = stateError?.let { { Text(it) } },
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor()
                    )

                    ExposedDropdownMenu(
                        expanded = stateExpanded,
                        onDismissRequest = { stateExpanded = false }
                    ) {
                        IndianStates.list.forEach { state ->
                            DropdownMenuItem(
                                text = { Text(state) },
                                onClick = {
                                    selectedState = state
                                    stateExpanded = false
                                    stateError = null
                                }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))

                ElevatedButton(
                    onClick = {
                        var hasError = false
                        if (displayName.isBlank()) {
                            nameError = "Name is required"
                            hasError = true
                        }
                        if (villageName.isBlank()) {
                            villageError = "Village name is required"
                            hasError = true
                        }
                        if (selectedState.isBlank()) {
                            stateError = "Please select a state"
                            hasError = true
                        }
                        if (!hasError) {
                            viewModel.saveProfile(displayName, villageName, selectedState)
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = uiState !is ProfileSetupUiState.Loading
                ) {
                    Text("Save & Continue")
                }

                Spacer(modifier = Modifier.height(32.dp))
            }

            if (uiState is ProfileSetupUiState.Loading) {
                LoadingOverlay(isLoading = true, message = "Saving profile...")
            }
        }
    }
}
