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
public final class N1vNRFSd extends SuspendLambda implements Function2 {
    public final /* synthetic */ SFMiYa zzzipaaa;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N1vNRFSd(SFMiYa sFMiYa, Continuation continuation) {
        super(2, continuation);
        this.zzzipaaa = sFMiYa;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new N1vNRFSd(this.zzzipaaa, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new N1vNRFSd(this.zzzipaaa, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        if (!SFMiYa.eLbhX59K("/data/local/tmp/a/e") && !SFMiYa.eLbhX59K("/data/local/tmp/a")) {
            return Boxing.boxBoolean(false);
        }
        SFMiYa.aXYSYCVY(this.zzzipaaa, "GhostLockDropDir", "GhostLock drop dir present", "/data/local/tmp/a");
        return Boxing.boxBoolean(true);
    }
}
