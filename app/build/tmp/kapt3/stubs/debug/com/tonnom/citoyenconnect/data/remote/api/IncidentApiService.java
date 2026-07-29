package com.tonnom.citoyenconnect.data.remote.api;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u0005J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007H\u00a7@\u00a2\u0006\u0002\u0010\bJ.\u0010\t\u001a\u00020\u00032\b\b\u0001\u0010\n\u001a\u00020\u000b2\u0014\b\u0001\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\rH\u00a7@\u00a2\u0006\u0002\u0010\u000f\u00a8\u0006\u0010"}, d2 = {"Lcom/tonnom/citoyenconnect/data/remote/api/IncidentApiService;", "", "createIncident", "Lcom/tonnom/citoyenconnect/data/remote/dto/IncidentDto;", "incident", "(Lcom/tonnom/citoyenconnect/data/remote/dto/IncidentDto;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getIncidents", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateStatus", "id", "", "status", "", "", "(JLjava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface IncidentApiService {
    
    @retrofit2.http.GET(value = "incidents")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getIncidents(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.tonnom.citoyenconnect.data.remote.dto.IncidentDto>> $completion);
    
    @retrofit2.http.POST(value = "incidents")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object createIncident(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.tonnom.citoyenconnect.data.remote.dto.IncidentDto incident, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.tonnom.citoyenconnect.data.remote.dto.IncidentDto> $completion);
    
    @retrofit2.http.PATCH(value = "incidents/{id}")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateStatus(@retrofit2.http.Path(value = "id")
    long id, @retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    java.util.Map<java.lang.String, java.lang.String> status, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.tonnom.citoyenconnect.data.remote.dto.IncidentDto> $completion);
}