package Gb;

import android.content.pm.PackageInfo;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AliKj1I extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ RFQ3AA8 jy5Wq;
    public final /* synthetic */ p349lb.GU39Hcg xqdx76rP;
    public final /* synthetic */ ArrayList yDLVZ;
    public /* synthetic */ Object zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AliKj1I(ArrayList arrayList, RFQ3AA8 rfq3aa8, p349lb.GU39Hcg gU39Hcg, Continuation continuation) {
        super(2, continuation);
        this.yDLVZ = arrayList;
        this.jy5Wq = rfq3aa8;
        this.xqdx76rP = gU39Hcg;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AliKj1I aliKj1I = new AliKj1I(this.yDLVZ, this.jy5Wq, this.xqdx76rP, continuation);
        aliKj1I.zhrt = obj;
        return aliKj1I;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AliKj1I) create((QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            QLaNltKD qLaNltKD = (QLaNltKD) this.zhrt;
            ArrayList arrayList = this.yDLVZ;
            RFQ3AA8 rfq3aa8 = this.jy5Wq;
            p349lb.GU39Hcg gU39Hcg = this.xqdx76rP;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                arrayList2.add(kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD, rfq3aa8.eLbhX59K, null, new Jg4Z0Io9(gU39Hcg, rfq3aa8, (PackageInfo) arrayList.get(i11), null), 2, null));
            }
            this.ihueSqAL = 1;
            obj = kotlinx.coroutines.XbU7b.eszJ2B0a(arrayList2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return CollectionsKt.filterNotNull((Iterable) obj);
    }
}
