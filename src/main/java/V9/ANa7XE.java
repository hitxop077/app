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
public final class ANa7XE extends SuspendLambda implements Function2 {
    public final /* synthetic */ long g7XfShe;
    public Object ihueSqAL;
    public long jy5Wq;
    public final /* synthetic */ AjKBk qrcgs;
    public int xqdx76rP;
    public AjKBk yDLVZ;
    public Object zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ANa7XE(AjKBk ajKBk, long j10, Continuation continuation) {
        super(2, continuation);
        this.qrcgs = ajKBk;
        this.g7XfShe = j10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ANa7XE(this.qrcgs, this.g7XfShe, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new ANa7XE(this.qrcgs, this.g7XfShe, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0077  */
    /* JADX WARN: Code duplicated, block: B:24:0x007b A[Catch: all -> 0x00e1, TryCatch #0 {all -> 0x00e1, blocks: (B:21:0x0071, B:24:0x007b, B:25:0x008b, B:27:0x0091), top: B:50:0x0071 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0091 A[Catch: all -> 0x00e1, TRY_LEAVE, TryCatch #0 {all -> 0x00e1, blocks: (B:21:0x0071, B:24:0x007b, B:25:0x008b, B:27:0x0091), top: B:50:0x0071 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00f7 A[Catch: all -> 0x00dd, TryCatch #2 {all -> 0x00dd, blocks: (B:29:0x00a1, B:34:0x00e5, B:36:0x00f7, B:37:0x00fa, B:38:0x00fc), top: B:54:0x00a1 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x010f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0071 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x0126 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:? A[LOOP:0: B:40:0x0109->B:59:?, LOOP_END, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Collection arrayList;
        AjKBk ajKBk;
        p349lb.MY3jR mY3jR;
        long j10;
        Iterator it2;
        p349lb.MY3jR mY3jR2;
        kotlinx.coroutines.IDClkQ0 iDClkQ0;
        AjKBk ajKBk2;
        Iterator it3;
        MY3jR mY3jR3;
        kotlinx.coroutines.flow.AliKj1I aliKj1I;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.xqdx76rP;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            long j11 = this.qrcgs.aXYSYCVY;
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
                if (!ajKBk.q1ORKN) {
                    try {
                        if (ajKBk.qLLw0g != j10) {
                            mY3jR2 = mY3jR;
                        } else {
                            it2 = SetsKt.minus(ajKBk.yxejkub, (Iterable) ajKBk.mTWLV.keySet()).iterator();
                            while (it2.hasNext()) {
                                int iIntValue = ((Number) it2.next()).intValue();
                                LNd998w lNd998w = LNd998w.ERROR;
                                mY3jR2 = mY3jR;
                                try {
                                    Bv3FS bv3FS = new Bv3FS(iIntValue, lNd998w, "Timeout after " + ajKBk.aXYSYCVY + "ms", ((Number) ajKBk.osx7Pl0E.invoke()).longValue());
                                    ajKBk.mTWLV.put(Boxing.boxInt(iIntValue), bv3FS);
                                    arrayList.add(new XbU7b(j10, bv3FS));
                                    mY3jR = mY3jR2;
                                } catch (Throwable th2) {
                                    th = th2;
                                    mY3jR = mY3jR2;
                                    mY3jR.dUI84(null);
                                    throw th;
                                }
                            }
                            mY3jR2 = mY3jR;
                            arrayList.add(ajKBk.eszJ2B0a(j10, false));
                            ajKBk.q1ORKN = false;
                            ajKBk.rJCQt16 = null;
                            iDClkQ0 = ajKBk.jAM6dcNA;
                            if (iDClkQ0 != null) {
                                kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
                            }
                            ajKBk.jAM6dcNA = null;
                        }
                        Unit unit = Unit.INSTANCE;
                        mY3jR2.dUI84(null);
                        ajKBk2 = this.qrcgs;
                        it3 = arrayList.iterator();
                    } catch (Throwable th3) {
                        th = th3;
                        mY3jR.dUI84(null);
                        throw th;
                    }
                } else {
                    mY3jR2 = mY3jR;
                    Unit unit2 = Unit.INSTANCE;
                    mY3jR2.dUI84(null);
                    ajKBk2 = this.qrcgs;
                    it3 = arrayList.iterator();
                }
                return coroutine_suspended;
            } catch (Throwable th4) {
                th = th4;
            }
        } else {
            if (i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it3 = (Iterator) this.zhrt;
            ajKBk2 = (AjKBk) this.ihueSqAL;
            ResultKt.throwOnFailure(obj);
        }
        while (it3.hasNext()) {
            mY3jR3 = (MY3jR) it3.next();
            aliKj1I = ajKBk2.dUI84;
            this.ihueSqAL = ajKBk2;
            this.zhrt = it3;
            this.yDLVZ = null;
            this.xqdx76rP = 3;
            if (aliKj1I.emit(mY3jR3, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
        arrayList = new ArrayList();
        ajKBk = this.qrcgs;
        p349lb.MY3jR mY3jR4 = ajKBk.rjljd6i;
        long j12 = this.g7XfShe;
        this.ihueSqAL = arrayList;
        this.zhrt = mY3jR4;
        this.yDLVZ = ajKBk;
        this.jy5Wq = j12;
        this.xqdx76rP = 2;
        if (mY3jR4.osx7Pl0E(null, this) != coroutine_suspended) {
            mY3jR = mY3jR4;
            j10 = j12;
            if (!ajKBk.q1ORKN) {
                mY3jR2 = mY3jR;
                Unit unit3 = Unit.INSTANCE;
                mY3jR2.dUI84(null);
                ajKBk2 = this.qrcgs;
                it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    mY3jR3 = (MY3jR) it3.next();
                    aliKj1I = ajKBk2.dUI84;
                    this.ihueSqAL = ajKBk2;
                    this.zhrt = it3;
                    this.yDLVZ = null;
                    this.xqdx76rP = 3;
                    if (aliKj1I.emit(mY3jR3, this) == coroutine_suspended) {
                    }
                }
                return Unit.INSTANCE;
            }
            if (ajKBk.qLLw0g != j10) {
                mY3jR2 = mY3jR;
            } else {
                it2 = SetsKt.minus(ajKBk.yxejkub, (Iterable) ajKBk.mTWLV.keySet()).iterator();
                while (it2.hasNext()) {
                    int iIntValue2 = ((Number) it2.next()).intValue();
                    LNd998w lNd998w2 = LNd998w.ERROR;
                    mY3jR2 = mY3jR;
                    Bv3FS bv3FS2 = new Bv3FS(iIntValue2, lNd998w2, "Timeout after " + ajKBk.aXYSYCVY + "ms", ((Number) ajKBk.osx7Pl0E.invoke()).longValue());
                    ajKBk.mTWLV.put(Boxing.boxInt(iIntValue2), bv3FS2);
                    arrayList.add(new XbU7b(j10, bv3FS2));
                    mY3jR = mY3jR2;
                }
                mY3jR2 = mY3jR;
                arrayList.add(ajKBk.eszJ2B0a(j10, false));
                ajKBk.q1ORKN = false;
                ajKBk.rJCQt16 = null;
                iDClkQ0 = ajKBk.jAM6dcNA;
                if (iDClkQ0 != null) {
                    kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
                }
                ajKBk.jAM6dcNA = null;
            }
            Unit unit4 = Unit.INSTANCE;
            mY3jR2.dUI84(null);
            ajKBk2 = this.qrcgs;
            it3 = arrayList.iterator();
            while (it3.hasNext()) {
                mY3jR3 = (MY3jR) it3.next();
                aliKj1I = ajKBk2.dUI84;
                this.ihueSqAL = ajKBk2;
                this.zhrt = it3;
                this.yDLVZ = null;
                this.xqdx76rP = 3;
                if (aliKj1I.emit(mY3jR3, this) == coroutine_suspended) {
                }
            }
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }
}
