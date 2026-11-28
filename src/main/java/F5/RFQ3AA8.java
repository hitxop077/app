package F5;

import E5.IntegrityChecks;
import E5.OtherChecks;
import E5.SimpleFeatureConfig;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 extends SuspendLambda implements Function2 {
    public int zzzipaaa;
    public final /* synthetic */ HicDZW zzzipaab;
    public final /* synthetic */ String zzzipaac;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RFQ3AA8(HicDZW hicDZW, String str, Continuation continuation) {
        super(2, continuation);
        this.zzzipaab = hicDZW;
        this.zzzipaac = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new RFQ3AA8(this.zzzipaab, this.zzzipaac, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new RFQ3AA8(this.zzzipaab, this.zzzipaac, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        OtherChecks otherChecks;
        SimpleFeatureConfig debuggableCheck;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.zzzipaaa;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            IntegrityChecks integrityChecks = this.zzzipaab.aXYSYCVY;
            if (integrityChecks == null || (otherChecks = integrityChecks.getOtherChecks()) == null || (debuggableCheck = otherChecks.getDebuggableCheck()) == null) {
                String str = this.zzzipaab.zDWsfFRp;
            } else {
                HicDZW hicDZW = this.zzzipaab;
                String str2 = this.zzzipaac;
                A5.AAnYcst aAnYcst = A5.AAnYcst.CHECK_APP_DEBUGGABLE;
                MY3jR mY3jR = new MY3jR(hicDZW, null);
                AAnYcst aAnYcst2 = new AAnYcst(null);
                this.zzzipaaa = 1;
                if (hicDZW.zPJpxWz(debuggableCheck, "db", str2, aAnYcst, mY3jR, aAnYcst2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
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
