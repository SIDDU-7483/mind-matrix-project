package com.grameenlight.ui.screen.map;

import androidx.lifecycle.ViewModel;
import com.google.firebase.auth.FirebaseAuth;
import com.grameenlight.domain.model.Pole;
import com.grameenlight.domain.usecase.GetPolesUseCase;
import com.grameenlight.domain.usecase.GetUserProfileUseCase;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.StateFlow;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0006\u0010\u0018\u001a\u00020\u0019J\b\u0010\u001a\u001a\u00020\u0019H\u0002J\u0006\u0010\u001b\u001a\u00020\u0019J\u000e\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u000bR\u0016\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013\u00a8\u0006\u001e"}, d2 = {"Lcom/grameenlight/ui/screen/map/PoleMapViewModel;", "Landroidx/lifecycle/ViewModel;", "getPolesUseCase", "Lcom/grameenlight/domain/usecase/GetPolesUseCase;", "getUserProfileUseCase", "Lcom/grameenlight/domain/usecase/GetUserProfileUseCase;", "auth", "Lcom/google/firebase/auth/FirebaseAuth;", "(Lcom/grameenlight/domain/usecase/GetPolesUseCase;Lcom/grameenlight/domain/usecase/GetUserProfileUseCase;Lcom/google/firebase/auth/FirebaseAuth;)V", "_selectedPole", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/grameenlight/domain/model/Pole;", "_uiState", "Lcom/grameenlight/ui/screen/map/MapUiState;", "_villageName", "", "selectedPole", "Lkotlinx/coroutines/flow/StateFlow;", "getSelectedPole", "()Lkotlinx/coroutines/flow/StateFlow;", "uiState", "getUiState", "villageName", "getVillageName", "clearSelectedPole", "", "loadUserAndPoles", "refreshPoles", "selectPole", "pole", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class PoleMapViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.grameenlight.domain.usecase.GetPolesUseCase getPolesUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final com.grameenlight.domain.usecase.GetUserProfileUseCase getUserProfileUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final com.google.firebase.auth.FirebaseAuth auth = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.grameenlight.ui.screen.map.MapUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.grameenlight.ui.screen.map.MapUiState> uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> _villageName = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.String> villageName = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.grameenlight.domain.model.Pole> _selectedPole = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.grameenlight.domain.model.Pole> selectedPole = null;
    
    @javax.inject.Inject()
    public PoleMapViewModel(@org.jetbrains.annotations.NotNull()
    com.grameenlight.domain.usecase.GetPolesUseCase getPolesUseCase, @org.jetbrains.annotations.NotNull()
    com.grameenlight.domain.usecase.GetUserProfileUseCase getUserProfileUseCase, @org.jetbrains.annotations.NotNull()
    com.google.firebase.auth.FirebaseAuth auth) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.grameenlight.ui.screen.map.MapUiState> getUiState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.String> getVillageName() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.grameenlight.domain.model.Pole> getSelectedPole() {
        return null;
    }
    
    private final void loadUserAndPoles() {
    }
    
    public final void selectPole(@org.jetbrains.annotations.NotNull()
    com.grameenlight.domain.model.Pole pole) {
    }
    
    public final void clearSelectedPole() {
    }
    
    public final void refreshPoles() {
    }
}