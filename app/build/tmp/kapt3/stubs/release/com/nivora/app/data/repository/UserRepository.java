package com.nivora.app.data.repository;

import com.nivora.app.data.datastore.UserPreferences;
import com.nivora.app.data.db.UserDao;
import com.nivora.app.data.db.entities.UserEntity;
import com.nivora.app.domain.model.User;
import kotlinx.coroutines.flow.Flow;
import org.json.JSONArray;
import javax.inject.Inject;
import javax.inject.Singleton;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0010\u0010\f\u001a\u0004\u0018\u00010\tH\u0086@\u00a2\u0006\u0002\u0010\rJ\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bJ\u001e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0013H\u0086@\u00a2\u0006\u0002\u0010\u0014R\u0019\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"}, d2 = {"Lcom/nivora/app/data/repository/UserRepository;", "", "userDao", "Lcom/nivora/app/data/db/UserDao;", "prefs", "Lcom/nivora/app/data/datastore/UserPreferences;", "(Lcom/nivora/app/data/db/UserDao;Lcom/nivora/app/data/datastore/UserPreferences;)V", "currentUser", "Lkotlinx/coroutines/flow/Flow;", "Lcom/nivora/app/domain/model/User;", "getCurrentUser", "()Lkotlinx/coroutines/flow/Flow;", "getFirst", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeFirst", "save", "", "user", "isNew", "", "(Lcom/nivora/app/domain/model/User;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"})
public final class UserRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.nivora.app.data.db.UserDao userDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.nivora.app.data.datastore.UserPreferences prefs = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.Flow<com.nivora.app.domain.model.User> currentUser = null;
    
    @javax.inject.Inject()
    public UserRepository(@org.jetbrains.annotations.NotNull()
    com.nivora.app.data.db.UserDao userDao, @org.jetbrains.annotations.NotNull()
    com.nivora.app.data.datastore.UserPreferences prefs) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<com.nivora.app.domain.model.User> getCurrentUser() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object save(@org.jetbrains.annotations.NotNull()
    com.nivora.app.domain.model.User user, boolean isNew, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<com.nivora.app.domain.model.User> observeFirst() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getFirst(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.nivora.app.domain.model.User> $completion) {
        return null;
    }
}