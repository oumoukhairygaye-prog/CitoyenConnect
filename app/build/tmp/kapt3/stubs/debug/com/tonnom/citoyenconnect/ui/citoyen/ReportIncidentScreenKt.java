package com.tonnom.citoyenconnect.ui.citoyen;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000*\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007\u001a\u001a\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0007\u001a*\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u000e2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u0011H\u0007\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0004\u00a8\u0006\u0012"}, d2 = {"categories", "", "", "getCategories", "()Ljava/util/List;", "priorites", "getPriorites", "IncidentCard", "", "incident", "Lcom/tonnom/citoyenconnect/data/local/entity/IncidentEntity;", "IncidentListScreen", "userId", "viewModel", "Lcom/tonnom/citoyenconnect/viewmodel/IncidentViewModel;", "ReportIncidentScreen", "onNavigateToHistory", "Lkotlin/Function0;", "app_debug"})
public final class ReportIncidentScreenKt {
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<java.lang.String> categories = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<java.lang.String> priorites = null;
    
    @org.jetbrains.annotations.NotNull()
    public static final java.util.List<java.lang.String> getCategories() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public static final java.util.List<java.lang.String> getPriorites() {
        return null;
    }
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    public static final void ReportIncidentScreen(@org.jetbrains.annotations.NotNull()
    java.lang.String userId, @org.jetbrains.annotations.NotNull()
    com.tonnom.citoyenconnect.viewmodel.IncidentViewModel viewModel, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onNavigateToHistory) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void IncidentListScreen(@org.jetbrains.annotations.NotNull()
    java.lang.String userId, @org.jetbrains.annotations.NotNull()
    com.tonnom.citoyenconnect.viewmodel.IncidentViewModel viewModel) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void IncidentCard(@org.jetbrains.annotations.NotNull()
    com.tonnom.citoyenconnect.data.local.entity.IncidentEntity incident) {
    }
}