package com.tonnom.citoyenconnect.data.repository;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\rJ\u001e\u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\rJ\u0012\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0011J\u001a\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u00112\u0006\u0010\u0015\u001a\u00020\fJ\u0016\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0013H\u0086@\u00a2\u0006\u0002\u0010\u0018R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"}, d2 = {"Lcom/tonnom/citoyenconnect/data/repository/IncidentRepository;", "", "dao", "Lcom/tonnom/citoyenconnect/data/local/dao/IncidentDao;", "api", "Lcom/tonnom/citoyenconnect/data/remote/api/IncidentApiService;", "(Lcom/tonnom/citoyenconnect/data/local/dao/IncidentDao;Lcom/tonnom/citoyenconnect/data/remote/api/IncidentApiService;)V", "assignService", "", "incidentId", "", "service", "", "(JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "changeStatus", "status", "getAllIncidents", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/tonnom/citoyenconnect/data/local/entity/IncidentEntity;", "getUserIncidents", "userId", "reportIncident", "incident", "(Lcom/tonnom/citoyenconnect/data/local/entity/IncidentEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class IncidentRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.tonnom.citoyenconnect.data.local.dao.IncidentDao dao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.tonnom.citoyenconnect.data.remote.api.IncidentApiService api = null;
    
    @javax.inject.Inject()
    public IncidentRepository(@org.jetbrains.annotations.NotNull()
    com.tonnom.citoyenconnect.data.local.dao.IncidentDao dao, @org.jetbrains.annotations.NotNull()
    com.tonnom.citoyenconnect.data.remote.api.IncidentApiService api) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.tonnom.citoyenconnect.data.local.entity.IncidentEntity>> getUserIncidents(@org.jetbrains.annotations.NotNull()
    java.lang.String userId) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object reportIncident(@org.jetbrains.annotations.NotNull()
    com.tonnom.citoyenconnect.data.local.entity.IncidentEntity incident, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.tonnom.citoyenconnect.data.local.entity.IncidentEntity>> getAllIncidents() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object changeStatus(long incidentId, @org.jetbrains.annotations.NotNull()
    java.lang.String status, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object assignService(long incidentId, @org.jetbrains.annotations.NotNull()
    java.lang.String service, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}