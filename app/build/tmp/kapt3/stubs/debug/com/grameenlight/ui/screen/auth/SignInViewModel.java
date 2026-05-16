package com.grameenlight.ui.screen.auth;

import androidx.lifecycle.ViewModel;
import com.google.firebase.auth.FirebaseAuth;
import com.grameenlight.domain.usecase.GetUserProfileUseCase;
import com.grameenlight.domain.usecase.SignInEmailUseCase;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.StateFlow;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0014J\u0016\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u0017"}, d2 = {"Lcom/grameenlight/ui/screen/auth/SignInViewModel;", "Landroidx/lifecycle/ViewModel;", "signInEmailUseCase", "Lcom/grameenlight/domain/usecase/SignInEmailUseCase;", "getUserProfileUseCase", "Lcom/grameenlight/domain/usecase/GetUserProfileUseCase;", "auth", "Lcom/google/firebase/auth/FirebaseAuth;", "(Lcom/grameenlight/domain/usecase/SignInEmailUseCase;Lcom/grameenlight/domain/usecase/GetUserProfileUseCase;Lcom/google/firebase/auth/FirebaseAuth;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/grameenlight/ui/screen/auth/SignInUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "resetState", "", "sendPasswordReset", "email", "", "signIn", "password", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class SignInViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.grameenlight.domain.usecase.SignInEmailUseCase signInEmailUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final com.grameenlight.domain.usecase.GetUserProfileUseCase getUserProfileUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final com.google.firebase.auth.FirebaseAuth auth = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.grameenlight.ui.screen.auth.SignInUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.grameenlight.ui.screen.auth.SignInUiState> uiState = null;
    
    @javax.inject.Inject()
    public SignInViewModel(@org.jetbrains.annotations.NotNull()
    com.grameenlight.domain.usecase.SignInEmailUseCase signInEmailUseCase, @org.jetbrains.annotations.NotNull()
    com.grameenlight.domain.usecase.GetUserProfileUseCase getUserProfileUseCase, @org.jetbrains.annotations.NotNull()
    com.google.firebase.auth.FirebaseAuth auth) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.grameenlight.ui.screen.auth.SignInUiState> getUiState() {
        return null;
    }
    
    public final void signIn(@org.jetbrains.annotations.NotNull()
    java.lang.String email, @org.jetbrains.annotations.NotNull()
    java.lang.String password) {
    }
    
    public final void sendPasswordReset(@org.jetbrains.annotations.NotNull()
    java.lang.String email) {
    }
    
    public final void resetState() {
    }
}