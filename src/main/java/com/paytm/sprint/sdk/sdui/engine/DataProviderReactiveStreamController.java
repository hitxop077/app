package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.delegates.PlatformReactiveJsonStream;
import kotlin.Metadata;
import kotlinx.serialization.json.JsonElement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J4\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH&¨\u0006\u000e"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/DataProviderReactiveStreamController;", "", "registerSingleSourceReactiveStream", "", "normalizedStoreAt", "", "config", "Lcom/paytm/sprint/sdk/sdui/engine/ResolvedDataProviderConfig;", "bindValue", "Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;", "stream", "Lcom/paytm/sprint/sdk/delegates/PlatformReactiveJsonStream;", "snapshotMerged", "Lkotlinx/serialization/json/JsonElement;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface DataProviderReactiveStreamController {
    void registerSingleSourceReactiveStream(String normalizedStoreAt, ResolvedDataProviderConfig config, BindsValue bindValue, PlatformReactiveJsonStream stream, JsonElement snapshotMerged);
}
