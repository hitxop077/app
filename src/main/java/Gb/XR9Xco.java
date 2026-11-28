package Gb;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import tf9n8a5.O4Wup9pT;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class XR9Xco extends SuspendLambda implements Function2 {
    public final /* synthetic */ RFQ3AA8 ihueSqAL;
    public final /* synthetic */ String zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XR9Xco(RFQ3AA8 rfq3aa8, String str, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = rfq3aa8;
        this.zhrt = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new XR9Xco(this.ihueSqAL, this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new XR9Xco(this.ihueSqAL, this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        if (!this.ihueSqAL.eszJ2B0a) {
            return null;
        }
        O4Wup9pT o4Wup9pT = O4Wup9pT.eszJ2B0a;
        return O4Wup9pT.ivfTYNl(this.zhrt);
    }
}
