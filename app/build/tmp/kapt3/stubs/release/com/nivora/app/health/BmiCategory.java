package com.nivora.app.health;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\t\n\u000b\f\rB\u0017\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u0082\u0001\u0005\u000e\u000f\u0010\u0011\u0012\u00a8\u0006\u0013"}, d2 = {"Lcom/nivora/app/health/BmiCategory;", "", "label", "", "description", "(Ljava/lang/String;Ljava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "getLabel", "Normal", "ObeseI", "ObeseII", "Overweight", "Underweight", "Lcom/nivora/app/health/BmiCategory$Normal;", "Lcom/nivora/app/health/BmiCategory$ObeseI;", "Lcom/nivora/app/health/BmiCategory$ObeseII;", "Lcom/nivora/app/health/BmiCategory$Overweight;", "Lcom/nivora/app/health/BmiCategory$Underweight;", "app_release"})
public abstract class BmiCategory {
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String label = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String description = null;
    
    private BmiCategory(java.lang.String label, java.lang.String description) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getLabel() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getDescription() {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/nivora/app/health/BmiCategory$Normal;", "Lcom/nivora/app/health/BmiCategory;", "()V", "app_release"})
    public static final class Normal extends com.nivora.app.health.BmiCategory {
        @org.jetbrains.annotations.NotNull()
        public static final com.nivora.app.health.BmiCategory.Normal INSTANCE = null;
        
        private Normal() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/nivora/app/health/BmiCategory$ObeseI;", "Lcom/nivora/app/health/BmiCategory;", "()V", "app_release"})
    public static final class ObeseI extends com.nivora.app.health.BmiCategory {
        @org.jetbrains.annotations.NotNull()
        public static final com.nivora.app.health.BmiCategory.ObeseI INSTANCE = null;
        
        private ObeseI() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/nivora/app/health/BmiCategory$ObeseII;", "Lcom/nivora/app/health/BmiCategory;", "()V", "app_release"})
    public static final class ObeseII extends com.nivora.app.health.BmiCategory {
        @org.jetbrains.annotations.NotNull()
        public static final com.nivora.app.health.BmiCategory.ObeseII INSTANCE = null;
        
        private ObeseII() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/nivora/app/health/BmiCategory$Overweight;", "Lcom/nivora/app/health/BmiCategory;", "()V", "app_release"})
    public static final class Overweight extends com.nivora.app.health.BmiCategory {
        @org.jetbrains.annotations.NotNull()
        public static final com.nivora.app.health.BmiCategory.Overweight INSTANCE = null;
        
        private Overweight() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/nivora/app/health/BmiCategory$Underweight;", "Lcom/nivora/app/health/BmiCategory;", "()V", "app_release"})
    public static final class Underweight extends com.nivora.app.health.BmiCategory {
        @org.jetbrains.annotations.NotNull()
        public static final com.nivora.app.health.BmiCategory.Underweight INSTANCE = null;
        
        private Underweight() {
        }
    }
}