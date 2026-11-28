package p704x5;

import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import p733y5.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w extends SuspendLambda implements Function2 {
    public /* synthetic */ Object zzzipaaa;
    public final /* synthetic */ MY3jR zzzipaab;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LNd998w(MY3jR mY3jR, Continuation continuation) {
        super(2, continuation);
        this.zzzipaab = mY3jR;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        LNd998w lNd998w = new LNd998w(this.zzzipaab, continuation);
        lNd998w.zzzipaaa = obj;
        return lNd998w;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LNd998w lNd998w = new LNd998w(this.zzzipaab, (Continuation) obj2);
        lNd998w.zzzipaaa = (List) obj;
        return lNd998w.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        return this.zzzipaab.aXYSYCVY((List) this.zzzipaaa);
    }
}
