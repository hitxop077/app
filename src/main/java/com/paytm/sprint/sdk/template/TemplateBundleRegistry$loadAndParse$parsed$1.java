package com.paytm.sprint.sdk.template;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "Lcom/paytm/sprint/sdk/template/BundleParseResult;", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Lcom/paytm/sprint/sdk/template/BundleParseResult;"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.paytm.sprint.sdk.template.TemplateBundleRegistry$loadAndParse$parsed$1", f = "TemplateBundleRegistry.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class TemplateBundleRegistry$loadAndParse$parsed$1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super BundleParseResult>, Object> {
    final /* synthetic */ String $body;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateBundleRegistry$loadAndParse$parsed$1(String str, Continuation<? super TemplateBundleRegistry$loadAndParse$parsed$1> continuation) {
        super(2, continuation);
        this.$body = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateBundleRegistry$loadAndParse$parsed$1(this.$body, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return BundleParser.INSTANCE.parse(this.$body);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super BundleParseResult> continuation) {
        return ((TemplateBundleRegistry$loadAndParse$parsed$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
