package com.nivora.app.data.db;

import com.nivora.app.data.db.FoodSeedData;
import javax.inject.Inject;
import javax.inject.Singleton;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u0006H\u0086@\u00a2\u0006\u0002\u0010\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2 = {"Lcom/nivora/app/data/db/FoodDatabaseSeeder;", "", "foodItemDao", "Lcom/nivora/app/data/db/FoodItemDao;", "(Lcom/nivora/app/data/db/FoodItemDao;)V", "seedIfEmpty", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"})
public final class FoodDatabaseSeeder {
    @org.jetbrains.annotations.NotNull()
    private final com.nivora.app.data.db.FoodItemDao foodItemDao = null;
    
    @javax.inject.Inject()
    public FoodDatabaseSeeder(@org.jetbrains.annotations.NotNull()
    com.nivora.app.data.db.FoodItemDao foodItemDao) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object seedIfEmpty(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}