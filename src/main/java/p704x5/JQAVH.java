package p704x5;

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
import kotlinx.coroutines.XbU7b;
import p733y5.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class JQAVH extends SuspendLambda implements Function2 {
    public int zzzipaaa;
    public /* synthetic */ Object zzzipaab;
    public final /* synthetic */ List zzzipaac;
    public final /* synthetic */ Bv3FS zzzipaad;
    public final /* synthetic */ String zzzipaae;
    public final /* synthetic */ MY3jR zzzipaaf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JQAVH(List list, Bv3FS bv3FS, String str, MY3jR mY3jR, Continuation continuation) {
        super(2, continuation);
        this.zzzipaac = list;
        this.zzzipaad = bv3FS;
        this.zzzipaae = str;
        this.zzzipaaf = mY3jR;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        JQAVH jqavh = new JQAVH(this.zzzipaac, this.zzzipaad, this.zzzipaae, this.zzzipaaf, continuation);
        jqavh.zzzipaab = obj;
        return jqavh;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((JQAVH) create((QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.zzzipaaa;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            QLaNltKD qLaNltKD = (QLaNltKD) this.zzzipaab;
            ArrayList arrayList = new ArrayList();
            if (this.zzzipaac.contains(A5.MY3jR.CHECK_EMU_KEYWORDS)) {
                arrayList.add(Lx1jI.aXYSYCVY(qLaNltKD, null, null, new RFQ3AA8(this.zzzipaad, this.zzzipaae, this.zzzipaaf, null), 3, null));
            }
            if (this.zzzipaac.contains(A5.MY3jR.CHECK_EMU_PATHS)) {
                arrayList.add(Lx1jI.aXYSYCVY(qLaNltKD, null, null, new XbU7b(this.zzzipaad, this.zzzipaae, this.zzzipaaf, null), 3, null));
            }
            if (this.zzzipaac.contains(A5.MY3jR.CHECK_EMU_KNOWN_NUMBERS)) {
                arrayList.add(Lx1jI.aXYSYCVY(qLaNltKD, null, null, new HicDZW(this.zzzipaad, this.zzzipaae, this.zzzipaaf, null), 3, null));
            }
            this.zzzipaaa = 1;
            if (XbU7b.eszJ2B0a(arrayList, this) == coroutine_suspended) {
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
