package vu;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class Jg4Z0Io9 extends SuspendLambda implements Function2 {
    public /* synthetic */ Object ihueSqAL;
    public final /* synthetic */ String zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Jg4Z0Io9(String str, Continuation continuation) {
        super(2, continuation);
        this.zhrt = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        Jg4Z0Io9 jg4Z0Io9 = new Jg4Z0Io9(this.zhrt, continuation);
        jg4Z0Io9.ihueSqAL = obj;
        return jg4Z0Io9;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Jg4Z0Io9 jg4Z0Io9 = new Jg4Z0Io9(this.zhrt, (Continuation) obj2);
        jg4Z0Io9.ihueSqAL = (androidx.datastore.preferences.core.RFQ3AA8) obj;
        return jg4Z0Io9.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        androidx.datastore.preferences.core.RFQ3AA8 rfq3aa8 = (androidx.datastore.preferences.core.RFQ3AA8) this.ihueSqAL;
        LksRT6 lksRT6 = LksRT6.eszJ2B0a;
        rfq3aa8.rjljd6i(androidx.datastore.preferences.core.HicDZW.dUI84(LksRT6.osx7Pl0E(this.zhrt)));
        return Unit.INSTANCE;
    }
}
