package Bu;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.main.N5ObrQe;
import tf9n8a5.VaiTyLF;
import tf9n8a5.ZwLPSrZ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class UjGBKKw extends SuspendLambda implements Function2 {
    public final /* synthetic */ N5ObrQe ihueSqAL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UjGBKKw(N5ObrQe n5ObrQe, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = n5ObrQe;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new UjGBKKw(this.ihueSqAL, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new UjGBKKw(this.ihueSqAL, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        N5ObrQe n5ObrQe = this.ihueSqAL;
        int i10 = RFQ3AA8.eszJ2B0a;
        ZwLPSrZ zwLPSrZ = ZwLPSrZ.njNibPNp;
        Qq2TyU2J listener = new Qq2TyU2J(n5ObrQe);
        Intrinsics.checkNotNullParameter(listener, "listener");
        ZwLPSrZ.zYD7SXW6 = listener;
        androidx.lifecycle.O0DWnU.dNE3s.eszJ2B0a().getLifecycle().eszJ2B0a(zwLPSrZ);
        VaiTyLF.eszJ2B0a(n5ObrQe.ihueSqAL);
        return Unit.INSTANCE;
    }
}
