package com.tonnom.citoyenconnect.viewmodel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\bJ\u000e\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\rR\u001d\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2 = {"Lcom/tonnom/citoyenconnect/viewmodel/IncidentViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/tonnom/citoyenconnect/data/repository/IncidentRepository;", "(Lcom/tonnom/citoyenconnect/data/repository/IncidentRepository;)V", "incidents", "Lkotlinx/coroutines/flow/StateFlow;", "", "Lcom/tonnom/citoyenconnect/data/local/entity/IncidentEntity;", "getIncidents", "()Lkotlinx/coroutines/flow/StateFlow;", "userId", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "reportIncident", "", "incident", "setUserId", "id", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class IncidentViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.tonnom.citoyenconnect.data.repository.IncidentRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> userId = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.tonnom.citoyenconnect.data.local.entity.IncidentEntity>> incidents = null;
    
    @javax.inject.Inject()
    public IncidentViewModel(@org.jetbrains.annotations.NotNull()
    com.tonnom.citoyenconnect.data.repository.IncidentRepository repository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.tonnom.citoyenconnect.data.local.entity.IncidentEntity>> getIncidents() {
        return null;
    }
    
    public final void setUserId(@org.jetbrains.annotations.NotNull()
    java.lang.String id) {
    }
    
    public final void reportIncident(@org.jetbrains.annotations.NotNull()
    com.tonnom.citoyenconnect.data.local.entity.IncidentEntity incident) {
    }
}