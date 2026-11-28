package I5;

import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Bv3FS extends SuspendLambda implements Function2 {
    public int zzzipaaa;
    public /* synthetic */ Object zzzipaab;
    public final /* synthetic */ List zzzipaac;
    public final /* synthetic */ VI3TfJlk zzzipaad;
    public final /* synthetic */ String zzzipaae;
    public final /* synthetic */ J5.AAnYcst zzzipaaf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Bv3FS(List list, VI3TfJlk vI3TfJlk, String str, J5.AAnYcst aAnYcst, Continuation continuation) {
        super(2, continuation);
        this.zzzipaac = list;
        this.zzzipaad = vI3TfJlk;
        this.zzzipaae = str;
        this.zzzipaaf = aAnYcst;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        Bv3FS bv3FS = new Bv3FS(this.zzzipaac, this.zzzipaad, this.zzzipaae, this.zzzipaaf, continuation);
        bv3FS.zzzipaab = obj;
        return bv3FS;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Bv3FS) create((QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.zzzipaaa;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            QLaNltKD qLaNltKD = (QLaNltKD) this.zzzipaab;
            ArrayList arrayList = new ArrayList();
            if (this.zzzipaac.contains(A5.RFQ3AA8.KNOWN_ROOT_PACKAGES)) {
                arrayList.add(kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD, null, null, new PGzD6265(this.zzzipaad, this.zzzipaae, this.zzzipaaf, null), 3, null));
            }
            if (this.zzzipaac.contains(A5.RFQ3AA8.KNOWN_DANGEROUS_APPS)) {
                arrayList.add(kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD, null, null, new GMtmhHQ(this.zzzipaad, this.zzzipaae, this.zzzipaaf, null), 3, null));
            }
            if (this.zzzipaac.contains(A5.RFQ3AA8.KNOWN_ROOT_CLOAKING_PACKAGES)) {
                arrayList.add(kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD, null, null, new Qq2TyU2J(this.zzzipaad, this.zzzipaae, this.zzzipaaf, null), 3, null));
            }
            if (this.zzzipaac.contains(A5.RFQ3AA8.CHECK_SU_PATHS)) {
                arrayList.add(kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD, null, null, new I1KGSb0S(this.zzzipaad, this.zzzipaae, this.zzzipaaf, null), 3, null));
            }
            if (this.zzzipaac.contains(A5.RFQ3AA8.DANGEROUS_PROPS)) {
                arrayList.add(kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD, null, null, new UvR31Td(this.zzzipaad, this.zzzipaae, this.zzzipaaf, null), 3, null));
            }
            if (this.zzzipaac.contains(A5.RFQ3AA8.CHECK_WRITABLE_PATHS)) {
                arrayList.add(kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD, null, null, new AAnYcst(this.zzzipaad, this.zzzipaae, this.zzzipaaf, null), 3, null));
            }
            if (this.zzzipaac.contains(A5.RFQ3AA8.DETECT_TEST_KEYS)) {
                arrayList.add(kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD, null, null, new N1vNRFSd(this.zzzipaad, this.zzzipaae, this.zzzipaaf, null), 3, null));
            }
            if (this.zzzipaac.contains(A5.RFQ3AA8.CHECK_SU_EXISTS)) {
                arrayList.add(kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD, null, null, new GU39Hcg(this.zzzipaad, this.zzzipaae, this.zzzipaaf, null), 3, null));
            }
            if (this.zzzipaac.contains(A5.RFQ3AA8.CHECK_ROOT_NATIVE)) {
                arrayList.add(kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD, null, null, new Lx1jI(this.zzzipaad, this.zzzipaae, this.zzzipaaf, null), 3, null));
            }
            if (this.zzzipaac.contains(A5.RFQ3AA8.CHECK_MAGISK_HIDE)) {
                arrayList.add(kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD, null, null, new JmXmcSi(this.zzzipaad, this.zzzipaae, this.zzzipaaf, null), 3, null));
            }
            if (this.zzzipaac.contains(A5.RFQ3AA8.CHECK_HIDE_MY_APP_MODULE)) {
                arrayList.add(kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD, null, null, new H8UuVVi(this.zzzipaad, this.zzzipaae, this.zzzipaaf, null), 3, null));
            }
            if (this.zzzipaac.contains(A5.RFQ3AA8.CHECK_MAGISK_BINARY)) {
                arrayList.add(kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD, null, null, new IMpOqqn(this.zzzipaad, this.zzzipaae, this.zzzipaaf, null), 3, null));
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
