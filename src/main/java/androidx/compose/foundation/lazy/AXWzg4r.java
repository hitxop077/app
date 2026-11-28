package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import androidx.compose.ui.layout.CuakH3s9;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AXWzg4r implements Bv3FS, androidx.compose.foundation.lazy.layout.PGzD6265 {
    public final List aXYSYCVY;
    public boolean bsO5Vo;
    public int c1pvtY;
    public final boolean dUI84;
    public int eImdmIyv;
    public final boolean eLbhX59K;
    public final int eszJ2B0a;
    public final androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 ivfTYNl;
    public final int jAM6dcNA;
    public final int[] mK94T;
    public int mTWLV;
    public final int n84TFkA9;
    public final int oZ7qYn;
    public final fxz8mb.AXWzg4r osx7Pl0E;
    public final int oyaOvpOs;
    public final Object q1ORKN;
    public final long qLLw0g;
    public final int rJCQt16;
    public final int rjljd6i;
    public final int rtsRj;
    public int sMxPLer;
    public final Object uTIfLNK0;
    public final LazyLayoutItemAnimator uYRSwDm;
    public final long yxejkub;
    public final androidx.compose.ui.RFQ3AA8.AAnYcst zDWsfFRp;
    public final int zPJpxWz;

    public /* synthetic */ AXWzg4r(int i10, List list, boolean z10, androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcst, androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8, fxz8mb.AXWzg4r aXWzg4r, boolean z11, int i11, int i12, int i13, long j10, Object obj, Object obj2, LazyLayoutItemAnimator lazyLayoutItemAnimator, long j11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, list, z10, aAnYcst, interfaceC0503RFQ3AA8, aXWzg4r, z11, i11, i12, i13, j10, obj, obj2, lazyLayoutItemAnimator, j11);
    }

    @Override // androidx.compose.foundation.lazy.Bv3FS
    public int aXYSYCVY() {
        return this.rJCQt16;
    }

    @Override // androidx.compose.foundation.lazy.layout.PGzD6265
    public void dUI84(int i10, int i11, int i12, int i13) {
        rtsRj(i10, i12, i13);
    }

    @Override // androidx.compose.foundation.lazy.layout.PGzD6265
    public int eLbhX59K() {
        return this.aXYSYCVY.size();
    }

    @Override // androidx.compose.foundation.lazy.Bv3FS
    public int eszJ2B0a() {
        return this.mTWLV;
    }

    @Override // androidx.compose.foundation.lazy.Bv3FS, androidx.compose.foundation.lazy.layout.PGzD6265
    public int getIndex() {
        return this.eszJ2B0a;
    }

    @Override // androidx.compose.foundation.lazy.layout.PGzD6265
    public Object getKey() {
        return this.q1ORKN;
    }

    @Override // androidx.compose.foundation.lazy.layout.PGzD6265
    public void ivfTYNl(boolean z10) {
        this.bsO5Vo = z10;
    }

    public final void jAM6dcNA(CuakH3s9.MY3jR mY3jR, boolean z10) {
        androidx.compose.ui.graphics.layer.RFQ3AA8 rfq3aa8MTWLV;
        CuakH3s9.MY3jR mY3jR2;
        int iZPJpxWz;
        int iQLLw0g;
        if (this.sMxPLer == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("position() should be called first");
        }
        int iELbhX59K = eLbhX59K();
        int i10 = 0;
        while (i10 < iELbhX59K) {
            CuakH3s9 cuakH3s9 = (CuakH3s9) this.aXYSYCVY.get(i10);
            int iMTWLV = this.c1pvtY - mTWLV(cuakH3s9);
            int i11 = this.eImdmIyv;
            long jUTIfLNK0 = uTIfLNK0(i10);
            androidx.compose.foundation.lazy.layout.VI3TfJlk vI3TfJlkIvfTYNl = this.uYRSwDm.ivfTYNl(getKey(), i10);
            if (vI3TfJlkIvfTYNl != null) {
                if (z10) {
                    vI3TfJlkIvfTYNl.fk0tr(jUTIfLNK0);
                } else {
                    if (!fxz8mb.SFMiYa.rjljd6i(vI3TfJlkIvfTYNl.rJCQt16(), androidx.compose.foundation.lazy.layout.VI3TfJlk.rtsRj.eszJ2B0a())) {
                        jUTIfLNK0 = vI3TfJlkIvfTYNl.rJCQt16();
                    }
                    long jUYRSwDm = fxz8mb.SFMiYa.uYRSwDm(jUTIfLNK0, vI3TfJlkIvfTYNl.jAM6dcNA());
                    if ((yxejkub(jUTIfLNK0) <= iMTWLV && yxejkub(jUYRSwDm) <= iMTWLV) || (yxejkub(jUTIfLNK0) >= i11 && yxejkub(jUYRSwDm) >= i11)) {
                        vI3TfJlkIvfTYNl.uYRSwDm();
                    }
                    jUTIfLNK0 = jUYRSwDm;
                }
                rfq3aa8MTWLV = vI3TfJlkIvfTYNl.mTWLV();
            } else {
                rfq3aa8MTWLV = null;
            }
            if (this.dUI84) {
                if (osx7Pl0E()) {
                    iZPJpxWz = fxz8mb.SFMiYa.zPJpxWz(jUTIfLNK0);
                } else {
                    iZPJpxWz = (this.sMxPLer - fxz8mb.SFMiYa.zPJpxWz(jUTIfLNK0)) - mTWLV(cuakH3s9);
                }
                if (osx7Pl0E()) {
                    iQLLw0g = (this.sMxPLer - fxz8mb.SFMiYa.qLLw0g(jUTIfLNK0)) - mTWLV(cuakH3s9);
                } else {
                    iQLLw0g = fxz8mb.SFMiYa.qLLw0g(jUTIfLNK0);
                }
                jUTIfLNK0 = fxz8mb.U080F.eszJ2B0a(iZPJpxWz, iQLLw0g);
            }
            long jUYRSwDm2 = fxz8mb.SFMiYa.uYRSwDm(jUTIfLNK0, this.qLLw0g);
            if (!z10 && vI3TfJlkIvfTYNl != null) {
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

    public final int mTWLV(CuakH3s9 cuakH3s9) {
        return osx7Pl0E() ? cuakH3s9.sxIF4R1() : cuakH3s9.yeAakhkZ();
    }

    public final void oZ7qYn(int i10, boolean z10) {
        if (rJCQt16()) {
            return;
        }
        this.mTWLV = eszJ2B0a() + i10;
        int length = this.mK94T.length;
        for (int i11 = 0; i11 < length; i11++) {
            if ((osx7Pl0E() && i11 % 2 == 1) || (!osx7Pl0E() && i11 % 2 == 0)) {
                int[] iArr = this.mK94T;
                iArr[i11] = iArr[i11] + i10;
            }
        }
        if (z10) {
            int iELbhX59K = eLbhX59K();
            for (int i12 = 0; i12 < iELbhX59K; i12++) {
                androidx.compose.foundation.lazy.layout.VI3TfJlk vI3TfJlkIvfTYNl = this.uYRSwDm.ivfTYNl(getKey(), i12);
                if (vI3TfJlkIvfTYNl != null) {
                    long jRtsRj = vI3TfJlkIvfTYNl.rtsRj();
                    int iZPJpxWz = osx7Pl0E() ? fxz8mb.SFMiYa.zPJpxWz(jRtsRj) : Integer.valueOf(fxz8mb.SFMiYa.zPJpxWz(jRtsRj) + i10).intValue();
                    boolean zOsx7Pl0E = osx7Pl0E();
                    int iQLLw0g = fxz8mb.SFMiYa.qLLw0g(jRtsRj);
                    if (zOsx7Pl0E) {
                        iQLLw0g += i10;
                    }
                    vI3TfJlkIvfTYNl.d3penA(fxz8mb.U080F.eszJ2B0a(iZPJpxWz, iQLLw0g));
                }
            }
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.PGzD6265
    public boolean osx7Pl0E() {
        return this.eLbhX59K;
    }

    public final void oyaOvpOs(int i10) {
        this.sMxPLer = i10;
        this.eImdmIyv = i10 + this.rjljd6i;
    }

    @Override // androidx.compose.foundation.lazy.layout.PGzD6265
    public Object q1ORKN(int i10) {
        return ((CuakH3s9) this.aXYSYCVY.get(i10)).osx7Pl0E();
    }

    @Override // androidx.compose.foundation.lazy.layout.PGzD6265
    public int qLLw0g() {
        return this.oyaOvpOs;
    }

    public boolean rJCQt16() {
        return this.bsO5Vo;
    }

    @Override // androidx.compose.foundation.lazy.layout.PGzD6265
    public int rjljd6i() {
        return this.rtsRj;
    }

    public final void rtsRj(int i10, int i11, int i12) {
        int iYeAakhkZ;
        this.mTWLV = i10;
        this.sMxPLer = osx7Pl0E() ? i12 : i11;
        List list = this.aXYSYCVY;
        int size = list.size();
        for (int i13 = 0; i13 < size; i13++) {
            CuakH3s9 cuakH3s9 = (CuakH3s9) list.get(i13);
            int i14 = i13 * 2;
            if (osx7Pl0E()) {
                int[] iArr = this.mK94T;
                androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcst = this.zDWsfFRp;
                if (aAnYcst == null) {
                    throw new IllegalArgumentException("null horizontalAlignment when isVertical == true");
                }
                iArr[i14] = aAnYcst.eszJ2B0a(cuakH3s9.yeAakhkZ(), i11, this.osx7Pl0E);
                this.mK94T[i14 + 1] = i10;
                iYeAakhkZ = cuakH3s9.sxIF4R1();
            } else {
                int[] iArr2 = this.mK94T;
                iArr2[i14] = i10;
                int i15 = i14 + 1;
                androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8 = this.ivfTYNl;
                if (interfaceC0503RFQ3AA8 == null) {
                    throw new IllegalArgumentException("null verticalAlignment when isVertical == false");
                }
                iArr2[i15] = interfaceC0503RFQ3AA8.eszJ2B0a(cuakH3s9.sxIF4R1(), i12);
                iYeAakhkZ = cuakH3s9.yeAakhkZ();
            }
            i10 += iYeAakhkZ;
        }
        this.c1pvtY = -this.oZ7qYn;
        this.eImdmIyv = this.sMxPLer + this.rjljd6i;
    }

    @Override // androidx.compose.foundation.lazy.layout.PGzD6265
    public long uTIfLNK0(int i10) {
        int[] iArr = this.mK94T;
        int i11 = i10 * 2;
        return fxz8mb.U080F.eszJ2B0a(iArr[i11], iArr[i11 + 1]);
    }

    @Override // androidx.compose.foundation.lazy.layout.PGzD6265
    public int uYRSwDm() {
        return this.jAM6dcNA;
    }

    public final int yxejkub(long j10) {
        return osx7Pl0E() ? fxz8mb.SFMiYa.qLLw0g(j10) : fxz8mb.SFMiYa.zPJpxWz(j10);
    }

    @Override // androidx.compose.foundation.lazy.layout.PGzD6265
    public long zDWsfFRp() {
        return this.yxejkub;
    }

    public final int zPJpxWz() {
        return this.n84TFkA9;
    }

    public AXWzg4r(int i10, List list, boolean z10, androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcst, androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8, fxz8mb.AXWzg4r aXWzg4r, boolean z11, int i11, int i12, int i13, long j10, Object obj, Object obj2, LazyLayoutItemAnimator lazyLayoutItemAnimator, long j11) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = list;
        this.eLbhX59K = z10;
        this.zDWsfFRp = aAnYcst;
        this.ivfTYNl = interfaceC0503RFQ3AA8;
        this.osx7Pl0E = aXWzg4r;
        this.dUI84 = z11;
        this.oZ7qYn = i11;
        this.rjljd6i = i12;
        this.zPJpxWz = i13;
        this.qLLw0g = j10;
        this.q1ORKN = obj;
        this.uTIfLNK0 = obj2;
        this.uYRSwDm = lazyLayoutItemAnimator;
        this.yxejkub = j11;
        this.rtsRj = 1;
        this.sMxPLer = Integer.MIN_VALUE;
        int size = list.size();
        int iSxIF4R1 = 0;
        int iMax = 0;
        for (int i14 = 0; i14 < size; i14++) {
            CuakH3s9 cuakH3s9 = (CuakH3s9) list.get(i14);
            iSxIF4R1 += osx7Pl0E() ? cuakH3s9.sxIF4R1() : cuakH3s9.yeAakhkZ();
            iMax = Math.max(iMax, !osx7Pl0E() ? cuakH3s9.sxIF4R1() : cuakH3s9.yeAakhkZ());
        }
        this.rJCQt16 = iSxIF4R1;
        this.oyaOvpOs = RangesKt.coerceAtLeast(aXYSYCVY() + this.zPJpxWz, 0);
        this.n84TFkA9 = iMax;
        this.mK94T = new int[this.aXYSYCVY.size() * 2];
    }
}
