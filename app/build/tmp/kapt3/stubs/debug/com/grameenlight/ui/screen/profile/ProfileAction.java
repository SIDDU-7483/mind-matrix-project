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

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0003\u0004\u0005\u0006\u0007B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\u0005\b\t\n\u000b\f\u00a8\u0006\r"}, d2 = {"Lcom/grameenlight/ui/screen/profile/ProfileAction;", "", "()V", "AccountDeleted", "Error", "None", "ProfileUpdated", "SignedOut", "Lcom/grameenlight/ui/screen/profile/ProfileAction$AccountDeleted;", "Lcom/grameenlight/ui/screen/profile/ProfileAction$Error;", "Lcom/grameenlight/ui/screen/profile/ProfileAction$None;", "Lcom/grameenlight/ui/screen/profile/ProfileAction$ProfileUpdated;", "Lcom/grameenlight/ui/screen/profile/ProfileAction$SignedOut;", "app_debug"})
public abstract class ProfileAction {
    
    private ProfileAction() {
        super();
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/grameenlight/ui/screen/profile/ProfileAction$AccountDeleted;", "Lcom/grameenlight/ui/screen/profile/ProfileAction;", "()V", "app_debug"})
    public static final class AccountDeleted extends com.grameenlight.ui.screen.profile.ProfileAction {
        @org.jetbrains.annotations.NotNull()
        public static final com.grameenlight.ui.screen.profile.ProfileAction.AccountDeleted INSTANCE = null;
        
        private AccountDeleted() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010"}, d2 = {"Lcom/grameenlight/ui/screen/profile/ProfileAction$Error;", "Lcom/grameenlight/ui/screen/profile/ProfileAction;", "message", "", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_debug"})
    public static final class Error extends com.grameenlight.ui.screen.profile.ProfileAction {
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String message = null;
        
        public Error(@org.jetbrains.annotations.NotNull()
        java.lang.String message) {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getMessage() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.grameenlight.ui.screen.profile.ProfileAction.Error copy(@org.jetbrains.annotations.NotNull()
        java.lang.String message) {
            return null;
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/grameenlight/ui/screen/profile/ProfileAction$None;", "Lcom/grameenlight/ui/screen/profile/ProfileAction;", "()V", "app_debug"})
    public static final class None extends com.grameenlight.ui.screen.profile.ProfileAction {
        @org.jetbrains.annotations.NotNull()
        public static final com.grameenlight.ui.screen.profile.ProfileAction.None INSTANCE = null;
        
        private None() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/grameenlight/ui/screen/profile/ProfileAction$ProfileUpdated;", "Lcom/grameenlight/ui/screen/profile/ProfileAction;", "()V", "app_debug"})
    public static final class ProfileUpdated extends com.grameenlight.ui.screen.profile.ProfileAction {
        @org.jetbrains.annotations.NotNull()
        public static final com.grameenlight.ui.screen.profile.ProfileAction.ProfileUpdated INSTANCE = null;
        
        private ProfileUpdated() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/grameenlight/ui/screen/profile/ProfileAction$SignedOut;", "Lcom/grameenlight/ui/screen/profile/ProfileAction;", "()V", "app_debug"})
    public static final class SignedOut extends com.grameenlight.ui.screen.profile.ProfileAction {
        @org.jetbrains.annotations.NotNull()
        public static final com.grameenlight.ui.screen.profile.ProfileAction.SignedOut INSTANCE = null;
        
        private SignedOut() {
        }
    }
}