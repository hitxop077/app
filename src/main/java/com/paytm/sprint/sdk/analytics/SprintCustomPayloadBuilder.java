package com.paytm.sprint.sdk.analytics;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/paytm/sprint/sdk/analytics/SprintCustomPayloadBuilder;", "", "buildPayload", "Lcom/paytm/sprint/sdk/analytics/AnalyticsPayload;", "context", "Lcom/paytm/sprint/sdk/analytics/CustomPayloadContext;", "(Lcom/paytm/sprint/sdk/analytics/CustomPayloadContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SprintCustomPayloadBuilder {
    Object buildPayload(CustomPayloadContext customPayloadContext, Continuation<? super AnalyticsPayload> continuation);
}
