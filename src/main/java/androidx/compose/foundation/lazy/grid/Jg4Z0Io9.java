package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import androidx.compose.ui.layout.CuakH3s9;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Jg4Z0Io9 implements Lx1jI, androidx.compose.foundation.lazy.layout.PGzD6265 {
    public final Object aXYSYCVY;
    public long bsO5Vo;
    public int c1pvtY;
    public final int dUI84;
    public boolean eImdmIyv;
    public final boolean eLbhX59K;
    public final int eszJ2B0a;
    public final boolean ivfTYNl;
    public int jAM6dcNA;
    public final int mTWLV;
    public final long n84TFkA9;
    public final int oZ7qYn;
    public final fxz8mb.AXWzg4r osx7Pl0E;
    public int oyaOvpOs;
    public final LazyLayoutItemAnimator q1ORKN;
    public final Object qLLw0g;
    public final int rJCQt16;
    public final List rjljd6i;
    public int rtsRj;
    public int sMxPLer;
    public final long uTIfLNK0;
    public final int uYRSwDm;
    public final int yxejkub;
    public final int zDWsfFRp;
    public final long zPJpxWz;

    public /* synthetic */ Jg4Z0Io9(int i10, Object obj, boolean z10, int i11, int i12, boolean z11, fxz8mb.AXWzg4r aXWzg4r, int i13, int i14, List list, long j10, Object obj2, LazyLayoutItemAnimator lazyLayoutItemAnimator, long j11, int i15, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, obj, z10, i11, i12, z11, aXWzg4r, i13, i14, list, j10, obj2, lazyLayoutItemAnimator, j11, i15, i16);
    }

    private final int jAM6dcNA(CuakH3s9 cuakH3s9) {
        return osx7Pl0E() ? cuakH3s9.sxIF4R1() : cuakH3s9.yeAakhkZ();
    }

    private final int mTWLV(long j10) {
        return osx7Pl0E() ? fxz8mb.SFMiYa.qLLw0g(j10) : fxz8mb.SFMiYa.zPJpxWz(j10);
    }

    @Override // androidx.compose.foundation.lazy.grid.Lx1jI
    public long aXYSYCVY() {
        return this.n84TFkA9;
    }

    public final void bsO5Vo(int i10) {
        this.jAM6dcNA = i10;
        this.oyaOvpOs = i10 + this.oZ7qYn;
    }

    @Override // androidx.compose.foundation.lazy.layout.PGzD6265
    public void dUI84(int i10, int i11, int i12, int i13) {
        n84TFkA9(i10, i11, i12, i13, -1, -1);
    }

    @Override // androidx.compose.foundation.lazy.layout.PGzD6265
    public int eLbhX59K() {
        return this.rjljd6i.size();
    }

    @Override // androidx.compose.foundation.lazy.grid.Lx1jI
    public int eszJ2B0a() {
        return this.c1pvtY;
    }

    @Override // androidx.compose.foundation.lazy.grid.Lx1jI, androidx.compose.foundation.lazy.layout.PGzD6265
    public int getIndex() {
        return this.eszJ2B0a;
    }

    @Override // androidx.compose.foundation.lazy.layout.PGzD6265
    public Object getKey() {
        return this.aXYSYCVY;
    }

    @Override // androidx.compose.foundation.lazy.layout.PGzD6265
    public void ivfTYNl(boolean z10) {
        this.eImdmIyv = z10;
    }

    public final void n84TFkA9(int i10, int i11, int i12, int i13, int i14, int i15) {
        this.jAM6dcNA = osx7Pl0E() ? i13 : i12;
        if (!osx7Pl0E()) {
            i12 = i13;
        }
        if (osx7Pl0E() && this.osx7Pl0E == fxz8mb.AXWzg4r.Rtl) {
            i11 = (i12 - i11) - this.zDWsfFRp;
        }
        this.bsO5Vo = osx7Pl0E() ? fxz8mb.U080F.eszJ2B0a(i11, i10) : fxz8mb.U080F.eszJ2B0a(i10, i11);
        this.sMxPLer = i14;
        this.c1pvtY = i15;
        this.rtsRj = -this.dUI84;
        this.oyaOvpOs = this.jAM6dcNA + this.oZ7qYn;
    }

    @Override // androidx.compose.foundation.lazy.grid.Lx1jI
    public long oZ7qYn() {
        return this.bsO5Vo;
    }

    @Override // androidx.compose.foundation.lazy.layout.PGzD6265
    public boolean osx7Pl0E() {
        return this.eLbhX59K;
    }

    public final void oyaOvpOs(CuakH3s9.MY3jR mY3jR) {
        androidx.compose.ui.graphics.layer.RFQ3AA8 rfq3aa8MTWLV;
        CuakH3s9.MY3jR mY3jR2;
        int iZPJpxWz;
        int iQLLw0g;
        if (this.jAM6dcNA == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("position() should be called first");
        }
        int iELbhX59K = eLbhX59K();
        int i10 = 0;
        while (i10 < iELbhX59K) {
            CuakH3s9 cuakH3s9 = (CuakH3s9) this.rjljd6i.get(i10);
            int iJAM6dcNA = this.rtsRj - jAM6dcNA(cuakH3s9);
            int i11 = this.oyaOvpOs;
            long jOZ7qYn = oZ7qYn();
            androidx.compose.foundation.lazy.layout.VI3TfJlk vI3TfJlkIvfTYNl = this.q1ORKN.ivfTYNl(getKey(), i10);
            if (vI3TfJlkIvfTYNl != null) {
                long jUYRSwDm = fxz8mb.SFMiYa.uYRSwDm(jOZ7qYn, vI3TfJlkIvfTYNl.jAM6dcNA());
                if ((mTWLV(jOZ7qYn) <= iJAM6dcNA && mTWLV(jUYRSwDm) <= iJAM6dcNA) || (mTWLV(jOZ7qYn) >= i11 && mTWLV(jUYRSwDm) >= i11)) {
                    vI3TfJlkIvfTYNl.uYRSwDm();
                }
                rfq3aa8MTWLV = vI3TfJlkIvfTYNl.mTWLV();
                jOZ7qYn = jUYRSwDm;
            } else {
                rfq3aa8MTWLV = null;
            }
            if (this.ivfTYNl) {
                if (osx7Pl0E()) {
                    iZPJpxWz = fxz8mb.SFMiYa.zPJpxWz(jOZ7qYn);
                } else {
                    iZPJpxWz = (this.jAM6dcNA - fxz8mb.SFMiYa.zPJpxWz(jOZ7qYn)) - jAM6dcNA(cuakH3s9);
                }
                if (osx7Pl0E()) {
                    iQLLw0g = (this.jAM6dcNA - fxz8mb.SFMiYa.qLLw0g(jOZ7qYn)) - jAM6dcNA(cuakH3s9);
                } else {
                    iQLLw0g = fxz8mb.SFMiYa.qLLw0g(jOZ7qYn);
                }
                jOZ7qYn = fxz8mb.U080F.eszJ2B0a(iZPJpxWz, iQLLw0g);
            }
            long jUYRSwDm2 = fxz8mb.SFMiYa.uYRSwDm(jOZ7qYn, this.zPJpxWz);
            if (vI3TfJlkIvfTYNl != null) {
                vI3TfJlkIvfTYNl.gA0EO(jUYRSwDm2);
            }
            if (!osx7Pl0E()) {
                mY3jR2 = mY3jR;
                androidx.compose.ui.graphics.layer.RFQ3AA8 rfq3aa8 = rfq3aa8MTWLV;
                if (rfq3aa8 != null) {
                    CuakH3s9.MY3jR.n84TFkA9(mY3jR2, cuakH3s9, jUYRSwDm2, rfq3aa8, 0.0f, 4, null);
                } else {
                    CuakH3s9.MY3jR.oyaOvpOs(mY3jR2, cuakH3s9, jUYRSwDm2, 0.0f, null, 6, null);
                }
            } else if (rfq3aa8MTWLV != null) {
                mY3jR2 = mY3jR;
                CuakH3s9.MY3jR.eTQUrp(mY3jR2, cuakH3s9, jUYRSwDm2, rfq3aa8MTWLV, 0.0f, 4, null);
            } else {
                mY3jR2 = mY3jR;
                CuakH3s9.MY3jR.mK94T(mY3jR2, cuakH3s9, jUYRSwDm2, 0.0f, null, 6, null);
            }
            i10++;
            mY3jR = mY3jR2;
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.PGzD6265
    public Object q1ORKN(int i10) {
        return ((CuakH3s9) this.rjljd6i.get(i10)).osx7Pl0E();
    }

    @Override // androidx.compose.foundation.lazy.layout.PGzD6265
    public int qLLw0g() {
        return this.rJCQt16;
    }

    public final int rJCQt16() {
        return this.mTWLV;
    }

    @Override // androidx.compose.foundation.lazy.layout.PGzD6265
    public int rjljd6i() {
        return this.yxejkub;
    }

    public boolean rtsRj() {
        return this.eImdmIyv;
    }

    @Override // androidx.compose.foundation.lazy.layout.PGzD6265
    public long uTIfLNK0(int i10) {
        return oZ7qYn();
    }

    @Override // androidx.compose.foundation.lazy.layout.PGzD6265
    public int uYRSwDm() {
        return this.uYRSwDm;
    }

    public final void yxejkub(int i10) {
        if (rtsRj()) {
            return;
        }
        long jOZ7qYn = oZ7qYn();
        int iZPJpxWz = osx7Pl0E() ? fxz8mb.SFMiYa.zPJpxWz(jOZ7qYn) : fxz8mb.SFMiYa.zPJpxWz(jOZ7qYn) + i10;
        boolean zOsx7Pl0E = osx7Pl0E();
        int iQLLw0g = fxz8mb.SFMiYa.qLLw0g(jOZ7qYn);
        if (zOsx7Pl0E) {
            iQLLw0g += i10;
        }
        this.bsO5Vo = fxz8mb.U080F.eszJ2B0a(iZPJpxWz, iQLLw0g);
        int iELbhX59K = eLbhX59K();
        for (int i11 = 0; i11 < iELbhX59K; i11++) {
            androidx.compose.foundation.lazy.layout.VI3TfJlk vI3TfJlkIvfTYNl = this.q1ORKN.ivfTYNl(getKey(), i11);
            if (vI3TfJlkIvfTYNl != null) {
                long jRtsRj = vI3TfJlkIvfTYNl.rtsRj();
                int iZPJpxWz2 = osx7Pl0E() ? fxz8mb.SFMiYa.zPJpxWz(jRtsRj) : Integer.valueOf(fxz8mb.SFMiYa.zPJpxWz(jRtsRj) + i10).intValue();
                boolean zOsx7Pl0E2 = osx7Pl0E();
                int iQLLw0g2 = fxz8mb.SFMiYa.qLLw0g(jRtsRj);
                if (zOsx7Pl0E2) {
                    iQLLw0g2 += i10;
                }
                vI3TfJlkIvfTYNl.d3penA(fxz8mb.U080F.eszJ2B0a(iZPJpxWz2, iQLLw0g2));
            }
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.PGzD6265
    public long zDWsfFRp() {
        return this.uTIfLNK0;
    }

    @Override // androidx.compose.foundation.lazy.grid.Lx1jI
    public int zPJpxWz() {
        return this.sMxPLer;
    }

    public Jg4Z0Io9(int i10, Object obj, boolean z10, int i11, int i12, boolean z11, fxz8mb.AXWzg4r aXWzg4r, int i13, int i14, List list, long j10, Object obj2, LazyLayoutItemAnimator lazyLayoutItemAnimator, long j11, int i15, int i16) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = obj;
        this.eLbhX59K = z10;
        this.zDWsfFRp = i11;
        this.ivfTYNl = z11;
        this.osx7Pl0E = aXWzg4r;
        this.dUI84 = i13;
        this.oZ7qYn = i14;
        this.rjljd6i = list;
        this.zPJpxWz = j10;
        this.qLLw0g = obj2;
        this.q1ORKN = lazyLayoutItemAnimator;
        this.uTIfLNK0 = j11;
        this.uYRSwDm = i15;
        this.yxejkub = i16;
        this.jAM6dcNA = Integer.MIN_VALUE;
        int size = list.size();
        int iMax = 0;
        for (int i17 = 0; i17 < size; i17++) {
            CuakH3s9 cuakH3s9 = (CuakH3s9) list.get(i17);
            iMax = Math.max(iMax, osx7Pl0E() ? cuakH3s9.sxIF4R1() : cuakH3s9.yeAakhkZ());
        }
        this.mTWLV = iMax;
        this.rJCQt16 = RangesKt.coerceAtLeast(i12 + iMax, 0);
        this.n84TFkA9 = osx7Pl0E() ? fxz8mb.O5Z56VT6.eszJ2B0a(this.zDWsfFRp, iMax) : fxz8mb.O5Z56VT6.eszJ2B0a(iMax, this.zDWsfFRp);
        this.bsO5Vo = fxz8mb.SFMiYa.aXYSYCVY.eszJ2B0a();
        this.sMxPLer = -1;
        this.c1pvtY = -1;
    }
}
