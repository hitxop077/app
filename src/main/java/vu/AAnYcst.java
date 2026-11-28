package vu;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class AAnYcst extends SuspendLambda implements Function2 {
    public /* synthetic */ Object ihueSqAL;
    public final /* synthetic */ String yDLVZ;
    public final /* synthetic */ String zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AAnYcst(String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.zhrt = str;
        this.yDLVZ = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AAnYcst aAnYcst = new AAnYcst(this.zhrt, this.yDLVZ, continuation);
        aAnYcst.ihueSqAL = obj;
        return aAnYcst;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AAnYcst) create((androidx.datastore.preferences.core.RFQ3AA8) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        ((androidx.datastore.preferences.core.RFQ3AA8) this.ihueSqAL).zPJpxWz(androidx.datastore.preferences.core.HicDZW.dUI84(this.zhrt), this.yDLVZ);
        return Unit.INSTANCE;
    }
}
