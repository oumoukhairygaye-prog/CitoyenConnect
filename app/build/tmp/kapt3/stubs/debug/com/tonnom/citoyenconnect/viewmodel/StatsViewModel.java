package com.tonnom.citoyenconnect.viewmodel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t\u00a8\u0006\n"}, d2 = {"Lcom/tonnom/citoyenconnect/viewmodel/StatsViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/tonnom/citoyenconnect/data/repository/IncidentRepository;", "(Lcom/tonnom/citoyenconnect/data/repository/IncidentRepository;)V", "stats", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/tonnom/citoyenconnect/viewmodel/IncidentStats;", "getStats", "()Lkotlinx/coroutines/flow/StateFlow;", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class StatsViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.tonnom.citoyenconnect.viewmodel.IncidentStats> stats = null;
    
    @javax.inject.Inject()
    public StatsViewModel(@org.jetbrains.annotations.NotNull()
    com.tonnom.citoyenconnect.data.repository.IncidentRepository repository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.tonnom.citoyenconnect.viewmodel.IncidentStats> getStats() {
        return null;
    }
}