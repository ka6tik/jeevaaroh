package com.nivora.app.data.repository;

import com.nivora.app.data.db.FoodItemDao;
import com.nivora.app.data.db.FoodLogDao;
import com.nivora.app.data.db.entities.FoodItemEntity;
import com.nivora.app.data.db.entities.FoodLogEntity;
import kotlinx.coroutines.flow.Flow;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.UUID;
import javax.inject.Inject;
import javax.inject.Singleton;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u000bJ\u001a\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r2\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u0012\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u000bJ.\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0018H\u0086@\u00a2\u0006\u0002\u0010\u0019J\u001a\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r2\u0006\u0010\u001b\u001a\u00020\u0011J\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00180\r2\u0006\u0010\u0014\u001a\u00020\u0011J\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00180\r2\u0006\u0010\u0014\u001a\u00020\u0011J\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00180\r2\u0006\u0010\u0014\u001a\u00020\u0011J\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00180\r2\u0006\u0010\u0014\u001a\u00020\u0011J\u001a\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000e0\r2\u0006\u0010\u0014\u001a\u00020\u0011J\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00180\r2\u0006\u0010\u0014\u001a\u00020\u0011J\u0014\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020$0#H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006%"}, d2 = {"Lcom/nivora/app/data/repository/FoodRepository;", "", "foodItemDao", "Lcom/nivora/app/data/db/FoodItemDao;", "foodLogDao", "Lcom/nivora/app/data/db/FoodLogDao;", "(Lcom/nivora/app/data/db/FoodItemDao;Lcom/nivora/app/data/db/FoodLogDao;)V", "deleteLog", "", "log", "Lcom/nivora/app/data/db/entities/FoodLogEntity;", "(Lcom/nivora/app/data/db/entities/FoodLogEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foodsByCategory", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/nivora/app/data/db/entities/FoodItemEntity;", "cat", "", "insertLog", "logFood", "userId", "item", "mealType", "servings", "", "(Ljava/lang/String;Lcom/nivora/app/data/db/entities/FoodItemEntity;Ljava/lang/String;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "searchFoods", "q", "todayCalories", "todayCarbs", "todayFat", "todayFibre", "todayLogs", "todayProtein", "todayRange", "Lkotlin/Pair;", "", "app_release"})
public final class FoodRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.nivora.app.data.db.FoodItemDao foodItemDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.nivora.app.data.db.FoodLogDao foodLogDao = null;
    
    @javax.inject.Inject()
    public FoodRepository(@org.jetbrains.annotations.NotNull()
    com.nivora.app.data.db.FoodItemDao foodItemDao, @org.jetbrains.annotations.NotNull()
    com.nivora.app.data.db.FoodLogDao foodLogDao) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.nivora.app.data.db.entities.FoodItemEntity>> searchFoods(@org.jetbrains.annotations.NotNull()
    java.lang.String q) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.nivora.app.data.db.entities.FoodItemEntity>> foodsByCategory(@org.jetbrains.annotations.NotNull()
    java.lang.String cat) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object logFood(@org.jetbrains.annotations.NotNull()
    java.lang.String userId, @org.jetbrains.annotations.NotNull()
    com.nivora.app.data.db.entities.FoodItemEntity item, @org.jetbrains.annotations.NotNull()
    java.lang.String mealType, float servings, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.nivora.app.data.db.entities.FoodLogEntity>> todayLogs(@org.jetbrains.annotations.NotNull()
    java.lang.String userId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.lang.Float> todayCalories(@org.jetbrains.annotations.NotNull()
    java.lang.String userId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.lang.Float> todayProtein(@org.jetbrains.annotations.NotNull()
    java.lang.String userId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.lang.Float> todayCarbs(@org.jetbrains.annotations.NotNull()
    java.lang.String userId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.lang.Float> todayFat(@org.jetbrains.annotations.NotNull()
    java.lang.String userId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.lang.Float> todayFibre(@org.jetbrains.annotations.NotNull()
    java.lang.String userId) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object insertLog(@org.jetbrains.annotations.NotNull()
    com.nivora.app.data.db.entities.FoodLogEntity log, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deleteLog(@org.jetbrains.annotations.NotNull()
    com.nivora.app.data.db.entities.FoodLogEntity log, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    private final kotlin.Pair<java.lang.Long, java.lang.Long> todayRange() {
        return null;
    }
}