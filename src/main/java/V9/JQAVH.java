package V9;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class JQAVH extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ ZIAa4n zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JQAVH(ZIAa4n zIAa4n, Continuation continuation) {
        super(2, continuation);
        this.zhrt = zIAa4n;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new JQAVH(this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new JQAVH(this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            ZIAa4n zIAa4n = this.zhrt;
            kotlinx.coroutines.flow.Qq2TyU2J qq2TyU2J = zIAa4n.eszJ2B0a.oZ7qYn;
            N1vNRFSd n1vNRFSd = new N1vNRFSd(zIAa4n);
            this.ihueSqAL = 1;
            Object objCollect = qq2TyU2J.collect(new PNhZ1c(n1vNRFSd), this);
            if (objCollect != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objCollect = Unit.INSTANCE;
            }
            if (objCollect == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
