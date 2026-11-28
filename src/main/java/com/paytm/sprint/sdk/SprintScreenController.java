package com.paytm.sprint.sdk;

import com.paytm.sprint.sdk.analytics.AnalyticsEngine;
import com.paytm.sprint.sdk.sdui.actions.DefaultStateProvider;
import com.paytm.sprint.sdk.sdui.engine.BindsValue;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\"\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001a8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/paytm/sprint/sdk/SprintScreenController;", "", "Lcom/paytm/sprint/sdk/SprintModel;", "model", "", "loadScreen", "(Lcom/paytm/sprint/sdk/SprintModel;)V", "retry", "()V", "Lkotlinx/coroutines/flow/CWlPQz9u;", "Lcom/paytm/sprint/sdk/SprintScreenUiState;", "getUiState", "()Lkotlinx/coroutines/flow/CWlPQz9u;", "uiState", "Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;", "getBindsValue", "()Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;", "bindsValue", "Lcom/paytm/sprint/sdk/sdui/actions/DefaultStateProvider;", "getStateProvider", "()Lcom/paytm/sprint/sdk/sdui/actions/DefaultStateProvider;", "stateProvider", "Lcom/paytm/sprint/sdk/analytics/AnalyticsEngine;", "getAnalyticsEngine", "()Lcom/paytm/sprint/sdk/analytics/AnalyticsEngine;", "analyticsEngine", "Lkotlin/Function1;", "", "getJqlResolver", "()Lkotlin/jvm/functions/Function1;", "jqlResolver", "Lcom/paytm/sprint/sdk/SprintScreenStateHolder;", "getStateHolder", "()Lcom/paytm/sprint/sdk/SprintScreenStateHolder;", "stateHolder", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SprintScreenController {
    AnalyticsEngine getAnalyticsEngine();

    BindsValue getBindsValue();

    Function1<String, String> getJqlResolver();

    SprintScreenStateHolder getStateHolder();

    DefaultStateProvider getStateProvider();

    kotlinx.coroutines.flow.CWlPQz9u getUiState();

    void loadScreen(SprintModel model);

    void retry();
}
