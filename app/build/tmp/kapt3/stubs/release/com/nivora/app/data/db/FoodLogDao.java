package com.nivora.app.data.db;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import com.nivora.app.data.db.entities.FoodLogEntity;
import kotlinx.coroutines.flow.Flow;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010\t\u001a\u00020\nH\u00a7@\u00a2\u0006\u0002\u0010\u000bJ\u0016\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J,\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\b0\u000e2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\'J(\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u000e2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0010H\'J(\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u000e2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0010H\'J(\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u000e2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0010H\'J(\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u000e2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0010H\'J(\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u000e2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0010H\'\u00a8\u0006\u001a"}, d2 = {"Lcom/nivora/app/data/db/FoodLogDao;", "", "delete", "", "log", "Lcom/nivora/app/data/db/entities/FoodLogEntity;", "(Lcom/nivora/app/data/db/entities/FoodLogEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllForUser", "", "uid", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insert", "logsForDay", "Lkotlinx/coroutines/flow/Flow;", "startMs", "", "endMs", "totalCalories", "", "s", "e", "totalCarbs", "totalFat", "totalFibre", "totalProtein", "app_release"})
@androidx.room.Dao()
public abstract interface FoodLogDao {
    
    @androidx.room.Insert()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insert(@org.jetbrains.annotations.NotNull()
    com.nivora.app.data.db.entities.FoodLogEntity log, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Delete()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object delete(@org.jetbrains.annotations.NotNull()
    com.nivora.app.data.db.entities.FoodLogEntity log, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM food_logs WHERE userId = :uid AND loggedAt >= :startMs AND loggedAt < :endMs ORDER BY loggedAt DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.nivora.app.data.db.entities.FoodLogEntity>> logsForDay(@org.jetbrains.annotations.NotNull()
    java.lang.String uid, long startMs, long endMs);
    
    @androidx.room.Query(value = "SELECT SUM(caloriesKcal) FROM food_logs WHERE userId = :uid AND loggedAt >= :s AND loggedAt < :e")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.lang.Float> totalCalories(@org.jetbrains.annotations.NotNull()
    java.lang.String uid, long s, long e);
    
    @androidx.room.Query(value = "SELECT SUM(proteinG) FROM food_logs WHERE userId = :uid AND loggedAt >= :s AND loggedAt < :e")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.lang.Float> totalProtein(@org.jetbrains.annotations.NotNull()
    java.lang.String uid, long s, long e);
    
    @androidx.room.Query(value = "SELECT SUM(carbsG) FROM food_logs WHERE userId = :uid AND loggedAt >= :s AND loggedAt < :e")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.lang.Float> totalCarbs(@org.jetbrains.annotations.NotNull()
    java.lang.String uid, long s, long e);
    
    @androidx.room.Query(value = "SELECT SUM(fatG) FROM food_logs WHERE userId = :uid AND loggedAt >= :s AND loggedAt < :e")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.lang.Float> totalFat(@org.jetbrains.annotations.NotNull()
    java.lang.String uid, long s, long e);
    
    @androidx.room.Query(value = "SELECT SUM(fibreG) FROM food_logs WHERE userId = :uid AND loggedAt >= :s AND loggedAt < :e")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.lang.Float> totalFibre(@org.jetbrains.annotations.NotNull()
    java.lang.String uid, long s, long e);
    
    @androidx.room.Query(value = "SELECT * FROM food_logs WHERE userId = :uid ORDER BY loggedAt DESC")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getAllForUser(@org.jetbrains.annotations.NotNull()
    java.lang.String uid, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.nivora.app.data.db.entities.FoodLogEntity>> $completion);
}