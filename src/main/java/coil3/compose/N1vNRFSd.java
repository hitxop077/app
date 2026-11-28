package coil3.compose;

import android.os.Trace;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.B7jyquGm;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.ui.graphics.CpUzy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.AliKj1I;
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class N1vNRFSd extends androidx.compose.ui.graphics.painter.LNd998w implements B7jyquGm {
    public static final MY3jR c7YX1WU9 = new MY3jR(null);
    public static final Function1 unpHX = new Function1() { // from class: coil3.compose.LNd998w
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return N1vNRFSd.q1ORKN((N1vNRFSd.RFQ3AA8) obj);
        }
    };
    public final ItX6BnZf aunfN;
    public AliKj1I ca3iT;
    public CpUzy dNE3s;
    public final CWlPQz9u gzG2nSGx;
    public boolean i2VlO;
    public AAnYcst kEFka3;
    public final CWlPQz9u lxTJQA;
    public final ItX6BnZf nhkrxQ;
    public GU39Hcg qLTwSRg;
    public Function1 sRtu3PUY;
    public QLaNltKD xnFvJEz;
    public IDClkQ0 zigsCJW;
    public final FjjWA4N vskcqLTQ = AWBQ0Hz.ivfTYNl(null, null, 2, null);
    public float pz7TsV = 1.0f;
    public long bBHqyf = fu36n3.VVpVRy.aXYSYCVY.eszJ2B0a();
    public Function1 cOkM2 = unpHX;
    public androidx.compose.ui.layout.Lx1jI ytgMq = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl();
    public int lw3QOa = androidx.compose.ui.graphics.drawscope.XbU7b.osx7Pl0E.aXYSYCVY();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final aa9a0.XbU7b aXYSYCVY;
        public final coil3.compose.RFQ3AA8 eLbhX59K;
        public final coil3.NUIvmoc eszJ2B0a;

        public AAnYcst(coil3.NUIvmoc nUIvmoc, aa9a0.XbU7b xbU7b, coil3.compose.RFQ3AA8 rfq3aa8) {
            this.eszJ2B0a = nUIvmoc;
            this.aXYSYCVY = xbU7b;
            this.eLbhX59K = rfq3aa8;
        }

        public final aa9a0.XbU7b aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K) && this.eLbhX59K.aXYSYCVY(this.aXYSYCVY, aAnYcst.aXYSYCVY);
        }

        public final coil3.NUIvmoc eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return (((this.eszJ2B0a.hashCode() * 31) + this.eLbhX59K.hashCode()) * 31) + this.eLbhX59K.eLbhX59K(this.aXYSYCVY);
        }

        public String toString() {
            return "Input(imageLoader=" + this.eszJ2B0a + ", request=" + this.aXYSYCVY + ", modelEqualityDelegate=" + this.eLbhX59K + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ AAnYcst $input;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(AAnYcst aAnYcst, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$input = aAnYcst;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return N1vNRFSd.this.new LNd998w(this.$input, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0045, code lost:
        
            if (r5 == r0) goto L18;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1e
                if (r1 != r2) goto L16
                java.lang.Object r0 = r4.L$0
                coil3.compose.N1vNRFSd r0 = (coil3.compose.N1vNRFSd) r0
                kotlin.ResultKt.throwOnFailure(r5)
                goto L6c
            L16:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1e:
                kotlin.ResultKt.throwOnFailure(r5)
                goto L48
            L22:
                kotlin.ResultKt.throwOnFailure(r5)
                coil3.compose.N1vNRFSd r5 = coil3.compose.N1vNRFSd.this
                coil3.compose.GU39Hcg r5 = r5.rtsRj()
                if (r5 == 0) goto L4b
                coil3.compose.N1vNRFSd r1 = coil3.compose.N1vNRFSd.this
                coil3.compose.N1vNRFSd$AAnYcst r2 = r4.$input
                aa9a0.XbU7b r2 = r2.aXYSYCVY()
                aa9a0.XbU7b r1 = coil3.compose.N1vNRFSd.yxejkub(r1, r2, r3)
                coil3.compose.N1vNRFSd$AAnYcst r2 = r4.$input
                coil3.NUIvmoc r2 = r2.eszJ2B0a()
                r4.label = r3
                java.lang.Object r5 = r5.eszJ2B0a(r2, r1, r4)
                if (r5 != r0) goto L48
                goto L6a
            L48:
                coil3.compose.N1vNRFSd$RFQ3AA8 r5 = (coil3.compose.N1vNRFSd.RFQ3AA8) r5
                goto L72
            L4b:
                coil3.compose.N1vNRFSd r5 = coil3.compose.N1vNRFSd.this
                coil3.compose.N1vNRFSd$AAnYcst r1 = r4.$input
                aa9a0.XbU7b r1 = r1.aXYSYCVY()
                r3 = 0
                aa9a0.XbU7b r5 = coil3.compose.N1vNRFSd.yxejkub(r5, r1, r3)
                coil3.compose.N1vNRFSd r1 = coil3.compose.N1vNRFSd.this
                coil3.compose.N1vNRFSd$AAnYcst r3 = r4.$input
                coil3.NUIvmoc r3 = r3.eszJ2B0a()
                r4.L$0 = r1
                r4.label = r2
                java.lang.Object r5 = r3.zDWsfFRp(r5, r4)
                if (r5 != r0) goto L6b
            L6a:
                return r0
            L6b:
                r0 = r1
            L6c:
                aa9a0.HicDZW r5 = (aa9a0.HicDZW) r5
                coil3.compose.N1vNRFSd$RFQ3AA8 r5 = coil3.compose.N1vNRFSd.uYRSwDm(r0, r5)
            L72:
                coil3.compose.N1vNRFSd r0 = coil3.compose.N1vNRFSd.this
                coil3.compose.N1vNRFSd.mTWLV(r0, r5)
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: coil3.compose.N1vNRFSd.LNd998w.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Function1 eszJ2B0a() {
            return N1vNRFSd.unpHX;
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements RFQ3AA8 {
            public final aa9a0.N1vNRFSd aXYSYCVY;
            public final androidx.compose.ui.graphics.painter.LNd998w eszJ2B0a;

            public AAnYcst(androidx.compose.ui.graphics.painter.LNd998w lNd998w, aa9a0.N1vNRFSd n1vNRFSd) {
                this.eszJ2B0a = lNd998w;
                this.aXYSYCVY = n1vNRFSd;
            }

            @Override // coil3.compose.N1vNRFSd.RFQ3AA8
            public androidx.compose.ui.graphics.painter.LNd998w eLbhX59K() {
                return this.eszJ2B0a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof AAnYcst)) {
                    return false;
                }
                AAnYcst aAnYcst = (AAnYcst) obj;
                return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY);
            }

            public final aa9a0.N1vNRFSd eszJ2B0a() {
                return this.aXYSYCVY;
            }

            public int hashCode() {
                androidx.compose.ui.graphics.painter.LNd998w lNd998w = this.eszJ2B0a;
                return ((lNd998w == null ? 0 : lNd998w.hashCode()) * 31) + this.aXYSYCVY.hashCode();
            }

            public String toString() {
                return "Error(painter=" + this.eszJ2B0a + ", result=" + this.aXYSYCVY + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w implements RFQ3AA8 {
            public final aa9a0.NUIvmoc aXYSYCVY;
            public final androidx.compose.ui.graphics.painter.LNd998w eszJ2B0a;

            public LNd998w(androidx.compose.ui.graphics.painter.LNd998w lNd998w, aa9a0.NUIvmoc nUIvmoc) {
                this.eszJ2B0a = lNd998w;
                this.aXYSYCVY = nUIvmoc;
            }

            @Override // coil3.compose.N1vNRFSd.RFQ3AA8
            public androidx.compose.ui.graphics.painter.LNd998w eLbhX59K() {
                return this.eszJ2B0a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof LNd998w)) {
                    return false;
                }
                LNd998w lNd998w = (LNd998w) obj;
                return Intrinsics.areEqual(this.eszJ2B0a, lNd998w.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, lNd998w.aXYSYCVY);
            }

            public final aa9a0.NUIvmoc eszJ2B0a() {
                return this.aXYSYCVY;
            }

            public int hashCode() {
                return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
            }

            public String toString() {
                return "Success(painter=" + this.eszJ2B0a + ", result=" + this.aXYSYCVY + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements RFQ3AA8 {
            public static final MY3jR eszJ2B0a = new MY3jR();

            @Override // coil3.compose.N1vNRFSd.RFQ3AA8
            public androidx.compose.ui.graphics.painter.LNd998w eLbhX59K() {
                return null;
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof MY3jR);
            }

            public int hashCode() {
                return -1625786264;
            }

            public String toString() {
                return "Empty";
            }
        }

        /* JADX INFO: renamed from: coil3.compose.N1vNRFSd$RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0812RFQ3AA8 implements RFQ3AA8 {
            public final androidx.compose.ui.graphics.painter.LNd998w eszJ2B0a;

            public C0812RFQ3AA8(androidx.compose.ui.graphics.painter.LNd998w lNd998w) {
                this.eszJ2B0a = lNd998w;
            }

            @Override // coil3.compose.N1vNRFSd.RFQ3AA8
            public androidx.compose.ui.graphics.painter.LNd998w eLbhX59K() {
                return this.eszJ2B0a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C0812RFQ3AA8) && Intrinsics.areEqual(this.eszJ2B0a, ((C0812RFQ3AA8) obj).eszJ2B0a);
            }

            public int hashCode() {
                androidx.compose.ui.graphics.painter.LNd998w lNd998w = this.eszJ2B0a;
                if (lNd998w == null) {
                    return 0;
                }
                return lNd998w.hashCode();
            }

            public String toString() {
                return "Loading(painter=" + this.eszJ2B0a + ")";
            }
        }

        androidx.compose.ui.graphics.painter.LNd998w eLbhX59K();
    }

    public N1vNRFSd(AAnYcst aAnYcst) {
        this.kEFka3 = aAnYcst;
        ItX6BnZf itX6BnZfEszJ2B0a = FsJiNjAN.eszJ2B0a(aAnYcst);
        this.nhkrxQ = itX6BnZfEszJ2B0a;
        this.gzG2nSGx = kotlinx.coroutines.flow.Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a);
        ItX6BnZf itX6BnZfEszJ2B0a2 = FsJiNjAN.eszJ2B0a(RFQ3AA8.MY3jR.eszJ2B0a);
        this.aunfN = itX6BnZfEszJ2B0a2;
        this.lxTJQA = kotlinx.coroutines.flow.Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a2);
    }

    private final androidx.compose.ui.graphics.painter.LNd998w jAM6dcNA() {
        return (androidx.compose.ui.graphics.painter.LNd998w) this.vskcqLTQ.getValue();
    }

    private final void nyeBEo(androidx.compose.ui.graphics.painter.LNd998w lNd998w) {
        this.vskcqLTQ.setValue(lNd998w);
    }

    @Override // androidx.compose.ui.graphics.painter.LNd998w
    public boolean aXYSYCVY(CpUzy cpUzy) {
        this.dNE3s = cpUzy;
        return true;
    }

    public final void bsO5Vo() {
        AAnYcst aAnYcst = this.kEFka3;
        if (aAnYcst == null) {
            return;
        }
        jdF33N(hz7t3r41.W7Cnq5.eszJ2B0a(oyaOvpOs(), new LNd998w(aAnYcst, null)));
    }

    public final void c1pvtY(androidx.compose.ui.layout.Lx1jI lx1jI) {
        this.ytgMq = lx1jI;
    }

    public final aa9a0.XbU7b ceTXybVl(aa9a0.XbU7b xbU7b, boolean z10) {
        xbU7b.c1pvtY();
        aa9a0.XbU7b.MY3jR mY3jRRjljd6i = aa9a0.XbU7b.eTQUrp(xbU7b, null, 1, null).rjljd6i(new C0811N1vNRFSd(xbU7b, this));
        if (xbU7b.oZ7qYn().uTIfLNK0() == null) {
            mY3jRRjljd6i.oZ7qYn(bk1xwvoq.GU39Hcg.eLbhX59K);
        }
        if (xbU7b.oZ7qYn().q1ORKN() == null) {
            mY3jRRjljd6i.dUI84(hz7t3r41.Lx1jI.q1ORKN(this.ytgMq));
        }
        if (xbU7b.oZ7qYn().qLLw0g() == null) {
            mY3jRRjljd6i.osx7Pl0E(bk1xwvoq.RFQ3AA8.INEXACT);
        }
        if (z10) {
            mY3jRRjljd6i.aXYSYCVY(EmptyCoroutineContext.INSTANCE);
        }
        return mY3jRRjljd6i.eszJ2B0a();
    }

    public final void d3penA(RFQ3AA8 rfq3aa8) {
        RFQ3AA8 rfq3aa9 = (RFQ3AA8) this.aunfN.getValue();
        RFQ3AA8 rfq3aa10 = (RFQ3AA8) this.cOkM2.invoke(rfq3aa8);
        this.aunfN.setValue(rfq3aa10);
        androidx.compose.ui.graphics.painter.LNd998w lNd998wEszJ2B0a = W7Cnq5.eszJ2B0a(rfq3aa9, rfq3aa10, this.ytgMq);
        if (lNd998wEszJ2B0a == null) {
            lNd998wEszJ2B0a = rfq3aa10.eLbhX59K();
        }
        nyeBEo(lNd998wEszJ2B0a);
        if (rfq3aa9.eLbhX59K() != rfq3aa10.eLbhX59K()) {
            Object objELbhX59K = rfq3aa9.eLbhX59K();
            B7jyquGm b7jyquGm = objELbhX59K instanceof B7jyquGm ? (B7jyquGm) objELbhX59K : null;
            if (b7jyquGm != null) {
                b7jyquGm.onForgotten();
            }
            Object objELbhX59K2 = rfq3aa10.eLbhX59K();
            B7jyquGm b7jyquGm2 = objELbhX59K2 instanceof B7jyquGm ? (B7jyquGm) objELbhX59K2 : null;
            if (b7jyquGm2 != null) {
                b7jyquGm2.onRemembered();
            }
        }
        Function1 function1 = this.sRtu3PUY;
        if (function1 != null) {
            function1.invoke(rfq3aa10);
        }
    }

    public final void eImdmIyv(long j10) {
        if (fu36n3.VVpVRy.osx7Pl0E(this.bBHqyf, j10)) {
            return;
        }
        this.bBHqyf = j10;
        AliKj1I aliKj1I = this.ca3iT;
        if (aliKj1I != null) {
            aliKj1I.eLbhX59K(fu36n3.VVpVRy.eLbhX59K(j10));
        }
    }

    public final void eTQUrp(Function1 function1) {
        this.sRtu3PUY = function1;
    }

    public final RFQ3AA8 egsKh(aa9a0.HicDZW hicDZW) {
        if (hicDZW instanceof aa9a0.NUIvmoc) {
            aa9a0.NUIvmoc nUIvmoc = (aa9a0.NUIvmoc) hicDZW;
            return new RFQ3AA8.LNd998w(VVpVRy.eszJ2B0a(nUIvmoc.sgXstV(), nUIvmoc.getRequest().eLbhX59K(), this.lw3QOa), nUIvmoc);
        }
        if (!(hicDZW instanceof aa9a0.N1vNRFSd)) {
            throw new NoWhenBranchMatchedException();
        }
        aa9a0.N1vNRFSd n1vNRFSd = (aa9a0.N1vNRFSd) hicDZW;
        coil3.SFMiYa sFMiYaSgXstV = n1vNRFSd.sgXstV();
        return new RFQ3AA8.AAnYcst(sFMiYaSgXstV != null ? VVpVRy.eszJ2B0a(sFMiYaSgXstV, n1vNRFSd.getRequest().eLbhX59K(), this.lw3QOa) : null, n1vNRFSd);
    }

    @Override // androidx.compose.ui.graphics.painter.LNd998w
    public boolean eszJ2B0a(float f10) {
        this.pz7TsV = f10;
        return true;
    }

    public final void fk0tr(Function1 function1) {
        this.cOkM2 = function1;
    }

    public final void gA0EO(QLaNltKD qLaNltKD) {
        this.xnFvJEz = qLaNltKD;
    }

    public final void jdF33N(IDClkQ0 iDClkQ0) {
        IDClkQ0 iDClkQ1 = this.zigsCJW;
        if (iDClkQ1 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ1, null, 1, null);
        }
        this.zigsCJW = iDClkQ0;
    }

    public final void mK94T(int i10) {
        this.lw3QOa = i10;
    }

    public final CWlPQz9u n84TFkA9() {
        return this.lxTJQA;
    }

    @Override // androidx.compose.ui.graphics.painter.LNd998w
    public long oZ7qYn() {
        androidx.compose.ui.graphics.painter.LNd998w lNd998wJAM6dcNA = jAM6dcNA();
        return lNd998wJAM6dcNA != null ? lNd998wJAM6dcNA.oZ7qYn() : fu36n3.VVpVRy.aXYSYCVY.eszJ2B0a();
    }

    @Override // androidx.compose.runtime.B7jyquGm
    public void onAbandoned() {
        jdF33N(null);
        Object objJAM6dcNA = jAM6dcNA();
        B7jyquGm b7jyquGm = objJAM6dcNA instanceof B7jyquGm ? (B7jyquGm) objJAM6dcNA : null;
        if (b7jyquGm != null) {
            b7jyquGm.onAbandoned();
        }
        this.i2VlO = false;
    }

    @Override // androidx.compose.runtime.B7jyquGm
    public void onForgotten() {
        jdF33N(null);
        Object objJAM6dcNA = jAM6dcNA();
        B7jyquGm b7jyquGm = objJAM6dcNA instanceof B7jyquGm ? (B7jyquGm) objJAM6dcNA : null;
        if (b7jyquGm != null) {
            b7jyquGm.onForgotten();
        }
        this.i2VlO = false;
    }

    @Override // androidx.compose.runtime.B7jyquGm
    public void onRemembered() {
        Trace.beginSection("AsyncImagePainter.onRemembered");
        try {
            Object objJAM6dcNA = jAM6dcNA();
            B7jyquGm b7jyquGm = objJAM6dcNA instanceof B7jyquGm ? (B7jyquGm) objJAM6dcNA : null;
            if (b7jyquGm != null) {
                b7jyquGm.onRemembered();
            }
            bsO5Vo();
            this.i2VlO = true;
            Unit unit = Unit.INSTANCE;
        } finally {
            Trace.endSection();
        }
    }

    public final QLaNltKD oyaOvpOs() {
        QLaNltKD qLaNltKD = this.xnFvJEz;
        if (qLaNltKD != null) {
            return qLaNltKD;
        }
        Intrinsics.throwUninitializedPropertyAccessException("scope");
        return null;
    }

    public final int rJCQt16() {
        return this.lw3QOa;
    }

    public final GU39Hcg rtsRj() {
        return this.qLTwSRg;
    }

    public final void sMxPLer() {
        if (this.kEFka3 == null) {
            jdF33N(null);
        } else if (this.i2VlO) {
            bsO5Vo();
        }
    }

    public final void wtGiK9b(GU39Hcg gU39Hcg) {
        this.qLTwSRg = gU39Hcg;
    }

    public final void z3luKc(AAnYcst aAnYcst) {
        if (Intrinsics.areEqual(this.kEFka3, aAnYcst)) {
            return;
        }
        this.kEFka3 = aAnYcst;
        sMxPLer();
        if (aAnYcst != null) {
            this.nhkrxQ.setValue(aAnYcst);
        }
    }

    @Override // androidx.compose.ui.graphics.painter.LNd998w
    public void zPJpxWz(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b) {
        eImdmIyv(xbU7b.eszJ2B0a());
        androidx.compose.ui.graphics.painter.LNd998w lNd998wJAM6dcNA = jAM6dcNA();
        if (lNd998wJAM6dcNA != null) {
            lNd998wJAM6dcNA.dUI84(xbU7b, xbU7b.eszJ2B0a(), this.pz7TsV, this.dNE3s);
        }
    }

    /* JADX INFO: renamed from: coil3.compose.N1vNRFSd$N1vNRFSd, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0811N1vNRFSd implements a0pnrl77.MY3jR {
        public final /* synthetic */ N1vNRFSd aXYSYCVY;
        public final /* synthetic */ aa9a0.XbU7b eszJ2B0a;

        public C0811N1vNRFSd(aa9a0.XbU7b xbU7b, N1vNRFSd n1vNRFSd) {
            this.eszJ2B0a = xbU7b;
            this.aXYSYCVY = n1vNRFSd;
        }

        @Override // a0pnrl77.MY3jR
        public void eszJ2B0a(coil3.SFMiYa sFMiYa) {
            this.aXYSYCVY.d3penA(new RFQ3AA8.C0812RFQ3AA8(sFMiYa != null ? VVpVRy.eszJ2B0a(sFMiYa, this.eszJ2B0a.eLbhX59K(), this.aXYSYCVY.rJCQt16()) : null));
        }

        @Override // a0pnrl77.MY3jR
        public void eLbhX59K(coil3.SFMiYa sFMiYa) {
        }

        @Override // a0pnrl77.MY3jR
        public void zDWsfFRp(coil3.SFMiYa sFMiYa) {
        }
    }

    public static final RFQ3AA8 q1ORKN(RFQ3AA8 rfq3aa8) {
        return rfq3aa8;
    }
}
