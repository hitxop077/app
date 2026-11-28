package I5;

import E5.FeatureConfig;
import E5.IntegrityChecks;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class IMpOqqn extends SuspendLambda implements Function2 {
    public int zzzipaaa;
    public final /* synthetic */ VI3TfJlk zzzipaab;
    public final /* synthetic */ String zzzipaac;
    public final /* synthetic */ J5.AAnYcst zzzipaad;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMpOqqn(VI3TfJlk vI3TfJlk, String str, J5.AAnYcst aAnYcst, Continuation continuation) {
        super(2, continuation);
        this.zzzipaab = vI3TfJlk;
        this.zzzipaac = str;
        this.zzzipaad = aAnYcst;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new IMpOqqn(this.zzzipaab, this.zzzipaac, this.zzzipaad, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((IMpOqqn) create((QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        E5.GU39Hcg rootBeer;
        FeatureConfig checkForMagiskBinary;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.zzzipaaa;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            IntegrityChecks integrityChecks = this.zzzipaab.aXYSYCVY;
            if (integrityChecks == null || (rootBeer = integrityChecks.getRootBeer()) == null || (checkForMagiskBinary = rootBeer.getCheckForMagiskBinary()) == null) {
                String str = this.zzzipaab.zDWsfFRp;
            } else {
                VI3TfJlk vI3TfJlk = this.zzzipaab;
                String str2 = this.zzzipaac;
                J5.AAnYcst aAnYcst = this.zzzipaad;
                A5.RFQ3AA8 rfq3aa8 = A5.RFQ3AA8.CHECK_MAGISK_BINARY;
                LksRT6 lksRT6 = new LksRT6(aAnYcst, null);
                RkdvoZ rkdvoZ = new RkdvoZ(null);
                this.zzzipaaa = 1;
                if (vI3TfJlk.eszJ2B0a(checkForMagiskBinary, "mb", str2, rfq3aa8, lksRT6, rkdvoZ, this) == coroutine_suspended) {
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
