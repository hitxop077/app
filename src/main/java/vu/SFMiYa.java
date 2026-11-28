package vu;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class SFMiYa extends SuspendLambda implements Function2 {
    public /* synthetic */ Object ihueSqAL;
    public final /* synthetic */ String zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFMiYa(String str, Continuation continuation) {
        super(2, continuation);
        this.zhrt = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SFMiYa sFMiYa = new SFMiYa(this.zhrt, continuation);
        sFMiYa.ihueSqAL = obj;
        return sFMiYa;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SFMiYa sFMiYa = new SFMiYa(this.zhrt, (Continuation) obj2);
        sFMiYa.ihueSqAL = (androidx.datastore.preferences.core.RFQ3AA8) obj;
        return sFMiYa.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        ((androidx.datastore.preferences.core.RFQ3AA8) this.ihueSqAL).rjljd6i(androidx.datastore.preferences.core.HicDZW.dUI84(this.zhrt));
        return Unit.INSTANCE;
    }
}
