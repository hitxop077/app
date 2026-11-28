package net.one97.paytm.phoenix.provider;

import android.content.Context;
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
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Ljava/lang/String;"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "net.one97.paytm.phoenix.provider.PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$7", f = "PaytmAppUtilityProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$7 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super String>, Object> {
    final /* synthetic */ Context $context;
    int label;
    final /* synthetic */ PaytmAppUtilityProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$7(PaytmAppUtilityProvider paytmAppUtilityProvider, Context context, Continuation<? super PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$7> continuation) {
        super(2, continuation);
        this.this$0 = paytmAppUtilityProvider;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$7(this.this$0, this.$context, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return String.valueOf(this.this$0.getGoogleServiceStatus(this.$context));
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super String> continuation) {
        return ((PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$7) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
