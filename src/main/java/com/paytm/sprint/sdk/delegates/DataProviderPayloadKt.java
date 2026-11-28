package com.paytm.sprint.sdk.delegates;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.HicDZW;
import kotlinx.serialization.json.JsonElement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0017\u0010\u0007\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00000\u0006¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lkotlinx/serialization/json/JsonElement;", "Lcom/paytm/sprint/sdk/delegates/PlatformReactiveJsonStream;", "reactive", "Lcom/paytm/sprint/sdk/delegates/DataProviderPayload;", "toDataProviderPayload", "(Lkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/delegates/PlatformReactiveJsonStream;)Lcom/paytm/sprint/sdk/delegates/DataProviderPayload;", "Lkotlinx/coroutines/flow/HicDZW;", "asPlatformReactiveJsonStream", "(Lkotlinx/coroutines/flow/HicDZW;)Lcom/paytm/sprint/sdk/delegates/PlatformReactiveJsonStream;", "sprint-sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DataProviderPayloadKt {
    public static final PlatformReactiveJsonStream asPlatformReactiveJsonStream(HicDZW hicDZW) {
        Intrinsics.checkNotNullParameter(hicDZW, "<this>");
        return new FlowPlatformReactiveJsonStream(hicDZW);
    }

    public static final DataProviderPayload toDataProviderPayload(JsonElement jsonElement, PlatformReactiveJsonStream platformReactiveJsonStream) {
        Intrinsics.checkNotNullParameter(jsonElement, "<this>");
        return new DataProviderPayload(jsonElement, platformReactiveJsonStream);
    }

    public static /* synthetic */ DataProviderPayload toDataProviderPayload$default(JsonElement jsonElement, PlatformReactiveJsonStream platformReactiveJsonStream, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            platformReactiveJsonStream = null;
        }
        return toDataProviderPayload(jsonElement, platformReactiveJsonStream);
    }
}
