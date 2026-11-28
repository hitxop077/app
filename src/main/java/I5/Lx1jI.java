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
import net.one97.paytm.phoenix.viewmodel.pHS.gVZkz;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class Lx1jI extends SuspendLambda implements Function2 {
    public int zzzipaaa;
    public final /* synthetic */ VI3TfJlk zzzipaab;
    public final /* synthetic */ String zzzipaac;
    public final /* synthetic */ J5.AAnYcst zzzipaad;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Lx1jI(VI3TfJlk vI3TfJlk, String str, J5.AAnYcst aAnYcst, Continuation continuation) {
        super(2, continuation);
        this.zzzipaab = vI3TfJlk;
        this.zzzipaac = str;
        this.zzzipaad = aAnYcst;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new Lx1jI(this.zzzipaab, this.zzzipaac, this.zzzipaad, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Lx1jI) create((QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        E5.GU39Hcg rootBeer;
        FeatureConfig checkForRootNative;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.zzzipaaa;
        if (i10 != 0) {
            if (i10 == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException(gVZkz.rFxu);
            }
        } else {
            ResultKt.throwOnFailure(obj);
            IntegrityChecks integrityChecks = this.zzzipaab.aXYSYCVY;
            if (integrityChecks != null && (rootBeer = integrityChecks.getRootBeer()) != null && (checkForRootNative = rootBeer.getCheckForRootNative()) != null) {
                VI3TfJlk vI3TfJlk = this.zzzipaab;
                String str = this.zzzipaac;
                J5.AAnYcst aAnYcst = this.zzzipaad;
                A5.RFQ3AA8 rfq3aa8 = A5.RFQ3AA8.CHECK_ROOT_NATIVE;
                HicDZW hicDZW = new HicDZW(aAnYcst, null);
                JQAVH jqavh = new JQAVH(null);
                this.zzzipaaa = 1;
                if (vI3TfJlk.eszJ2B0a(checkForRootNative, "nr", str, rfq3aa8, hicDZW, jqavh, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                String str2 = this.zzzipaab.zDWsfFRp;
            }
        }
        return Unit.INSTANCE;
    }
}
