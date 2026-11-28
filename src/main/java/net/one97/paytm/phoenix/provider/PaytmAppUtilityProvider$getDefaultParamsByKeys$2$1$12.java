package net.one97.paytm.phoenix.provider;

import java.util.Date;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.QLaNltKD;
import p497q7.ZQB7k;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "Ljava/util/Date;", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Ljava/util/Date;"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "net.one97.paytm.phoenix.provider.PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$12", f = "PaytmAppUtilityProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$12 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Date>, Object> {
    int label;

    public PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$12(Continuation<? super PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$12> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$12(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return ZQB7k.eszJ2B0a.zDWsfFRp();
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Date> continuation) {
        return ((PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$12) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
