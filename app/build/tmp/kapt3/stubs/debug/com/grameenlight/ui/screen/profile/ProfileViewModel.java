package com.grameenlight.ui.screen.profile;

import android.graphics.Bitmap;
import androidx.lifecycle.ViewModel;
import com.google.firebase.auth.FirebaseAuth;
import com.grameenlight.domain.model.EnergyStats;
import com.grameenlight.domain.model.User;
import com.grameenlight.domain.usecase.DeleteAccountUseCase;
import com.grameenlight.domain.usecase.GetEnergyStatsUseCase;
import com.grameenlight.domain.usecase.GetUserProfileUseCase;
import com.grameenlight.domain.usecase.SignOutUseCase;
import com.grameenlight.domain.repository.UserRepository;
import com.grameenlight.util.Base64ImageUtils;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.StateFlow;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B7\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u00a2\u0006\u0002\u0010\u000eJ\u0006\u0010\u001a\u001a\u00020\u001bJ\b\u0010\u001c\u001a\u00020\u001bH\u0002J\u0006\u0010\u001d\u001a\u00020\u001bJ\u0006\u0010\u001e\u001a\u00020\u001bJ \u0010\u001f\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020!2\b\u0010#\u001a\u0004\u0018\u00010$R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u0015\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\u0015\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006%"}, d2 = {"Lcom/grameenlight/ui/screen/profile/ProfileViewModel;", "Landroidx/lifecycle/ViewModel;", "getUserProfileUseCase", "Lcom/grameenlight/domain/usecase/GetUserProfileUseCase;", "getEnergyStatsUseCase", "Lcom/grameenlight/domain/usecase/GetEnergyStatsUseCase;", "signOutUseCase", "Lcom/grameenlight/domain/usecase/SignOutUseCase;", "deleteAccountUseCase", "Lcom/grameenlight/domain/usecase/DeleteAccountUseCase;", "userRepository", "Lcom/grameenlight/domain/repository/UserRepository;", "auth", "Lcom/google/firebase/auth/FirebaseAuth;", "(Lcom/grameenlight/domain/usecase/GetUserProfileUseCase;Lcom/grameenlight/domain/usecase/GetEnergyStatsUseCase;Lcom/grameenlight/domain/usecase/SignOutUseCase;Lcom/grameenlight/domain/usecase/DeleteAccountUseCase;Lcom/grameenlight/domain/repository/UserRepository;Lcom/google/firebase/auth/FirebaseAuth;)V", "_action", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/grameenlight/ui/screen/profile/ProfileAction;", "_uiState", "Lcom/grameenlight/ui/screen/profile/ProfileUiState;", "action", "Lkotlinx/coroutines/flow/StateFlow;", "getAction", "()Lkotlinx/coroutines/flow/StateFlow;", "uiState", "getUiState", "deleteAccount", "", "loadProfile", "resetAction", "signOut", "updateProfile", "displayName", "", "villageName", "avatarBitmap", "Landroid/graphics/Bitmap;", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class ProfileViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.grameenlight.domain.usecase.GetUserProfileUseCase getUserProfileUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final com.grameenlight.domain.usecase.GetEnergyStatsUseCase getEnergyStatsUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final com.grameenlight.domain.usecase.SignOutUseCase signOutUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final com.grameenlight.domain.usecase.DeleteAccountUseCase deleteAccountUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final com.grameenlight.domain.repository.UserRepository userRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.google.firebase.auth.FirebaseAuth auth = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.grameenlight.ui.screen.profile.ProfileUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.grameenlight.ui.screen.profile.ProfileUiState> uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.grameenlight.ui.screen.profile.ProfileAction> _action = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.grameenlight.ui.screen.profile.ProfileAction> action = null;
    
    @javax.inject.Inject()
    public ProfileViewModel(@org.jetbrains.annotations.NotNull()
    com.grameenlight.domain.usecase.GetUserProfileUseCase getUserProfileUseCase, @org.jetbrains.annotations.NotNull()
    com.grameenlight.domain.usecase.GetEnergyStatsUseCase getEnergyStatsUseCase, @org.jetbrains.annotations.NotNull()
    com.grameenlight.domain.usecase.SignOutUseCase signOutUseCase, @org.jetbrains.annotations.NotNull()
    com.grameenlight.domain.usecase.DeleteAccountUseCase deleteAccountUseCase, @org.jetbrains.annotations.NotNull()
    com.grameenlight.domain.repository.UserRepository userRepository, @org.jetbrains.annotations.NotNull()
    com.google.firebase.auth.FirebaseAuth auth) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.grameenlight.ui.screen.profile.ProfileUiState> getUiState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.grameenlight.ui.screen.profile.ProfileAction> getAction() {
        return null;
    }
    
    private final void loadProfile() {
    }
    
    public final void updateProfile(@org.jetbrains.annotations.NotNull()
    java.lang.String displayName, @org.jetbrains.annotations.NotNull()
    java.lang.String villageName, @org.jetbrains.annotations.Nullable()
    android.graphics.Bitmap avatarBitmap) {
    }
    
    public final void signOut() {
    }
    
    public final void deleteAccount() {
    }
    
    public final void resetAction() {
    }
}