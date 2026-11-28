package U4;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class GU39Hcg extends SuspendLambda implements Function2 {
    public final /* synthetic */ SFMiYa zzzipaaa;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GU39Hcg(SFMiYa sFMiYa, Continuation continuation) {
        super(2, continuation);
        this.zzzipaaa = sFMiYa;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new GU39Hcg(this.zzzipaaa, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new GU39Hcg(this.zzzipaaa, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        int iEszJ2B0a = SFMiYa.eszJ2B0a();
        if (iEszJ2B0a != 0) {
            return Boxing.boxBoolean(false);
        }
        SFMiYa.aXYSYCVY(this.zzzipaaa, "KernelSuOwnProcess", "Own process runs as UID 0", String.valueOf(iEszJ2B0a));
        return Boxing.boxBoolean(true);
    }
}
