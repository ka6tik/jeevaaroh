package com.nivora.app.health;

/**
 * Activity multipliers from Mifflin-St Jeor validation literature.
 * Labels match FAO/WHO/UNU 2004 physical activity levels.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0007R\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\tj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011\u00a8\u0006\u0012"}, d2 = {"Lcom/nivora/app/health/ActivityLevel;", "", "factor", "", "label", "", "description", "(Ljava/lang/String;IDLjava/lang/String;Ljava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "getFactor", "()D", "getLabel", "SEDENTARY", "LIGHTLY_ACTIVE", "MODERATELY_ACTIVE", "VERY_ACTIVE", "EXTRA_ACTIVE", "app_release"})
public enum ActivityLevel {
    /*public static final*/ SEDENTARY /* = new SEDENTARY(0.0, null, null) */,
    /*public static final*/ LIGHTLY_ACTIVE /* = new LIGHTLY_ACTIVE(0.0, null, null) */,
    /*public static final*/ MODERATELY_ACTIVE /* = new MODERATELY_ACTIVE(0.0, null, null) */,
    /*public static final*/ VERY_ACTIVE /* = new VERY_ACTIVE(0.0, null, null) */,
    /*public static final*/ EXTRA_ACTIVE /* = new EXTRA_ACTIVE(0.0, null, null) */;
    private final double factor = 0.0;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String label = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String description = null;
    
    ActivityLevel(double factor, java.lang.String label, java.lang.String description) {
    }
    
    public final double getFactor() {
        return 0.0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getLabel() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getDescription() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public static kotlin.enums.EnumEntries<com.nivora.app.health.ActivityLevel> getEntries() {
        return null;
    }
}