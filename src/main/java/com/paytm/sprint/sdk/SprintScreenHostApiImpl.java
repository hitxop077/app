package com.paytm.sprint.sdk;

import com.paytm.sprint.sdk.delegates.SprintCustomActionables;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0014H\u0016¢\u0006\u0004\b\u0012\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0013J-\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001e\u0010\bJ\u0017\u0010 \u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b \u0010\u001dJC\u0010$\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u001a\u0010\"\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00140!2\u0006\u0010\u001f\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u000bH\u0016¢\u0006\u0004\b$\u0010%J\u001f\u0010&\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b&\u0010\u001bJ\u001d\u0010*\u001a\u00020\u00062\f\u0010)\u001a\b\u0012\u0004\u0012\u00020(0'H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u000bH\u0016¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020\u000eH\u0016¢\u0006\u0004\b/\u00100R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00101R\u001a\u00106\u001a\b\u0012\u0004\u0012\u000203028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u00105¨\u00067"}, d2 = {"Lcom/paytm/sprint/sdk/SprintScreenHostApiImpl;", "Lcom/paytm/sprint/sdk/SprintScreenHostApi;", "Lcom/paytm/sprint/sdk/SprintScreenViewModel;", "viewModel", "<init>", "(Lcom/paytm/sprint/sdk/SprintScreenViewModel;)V", "", "retry", "()V", "Lcom/paytm/sprint/sdk/SprintModel;", "model", "", "tryReloadDataOnly", "(Lcom/paytm/sprint/sdk/SprintModel;)Z", "", "namespace", "Lkotlinx/serialization/json/JsonObject;", "json", "setHostNamespaceData", "(Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;)V", "", "", Item.CTA_URL_TYPE_MAP, "(Ljava/lang/String;Ljava/util/Map;)V", "mergeHostNamespaceData", "jsonString", "setHostNamespaceJson", "(Ljava/lang/String;Ljava/lang/String;)V", "removeHostNamespaceData", "(Ljava/lang/String;)V", "clearHostNamespaceData", "storeAt", "requestDataProviderRevalidation", "Lkotlinx/coroutines/flow/HicDZW;", "flow", "distinctUntilChanged", "bindHostNamespaceToDataProviderRevalidation", "(Ljava/lang/String;Lkotlinx/coroutines/flow/HicDZW;Ljava/lang/String;Z)V", "unbindHostNamespaceFlowForDataProviderRevalidation", "", "Lcom/paytm/sprint/sdk/delegates/SprintCustomActionables;", "providers", "setLocalCustomActionables", "(Ljava/util/List;)V", "triggerNetworkRefresh", "()Z", "actionJson", "dispatchAction", "(Ljava/lang/String;)Z", "Lcom/paytm/sprint/sdk/SprintScreenViewModel;", "Lkotlinx/coroutines/flow/CWlPQz9u;", "Lcom/paytm/sprint/sdk/SprintScreenUiState;", "getUiState", "()Lkotlinx/coroutines/flow/CWlPQz9u;", "uiState", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SprintScreenHostApiImpl implements SprintScreenHostApi {
    public static final int $stable = 8;
    private final SprintScreenViewModel viewModel;

    public SprintScreenHostApiImpl(SprintScreenViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.viewModel = viewModel;
    }

    @Override // com.paytm.sprint.sdk.SprintScreenHostApi
    public void bindHostNamespaceToDataProviderRevalidation(String namespace, kotlinx.coroutines.flow.HicDZW flow, String storeAt, boolean distinctUntilChanged) {
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        Intrinsics.checkNotNullParameter(flow, "flow");
        Intrinsics.checkNotNullParameter(storeAt, "storeAt");
        this.viewModel.bindHostNamespaceToDataProviderRevalidation(namespace, flow, storeAt, distinctUntilChanged);
    }

    @Override // com.paytm.sprint.sdk.SprintScreenHostApi
    public void clearHostNamespaceData() {
        this.viewModel.clearHostNamespaceData();
    }

    @Override // com.paytm.sprint.sdk.SprintScreenHostApi
    public boolean dispatchAction(String actionJson) {
        Intrinsics.checkNotNullParameter(actionJson, "actionJson");
        return this.viewModel.dispatchAction(actionJson);
    }

    @Override // com.paytm.sprint.sdk.SprintScreenHostApi
    public kotlinx.coroutines.flow.CWlPQz9u getUiState() {
        return this.viewModel.getUiState();
    }

    @Override // com.paytm.sprint.sdk.SprintScreenHostApi
    public void mergeHostNamespaceData(String namespace, JsonObject json) {
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        Intrinsics.checkNotNullParameter(json, "json");
        this.viewModel.mergeHostNamespaceData(namespace, json);
    }

    @Override // com.paytm.sprint.sdk.SprintScreenHostApi
    public void removeHostNamespaceData(String namespace) {
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        this.viewModel.removeHostNamespaceData(namespace);
    }

    @Override // com.paytm.sprint.sdk.SprintScreenHostApi
    public void requestDataProviderRevalidation(String storeAt) {
        Intrinsics.checkNotNullParameter(storeAt, "storeAt");
        this.viewModel.requestDataProviderRevalidation(storeAt);
    }

    @Override // com.paytm.sprint.sdk.SprintScreenHostApi
    public void retry() {
        this.viewModel.retry();
    }

    @Override // com.paytm.sprint.sdk.SprintScreenHostApi
    public void setHostNamespaceData(String namespace, JsonObject json) {
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        Intrinsics.checkNotNullParameter(json, "json");
        this.viewModel.setHostNamespaceData(namespace, json);
    }

    @Override // com.paytm.sprint.sdk.SprintScreenHostApi
    public void setHostNamespaceJson(String namespace, String jsonString) {
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        this.viewModel.setHostNamespaceJson(namespace, jsonString);
    }

    @Override // com.paytm.sprint.sdk.SprintScreenHostApi
    public void setLocalCustomActionables(List<? extends SprintCustomActionables> providers) {
        Intrinsics.checkNotNullParameter(providers, "providers");
        this.viewModel.getBindsValue().setLocalCustomActionables(providers);
    }

    @Override // com.paytm.sprint.sdk.SprintScreenHostApi
    public boolean triggerNetworkRefresh() {
        return this.viewModel.triggerNetworkRefresh();
    }

    @Override // com.paytm.sprint.sdk.SprintScreenHostApi
    public boolean tryReloadDataOnly(SprintModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return this.viewModel.tryReloadDataOnly(model);
    }

    @Override // com.paytm.sprint.sdk.SprintScreenHostApi
    public void unbindHostNamespaceFlowForDataProviderRevalidation(String namespace, String storeAt) {
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        Intrinsics.checkNotNullParameter(storeAt, "storeAt");
        this.viewModel.unbindHostNamespaceFlowForDataProviderRevalidation(namespace, storeAt);
    }

    @Override // com.paytm.sprint.sdk.SprintScreenHostApi
    public void mergeHostNamespaceData(String namespace, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        Intrinsics.checkNotNullParameter(map, "map");
        this.viewModel.mergeHostNamespaceData(namespace, map);
    }

    @Override // com.paytm.sprint.sdk.SprintScreenHostApi
    public void setHostNamespaceData(String namespace, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        Intrinsics.checkNotNullParameter(map, "map");
        this.viewModel.setHostNamespaceData(namespace, map);
    }
}
