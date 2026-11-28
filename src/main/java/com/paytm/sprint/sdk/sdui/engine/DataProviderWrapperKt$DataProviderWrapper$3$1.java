package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.debug.DataTraceBuffer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DataProviderWrapperKt$DataProviderWrapper$3$1", f = "DataProviderWrapper.kt", i = {0, 1, 1}, l = {113, 131}, m = "invokeSuspend", n = {"inFlight", "outcomeBranch", "resolveStart"}, s = {"L$0", "L$0", "J$0"})
public final class DataProviderWrapperKt$DataProviderWrapper$3$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ BindsValue $bindValue;
    final /* synthetic */ Boolean $cacheHitAtStart;
    final /* synthetic */ ResolvedDataProviderConfig $config;
    final /* synthetic */ DataTraceBuffer $dataTrace;
    final /* synthetic */ androidx.compose.runtime.FjjWA4N $hasError$delegate;
    final /* synthetic */ androidx.compose.runtime.FjjWA4N $isLoading$delegate;
    final /* synthetic */ DataProviderReactiveStreamController $reactiveController;
    final /* synthetic */ BindsValue $rootBind;
    final /* synthetic */ String $sourcesJoin;
    long J$0;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataProviderWrapperKt$DataProviderWrapper$3$1(BindsValue bindsValue, ResolvedDataProviderConfig resolvedDataProviderConfig, DataTraceBuffer dataTraceBuffer, BindsValue bindsValue2, DataProviderReactiveStreamController dataProviderReactiveStreamController, androidx.compose.runtime.FjjWA4N fjjWA4N, Boolean bool, String str, androidx.compose.runtime.FjjWA4N fjjWA4N2, Continuation<? super DataProviderWrapperKt$DataProviderWrapper$3$1> continuation) {
        super(2, continuation);
        this.$rootBind = bindsValue;
        this.$config = resolvedDataProviderConfig;
        this.$dataTrace = dataTraceBuffer;
        this.$bindValue = bindsValue2;
        this.$reactiveController = dataProviderReactiveStreamController;
        this.$isLoading$delegate = fjjWA4N;
        this.$cacheHitAtStart = bool;
        this.$sourcesJoin = str;
        this.$hasError$delegate = fjjWA4N2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DataProviderWrapperKt$DataProviderWrapper$3$1(this.$rootBind, this.$config, this.$dataTrace, this.$bindValue, this.$reactiveController, this.$isLoading$delegate, this.$cacheHitAtStart, this.$sourcesJoin, this.$hasError$delegate, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0273  */
    /* JADX WARN: Code duplicated, block: B:106:0x02af  */
    /* JADX WARN: Code duplicated, block: B:108:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:112:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:33:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:41:0x0126  */
    /* JADX WARN: Code duplicated, block: B:42:0x012b  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0074, code lost:
    
        if (r2.rjljd6i(r32) == r0) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x016c, code lost:
    
        if (r2 == r0) goto L50;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:103:0x0273, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:38:0x00f7, please report this as an issue */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r33) {
        /*
            Method dump skipped, instruction units count: 766
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.sdui.engine.DataProviderWrapperKt$DataProviderWrapper$3$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((DataProviderWrapperKt$DataProviderWrapper$3$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
