package com.nivora.app.data.repository;

import com.nivora.app.data.db.MeasurementDao;
import com.nivora.app.data.db.entities.MeasurementEntity;
import com.nivora.app.domain.model.Measurement;
import kotlinx.coroutines.flow.Flow;
import javax.inject.Inject;
import javax.inject.Singleton;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\tJ\u001a\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\f0\u000b2\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0006H\u0086@\u00a2\u0006\u0002\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011"}, d2 = {"Lcom/nivora/app/data/repository/MeasurementRepository;", "", "measurementDao", "Lcom/nivora/app/data/db/MeasurementDao;", "(Lcom/nivora/app/data/db/MeasurementDao;)V", "getLatest", "Lcom/nivora/app/domain/model/Measurement;", "userId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeForUser", "Lkotlinx/coroutines/flow/Flow;", "", "save", "", "measurement", "(Lcom/nivora/app/domain/model/Measurement;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"})
public final class MeasurementRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.nivora.app.data.db.MeasurementDao measurementDao = null;
    
    @javax.inject.Inject()
    public MeasurementRepository(@org.jetbrains.annotations.NotNull()
    com.nivora.app.data.db.MeasurementDao measurementDao) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.nivora.app.domain.model.Measurement>> observeForUser(@org.jetbrains.annotations.NotNull()
    java.lang.String userId) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getLatest(@org.jetbrains.annotations.NotNull()
    java.lang.String userId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.nivora.app.domain.model.Measurement> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object save(@org.jetbrains.annotations.NotNull()
    com.nivora.app.domain.model.Measurement measurement, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}