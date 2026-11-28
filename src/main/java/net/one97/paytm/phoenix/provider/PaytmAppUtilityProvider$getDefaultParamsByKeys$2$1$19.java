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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Ljava/lang/String;"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "net.one97.paytm.phoenix.provider.PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$19", f = "PaytmAppUtilityProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$19 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super String>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $key;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$19(Context context, String str, Continuation<? super PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$19> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$key = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$19(this.$context, this.$key, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return p497q7.Bv3FS.zDWsfFRp(this.$context, false).get(this.$key);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super String> continuation) {
        return ((PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$19) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
