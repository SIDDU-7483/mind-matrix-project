package com.grameenlight.ui.screen.auth

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.grameenlight.ui.components.LoadingOverlay
import com.grameenlight.ui.components.OtpInputRow
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PhoneOtpScreen(
    onNavigateToMap: () -> Unit,
    onNavigateToProfileSetup: () -> Unit,
    onNavigateBack: () -> Unit,
    viewModel: PhoneOtpViewModel = hiltViewModel()
) {
    var phoneNumber by remember { mutableStateOf("") }
    var phoneError by remember { mutableStateOf<String?>(null) }
    var fullPhoneNumber by remember { mutableStateOf("") }
    val uiState by viewModel.uiState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }
    val isOtpStep = uiState is PhoneOtpUiState.OtpSent || uiState is PhoneOtpUiState.VerifyingOtp

    var resendTimer by remember { mutableIntStateOf(0) }

    LaunchedEffect(isOtpStep) {
        if (isOtpStep) {
            resendTimer = 30
            while (resendTimer > 0) {
                delay(1000)
                resendTimer--
            }
        }
    }

    LaunchedEffect(uiState) {
        when (val state = uiState) {
            is PhoneOtpUiState.Success -> {
                if (state.profileComplete) onNavigateToMap() else onNavigateToProfileSetup()
            }
            is PhoneOtpUiState.Error -> {
                snackbarHostState.showSnackbar(state.message)
                viewModel.resetState()
            }
            else -> {}
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Phone Verification") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                }
            )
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
                Spacer(modifier = Modifier.height(32.dp))

                AnimatedContent(
                    targetState = isOtpStep,
                    label = "phone_otp_transition"
                ) { showOtp ->
                    if (!showOtp) {
                        // Step A: Enter phone number
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "Enter your mobile number",
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "We'll send you a verification code",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(32.dp))

                            OutlinedTextField(
                                value = phoneNumber,
                                onValueChange = {
                                    if (it.length <= 10 && it.all { c -> c.isDigit() }) {
                                        phoneNumber = it
                                        phoneError = null
                                    }
                                },
                                label = { Text("Phone Number") },
                                prefix = { Text("+91 ") },
                                isError = phoneError != null,
                                supportingText = phoneError?.let { { Text(it) } },
                                keyboardOptions = KeyboardOptions(
                                    keyboardType = KeyboardType.Phone
                                ),
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth()
                            )

                            Spacer(modifier = Modifier.height(24.dp))

                            ElevatedButton(
                                onClick = {
                                    if (phoneNumber.length != 10) {
                                        phoneError = "Enter a valid 10-digit phone number"
                                    } else {
                                        fullPhoneNumber = "+91$phoneNumber"
                                        viewModel.sendOtp(fullPhoneNumber)
                                    }
                                },
                                modifier = Modifier.fillMaxWidth(),
                                enabled = uiState !is PhoneOtpUiState.SendingOtp
                            ) {
                                Text("Send OTP")
                            }
                        }
                    } else {
                        // Step B: Enter OTP
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "Enter the 6-digit OTP",
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "OTP sent to $fullPhoneNumber",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(32.dp))

                            OtpInputRow(
                                otpLength = 6,
                                onOtpComplete = { otp ->
                                    viewModel.verifyOtp(otp)
                                }
                            )

                            Spacer(modifier = Modifier.height(24.dp))

                            TextButton(
                                onClick = { viewModel.resendOtp(fullPhoneNumber) },
                                enabled = resendTimer == 0
                            ) {
                                Text(
                                    if (resendTimer > 0) "Resend OTP in ${resendTimer}s"
                                    else "Resend OTP"
                                )
                            }
                        }
                    }
                }
            }

            val isLoading = uiState is PhoneOtpUiState.SendingOtp ||
                    uiState is PhoneOtpUiState.VerifyingOtp
            if (isLoading) {
                LoadingOverlay(
                    isLoading = true,
                    message = if (uiState is PhoneOtpUiState.SendingOtp) "Sending OTP..."
                    else "Verifying..."
                )
            }
        }
    }
}
