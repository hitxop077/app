package com.paytm.sprint.sdk.analytics;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.paytm.sprint.sdk.analytics.AnalyticsEngine$Companion", f = "AnalyticsEngine.kt", i = {0}, l = {740}, m = "clearSessionOnceMarkers", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
public final class AnalyticsEngine$Companion$clearSessionOnceMarkers$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AnalyticsEngine.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnalyticsEngine$Companion$clearSessionOnceMarkers$1(AnalyticsEngine.Companion companion, Continuation<? super AnalyticsEngine$Companion$clearSessionOnceMarkers$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.clearSessionOnceMarkers(this);
    }
}
