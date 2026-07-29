package com.tonnom.citoyenconnect.data;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.tonnom.citoyenconnect.data.local.dao.IncidentDao;
import com.tonnom.citoyenconnect.data.remote.api.IncidentApiService;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation"
})
public final class SyncWorker_Factory {
  private final Provider<IncidentDao> daoProvider;

  private final Provider<IncidentApiService> apiProvider;

  public SyncWorker_Factory(Provider<IncidentDao> daoProvider,
      Provider<IncidentApiService> apiProvider) {
    this.daoProvider = daoProvider;
    this.apiProvider = apiProvider;
  }

  public SyncWorker get(Context context, WorkerParameters params) {
    return newInstance(context, params, daoProvider.get(), apiProvider.get());
  }

  public static SyncWorker_Factory create(Provider<IncidentDao> daoProvider,
      Provider<IncidentApiService> apiProvider) {
    return new SyncWorker_Factory(daoProvider, apiProvider);
  }

  public static SyncWorker newInstance(Context context, WorkerParameters params, IncidentDao dao,
      IncidentApiService api) {
    return new SyncWorker(context, params, dao, api);
  }
}
