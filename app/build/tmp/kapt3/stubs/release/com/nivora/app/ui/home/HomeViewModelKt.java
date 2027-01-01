package com.nivora.app.ui.home;

import android.content.Context;
import androidx.lifecycle.ViewModel;
import com.nivora.app.BuildConfig;
import com.nivora.app.data.datastore.UserPreferences;
import com.nivora.app.data.repository.FoodRepository;
import com.nivora.app.domain.model.HealthProfile;
import com.nivora.app.domain.usecase.GetHealthProfileUseCase;
import com.nivora.app.health.HealthConnectManager;
import dagger.hilt.android.lifecycle.HiltViewModel;
import dagger.hilt.android.qualifiers.ApplicationContext;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.StateFlow;
import org.json.JSONObject;
import java.net.URL;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0002"}, d2 = {"VERSION_CHECK_URL", "", "app_release"})
public final class HomeViewModelKt {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String VERSION_CHECK_URL = "https://raw.githubusercontent.com/ka6tik/jeevaaroh/main/version.json";
}