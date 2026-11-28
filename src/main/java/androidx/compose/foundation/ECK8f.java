package androidx.compose.foundation;

import android.view.View;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SvaBAkIt;
import androidx.compose.ui.node.OhhnIqrf;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ECK8f extends androidx.compose.ui.JQAVH.RFQ3AA8 implements androidx.compose.ui.node.AXWzg4r, androidx.compose.ui.node.NUIvmoc, OhhnIqrf, androidx.compose.ui.node.CuakH3s9 {
    public IJQvNt aunfN;
    public fxz8mb.LNd998w c7YX1WU9;
    public Function1 cOkM2;
    public QwG7ExJ egwiL;
    public boolean gzG2nSGx;
    public long hPPIn;
    public final FjjWA4N jac3rpKK;
    public float kEFka3;
    public boolean lw3QOa;
    public View lxTJQA;
    public float nhkrxQ;
    public long qLTwSRg;
    public Function1 sRtu3PUY;
    public fxz8mb.NUIvmoc tEbMphw;
    public CuakH3s9 unpHX;
    public kotlinx.coroutines.channels.W7Cnq5 vzUOf;
    public Function1 xnFvJEz;
    public float ytgMq;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function0 {
        public AAnYcst() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            return fu36n3.W7Cnq5.zDWsfFRp(m52invokeF1C5BW0());
        }

        /* JADX INFO: renamed from: invoke-F1C5BW0, reason: not valid java name */
        public final long m52invokeF1C5BW0() {
            return ECK8f.this.hPPIn;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function0 {
        public LNd998w() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m53invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m53invoke() {
            ECK8f.this.rFPiQv6();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        public MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            return fu36n3.W7Cnq5.zDWsfFRp(m54invokeF1C5BW0());
        }

        /* JADX INFO: renamed from: invoke-F1C5BW0, reason: not valid java name */
        public final long m54invokeF1C5BW0() {
            androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9AkPTh9t = ECK8f.this.akPTh9t();
            return jg4Z0Io9AkPTh9t != null ? androidx.compose.ui.layout.XR9Xco.ivfTYNl(jg4Z0Io9AkPTh9t) : fu36n3.W7Cnq5.aXYSYCVY.aXYSYCVY();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function1 {
            public static final MY3jR INSTANCE = new MY3jR();

            public MY3jR() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).longValue());
                return Unit.INSTANCE;
            }

            public final void invoke(long j10) {
            }
        }

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ECK8f.this.new RFQ3AA8(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0021  */
        /* JADX WARN: Code duplicated, block: B:13:0x0029  */
        /* JADX WARN: Code duplicated, block: B:16:0x0032  */
        /* JADX WARN: Code duplicated, block: B:18:0x003a  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0038 -> B:11:0x0021). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0042 -> B:21:0x0045). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r5)
                goto L45
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1a:
                kotlin.ResultKt.throwOnFailure(r5)
                goto L32
            L1e:
                kotlin.ResultKt.throwOnFailure(r5)
            L21:
                androidx.compose.foundation.ECK8f r5 = androidx.compose.foundation.ECK8f.this
                kotlinx.coroutines.channels.W7Cnq5 r5 = androidx.compose.foundation.ECK8f.mbqfW(r5)
                if (r5 == 0) goto L32
                r4.label = r3
                java.lang.Object r5 = r5.sMxPLer(r4)
                if (r5 != r0) goto L32
                goto L44
            L32:
                androidx.compose.foundation.ECK8f r5 = androidx.compose.foundation.ECK8f.this
                androidx.compose.foundation.CuakH3s9 r5 = androidx.compose.foundation.ECK8f.ygu2r(r5)
                if (r5 == 0) goto L21
                androidx.compose.foundation.ECK8f$RFQ3AA8$MY3jR r5 = androidx.compose.foundation.ECK8f.RFQ3AA8.MY3jR.INSTANCE
                r4.label = r2
                java.lang.Object r5 = androidx.compose.runtime.FtRxP0tp.aXYSYCVY(r5, r4)
                if (r5 != r0) goto L45
            L44:
                return r0
            L45:
                androidx.compose.foundation.ECK8f r5 = androidx.compose.foundation.ECK8f.this
                androidx.compose.foundation.CuakH3s9 r5 = androidx.compose.foundation.ECK8f.ygu2r(r5)
                if (r5 == 0) goto L21
                r5.zDWsfFRp()
                goto L21
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.ECK8f.RFQ3AA8.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public /* synthetic */ ECK8f(Function1 function1, Function1 function2, Function1 function3, float f10, boolean z10, long j10, float f11, float f12, boolean z11, IJQvNt iJQvNt, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1, function2, function3, f10, z10, j10, f11, f12, z11, iJQvNt);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final androidx.compose.ui.layout.Jg4Z0Io9 akPTh9t() {
        return (androidx.compose.ui.layout.Jg4Z0Io9) this.jac3rpKK.getValue();
    }

    @Override // androidx.compose.ui.node.AXWzg4r
    public void egsKh(androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9) {
        j7Fl83(jg4Z0Io9);
    }

    @Override // androidx.compose.ui.node.CuakH3s9
    public void g6RGH0() {
        androidx.compose.ui.node.IJQvNt.eszJ2B0a(this, new LNd998w());
    }

    public final void j7Fl83(androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9) {
        this.jac3rpKK.setValue(jg4Z0Io9);
    }

    @Override // androidx.compose.ui.node.NUIvmoc
    public void jAM6dcNA(androidx.compose.ui.graphics.drawscope.RFQ3AA8 rfq3aa8) {
        rfq3aa8.rD35B();
        kotlinx.coroutines.channels.W7Cnq5 w7Cnq5 = this.vzUOf;
        if (w7Cnq5 != null) {
            kotlinx.coroutines.channels.Lx1jI.aXYSYCVY(w7Cnq5.eLbhX59K(Unit.INSTANCE));
        }
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public void lJEvO() {
        CuakH3s9 cuakH3s9 = this.unpHX;
        if (cuakH3s9 != null) {
            cuakH3s9.dismiss();
        }
        this.unpHX = null;
    }

    public final void lfkSI() {
        fxz8mb.LNd998w lNd998w;
        CuakH3s9 cuakH3s9 = this.unpHX;
        if (cuakH3s9 == null || (lNd998w = this.c7YX1WU9) == null || fxz8mb.NUIvmoc.zDWsfFRp(cuakH3s9.aXYSYCVY(), this.tEbMphw)) {
            return;
        }
        Function1 function1 = this.sRtu3PUY;
        if (function1 != null) {
            function1.invoke(fxz8mb.Lx1jI.eLbhX59K(lNd998w.sgXstV(fxz8mb.O5Z56VT6.ivfTYNl(cuakH3s9.aXYSYCVY()))));
        }
        this.tEbMphw = fxz8mb.NUIvmoc.aXYSYCVY(cuakH3s9.aXYSYCVY());
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public void m8rcW6() {
        g6RGH0();
        this.vzUOf = kotlinx.coroutines.channels.JQAVH.aXYSYCVY(0, null, null, 7, null);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(lAA5v0F(), null, null, new RFQ3AA8(null), 3, null);
    }

    public final long mtvoSHYx() {
        if (this.egwiL == null) {
            this.egwiL = SvaBAkIt.ivfTYNl(new MY3jR());
        }
        QwG7ExJ qwG7ExJ = this.egwiL;
        return qwG7ExJ != null ? ((fu36n3.W7Cnq5) qwG7ExJ.getValue()).bsO5Vo() : fu36n3.W7Cnq5.aXYSYCVY.aXYSYCVY();
    }

    @Override // androidx.compose.ui.node.OhhnIqrf
    public void pYrsb(androidx.compose.ui.semantics.XR9Xco xR9Xco) {
        xR9Xco.eLbhX59K(ZTkvew3.aXYSYCVY(), new AAnYcst());
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005e  */
    public final void rFPiQv6() {
        long jAXYSYCVY;
        fxz8mb.LNd998w lNd998wRjljd6i = this.c7YX1WU9;
        if (lNd998wRjljd6i == null) {
            lNd998wRjljd6i = androidx.compose.ui.node.Lx1jI.rjljd6i(this);
            this.c7YX1WU9 = lNd998wRjljd6i;
        }
        long jBsO5Vo = ((fu36n3.W7Cnq5) this.xnFvJEz.invoke(lNd998wRjljd6i)).bsO5Vo();
        if (!fu36n3.GU39Hcg.eLbhX59K(jBsO5Vo) || !fu36n3.GU39Hcg.eLbhX59K(mtvoSHYx())) {
            this.hPPIn = fu36n3.W7Cnq5.aXYSYCVY.aXYSYCVY();
            CuakH3s9 cuakH3s9 = this.unpHX;
            if (cuakH3s9 != null) {
                cuakH3s9.dismiss();
                return;
            }
            return;
        }
        this.hPPIn = fu36n3.W7Cnq5.jAM6dcNA(mtvoSHYx(), jBsO5Vo);
        Function1 function1 = this.cOkM2;
        if (function1 != null) {
            fu36n3.W7Cnq5 w7Cnq5ZDWsfFRp = fu36n3.W7Cnq5.zDWsfFRp(((fu36n3.W7Cnq5) function1.invoke(lNd998wRjljd6i)).bsO5Vo());
            if (!fu36n3.GU39Hcg.eLbhX59K(w7Cnq5ZDWsfFRp.bsO5Vo())) {
                w7Cnq5ZDWsfFRp = null;
            }
            if (w7Cnq5ZDWsfFRp != null) {
                jAXYSYCVY = fu36n3.W7Cnq5.jAM6dcNA(mtvoSHYx(), w7Cnq5ZDWsfFRp.bsO5Vo());
            } else {
                jAXYSYCVY = fu36n3.W7Cnq5.aXYSYCVY.aXYSYCVY();
            }
        } else {
            jAXYSYCVY = fu36n3.W7Cnq5.aXYSYCVY.aXYSYCVY();
        }
        long j10 = jAXYSYCVY;
        if (this.unpHX == null) {
            xtQACAHT();
        }
        CuakH3s9 cuakH3s10 = this.unpHX;
        if (cuakH3s10 != null) {
            cuakH3s10.eLbhX59K(this.hPPIn, j10, this.ytgMq);
        }
        lfkSI();
    }

    public final void xtQACAHT() {
        CuakH3s9 cuakH3s9 = this.unpHX;
        if (cuakH3s9 != null) {
            cuakH3s9.dismiss();
        }
        View viewEszJ2B0a = this.lxTJQA;
        if (viewEszJ2B0a == null) {
            viewEszJ2B0a = androidx.compose.ui.node.Bv3FS.eszJ2B0a(this);
        }
        View view = viewEszJ2B0a;
        this.lxTJQA = view;
        fxz8mb.LNd998w lNd998wRjljd6i = this.c7YX1WU9;
        if (lNd998wRjljd6i == null) {
            lNd998wRjljd6i = androidx.compose.ui.node.Lx1jI.rjljd6i(this);
        }
        fxz8mb.LNd998w lNd998w = lNd998wRjljd6i;
        this.c7YX1WU9 = lNd998w;
        this.unpHX = this.aunfN.eszJ2B0a(view, this.lw3QOa, this.qLTwSRg, this.kEFka3, this.nhkrxQ, this.gzG2nSGx, lNd998w, this.ytgMq);
        lfkSI();
    }

    public final void ywA25jds(Function1 function1, Function1 function2, float f10, boolean z10, long j10, float f11, float f12, boolean z11, Function1 function3, IJQvNt iJQvNt) {
        float f13 = this.ytgMq;
        long j11 = this.qLTwSRg;
        float f14 = this.kEFka3;
        boolean z12 = this.lw3QOa;
        float f15 = this.nhkrxQ;
        boolean z13 = this.gzG2nSGx;
        IJQvNt iJQvNt2 = this.aunfN;
        View view = this.lxTJQA;
        fxz8mb.LNd998w lNd998w = this.c7YX1WU9;
        this.xnFvJEz = function1;
        this.cOkM2 = function2;
        this.ytgMq = f10;
        this.lw3QOa = z10;
        this.qLTwSRg = j10;
        this.kEFka3 = f11;
        this.nhkrxQ = f12;
        this.gzG2nSGx = z11;
        this.sRtu3PUY = function3;
        this.aunfN = iJQvNt;
        View viewEszJ2B0a = androidx.compose.ui.node.Bv3FS.eszJ2B0a(this);
        fxz8mb.LNd998w lNd998wRjljd6i = androidx.compose.ui.node.Lx1jI.rjljd6i(this);
        if (this.unpHX != null && ((!ZTkvew3.eszJ2B0a(f10, f13) && !iJQvNt.aXYSYCVY()) || !fxz8mb.Lx1jI.osx7Pl0E(j10, j11) || !fxz8mb.GU39Hcg.uTIfLNK0(f11, f14) || !fxz8mb.GU39Hcg.uTIfLNK0(f12, f15) || z10 != z12 || z11 != z13 || !Intrinsics.areEqual(iJQvNt, iJQvNt2) || !Intrinsics.areEqual(viewEszJ2B0a, view) || !Intrinsics.areEqual(lNd998wRjljd6i, lNd998w))) {
            xtQACAHT();
        }
        rFPiQv6();
    }

    public ECK8f(Function1 function1, Function1 function2, Function1 function3, float f10, boolean z10, long j10, float f11, float f12, boolean z11, IJQvNt iJQvNt) {
        this.xnFvJEz = function1;
        this.cOkM2 = function2;
        this.sRtu3PUY = function3;
        this.ytgMq = f10;
        this.lw3QOa = z10;
        this.qLTwSRg = j10;
        this.kEFka3 = f11;
        this.nhkrxQ = f12;
        this.gzG2nSGx = z11;
        this.aunfN = iJQvNt;
        this.jac3rpKK = SvaBAkIt.rjljd6i(null, SvaBAkIt.qLLw0g());
        this.hPPIn = fu36n3.W7Cnq5.aXYSYCVY.aXYSYCVY();
    }
}
