package com.paytm.sprint.sdk;

import com.paytm.sprint.sdk.debug.AnalyticsTraceBuffer;
import com.paytm.sprint.sdk.debug.AnalyticsTraceEntry;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public /* synthetic */ class SprintScreenViewModel$analyticsEngine$2$1 extends FunctionReferenceImpl implements Function1<AnalyticsTraceEntry, Unit> {
    public SprintScreenViewModel$analyticsEngine$2$1(Object obj) {
        super(1, obj, AnalyticsTraceBuffer.class, "add", "add(Lcom/paytm/sprint/sdk/debug/AnalyticsTraceEntry;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AnalyticsTraceEntry analyticsTraceEntry) {
        invoke2(analyticsTraceEntry);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(AnalyticsTraceEntry p10) {
        Intrinsics.checkNotNullParameter(p10, "p0");
        ((AnalyticsTraceBuffer) this.receiver).add(p10);
    }
}
