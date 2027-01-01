package com.nivora.app.ui.challenges;

import androidx.lifecycle.ViewModel;
import com.nivora.app.data.db.ChallengeDao;
import com.nivora.app.data.db.entities.BadgeEntity;
import com.nivora.app.data.db.entities.ChallengeEntity;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.SharingStarted;
import java.util.UUID;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\bJ\b\u0010\u0013\u001a\u00020\u0011H\u0002J\u0016\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0016R\u001d\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001d\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u001d\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"}, d2 = {"Lcom/nivora/app/ui/challenges/ChallengesViewModel;", "Landroidx/lifecycle/ViewModel;", "dao", "Lcom/nivora/app/data/db/ChallengeDao;", "(Lcom/nivora/app/data/db/ChallengeDao;)V", "activeChallenges", "Lkotlinx/coroutines/flow/StateFlow;", "", "Lcom/nivora/app/data/db/entities/ChallengeEntity;", "getActiveChallenges", "()Lkotlinx/coroutines/flow/StateFlow;", "badges", "Lcom/nivora/app/data/db/entities/BadgeEntity;", "getBadges", "completedChallenges", "getCompletedChallenges", "completeChallenge", "", "challenge", "seedDefaultChallenges", "updateProgress", "progress", "", "app_release"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class ChallengesViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.nivora.app.data.db.ChallengeDao dao = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.nivora.app.data.db.entities.ChallengeEntity>> activeChallenges = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.nivora.app.data.db.entities.ChallengeEntity>> completedChallenges = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.nivora.app.data.db.entities.BadgeEntity>> badges = null;
    
    @javax.inject.Inject()
    public ChallengesViewModel(@org.jetbrains.annotations.NotNull()
    com.nivora.app.data.db.ChallengeDao dao) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.nivora.app.data.db.entities.ChallengeEntity>> getActiveChallenges() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.nivora.app.data.db.entities.ChallengeEntity>> getCompletedChallenges() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.nivora.app.data.db.entities.BadgeEntity>> getBadges() {
        return null;
    }
    
    private final void seedDefaultChallenges() {
    }
    
    public final void completeChallenge(@org.jetbrains.annotations.NotNull()
    com.nivora.app.data.db.entities.ChallengeEntity challenge) {
    }
    
    public final void updateProgress(@org.jetbrains.annotations.NotNull()
    com.nivora.app.data.db.entities.ChallengeEntity challenge, double progress) {
    }
}