package kotlinx.coroutines.flow;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IJQvNt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class AfGFIA extends kotlinx.coroutines.flow.internal.AAnYcst implements AliKj1I, kotlinx.coroutines.flow.RFQ3AA8, kotlinx.coroutines.flow.internal.NUIvmoc {
    public int ca3iT;
    public long dNE3s;
    public final int fdmP9GD;
    public long i2VlO;
    public Object[] pz7TsV;
    public final kotlinx.coroutines.channels.MY3jR vskcqLTQ;
    public final int xINpNt2d;
    public int zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[kotlinx.coroutines.channels.MY3jR.values().length];
            try {
                iArr[kotlinx.coroutines.channels.MY3jR.SUSPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[kotlinx.coroutines.channels.MY3jR.DROP_LATEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[kotlinx.coroutines.channels.MY3jR.DROP_OLDEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements IJQvNt {
        public final Object gmzPK;
        public final AfGFIA njNibPNp;
        public long vo5p9AUA;
        public final Continuation zYD7SXW6;

        public MY3jR(AfGFIA afGFIA, long j10, Object obj, Continuation continuation) {
            this.njNibPNp = afGFIA;
            this.vo5p9AUA = j10;
            this.gmzPK = obj;
            this.zYD7SXW6 = continuation;
        }

        @Override // kotlinx.coroutines.IJQvNt
        public void dispose() {
            this.njNibPNp.eImdmIyv(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AfGFIA.eTQUrp(AfGFIA.this, null, this);
        }
    }

    public AfGFIA(int i10, int i11, kotlinx.coroutines.channels.MY3jR mY3jR) {
        this.xINpNt2d = i10;
        this.fdmP9GD = i11;
        this.vskcqLTQ = mY3jR;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0092, code lost:
    
        if (((kotlinx.coroutines.flow.ECK8f) r9).eszJ2B0a(r0) == r1) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ java.lang.Object eTQUrp(kotlinx.coroutines.flow.AfGFIA r8, kotlinx.coroutines.flow.JQAVH r9, kotlin.coroutines.Continuation r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 224
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.AfGFIA.eTQUrp(kotlinx.coroutines.flow.AfGFIA, kotlinx.coroutines.flow.JQAVH, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object fk0tr(AfGFIA afGFIA, Object obj, Continuation continuation) throws Throwable {
        if (afGFIA.eLbhX59K(obj)) {
            return Unit.INSTANCE;
        }
        Object objZ3luKc = afGFIA.z3luKc(obj, continuation);
        return objZ3luKc == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZ3luKc : Unit.INSTANCE;
    }

    public final int aNB31q() {
        return (int) ((f4bPf() + ((long) this.zigsCJW)) - this.dNE3s);
    }

    @Override // kotlinx.coroutines.flow.AliKj1I
    public void aXYSYCVY() throws Throwable {
        synchronized (this) {
            try {
                try {
                    gOqrBax(d3penA(), this.i2VlO, d3penA(), ydGaB1bU());
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    public final Continuation[] bzHsCEa(long j10) {
        long j11;
        long j12;
        long j13;
        kotlinx.coroutines.flow.internal.LNd998w[] lNd998wArr;
        if (j10 > this.i2VlO) {
            return kotlinx.coroutines.flow.internal.RFQ3AA8.eszJ2B0a;
        }
        long jF4bPf = f4bPf();
        long j14 = ((long) this.zigsCJW) + jF4bPf;
        if (this.fdmP9GD == 0 && this.ca3iT > 0) {
            j14++;
        }
        if (this.vo5p9AUA != 0 && (lNd998wArr = this.njNibPNp) != null) {
            for (kotlinx.coroutines.flow.internal.LNd998w lNd998w : lNd998wArr) {
                if (lNd998w != null) {
                    long j15 = ((I1KGSb0S) lNd998w).eszJ2B0a;
                    if (j15 >= 0 && j15 < j14) {
                        j14 = j15;
                    }
                }
            }
        }
        if (j14 <= this.i2VlO) {
            return kotlinx.coroutines.flow.internal.RFQ3AA8.eszJ2B0a;
        }
        long jD3penA = d3penA();
        int iMin = q1ORKN() > 0 ? Math.min(this.ca3iT, this.fdmP9GD - ((int) (jD3penA - j14))) : this.ca3iT;
        Continuation[] continuationArr = kotlinx.coroutines.flow.internal.RFQ3AA8.eszJ2B0a;
        long j16 = ((long) this.ca3iT) + jD3penA;
        if (iMin > 0) {
            continuationArr = new Continuation[iMin];
            Object[] objArr = this.pz7TsV;
            Intrinsics.checkNotNull(objArr);
            j13 = 1;
            long j17 = jD3penA;
            int i10 = 0;
            while (true) {
                if (jD3penA >= j16) {
                    j11 = jF4bPf;
                    j12 = j14;
                    jD3penA = j17;
                    break;
                }
                Object objOsx7Pl0E = RNKsLmd.osx7Pl0E(objArr, jD3penA);
                j11 = jF4bPf;
                p257ib.EY5bX eY5bX = RNKsLmd.eszJ2B0a;
                if (objOsx7Pl0E != eY5bX) {
                    Intrinsics.checkNotNull(objOsx7Pl0E, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                    MY3jR mY3jR = (MY3jR) objOsx7Pl0E;
                    int i11 = i10 + 1;
                    j12 = j14;
                    continuationArr[i10] = mY3jR.zYD7SXW6;
                    RNKsLmd.dUI84(objArr, jD3penA, eY5bX);
                    RNKsLmd.dUI84(objArr, j17, mY3jR.gmzPK);
                    long j18 = j17 + 1;
                    if (i11 >= iMin) {
                        jD3penA = j18;
                        break;
                    }
                    i10 = i11;
                    j17 = j18;
                } else {
                    j12 = j14;
                }
                jD3penA++;
                jF4bPf = j11;
                j14 = j12;
            }
        } else {
            j11 = jF4bPf;
            j12 = j14;
            j13 = 1;
        }
        Continuation[] continuationArr2 = continuationArr;
        int i12 = (int) (jD3penA - j11);
        long j19 = q1ORKN() == 0 ? jD3penA : j12;
        long jMax = Math.max(this.dNE3s, jD3penA - ((long) Math.min(this.xINpNt2d, i12)));
        if (this.fdmP9GD == 0 && jMax < j16) {
            Object[] objArr2 = this.pz7TsV;
            Intrinsics.checkNotNull(objArr2);
            if (Intrinsics.areEqual(RNKsLmd.osx7Pl0E(objArr2, jMax), RNKsLmd.eszJ2B0a)) {
                jD3penA += j13;
                jMax += j13;
            }
        }
        gOqrBax(jMax, j19, jD3penA, j16);
        mK94T();
        return !(continuationArr2.length == 0) ? ceTXybVl(continuationArr2) : continuationArr2;
    }

    public final Object c1pvtY(I1KGSb0S i1KGSb0S, Continuation continuation) throws Throwable {
        kotlinx.coroutines.VI3TfJlk vI3TfJlk = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        synchronized (this) {
            try {
                if (hOK23P5(i1KGSb0S) < 0) {
                    i1KGSb0S.aXYSYCVY = vI3TfJlk;
                } else {
                    Result.Companion companion = Result.INSTANCE;
                    vI3TfJlk.resumeWith(Result.m429constructorimpl(Unit.INSTANCE));
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSMxPLer : Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [kotlin.coroutines.Continuation[]] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r6v3 */
    public final Continuation[] ceTXybVl(Continuation[] continuationArr) {
        kotlinx.coroutines.flow.internal.LNd998w[] lNd998wArr;
        I1KGSb0S i1KGSb0S;
        Continuation continuation;
        int length = continuationArr.length;
        if (this.vo5p9AUA != 0 && (lNd998wArr = this.njNibPNp) != null) {
            int length2 = lNd998wArr.length;
            int i10 = 0;
            continuationArr = continuationArr;
            while (i10 < length2) {
                kotlinx.coroutines.flow.internal.LNd998w lNd998w = lNd998wArr[i10];
                if (lNd998w != null && (continuation = (i1KGSb0S = (I1KGSb0S) lNd998w).aXYSYCVY) != null && hOK23P5(i1KGSb0S) >= 0) {
                    int length3 = continuationArr.length;
                    continuationArr = continuationArr;
                    if (length >= length3) {
                        Object[] objArrCopyOf = Arrays.copyOf((Object[]) continuationArr, Math.max(2, continuationArr.length * 2));
                        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
                        continuationArr = objArrCopyOf;
                    }
                    ((Continuation[]) continuationArr)[length] = continuation;
                    i1KGSb0S.aXYSYCVY = null;
                    length++;
                }
                i10++;
                continuationArr = continuationArr;
            }
        }
        return (Continuation[]) continuationArr;
    }

    @Override // kotlinx.coroutines.flow.Qq2TyU2J, kotlinx.coroutines.flow.HicDZW
    public Object collect(JQAVH jqavh, Continuation continuation) {
        return eTQUrp(this, jqavh, continuation);
    }

    public final long d3penA() {
        return f4bPf() + ((long) this.zigsCJW);
    }

    public final void eImdmIyv(MY3jR mY3jR) {
        synchronized (this) {
            if (mY3jR.vo5p9AUA < f4bPf()) {
                return;
            }
            Object[] objArr = this.pz7TsV;
            Intrinsics.checkNotNull(objArr);
            if (RNKsLmd.osx7Pl0E(objArr, mY3jR.vo5p9AUA) != mY3jR) {
                return;
            }
            RNKsLmd.dUI84(objArr, mY3jR.vo5p9AUA, RNKsLmd.eszJ2B0a);
            mK94T();
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // kotlinx.coroutines.flow.AliKj1I
    public boolean eLbhX59K(Object obj) {
        int i10;
        boolean z10;
        Continuation[] continuationArrCeTXybVl = kotlinx.coroutines.flow.internal.RFQ3AA8.eszJ2B0a;
        synchronized (this) {
            if (m7KrVcu(obj)) {
                continuationArrCeTXybVl = ceTXybVl(continuationArrCeTXybVl);
                z10 = true;
            } else {
                z10 = false;
            }
        }
        for (Continuation continuation : continuationArrCeTXybVl) {
            if (continuation != null) {
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m429constructorimpl(Unit.INSTANCE));
            }
        }
        return z10;
    }

    public final void egsKh(Object obj) {
        int iFIz14cTt = fIz14cTt();
        Object[] objArrSVizei = this.pz7TsV;
        if (objArrSVizei == null) {
            objArrSVizei = sVizei(null, 0, 2);
        } else if (iFIz14cTt >= objArrSVizei.length) {
            objArrSVizei = sVizei(objArrSVizei, iFIz14cTt, objArrSVizei.length * 2);
        }
        RNKsLmd.dUI84(objArrSVizei, f4bPf() + ((long) iFIz14cTt), obj);
    }

    @Override // kotlinx.coroutines.flow.AliKj1I, kotlinx.coroutines.flow.JQAVH
    public Object emit(Object obj, Continuation continuation) {
        return fk0tr(this, obj, continuation);
    }

    @Override // kotlinx.coroutines.flow.Qq2TyU2J
    public List eszJ2B0a() {
        synchronized (this) {
            int iANB31q = aNB31q();
            if (iANB31q == 0) {
                return CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList(iANB31q);
            Object[] objArr = this.pz7TsV;
            Intrinsics.checkNotNull(objArr);
            for (int i10 = 0; i10 < iANB31q; i10++) {
                arrayList.add(RNKsLmd.osx7Pl0E(objArr, this.dNE3s + ((long) i10)));
            }
            return arrayList;
        }
    }

    public final long f4bPf() {
        return Math.min(this.i2VlO, this.dNE3s);
    }

    public final int fIz14cTt() {
        return this.zigsCJW + this.ca3iT;
    }

    public final void gA0EO() {
        Object[] objArr = this.pz7TsV;
        Intrinsics.checkNotNull(objArr);
        RNKsLmd.dUI84(objArr, f4bPf(), null);
        this.zigsCJW--;
        long jF4bPf = f4bPf() + 1;
        if (this.dNE3s < jF4bPf) {
            this.dNE3s = jF4bPf;
        }
        if (this.i2VlO < jF4bPf) {
            nyeBEo(jF4bPf);
        }
    }

    public final void gOqrBax(long j10, long j11, long j12, long j13) {
        long jMin = Math.min(j11, j10);
        for (long jF4bPf = f4bPf(); jF4bPf < jMin; jF4bPf++) {
            Object[] objArr = this.pz7TsV;
            Intrinsics.checkNotNull(objArr);
            RNKsLmd.dUI84(objArr, jF4bPf, null);
        }
        this.dNE3s = j10;
        this.i2VlO = j11;
        this.zigsCJW = (int) (j12 - jMin);
        this.ca3iT = (int) (j13 - j12);
    }

    public final long hOK23P5(I1KGSb0S i1KGSb0S) {
        long j10 = i1KGSb0S.eszJ2B0a;
        if (j10 >= d3penA() && (this.fdmP9GD > 0 || j10 > f4bPf() || this.ca3iT == 0)) {
            return -1L;
        }
        return j10;
    }

    @Override // kotlinx.coroutines.flow.internal.NUIvmoc
    public HicDZW ivfTYNl(CoroutineContext coroutineContext, int i10, kotlinx.coroutines.channels.MY3jR mY3jR) {
        return RNKsLmd.ivfTYNl(this, coroutineContext, i10, mY3jR);
    }

    public final long jNLC3lHE() {
        long j10 = this.dNE3s;
        if (j10 < this.i2VlO) {
            this.i2VlO = j10;
        }
        return j10;
    }

    @Override // kotlinx.coroutines.flow.internal.AAnYcst
    /* JADX INFO: renamed from: jdF33N, reason: merged with bridge method [inline-methods] */
    public I1KGSb0S[] zPJpxWz(int i10) {
        return new I1KGSb0S[i10];
    }

    public final boolean m7KrVcu(Object obj) {
        if (q1ORKN() == 0) {
            return rrOpSI(obj);
        }
        if (this.zigsCJW >= this.fdmP9GD && this.i2VlO <= this.dNE3s) {
            int i10 = AAnYcst.eszJ2B0a[this.vskcqLTQ.ordinal()];
            if (i10 == 1) {
                return false;
            }
            if (i10 == 2) {
                return true;
            }
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
        }
        egsKh(obj);
        int i11 = this.zigsCJW + 1;
        this.zigsCJW = i11;
        if (i11 > this.fdmP9GD) {
            gA0EO();
        }
        if (aNB31q() > this.xINpNt2d) {
            gOqrBax(this.dNE3s + 1, this.i2VlO, d3penA(), ydGaB1bU());
        }
        return true;
    }

    public final void mK94T() {
        if (this.fdmP9GD != 0 || this.ca3iT > 1) {
            Object[] objArr = this.pz7TsV;
            Intrinsics.checkNotNull(objArr);
            while (this.ca3iT > 0 && RNKsLmd.osx7Pl0E(objArr, (f4bPf() + ((long) fIz14cTt())) - 1) == RNKsLmd.eszJ2B0a) {
                this.ca3iT--;
                RNKsLmd.dUI84(objArr, f4bPf() + ((long) fIz14cTt()), null);
            }
        }
    }

    public final Object myMyVU() {
        Object[] objArr = this.pz7TsV;
        Intrinsics.checkNotNull(objArr);
        return RNKsLmd.osx7Pl0E(objArr, (this.dNE3s + ((long) aNB31q())) - 1);
    }

    public final void nyeBEo(long j10) {
        kotlinx.coroutines.flow.internal.LNd998w[] lNd998wArr;
        if (this.vo5p9AUA != 0 && (lNd998wArr = this.njNibPNp) != null) {
            for (kotlinx.coroutines.flow.internal.LNd998w lNd998w : lNd998wArr) {
                if (lNd998w != null) {
                    I1KGSb0S i1KGSb0S = (I1KGSb0S) lNd998w;
                    long j11 = i1KGSb0S.eszJ2B0a;
                    if (j11 >= 0 && j11 < j10) {
                        i1KGSb0S.eszJ2B0a = j10;
                    }
                }
            }
        }
        this.i2VlO = j10;
    }

    public final boolean rrOpSI(Object obj) {
        if (this.xINpNt2d == 0) {
            return true;
        }
        egsKh(obj);
        int i10 = this.zigsCJW + 1;
        this.zigsCJW = i10;
        if (i10 > this.xINpNt2d) {
            gA0EO();
        }
        this.i2VlO = f4bPf() + ((long) this.zigsCJW);
        return true;
    }

    public final Object[] sVizei(Object[] objArr, int i10, int i11) {
        if (i11 <= 0) {
            throw new IllegalStateException("Buffer size overflow");
        }
        Object[] objArr2 = new Object[i11];
        this.pz7TsV = objArr2;
        if (objArr != null) {
            long jF4bPf = f4bPf();
            for (int i12 = 0; i12 < i10; i12++) {
                long j10 = ((long) i12) + jF4bPf;
                RNKsLmd.dUI84(objArr2, j10, RNKsLmd.osx7Pl0E(objArr, j10));
            }
        }
        return objArr2;
    }

    public final Object sgXstV(long j10) {
        Object[] objArr = this.pz7TsV;
        Intrinsics.checkNotNull(objArr);
        Object objOsx7Pl0E = RNKsLmd.osx7Pl0E(objArr, j10);
        return objOsx7Pl0E instanceof MY3jR ? ((MY3jR) objOsx7Pl0E).gmzPK : objOsx7Pl0E;
    }

    @Override // kotlinx.coroutines.flow.internal.AAnYcst
    /* JADX INFO: renamed from: wtGiK9b, reason: merged with bridge method [inline-methods] */
    public I1KGSb0S rjljd6i() {
        return new I1KGSb0S();
    }

    public final long ydGaB1bU() {
        return f4bPf() + ((long) this.zigsCJW) + ((long) this.ca3iT);
    }

    public final Object yiLiUsMh(I1KGSb0S i1KGSb0S) {
        Object obj;
        Continuation[] continuationArrBzHsCEa = kotlinx.coroutines.flow.internal.RFQ3AA8.eszJ2B0a;
        synchronized (this) {
            try {
                long jHOK23P5 = hOK23P5(i1KGSb0S);
                if (jHOK23P5 < 0) {
                    obj = RNKsLmd.eszJ2B0a;
                } else {
                    long j10 = i1KGSb0S.eszJ2B0a;
                    Object objSgXstV = sgXstV(jHOK23P5);
                    i1KGSb0S.eszJ2B0a = jHOK23P5 + 1;
                    continuationArrBzHsCEa = bzHsCEa(j10);
                    obj = objSgXstV;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        for (Continuation continuation : continuationArrBzHsCEa) {
            if (continuation != null) {
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m429constructorimpl(Unit.INSTANCE));
            }
        }
        return obj;
    }

    public final Object z3luKc(Object obj, Continuation continuation) throws Throwable {
        Throwable th2;
        Continuation[] continuationArrCeTXybVl;
        MY3jR mY3jR;
        kotlinx.coroutines.VI3TfJlk vI3TfJlk = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        Continuation[] continuationArrCeTXybVl2 = kotlinx.coroutines.flow.internal.RFQ3AA8.eszJ2B0a;
        synchronized (this) {
            try {
                if (m7KrVcu(obj)) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        vI3TfJlk.resumeWith(Result.m429constructorimpl(Unit.INSTANCE));
                        continuationArrCeTXybVl = ceTXybVl(continuationArrCeTXybVl2);
                        mY3jR = null;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } else {
                    try {
                        mY3jR = new MY3jR(this, f4bPf() + ((long) fIz14cTt()), obj, vI3TfJlk);
                        egsKh(mY3jR);
                        this.ca3iT++;
                        if (this.fdmP9GD == 0) {
                            continuationArrCeTXybVl2 = ceTXybVl(continuationArrCeTXybVl2);
                        }
                        continuationArrCeTXybVl = continuationArrCeTXybVl2;
                    } catch (Throwable th4) {
                        th = th4;
                        th2 = th;
                        throw th2;
                    }
                }
                if (mY3jR != null) {
                    kotlinx.coroutines.NUIvmoc.eszJ2B0a(vI3TfJlk, mY3jR);
                }
                for (Continuation continuation2 : continuationArrCeTXybVl) {
                    if (continuation2 != null) {
                        Result.Companion companion2 = Result.INSTANCE;
                        continuation2.resumeWith(Result.m429constructorimpl(Unit.INSTANCE));
                    }
                }
                Object objSMxPLer = vI3TfJlk.sMxPLer();
                if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(continuation);
                }
                return objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSMxPLer : Unit.INSTANCE;
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }
}
