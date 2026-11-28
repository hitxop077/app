package net.one97.paytm.phoenix.provider;

import android.content.Context;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.locale.storage.LocaleDBContract;
import p497q7.BgOcqi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)I"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "net.one97.paytm.phoenix.provider.PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$15", f = "PaytmAppUtilityProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$15 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Integer>, Object> {
    final /* synthetic */ Context $context;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$15(Context context, Continuation<? super PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$15> continuation) {
        super(2, continuation);
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$15(this.$context, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        String strDUI84 = BgOcqi.dUI84(this.$context);
        if (strDUI84 != null) {
            return Boxing.boxInt(LocaleDBContract.getLanguageIdFromLocale(strDUI84));
        }
        return null;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Integer> continuation) {
        return ((PaytmAppUtilityProvider$getDefaultParamsByKeys$2$1$15) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
