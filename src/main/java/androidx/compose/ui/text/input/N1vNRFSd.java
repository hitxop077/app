package androidx.compose.ui.text.input;

import android.graphics.Matrix;
import android.view.inputmethod.CursorAnchorInfo;
import androidx.compose.ui.graphics.EcP69;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class N1vNRFSd {
    public final JmXmcSi aXYSYCVY;
    public boolean dUI84;
    public final androidx.compose.ui.input.pointer.QLaNltKD eszJ2B0a;
    public boolean ivfTYNl;
    public boolean oZ7qYn;
    public boolean osx7Pl0E;
    public AfGFIA q1ORKN;
    public androidx.compose.ui.text.QLaNltKD qLLw0g;
    public boolean rjljd6i;
    public fu36n3.HicDZW uYRSwDm;
    public fu36n3.HicDZW yxejkub;
    public boolean zDWsfFRp;
    public CWlPQz9u zPJpxWz;
    public final Object eLbhX59K = new Object();
    public Function1 uTIfLNK0 = AAnYcst.INSTANCE;
    public final CursorAnchorInfo.Builder mTWLV = new CursorAnchorInfo.Builder();
    public final float[] rJCQt16 = EcP69.eLbhX59K(null, 1, null);
    public final Matrix jAM6dcNA = new Matrix();

    public N1vNRFSd(androidx.compose.ui.input.pointer.QLaNltKD qLaNltKD, JmXmcSi jmXmcSi) {
        this.eszJ2B0a = qLaNltKD;
        this.aXYSYCVY = jmXmcSi;
    }

    public final void aXYSYCVY(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        synchronized (this.eLbhX59K) {
            try {
                this.osx7Pl0E = z12;
                this.dUI84 = z13;
                this.oZ7qYn = z14;
                this.rjljd6i = z15;
                if (z10) {
                    this.ivfTYNl = true;
                    if (this.zPJpxWz != null) {
                        eLbhX59K();
                    }
                }
                this.zDWsfFRp = z11;
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void eLbhX59K() {
        if (this.aXYSYCVY.isActive()) {
            this.uTIfLNK0.invoke(EcP69.eszJ2B0a(this.rJCQt16));
            this.eszJ2B0a.mK94T(this.rJCQt16);
            androidx.compose.ui.graphics.CWlPQz9u.eszJ2B0a(this.jAM6dcNA, this.rJCQt16);
            JmXmcSi jmXmcSi = this.aXYSYCVY;
            CursorAnchorInfo.Builder builder = this.mTWLV;
            CWlPQz9u cWlPQz9u = this.zPJpxWz;
            Intrinsics.checkNotNull(cWlPQz9u);
            AfGFIA afGFIA = this.q1ORKN;
            Intrinsics.checkNotNull(afGFIA);
            androidx.compose.ui.text.QLaNltKD qLaNltKD = this.qLLw0g;
            Intrinsics.checkNotNull(qLaNltKD);
            Matrix matrix = this.jAM6dcNA;
            fu36n3.HicDZW hicDZW = this.uYRSwDm;
            Intrinsics.checkNotNull(hicDZW);
            fu36n3.HicDZW hicDZW2 = this.yxejkub;
            Intrinsics.checkNotNull(hicDZW2);
            jmXmcSi.eLbhX59K(LNd998w.aXYSYCVY(builder, cWlPQz9u, afGFIA, qLaNltKD, matrix, hicDZW, hicDZW2, this.osx7Pl0E, this.dUI84, this.oZ7qYn, this.rjljd6i));
            this.ivfTYNl = false;
        }
    }

    public final void eszJ2B0a() {
        synchronized (this.eLbhX59K) {
            this.zPJpxWz = null;
            this.q1ORKN = null;
            this.qLLw0g = null;
            this.uTIfLNK0 = MY3jR.INSTANCE;
            this.uYRSwDm = null;
            this.yxejkub = null;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void zDWsfFRp(CWlPQz9u cWlPQz9u, AfGFIA afGFIA, androidx.compose.ui.text.QLaNltKD qLaNltKD, Function1 function1, fu36n3.HicDZW hicDZW, fu36n3.HicDZW hicDZW2) {
        synchronized (this.eLbhX59K) {
            try {
                this.zPJpxWz = cWlPQz9u;
                this.q1ORKN = afGFIA;
                this.qLLw0g = qLaNltKD;
                this.uTIfLNK0 = function1;
                this.uYRSwDm = hicDZW;
                this.yxejkub = hicDZW2;
                if (this.ivfTYNl || this.zDWsfFRp) {
                    eLbhX59K();
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        public static final AAnYcst INSTANCE = new AAnYcst();

        public AAnYcst() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m256invoke58bKbWc(((EcP69) obj).jAM6dcNA());
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke-58bKbWc, reason: not valid java name */
        public final void m256invoke58bKbWc(float[] fArr) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m257invoke58bKbWc(((EcP69) obj).jAM6dcNA());
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke-58bKbWc, reason: not valid java name */
        public final void m257invoke58bKbWc(float[] fArr) {
        }
    }
}
