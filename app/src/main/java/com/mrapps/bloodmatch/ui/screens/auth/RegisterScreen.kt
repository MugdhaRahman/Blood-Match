package com.mrapps.bloodmatch.ui.screens.auth

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bloodtype
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Mail
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.outlined.ErrorOutline
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mrapps.bloodmatch.ui.auth.AuthState
import com.mrapps.bloodmatch.ui.auth.AuthViewModel
import com.mrapps.bloodmatch.ui.components.GlassBackground
import com.mrapps.bloodmatch.ui.components.GlassCard
import com.mrapps.bloodmatch.ui.components.GlassInputShape
import com.mrapps.bloodmatch.ui.components.GlassPrimaryButton
import com.mrapps.bloodmatch.ui.components.GlassTextField
import com.mrapps.bloodmatch.ui.theme.BloodMatchTheme
import com.mrapps.bloodmatch.ui.theme.BloodRed
import com.mrapps.bloodmatch.ui.theme.BloodRedDark

@Composable
fun RegisterScreen(
    onRegisterSuccess: () -> Unit,
    onLoginClick: () -> Unit,
    vm: AuthViewModel = viewModel(),
) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var bloodGroup by remember { mutableStateOf("O+") }
    val state by vm.state.collectAsState()

    RegisterScreenContent(
        name = name,
        onNameChange = { name = it },
        email = email,
        onEmailChange = { email = it },
        phone = phone,
        onPhoneChange = { phone = it },
        password = password,
        onPasswordChange = { password = it },
        bloodGroup = bloodGroup,
        onBloodGroupChange = { bloodGroup = it },
        state = state,
        onRegisterClick = { vm.register(name, email, phone, bloodGroup, password, onRegisterSuccess) },
        onLoginClick = onLoginClick
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterScreenContent(
    name: String,
    onNameChange: (String) -> Unit,
    email: String,
    onEmailChange: (String) -> Unit,
    phone: String,
    onPhoneChange: (String) -> Unit,
    password: String,
    onPasswordChange: (String) -> Unit,
    bloodGroup: String,
    onBloodGroupChange: (String) -> Unit,
    state: AuthState,
    onRegisterClick: () -> Unit,
    onLoginClick: () -> Unit,
) {
    var dropdownExpanded by remember { mutableStateOf(false) }
    val bloodGroups = listOf("A+", "A-", "B+", "B-", "O+", "O-", "AB+", "AB-")

    GlassBackground {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(16.dp))

                // Header Logo Badge
                Box(
                    modifier = Modifier
                        .size(76.dp)
                        .shadow(
                            elevation = 10.dp,
                            shape = CircleShape,
                            spotColor = Color(0x66B00020),
                            ambientColor = Color(0x33B00020)
                        )
                        .clip(CircleShape)
                        .background(
                            Brush.linearGradient(
                                colors = listOf(
                                    Color(0xFFD32F2F),
                                    Color(0xFFB00020),
                                    Color(0xFF880E4F)
                                )
                            )
                        )
                        .border(
                            width = 2.dp,
                            brush = Brush.linearGradient(
                                colors = listOf(
                                    Color.White.copy(alpha = 0.9f),
                                    Color.White.copy(alpha = 0.3f)
                                )
                            ),
                            shape = CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.Bloodtype,
                        contentDescription = "BloodMatch Logo",
                        tint = Color.White,
                        modifier = Modifier.size(44.dp)
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Join BloodMatch",
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontWeight = FontWeight.Bold,
                        letterSpacing = (-0.5).sp
                    ),
                    color = Color(0xFF7F0000)
                )

                Text(
                    text = "Become a hero, register as a donor",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontWeight = FontWeight.Medium
                    ),
                    color = Color(0xFF9E2A2B)
                )

                Spacer(modifier = Modifier.height(20.dp))

                // Main Frosted Glass Registration Card
                GlassCard(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Create Account",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Bold
                        ),
                        color = Color(0xFF4A121A)
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Full Name Field
                    GlassTextField(
                        value = name,
                        onValueChange = onNameChange,
                        label = "Full Name",
                        leadingIcon = Icons.Filled.Person
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Email Field
                    GlassTextField(
                        value = email,
                        onValueChange = onEmailChange,
                        label = "Email Address",
                        leadingIcon = Icons.Filled.Mail,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Phone Field
                    GlassTextField(
                        value = phone,
                        onValueChange = onPhoneChange,
                        label = "Phone Number",
                        leadingIcon = Icons.Filled.Phone,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone)
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Blood Group Selector
                    ExposedDropdownMenuBox(
                        expanded = dropdownExpanded,
                        onExpandedChange = { dropdownExpanded = !dropdownExpanded },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        OutlinedTextField(
                            value = bloodGroup,
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Blood Group") },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Filled.Bloodtype,
                                    contentDescription = null,
                                    tint = BloodRedDark
                                )
                            },
                            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(dropdownExpanded) },
                            shape = GlassInputShape,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedContainerColor = Color.White.copy(alpha = 0.75f),
                                unfocusedContainerColor = Color.White.copy(alpha = 0.55f),
                                focusedBorderColor = BloodRed,
                                unfocusedBorderColor = Color.White.copy(alpha = 0.8f),
                                focusedLabelColor = BloodRedDark,
                                unfocusedLabelColor = Color(0xFF6B3A3A),
                                focusedTextColor = Color(0xFF2C0B0B),
                                unfocusedTextColor = Color(0xFF2C0B0B)
                            ),
                            modifier = Modifier
                                .menuAnchor(type = ExposedDropdownMenuAnchorType.PrimaryNotEditable, enabled = true)
                                .fillMaxWidth()
                                .shadow(2.dp, GlassInputShape, ambientColor = Color(0x10000000))
                        )

                        ExposedDropdownMenu(
                            expanded = dropdownExpanded,
                            onDismissRequest = { dropdownExpanded = false },
                            modifier = Modifier
                                .background(Color.White.copy(alpha = 0.95f))
                                .border(1.dp, Color.White.copy(alpha = 0.8f), RoundedCornerShape(12.dp))
                        ) {
                            bloodGroups.forEach { group ->
                                DropdownMenuItem(
                                    text = {
                                        Text(
                                            text = group,
                                            fontWeight = FontWeight.Bold,
                                            color = Color(0xFF7F0000)
                                        )
                                    },
                                    onClick = {
                                        onBloodGroupChange(group)
                                        dropdownExpanded = false
                                    }
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Password Field
                    GlassTextField(
                        value = password,
                        onValueChange = onPasswordChange,
                        label = "Password (min 6 characters)",
                        leadingIcon = Icons.Filled.Lock,
                        visualTransformation = PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password)
                    )

                    // Error Message
                    AnimatedVisibility(
                        visible = state is AuthState.Error,
                        enter = fadeIn(),
                        exit = fadeOut()
                    ) {
                        if (state is AuthState.Error) {
                            Row(
                                modifier = Modifier
                                    .padding(top = 12.dp)
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(Color(0xFFFFEBEE))
                                    .border(1.dp, Color(0xFFFFCDD2), RoundedCornerShape(12.dp))
                                    .padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.ErrorOutline,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.error,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = state.message,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.error
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    // Register Action Button
                    GlassPrimaryButton(
                        onClick = onRegisterClick,
                        text = "Register",
                        enabled = (state !is AuthState.Loading && name.isNotBlank() && email.isNotBlank() && password.length >= 6),
                        isLoading = state is AuthState.Loading,
                        icon = Icons.Filled.PersonAdd
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Already have an account?",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color(0xFF6B3A3A)
                        )
                        TextButton(onClick = onLoginClick) {
                            Text(
                                text = "Login",
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    fontWeight = FontWeight.Bold
                                ),
                                color = Color(0xFFB00020)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RegisterScreenPreview() {
    BloodMatchTheme {
        RegisterScreenContent(
            name = "John Doe",
            email = "john@example.com",
            phone = "1234567890",
            password = "password",
            bloodGroup = "O+",
            onNameChange = {},
            onEmailChange = {},
            onPhoneChange = {},
            onPasswordChange = {},
            onBloodGroupChange = {},
            state = AuthState.Idle,
            onRegisterClick = {},
            onLoginClick = {}
        )
    }
}
