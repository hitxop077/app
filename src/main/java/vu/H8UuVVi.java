package vu;

import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class H8UuVVi extends SuspendLambda implements Function2 {
    public /* synthetic */ Object ihueSqAL;
    public final /* synthetic */ ArrayList zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H8UuVVi(ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.zhrt = arrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        H8UuVVi h8UuVVi = new H8UuVVi(this.zhrt, continuation);
        h8UuVVi.ihueSqAL = obj;
        return h8UuVVi;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        H8UuVVi h8UuVVi = new H8UuVVi(this.zhrt, (Continuation) obj2);
        h8UuVVi.ihueSqAL = (androidx.datastore.preferences.core.RFQ3AA8) obj;
        return h8UuVVi.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        androidx.datastore.preferences.core.RFQ3AA8 rfq3aa8 = (androidx.datastore.preferences.core.RFQ3AA8) this.ihueSqAL;
        ArrayList arrayList = this.zhrt;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            String str = (String) obj2;
            LksRT6 lksRT6 = LksRT6.eszJ2B0a;
            Intrinsics.checkNotNull(str);
            rfq3aa8.rjljd6i(androidx.datastore.preferences.core.HicDZW.dUI84(LksRT6.osx7Pl0E(str)));
        }
        return Unit.INSTANCE;
    }
}
