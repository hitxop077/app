package com.paytm.sprint.sdk;

import com.paytm.sprint.sdk.delegates.SprintCustomActionables;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlinx.serialization.json.JsonObject;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0010H&¢\u0006\u0004\b\u000e\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u0013\u0010\u000fJ-\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0010H&¢\u0006\u0004\b\u0013\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\nH&¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0002H&¢\u0006\u0004\b\u0019\u0010\u0004J\u0017\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\nH&¢\u0006\u0004\b\u001b\u0010\u0018JE\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u001a\u0010\u001d\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00100\u001c2\u0006\u0010\u001a\u001a\u00020\n2\b\b\u0002\u0010\u001e\u001a\u00020\u0007H&¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010!\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\nH&¢\u0006\u0004\b!\u0010\u0016J\u001d\u0010%\u001a\u00020\u00022\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"H&¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0007H&¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\nH&¢\u0006\u0004\b*\u0010+R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020-0,8&X¦\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/¨\u00061"}, d2 = {"Lcom/paytm/sprint/sdk/SprintScreenHostApi;", "", "", "retry", "()V", "Lcom/paytm/sprint/sdk/SprintModel;", "model", "", "tryReloadDataOnly", "(Lcom/paytm/sprint/sdk/SprintModel;)Z", "", "namespace", "Lkotlinx/serialization/json/JsonObject;", "json", "setHostNamespaceData", "(Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;)V", "", Item.CTA_URL_TYPE_MAP, "(Ljava/lang/String;Ljava/util/Map;)V", "mergeHostNamespaceData", "jsonString", "setHostNamespaceJson", "(Ljava/lang/String;Ljava/lang/String;)V", "removeHostNamespaceData", "(Ljava/lang/String;)V", "clearHostNamespaceData", "storeAt", "requestDataProviderRevalidation", "Lkotlinx/coroutines/flow/HicDZW;", "flow", "distinctUntilChanged", "bindHostNamespaceToDataProviderRevalidation", "(Ljava/lang/String;Lkotlinx/coroutines/flow/HicDZW;Ljava/lang/String;Z)V", "unbindHostNamespaceFlowForDataProviderRevalidation", "", "Lcom/paytm/sprint/sdk/delegates/SprintCustomActionables;", "providers", "setLocalCustomActionables", "(Ljava/util/List;)V", "triggerNetworkRefresh", "()Z", "actionJson", "dispatchAction", "(Ljava/lang/String;)Z", "Lkotlinx/coroutines/flow/CWlPQz9u;", "Lcom/paytm/sprint/sdk/SprintScreenUiState;", "getUiState", "()Lkotlinx/coroutines/flow/CWlPQz9u;", "uiState", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SprintScreenHostApi {

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void bindHostNamespaceToDataProviderRevalidation$default(SprintScreenHostApi sprintScreenHostApi, String str, kotlinx.coroutines.flow.HicDZW hicDZW, String str2, boolean z10, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: bindHostNamespaceToDataProviderRevalidation");
            }
            if ((i10 & 8) != 0) {
                z10 = true;
            }
            sprintScreenHostApi.bindHostNamespaceToDataProviderRevalidation(str, hicDZW, str2, z10);
        }
    }

    void bindHostNamespaceToDataProviderRevalidation(String namespace, kotlinx.coroutines.flow.HicDZW flow, String storeAt, boolean distinctUntilChanged);

    void clearHostNamespaceData();

    boolean dispatchAction(String actionJson);

    kotlinx.coroutines.flow.CWlPQz9u getUiState();

    void mergeHostNamespaceData(String namespace, Map<String, ? extends Object> map);

    void mergeHostNamespaceData(String namespace, JsonObject json);

    void removeHostNamespaceData(String namespace);

    void requestDataProviderRevalidation(String storeAt);

    void retry();

    void setHostNamespaceData(String namespace, Map<String, ? extends Object> map);

    void setHostNamespaceData(String namespace, JsonObject json);

    void setHostNamespaceJson(String namespace, String jsonString);

    void setLocalCustomActionables(List<? extends SprintCustomActionables> providers);

    boolean triggerNetworkRefresh();

    boolean tryReloadDataOnly(SprintModel model);

    void unbindHostNamespaceFlowForDataProviderRevalidation(String namespace, String storeAt);
}
