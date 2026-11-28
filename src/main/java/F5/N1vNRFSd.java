package F5;

import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class N1vNRFSd extends SuspendLambda implements Function3 {
    public int zzzipaaa;
    public /* synthetic */ List zzzipaab;
    public final /* synthetic */ HicDZW zzzipaac;
    public final /* synthetic */ String zzzipaad;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N1vNRFSd(HicDZW hicDZW, String str, Continuation continuation) {
        super(3, continuation);
        this.zzzipaac = hicDZW;
        this.zzzipaad = str;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        N1vNRFSd n1vNRFSd = new N1vNRFSd(this.zzzipaac, this.zzzipaad, (Continuation) obj3);
        n1vNRFSd.zzzipaab = (List) obj2;
        return n1vNRFSd.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.zzzipaaa;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            LNd998w lNd998w = new LNd998w(this.zzzipaab, this.zzzipaac, this.zzzipaad, null);
            this.zzzipaaa = 1;
            if (YcaGN.dUI84(lNd998w, this) == coroutine_suspended) {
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
