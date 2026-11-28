package Bu;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class O5Z56VT6 extends SuspendLambda implements Function2 {
    public final /* synthetic */ N5ObrQe ihueSqAL;
    public final /* synthetic */ int jy5Wq;
    public final /* synthetic */ int xqdx76rP;
    public final /* synthetic */ int yDLVZ;
    public final /* synthetic */ String zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O5Z56VT6(N5ObrQe n5ObrQe, String str, int i10, int i11, int i12, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = n5ObrQe;
        this.zhrt = str;
        this.yDLVZ = i10;
        this.jy5Wq = i11;
        this.xqdx76rP = i12;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new O5Z56VT6(this.ihueSqAL, this.zhrt, this.yDLVZ, this.jy5Wq, this.xqdx76rP, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((O5Z56VT6) create((kotlinx.coroutines.QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        N5ObrQe n5ObrQe = this.ihueSqAL;
        int i10 = this.yDLVZ;
        int i11 = this.jy5Wq;
        int i12 = this.xqdx76rP;
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        n5ObrQe.ihueSqAL(i10, i11, i12);
        return Unit.INSTANCE;
    }
}
