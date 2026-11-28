package F5;

import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w extends SuspendLambda implements Function2 {
    public int zzzipaaa;
    public /* synthetic */ Object zzzipaab;
    public final /* synthetic */ List zzzipaac;
    public final /* synthetic */ HicDZW zzzipaad;
    public final /* synthetic */ String zzzipaae;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LNd998w(List list, HicDZW hicDZW, String str, Continuation continuation) {
        super(2, continuation);
        this.zzzipaac = list;
        this.zzzipaad = hicDZW;
        this.zzzipaae = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        LNd998w lNd998w = new LNd998w(this.zzzipaac, this.zzzipaad, this.zzzipaae, continuation);
        lNd998w.zzzipaab = obj;
        return lNd998w;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LNd998w) create((QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.zzzipaaa;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            QLaNltKD qLaNltKD = (QLaNltKD) this.zzzipaab;
            ArrayList arrayList = new ArrayList();
            if (this.zzzipaac.contains(A5.AAnYcst.CHECK_APP_DEBUGGABLE)) {
                arrayList.add(Lx1jI.aXYSYCVY(qLaNltKD, null, null, new RFQ3AA8(this.zzzipaad, this.zzzipaae, null), 3, null));
            }
            this.zzzipaaa = 1;
            if (kotlinx.coroutines.XbU7b.eszJ2B0a(arrayList, this) == coroutine_suspended) {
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
