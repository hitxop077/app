package p704x5;

import E5.EmuChecks;
import E5.FeatureConfig;
import E5.IntegrityChecks;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.QLaNltKD;
import p733y5.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class HicDZW extends SuspendLambda implements Function2 {
    public int zzzipaaa;
    public final /* synthetic */ Bv3FS zzzipaab;
    public final /* synthetic */ String zzzipaac;
    public final /* synthetic */ MY3jR zzzipaad;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HicDZW(Bv3FS bv3FS, String str, MY3jR mY3jR, Continuation continuation) {
        super(2, continuation);
        this.zzzipaab = bv3FS;
        this.zzzipaac = str;
        this.zzzipaad = mY3jR;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new HicDZW(this.zzzipaab, this.zzzipaac, this.zzzipaad, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HicDZW) create((QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        EmuChecks emuChecks;
        FeatureConfig emuKnownNumbers;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.zzzipaaa;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            IntegrityChecks integrityChecks = this.zzzipaab.aXYSYCVY;
            if (integrityChecks == null || (emuChecks = integrityChecks.getEmuChecks()) == null || (emuKnownNumbers = emuChecks.getEmuKnownNumbers()) == null) {
                String str = this.zzzipaab.zDWsfFRp;
            } else {
                Bv3FS bv3FS = this.zzzipaab;
                String str2 = this.zzzipaac;
                MY3jR mY3jR = this.zzzipaad;
                A5.MY3jR mY3jR2 = A5.MY3jR.CHECK_EMU_KNOWN_NUMBERS;
                W7Cnq5 w7Cnq5 = new W7Cnq5(mY3jR, null);
                GU39Hcg gU39Hcg = new GU39Hcg(null);
                this.zzzipaaa = 1;
                if (bv3FS.eszJ2B0a(emuKnownNumbers, "en", str2, mY3jR2, w7Cnq5, gU39Hcg, this) == coroutine_suspended) {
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
