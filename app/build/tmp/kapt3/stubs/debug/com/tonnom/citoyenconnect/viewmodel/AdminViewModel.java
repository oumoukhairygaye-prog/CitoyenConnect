package com.tonnom.citoyenconnect.viewmodel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u0016\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0012R\u001d\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"}, d2 = {"Lcom/tonnom/citoyenconnect/viewmodel/AdminViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/tonnom/citoyenconnect/data/repository/IncidentRepository;", "context", "Landroid/content/Context;", "(Lcom/tonnom/citoyenconnect/data/repository/IncidentRepository;Landroid/content/Context;)V", "allIncidents", "Lkotlinx/coroutines/flow/StateFlow;", "", "Lcom/tonnom/citoyenconnect/data/local/entity/IncidentEntity;", "getAllIncidents", "()Lkotlinx/coroutines/flow/StateFlow;", "assignService", "", "incidentId", "", "service", "", "changeStatus", "status", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class AdminViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.tonnom.citoyenconnect.data.repository.IncidentRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final android.content.Context context = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.tonnom.citoyenconnect.data.local.entity.IncidentEntity>> allIncidents = null;
    
    @javax.inject.Inject()
    public AdminViewModel(@org.jetbrains.annotations.NotNull()
    com.tonnom.citoyenconnect.data.repository.IncidentRepository repository, @dagger.hilt.android.qualifiers.ApplicationContext()
    @org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.tonnom.citoyenconnect.data.local.entity.IncidentEntity>> getAllIncidents() {
        return null;
    }
    
    public final void changeStatus(long incidentId, @org.jetbrains.annotations.NotNull()
    java.lang.String status) {
    }
    
    public final void assignService(long incidentId, @org.jetbrains.annotations.NotNull()
    java.lang.String service) {
    }
}