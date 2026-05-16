package com.grameenlight.ui.screen.auth;

import androidx.lifecycle.ViewModel;
import com.google.firebase.auth.FirebaseAuth;
import com.grameenlight.domain.usecase.GetUserProfileUseCase;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.StateFlow;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0003\u0004\u0005\u0006B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\u0004\u0007\b\t\n\u00a8\u0006\u000b"}, d2 = {"Lcom/grameenlight/ui/screen/auth/SplashDestination;", "", "()V", "Loading", "Map", "ProfileSetup", "Welcome", "Lcom/grameenlight/ui/screen/auth/SplashDestination$Loading;", "Lcom/grameenlight/ui/screen/auth/SplashDestination$Map;", "Lcom/grameenlight/ui/screen/auth/SplashDestination$ProfileSetup;", "Lcom/grameenlight/ui/screen/auth/SplashDestination$Welcome;", "app_debug"})
public abstract class SplashDestination {
    
    private SplashDestination() {
        super();
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/grameenlight/ui/screen/auth/SplashDestination$Loading;", "Lcom/grameenlight/ui/screen/auth/SplashDestination;", "()V", "app_debug"})
    public static final class Loading extends com.grameenlight.ui.screen.auth.SplashDestination {
        @org.jetbrains.annotations.NotNull()
        public static final com.grameenlight.ui.screen.auth.SplashDestination.Loading INSTANCE = null;
        
        private Loading() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/grameenlight/ui/screen/auth/SplashDestination$Map;", "Lcom/grameenlight/ui/screen/auth/SplashDestination;", "()V", "app_debug"})
    public static final class Map extends com.grameenlight.ui.screen.auth.SplashDestination {
        @org.jetbrains.annotations.NotNull()
        public static final com.grameenlight.ui.screen.auth.SplashDestination.Map INSTANCE = null;
        
        private Map() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/grameenlight/ui/screen/auth/SplashDestination$ProfileSetup;", "Lcom/grameenlight/ui/screen/auth/SplashDestination;", "()V", "app_debug"})
    public static final class ProfileSetup extends com.grameenlight.ui.screen.auth.SplashDestination {
        @org.jetbrains.annotations.NotNull()
        public static final com.grameenlight.ui.screen.auth.SplashDestination.ProfileSetup INSTANCE = null;
        
        private ProfileSetup() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/grameenlight/ui/screen/auth/SplashDestination$Welcome;", "Lcom/grameenlight/ui/screen/auth/SplashDestination;", "()V", "app_debug"})
    public static final class Welcome extends com.grameenlight.ui.screen.auth.SplashDestination {
        @org.jetbrains.annotations.NotNull()
        public static final com.grameenlight.ui.screen.auth.SplashDestination.Welcome INSTANCE = null;
        
        private Welcome() {
        }
    }
}