package androidx.compose.ui.input.nestedscroll;

import androidx.compose.ui.JQAVH;
import androidx.compose.ui.node.CpUzy;
import androidx.compose.ui.node.IvVqPzQ;
import fu36n3.W7Cnq5;
import fxz8mb.LksRT6;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.phoenix.viewmodel.pHS.gVZkz;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LNd998w extends JQAVH.RFQ3AA8 implements CpUzy, androidx.compose.ui.input.nestedscroll.MY3jR {
    public androidx.compose.ui.input.nestedscroll.AAnYcst cOkM2;
    public final Object sRtu3PUY;
    public androidx.compose.ui.input.nestedscroll.MY3jR xnFvJEz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LNd998w.this.mo164onPreFlingQWom1Mo(0L, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        long J$0;
        long J$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LNd998w.this.mo76onPostFlingRZ2iAVY(0L, 0L, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function0 {
        public RFQ3AA8() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final QLaNltKD invoke() {
            return LNd998w.this.aJzbOa5L();
        }
    }

    public LNd998w(androidx.compose.ui.input.nestedscroll.MY3jR mY3jR, androidx.compose.ui.input.nestedscroll.AAnYcst aAnYcst) {
        this.xnFvJEz = mY3jR;
        this.cOkM2 = aAnYcst == null ? new androidx.compose.ui.input.nestedscroll.AAnYcst() : aAnYcst;
        this.sRtu3PUY = "androidx.compose.ui.input.nestedscroll.NestedScrollNode";
    }

    public final QLaNltKD aJzbOa5L() {
        QLaNltKD qLaNltKDAJzbOa5L;
        LNd998w lNd998wMpAwBV = mpAwBV();
        if (lNd998wMpAwBV != null && (qLaNltKDAJzbOa5L = lNd998wMpAwBV.aJzbOa5L()) != null) {
            return qLaNltKDAJzbOa5L;
        }
        QLaNltKD qLaNltKDOZ7qYn = this.cOkM2.oZ7qYn();
        if (qLaNltKDOZ7qYn != null) {
            return qLaNltKDOZ7qYn;
        }
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    }

    public final void j7Fl83(androidx.compose.ui.input.nestedscroll.MY3jR mY3jR, androidx.compose.ui.input.nestedscroll.AAnYcst aAnYcst) {
        this.xnFvJEz = mY3jR;
        mtvoSHYx(aAnYcst);
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public void lJEvO() {
        ytuWpJ();
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public void m8rcW6() {
        xtQACAHT();
    }

    public final LNd998w mpAwBV() {
        if (aaT6EaG()) {
            return (LNd998w) IvVqPzQ.aXYSYCVY(this);
        }
        return null;
    }

    public final void mtvoSHYx(androidx.compose.ui.input.nestedscroll.AAnYcst aAnYcst) {
        ytuWpJ();
        if (aAnYcst == null) {
            this.cOkM2 = new androidx.compose.ui.input.nestedscroll.AAnYcst();
        } else if (!Intrinsics.areEqual(aAnYcst, this.cOkM2)) {
            this.cOkM2 = aAnYcst;
        }
        if (aaT6EaG()) {
            xtQACAHT();
        }
    }

    @Override // androidx.compose.ui.input.nestedscroll.MY3jR
    /* JADX INFO: renamed from: onPostScroll-DzOQY0M */
    public long mo77onPostScrollDzOQY0M(long j10, long j11, int i10) {
        long jMo77onPostScrollDzOQY0M = this.xnFvJEz.mo77onPostScrollDzOQY0M(j10, j11, i10);
        androidx.compose.ui.input.nestedscroll.MY3jR mY3jRYgu2r = ygu2r();
        return W7Cnq5.jAM6dcNA(jMo77onPostScrollDzOQY0M, mY3jRYgu2r != null ? mY3jRYgu2r.mo77onPostScrollDzOQY0M(W7Cnq5.jAM6dcNA(j10, jMo77onPostScrollDzOQY0M), W7Cnq5.rJCQt16(j11, jMo77onPostScrollDzOQY0M), i10) : W7Cnq5.aXYSYCVY.eLbhX59K());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007a, code lost:
    
        if (r11 == r1) goto L27;
     */
    @Override // androidx.compose.ui.input.nestedscroll.MY3jR
    /* JADX INFO: renamed from: onPreFling-QWom1Mo */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo164onPreFlingQWom1Mo(long r9, kotlin.coroutines.Continuation r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof androidx.compose.ui.input.nestedscroll.LNd998w.AAnYcst
            if (r0 == 0) goto L13
            r0 = r11
            androidx.compose.ui.input.nestedscroll.LNd998w$AAnYcst r0 = (androidx.compose.ui.input.nestedscroll.LNd998w.AAnYcst) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.ui.input.nestedscroll.LNd998w$AAnYcst r0 = new androidx.compose.ui.input.nestedscroll.LNd998w$AAnYcst
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L40
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            long r9 = r0.J$0
            kotlin.ResultKt.throwOnFailure(r11)
            goto L7d
        L2e:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L36:
            long r9 = r0.J$0
            java.lang.Object r2 = r0.L$0
            androidx.compose.ui.input.nestedscroll.LNd998w r2 = (androidx.compose.ui.input.nestedscroll.LNd998w) r2
            kotlin.ResultKt.throwOnFailure(r11)
            goto L57
        L40:
            kotlin.ResultKt.throwOnFailure(r11)
            androidx.compose.ui.input.nestedscroll.MY3jR r11 = r8.ygu2r()
            if (r11 == 0) goto L61
            r0.L$0 = r8
            r0.J$0 = r9
            r0.label = r4
            java.lang.Object r11 = r11.mo164onPreFlingQWom1Mo(r9, r0)
            if (r11 != r1) goto L56
            goto L7c
        L56:
            r2 = r8
        L57:
            fxz8mb.LksRT6 r11 = (fxz8mb.LksRT6) r11
            long r4 = r11.yxejkub()
        L5d:
            r6 = r4
            r4 = r9
            r9 = r6
            goto L69
        L61:
            fxz8mb.LksRT6$MY3jR r11 = fxz8mb.LksRT6.aXYSYCVY
            long r4 = r11.eszJ2B0a()
            r2 = r8
            goto L5d
        L69:
            androidx.compose.ui.input.nestedscroll.MY3jR r11 = r2.xnFvJEz
            long r4 = fxz8mb.LksRT6.qLLw0g(r4, r9)
            r2 = 0
            r0.L$0 = r2
            r0.J$0 = r9
            r0.label = r3
            java.lang.Object r11 = r11.mo164onPreFlingQWom1Mo(r4, r0)
            if (r11 != r1) goto L7d
        L7c:
            return r1
        L7d:
            fxz8mb.LksRT6 r11 = (fxz8mb.LksRT6) r11
            long r0 = r11.yxejkub()
            long r9 = fxz8mb.LksRT6.q1ORKN(r9, r0)
            fxz8mb.LksRT6 r9 = fxz8mb.LksRT6.aXYSYCVY(r9)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.input.nestedscroll.LNd998w.mo164onPreFlingQWom1Mo(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.compose.ui.input.nestedscroll.MY3jR
    /* JADX INFO: renamed from: onPreScroll-OzD1aCk */
    public long mo96onPreScrollOzD1aCk(long j10, int i10) {
        androidx.compose.ui.input.nestedscroll.MY3jR mY3jRYgu2r = ygu2r();
        long jMo96onPreScrollOzD1aCk = mY3jRYgu2r != null ? mY3jRYgu2r.mo96onPreScrollOzD1aCk(j10, i10) : W7Cnq5.aXYSYCVY.eLbhX59K();
        return W7Cnq5.jAM6dcNA(jMo96onPreScrollOzD1aCk, this.xnFvJEz.mo96onPreScrollOzD1aCk(W7Cnq5.rJCQt16(j10, jMo96onPreScrollOzD1aCk), i10));
    }

    @Override // androidx.compose.ui.node.CpUzy
    public Object xAepMXB() {
        return this.sRtu3PUY;
    }

    public final void xtQACAHT() {
        this.cOkM2.zPJpxWz(this);
        this.cOkM2.rjljd6i(new RFQ3AA8());
        this.cOkM2.qLLw0g(lAA5v0F());
    }

    public final androidx.compose.ui.input.nestedscroll.MY3jR ygu2r() {
        if (aaT6EaG()) {
            return mpAwBV();
        }
        return null;
    }

    public final void ytuWpJ() {
        if (this.cOkM2.osx7Pl0E() == this) {
            this.cOkM2.zPJpxWz(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // androidx.compose.ui.input.nestedscroll.MY3jR
    /* JADX INFO: renamed from: onPostFling-RZ2iAVY */
    public Object mo76onPostFlingRZ2iAVY(long j10, long j11, Continuation continuation) {
        MY3jR mY3jR;
        LNd998w lNd998w;
        long j12;
        long j13;
        long jYxejkub;
        long jEszJ2B0a;
        long j14;
        if (continuation instanceof MY3jR) {
            mY3jR = (MY3jR) continuation;
            int i10 = mY3jR.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mY3jR.label = i10 - Integer.MIN_VALUE;
            } else {
                mY3jR = new MY3jR(continuation);
            }
        } else {
            mY3jR = new MY3jR(continuation);
        }
        MY3jR mY3jR2 = mY3jR;
        Object objMo76onPostFlingRZ2iAVY = mY3jR2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR2.label;
        if (i11 != 0) {
            if (i11 == 1) {
                j13 = mY3jR2.J$1;
                j12 = mY3jR2.J$0;
                lNd998w = (LNd998w) mY3jR2.L$0;
                ResultKt.throwOnFailure(objMo76onPostFlingRZ2iAVY);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException(gVZkz.kui);
                }
                j14 = mY3jR2.J$0;
                ResultKt.throwOnFailure(objMo76onPostFlingRZ2iAVY);
            }
            jEszJ2B0a = ((LksRT6) objMo76onPostFlingRZ2iAVY).yxejkub();
            jYxejkub = j14;
            return LksRT6.aXYSYCVY(LksRT6.q1ORKN(jYxejkub, jEszJ2B0a));
        }
        ResultKt.throwOnFailure(objMo76onPostFlingRZ2iAVY);
        androidx.compose.ui.input.nestedscroll.MY3jR mY3jR3 = this.xnFvJEz;
        mY3jR2.L$0 = this;
        mY3jR2.J$0 = j10;
        mY3jR2.J$1 = j11;
        mY3jR2.label = 1;
        objMo76onPostFlingRZ2iAVY = mY3jR3.mo76onPostFlingRZ2iAVY(j10, j11, mY3jR2);
        if (objMo76onPostFlingRZ2iAVY != coroutine_suspended) {
            lNd998w = this;
            j12 = j10;
            j13 = j11;
        }
        return coroutine_suspended;
        jYxejkub = ((LksRT6) objMo76onPostFlingRZ2iAVY).yxejkub();
        androidx.compose.ui.input.nestedscroll.MY3jR mY3jRYgu2r = lNd998w.ygu2r();
        if (mY3jRYgu2r != null) {
            long jQ1ORKN = LksRT6.q1ORKN(j12, jYxejkub);
            long jQLLw0g = LksRT6.qLLw0g(j13, jYxejkub);
            mY3jR2.L$0 = null;
            mY3jR2.J$0 = jYxejkub;
            mY3jR2.label = 2;
            objMo76onPostFlingRZ2iAVY = mY3jRYgu2r.mo76onPostFlingRZ2iAVY(jQ1ORKN, jQLLw0g, mY3jR2);
            if (objMo76onPostFlingRZ2iAVY != coroutine_suspended) {
                j14 = jYxejkub;
                jEszJ2B0a = ((LksRT6) objMo76onPostFlingRZ2iAVY).yxejkub();
                jYxejkub = j14;
            }
            return coroutine_suspended;
        }
        jEszJ2B0a = LksRT6.aXYSYCVY.eszJ2B0a();
        return LksRT6.aXYSYCVY(LksRT6.q1ORKN(jYxejkub, jEszJ2B0a));
    }
}
