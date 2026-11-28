package net.one97.storefront.view.viewholder;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "net.one97.storefront.view.viewholder.LottieInlineVHKt$LottieInlineContent$2$1", f = "LottieInlineVH.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class LottieInlineVHKt$LottieInlineContent$2$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ androidx.compose.runtime.FjjWA4N $hasImpressed$delegate;
    final /* synthetic */ Function0<Unit> $onImpression;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LottieInlineVHKt$LottieInlineContent$2$1(Function0<Unit> function0, androidx.compose.runtime.FjjWA4N fjjWA4N, Continuation<? super LottieInlineVHKt$LottieInlineContent$2$1> continuation) {
        super(2, continuation);
        this.$onImpression = function0;
        this.$hasImpressed$delegate = fjjWA4N;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LottieInlineVHKt$LottieInlineContent$2$1(this.$onImpression, this.$hasImpressed$delegate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (!LottieInlineVHKt.LottieInlineContent$lambda$1(this.$hasImpressed$delegate)) {
            LottieInlineVHKt.LottieInlineContent$lambda$2(this.$hasImpressed$delegate, true);
            this.$onImpression.invoke();
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((LottieInlineVHKt$LottieInlineContent$2$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
