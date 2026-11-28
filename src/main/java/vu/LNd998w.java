package vu;

import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class LNd998w extends SuspendLambda implements Function2 {
    public /* synthetic */ Object ihueSqAL;
    public final /* synthetic */ List zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LNd998w(List list, Continuation continuation) {
        super(2, continuation);
        this.zhrt = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        LNd998w lNd998w = new LNd998w(this.zhrt, continuation);
        lNd998w.ihueSqAL = obj;
        return lNd998w;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LNd998w lNd998w = new LNd998w(this.zhrt, (Continuation) obj2);
        lNd998w.ihueSqAL = (androidx.datastore.preferences.core.RFQ3AA8) obj;
        return lNd998w.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        androidx.datastore.preferences.core.RFQ3AA8 rfq3aa8 = (androidx.datastore.preferences.core.RFQ3AA8) this.ihueSqAL;
        Iterator it2 = this.zhrt.iterator();
        while (it2.hasNext()) {
            rfq3aa8.rjljd6i(androidx.datastore.preferences.core.HicDZW.dUI84((String) it2.next()));
        }
        return Unit.INSTANCE;
    }
}
