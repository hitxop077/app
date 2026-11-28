package V9;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class VaiTyLF extends SuspendLambda implements Function2 {
    public final /* synthetic */ long g7XfShe;
    public Object ihueSqAL;
    public long jy5Wq;
    public final /* synthetic */ AjKBk qrcgs;
    public int xqdx76rP;
    public AjKBk yDLVZ;
    public Object zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VaiTyLF(AjKBk ajKBk, long j10, Continuation continuation) {
        super(2, continuation);
        this.qrcgs = ajKBk;
        this.g7XfShe = j10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new VaiTyLF(this.qrcgs, this.g7XfShe, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new VaiTyLF(this.qrcgs, this.g7XfShe, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x008e A[Catch: all -> 0x00bf, LOOP:1: B:25:0x0088->B:27:0x008e, LOOP_END, TryCatch #0 {all -> 0x00bf, blocks: (B:19:0x006d, B:21:0x0071, B:24:0x0078, B:25:0x0088, B:27:0x008e, B:30:0x00c1, B:32:0x00cf, B:33:0x00d2, B:34:0x00d6), top: B:45:0x006d }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00cf A[Catch: all -> 0x00bf, TryCatch #0 {all -> 0x00bf, blocks: (B:19:0x006d, B:21:0x0071, B:24:0x0078, B:25:0x0088, B:27:0x008e, B:30:0x00c1, B:32:0x00cf, B:33:0x00d2, B:34:0x00d6), top: B:45:0x006d }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:48:0x00fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:? A[LOOP:0: B:36:0x00e1->B:50:?, LOOP_END, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Collection arrayList;
        AjKBk ajKBk;
        p349lb.MY3jR mY3jR;
        long j10;
        AjKBk ajKBk2;
        Iterator it2;
        Iterator it3;
        kotlinx.coroutines.IDClkQ0 iDClkQ0;
        MY3jR mY3jR2;
        kotlinx.coroutines.flow.AliKj1I aliKj1I;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.xqdx76rP;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            long j11 = this.qrcgs.ivfTYNl;
            this.xqdx76rP = 1;
            if (kotlinx.coroutines.VX4rr.aXYSYCVY(j11, this) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i10 == 1) {
            ResultKt.throwOnFailure(obj);
        } else if (i10 == 2) {
            j10 = this.jy5Wq;
            ajKBk = this.yDLVZ;
            mY3jR = (p349lb.MY3jR) this.zhrt;
            arrayList = (List) this.ihueSqAL;
            ResultKt.throwOnFailure(obj);
            try {
                if (ajKBk.q1ORKN && ajKBk.qLLw0g == j10) {
                    it3 = SetsKt.minus(ajKBk.yxejkub, (Iterable) ajKBk.mTWLV.keySet()).iterator();
                    while (it3.hasNext()) {
                        int iIntValue = ((Number) it3.next()).intValue();
                        Bv3FS bv3FS = new Bv3FS(iIntValue, LNd998w.ERROR, "PENDING", ((Number) ajKBk.osx7Pl0E.invoke()).longValue());
                        ajKBk.mTWLV.put(Boxing.boxInt(iIntValue), bv3FS);
                        arrayList.add(new XbU7b(j10, bv3FS));
                    }
                    arrayList.add(ajKBk.eszJ2B0a(j10, true));
                    ajKBk.q1ORKN = false;
                    iDClkQ0 = ajKBk.rJCQt16;
                    if (iDClkQ0 != null) {
                        kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
                    }
                    ajKBk.rJCQt16 = null;
                    ajKBk.jAM6dcNA = null;
                }
                Unit unit = Unit.INSTANCE;
                mY3jR.dUI84(null);
                ajKBk2 = this.qrcgs;
                it2 = arrayList.iterator();
            } catch (Throwable th2) {
                mY3jR.dUI84(null);
                throw th2;
            }
        } else {
            if (i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it2 = (Iterator) this.zhrt;
            ajKBk2 = (AjKBk) this.ihueSqAL;
            ResultKt.throwOnFailure(obj);
        }
        while (it2.hasNext()) {
            mY3jR2 = (MY3jR) it2.next();
            aliKj1I = ajKBk2.dUI84;
            this.ihueSqAL = ajKBk2;
            this.zhrt = it2;
            this.yDLVZ = null;
            this.xqdx76rP = 3;
            if (aliKj1I.emit(mY3jR2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
        arrayList = new ArrayList();
        ajKBk = this.qrcgs;
        p349lb.MY3jR mY3jR3 = ajKBk.rjljd6i;
        long j12 = this.g7XfShe;
        this.ihueSqAL = arrayList;
        this.zhrt = mY3jR3;
        this.yDLVZ = ajKBk;
        this.jy5Wq = j12;
        this.xqdx76rP = 2;
        if (mY3jR3.osx7Pl0E(null, this) != coroutine_suspended) {
            mY3jR = mY3jR3;
            j10 = j12;
            if (ajKBk.q1ORKN) {
                it3 = SetsKt.minus(ajKBk.yxejkub, (Iterable) ajKBk.mTWLV.keySet()).iterator();
                while (it3.hasNext()) {
                    int iIntValue2 = ((Number) it3.next()).intValue();
                    Bv3FS bv3FS2 = new Bv3FS(iIntValue2, LNd998w.ERROR, "PENDING", ((Number) ajKBk.osx7Pl0E.invoke()).longValue());
                    ajKBk.mTWLV.put(Boxing.boxInt(iIntValue2), bv3FS2);
                    arrayList.add(new XbU7b(j10, bv3FS2));
                }
                arrayList.add(ajKBk.eszJ2B0a(j10, true));
                ajKBk.q1ORKN = false;
                iDClkQ0 = ajKBk.rJCQt16;
                if (iDClkQ0 != null) {
                    kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
                }
                ajKBk.rJCQt16 = null;
                ajKBk.jAM6dcNA = null;
            }
            Unit unit2 = Unit.INSTANCE;
            mY3jR.dUI84(null);
            ajKBk2 = this.qrcgs;
            it2 = arrayList.iterator();
            while (it2.hasNext()) {
                mY3jR2 = (MY3jR) it2.next();
                aliKj1I = ajKBk2.dUI84;
                this.ihueSqAL = ajKBk2;
                this.zhrt = it2;
                this.yDLVZ = null;
                this.xqdx76rP = 3;
                if (aliKj1I.emit(mY3jR2, this) == coroutine_suspended) {
                }
            }
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }
}
