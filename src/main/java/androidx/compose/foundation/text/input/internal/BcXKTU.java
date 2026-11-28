package androidx.compose.foundation.text.input.internal;

import android.graphics.Matrix;
import android.view.inputmethod.CursorAnchorInfo;
import androidx.compose.ui.graphics.EcP69;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class BcXKTU {
    public final FtRxP0tp aXYSYCVY;
    public boolean dUI84;
    public final Function1 eszJ2B0a;
    public boolean ivfTYNl;
    public boolean oZ7qYn;
    public boolean osx7Pl0E;
    public androidx.compose.ui.text.input.AfGFIA q1ORKN;
    public androidx.compose.ui.text.QLaNltKD qLLw0g;
    public boolean rjljd6i;
    public fu36n3.HicDZW uTIfLNK0;
    public fu36n3.HicDZW uYRSwDm;
    public boolean zDWsfFRp;
    public androidx.compose.ui.text.input.CWlPQz9u zPJpxWz;
    public final Object eLbhX59K = new Object();
    public final CursorAnchorInfo.Builder yxejkub = new CursorAnchorInfo.Builder();
    public final float[] mTWLV = EcP69.eLbhX59K(null, 1, null);
    public final Matrix rJCQt16 = new Matrix();

    public BcXKTU(Function1 function1, FtRxP0tp ftRxP0tp) {
        this.eszJ2B0a = function1;
        this.aXYSYCVY = ftRxP0tp;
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
        if (!this.aXYSYCVY.isActive() || this.zPJpxWz == null || this.q1ORKN == null || this.qLLw0g == null || this.uTIfLNK0 == null || this.uYRSwDm == null) {
            return;
        }
        EcP69.oZ7qYn(this.mTWLV);
        this.eszJ2B0a.invoke(EcP69.eszJ2B0a(this.mTWLV));
        float[] fArr = this.mTWLV;
        fu36n3.HicDZW hicDZW = this.uYRSwDm;
        Intrinsics.checkNotNull(hicDZW);
        float f10 = -hicDZW.rjljd6i();
        fu36n3.HicDZW hicDZW2 = this.uYRSwDm;
        Intrinsics.checkNotNull(hicDZW2);
        EcP69.mTWLV(fArr, f10, -hicDZW2.q1ORKN(), 0.0f);
        androidx.compose.ui.graphics.CWlPQz9u.eszJ2B0a(this.rJCQt16, this.mTWLV);
        FtRxP0tp ftRxP0tp = this.aXYSYCVY;
        CursorAnchorInfo.Builder builder = this.yxejkub;
        androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u = this.zPJpxWz;
        Intrinsics.checkNotNull(cWlPQz9u);
        androidx.compose.ui.text.input.AfGFIA afGFIA = this.q1ORKN;
        Intrinsics.checkNotNull(afGFIA);
        androidx.compose.ui.text.QLaNltKD qLaNltKD = this.qLLw0g;
        Intrinsics.checkNotNull(qLaNltKD);
        Matrix matrix = this.rJCQt16;
        fu36n3.HicDZW hicDZW3 = this.uTIfLNK0;
        Intrinsics.checkNotNull(hicDZW3);
        fu36n3.HicDZW hicDZW4 = this.uYRSwDm;
        Intrinsics.checkNotNull(hicDZW4);
        ftRxP0tp.eLbhX59K(CPitRVD.aXYSYCVY(builder, cWlPQz9u, afGFIA, qLaNltKD, matrix, hicDZW3, hicDZW4, this.osx7Pl0E, this.dUI84, this.oZ7qYn, this.rjljd6i));
        this.ivfTYNl = false;
    }

    public final void eszJ2B0a() {
        synchronized (this.eLbhX59K) {
            this.zPJpxWz = null;
            this.q1ORKN = null;
            this.qLLw0g = null;
            this.uTIfLNK0 = null;
            this.uYRSwDm = null;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void zDWsfFRp(androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u, androidx.compose.ui.text.input.AfGFIA afGFIA, androidx.compose.ui.text.QLaNltKD qLaNltKD, fu36n3.HicDZW hicDZW, fu36n3.HicDZW hicDZW2) {
        synchronized (this.eLbhX59K) {
            try {
                this.zPJpxWz = cWlPQz9u;
                this.q1ORKN = afGFIA;
                this.qLLw0g = qLaNltKD;
                this.uTIfLNK0 = hicDZW;
                this.uYRSwDm = hicDZW2;
                if (this.ivfTYNl || this.zDWsfFRp) {
                    eLbhX59K();
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
