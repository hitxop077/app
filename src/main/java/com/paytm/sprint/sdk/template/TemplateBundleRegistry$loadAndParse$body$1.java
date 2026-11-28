package com.paytm.sprint.sdk.template;

import com.paytm.sprint.sdk.sdui.platform.PlatformJsonLoader;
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Ljava/lang/String;"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.paytm.sprint.sdk.template.TemplateBundleRegistry$loadAndParse$body$1", f = "TemplateBundleRegistry.kt", i = {}, l = {271}, m = "invokeSuspend", n = {}, s = {})
public final class TemplateBundleRegistry$loadAndParse$body$1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super String>, Object> {
    final /* synthetic */ BundleSource $source;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateBundleRegistry$loadAndParse$body$1(BundleSource bundleSource, Continuation<? super TemplateBundleRegistry$loadAndParse$body$1> continuation) {
        super(2, continuation);
        this.$source = bundleSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateBundleRegistry$loadAndParse$body$1(this.$source, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        PlatformJsonLoader platformJsonLoader = PlatformJsonLoader.INSTANCE;
        String fileName = ((BundleSource.Asset) this.$source).getFileName();
        this.label = 1;
        Object objLoadJsonByName = platformJsonLoader.loadJsonByName(fileName, this);
        return objLoadJsonByName == coroutine_suspended ? coroutine_suspended : objLoadJsonByName;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super String> continuation) {
        return ((TemplateBundleRegistry$loadAndParse$body$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
