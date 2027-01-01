package com.nivora.app.health;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0007\b\tB\u000f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0003\n\u000b\f\u00a8\u0006\r"}, d2 = {"Lcom/nivora/app/health/WhrCategory;", "", "label", "", "(Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "High", "Low", "Moderate", "Lcom/nivora/app/health/WhrCategory$High;", "Lcom/nivora/app/health/WhrCategory$Low;", "Lcom/nivora/app/health/WhrCategory$Moderate;", "app_release"})
public abstract class WhrCategory {
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String label = null;
    
    private WhrCategory(java.lang.String label) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getLabel() {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/nivora/app/health/WhrCategory$High;", "Lcom/nivora/app/health/WhrCategory;", "()V", "app_release"})
    public static final class High extends com.nivora.app.health.WhrCategory {
        @org.jetbrains.annotations.NotNull()
        public static final com.nivora.app.health.WhrCategory.High INSTANCE = null;
        
        private High() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/nivora/app/health/WhrCategory$Low;", "Lcom/nivora/app/health/WhrCategory;", "()V", "app_release"})
    public static final class Low extends com.nivora.app.health.WhrCategory {
        @org.jetbrains.annotations.NotNull()
        public static final com.nivora.app.health.WhrCategory.Low INSTANCE = null;
        
        private Low() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/nivora/app/health/WhrCategory$Moderate;", "Lcom/nivora/app/health/WhrCategory;", "()V", "app_release"})
    public static final class Moderate extends com.nivora.app.health.WhrCategory {
        @org.jetbrains.annotations.NotNull()
        public static final com.nivora.app.health.WhrCategory.Moderate INSTANCE = null;
        
        private Moderate() {
        }
    }
}