package com.grameenlight.ui.screen.auth;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import androidx.lifecycle.ViewModel;
import com.google.firebase.auth.FirebaseAuth;
import com.grameenlight.domain.model.User;
import com.grameenlight.domain.usecase.SaveUserProfileUseCase;
import com.grameenlight.util.Base64ImageUtils;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.StateFlow;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0006\u0010\u0017\u001a\u00020\u0018J\u001e\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\tJ\u000e\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001fR\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000f\u00a8\u0006 "}, d2 = {"Lcom/grameenlight/ui/screen/auth/ProfileSetupViewModel;", "Landroidx/lifecycle/ViewModel;", "saveUserProfileUseCase", "Lcom/grameenlight/domain/usecase/SaveUserProfileUseCase;", "auth", "Lcom/google/firebase/auth/FirebaseAuth;", "(Lcom/grameenlight/domain/usecase/SaveUserProfileUseCase;Lcom/google/firebase/auth/FirebaseAuth;)V", "_avatarBase64", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "_uiState", "Lcom/grameenlight/ui/screen/auth/ProfileSetupUiState;", "avatarBase64", "Lkotlinx/coroutines/flow/StateFlow;", "getAvatarBase64", "()Lkotlinx/coroutines/flow/StateFlow;", "currentAuthMethod", "getCurrentAuthMethod", "()Ljava/lang/String;", "currentDisplayName", "getCurrentDisplayName", "uiState", "getUiState", "resetState", "", "saveProfile", "displayName", "villageName", "state", "setAvatarBitmap", "bitmap", "Landroid/graphics/Bitmap;", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class ProfileSetupViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.grameenlight.domain.usecase.SaveUserProfileUseCase saveUserProfileUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final com.google.firebase.auth.FirebaseAuth auth = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.grameenlight.ui.screen.auth.ProfileSetupUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.grameenlight.ui.screen.auth.ProfileSetupUiState> uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> _avatarBase64 = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.String> avatarBase64 = null;
    
    @javax.inject.Inject()
    public ProfileSetupViewModel(@org.jetbrains.annotations.NotNull()
    com.grameenlight.domain.usecase.SaveUserProfileUseCase saveUserProfileUseCase, @org.jetbrains.annotations.NotNull()
    com.google.firebase.auth.FirebaseAuth auth) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.grameenlight.ui.screen.auth.ProfileSetupUiState> getUiState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.String> getAvatarBase64() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getCurrentDisplayName() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getCurrentAuthMethod() {
        return null;
    }
    
    public final void setAvatarBitmap(@org.jetbrains.annotations.NotNull()
    android.graphics.Bitmap bitmap) {
    }
    
    public final void saveProfile(@org.jetbrains.annotations.NotNull()
    java.lang.String displayName, @org.jetbrains.annotations.NotNull()
    java.lang.String villageName, @org.jetbrains.annotations.NotNull()
    java.lang.String state) {
    }
    
    public final void resetState() {
    }
}