package com.nivora.app.ui.doctors;

import androidx.lifecycle.ViewModel;
import com.nivora.app.data.db.DoctorDao;
import com.nivora.app.data.db.entities.DoctorEntity;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.flow.SharingStarted;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\u0012\u001a\u00020\u0013H\u0002J\u000e\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0007J\u000e\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u000eR\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u001d\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000b\u00a8\u0006\u0019"}, d2 = {"Lcom/nivora/app/ui/doctors/DoctorViewModel;", "Landroidx/lifecycle/ViewModel;", "dao", "Lcom/nivora/app/data/db/DoctorDao;", "(Lcom/nivora/app/data/db/DoctorDao;)V", "_cityFilter", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "cityFilter", "Lkotlinx/coroutines/flow/StateFlow;", "getCityFilter", "()Lkotlinx/coroutines/flow/StateFlow;", "doctors", "", "Lcom/nivora/app/data/db/entities/DoctorEntity;", "getDoctors", "favorites", "getFavorites", "seedDoctors", "", "setCity", "c", "toggleFavorite", "doctor", "Companion", "app_release"})
@kotlin.OptIn(markerClass = {kotlinx.coroutines.ExperimentalCoroutinesApi.class})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class DoctorViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.nivora.app.data.db.DoctorDao dao = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> _cityFilter = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.String> cityFilter = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.nivora.app.data.db.entities.DoctorEntity>> doctors = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.nivora.app.data.db.entities.DoctorEntity>> favorites = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<com.nivora.app.data.db.entities.DoctorEntity> SAMPLE_DOCTORS = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.nivora.app.ui.doctors.DoctorViewModel.Companion Companion = null;
    
    @javax.inject.Inject()
    public DoctorViewModel(@org.jetbrains.annotations.NotNull()
    com.nivora.app.data.db.DoctorDao dao) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.String> getCityFilter() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.nivora.app.data.db.entities.DoctorEntity>> getDoctors() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.nivora.app.data.db.entities.DoctorEntity>> getFavorites() {
        return null;
    }
    
    public final void setCity(@org.jetbrains.annotations.NotNull()
    java.lang.String c) {
    }
    
    public final void toggleFavorite(@org.jetbrains.annotations.NotNull()
    com.nivora.app.data.db.entities.DoctorEntity doctor) {
    }
    
    private final void seedDoctors() {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2 = {"Lcom/nivora/app/ui/doctors/DoctorViewModel$Companion;", "", "()V", "SAMPLE_DOCTORS", "", "Lcom/nivora/app/data/db/entities/DoctorEntity;", "app_release"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}