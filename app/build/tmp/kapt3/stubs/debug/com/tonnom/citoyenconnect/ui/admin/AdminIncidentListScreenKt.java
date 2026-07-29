package com.tonnom.citoyenconnect.ui.admin;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u00000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a8\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\fH\u0007\u001aB\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u00122\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u00122\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0012H\u0007\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0004\u00a8\u0006\u0015"}, d2 = {"services", "", "", "getServices", "()Ljava/util/List;", "statuts", "getStatuts", "AdminIncidentCard", "", "incident", "Lcom/tonnom/citoyenconnect/data/local/entity/IncidentEntity;", "onStatusChange", "Lkotlin/Function1;", "onServiceChange", "AdminIncidentListScreen", "viewModel", "Lcom/tonnom/citoyenconnect/viewmodel/AdminViewModel;", "onNavigateToMap", "Lkotlin/Function0;", "onNavigateToCategories", "onNavigateToStats", "app_debug"})
public final class AdminIncidentListScreenKt {
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<java.lang.String> statuts = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<java.lang.String> services = null;
    
    @org.jetbrains.annotations.NotNull()
    public static final java.util.List<java.lang.String> getStatuts() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public static final java.util.List<java.lang.String> getServices() {
        return null;
    }
    
    @androidx.compose.runtime.Composable()
    public static final void AdminIncidentListScreen(@org.jetbrains.annotations.NotNull()
    com.tonnom.citoyenconnect.viewmodel.AdminViewModel viewModel, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onNavigateToMap, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onNavigateToCategories, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onNavigateToStats) {
    }
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    public static final void AdminIncidentCard(@org.jetbrains.annotations.NotNull()
    com.tonnom.citoyenconnect.data.local.entity.IncidentEntity incident, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onStatusChange, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onServiceChange) {
    }
}