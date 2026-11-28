package androidx.compose.foundation.pager;

import androidx.compose.ui.layout.CuakH3s9;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class N1vNRFSd implements XbU7b {
    public final int aXYSYCVY;
    public final androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 dUI84;
    public final List eLbhX59K;
    public final int eszJ2B0a;
    public final Object ivfTYNl;
    public final fxz8mb.AXWzg4r oZ7qYn;
    public final androidx.compose.ui.RFQ3AA8.AAnYcst osx7Pl0E;
    public final int[] q1ORKN;
    public final int qLLw0g;
    public final boolean rjljd6i;
    public int uTIfLNK0;
    public int uYRSwDm;
    public final long zDWsfFRp;
    public final boolean zPJpxWz;

    public /* synthetic */ N1vNRFSd(int i10, int i11, List list, long j10, Object obj, androidx.compose.foundation.gestures.AliKj1I aliKj1I, androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcst, androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8, fxz8mb.AXWzg4r aXWzg4r, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11, list, j10, obj, aliKj1I, aAnYcst, interfaceC0503RFQ3AA8, aXWzg4r, z10);
    }

    public final void aXYSYCVY(int i10) {
        this.uTIfLNK0 = eszJ2B0a() + i10;
        int length = this.q1ORKN.length;
        for (int i11 = 0; i11 < length; i11++) {
            boolean z10 = this.zPJpxWz;
            if ((z10 && i11 % 2 == 1) || (!z10 && i11 % 2 == 0)) {
                int[] iArr = this.q1ORKN;
                iArr[i11] = iArr[i11] + i10;
            }
        }
    }

    public final int dUI84() {
        return this.aXYSYCVY;
    }

    public final int eLbhX59K() {
        return this.qLLw0g;
    }

    @Override // androidx.compose.foundation.pager.XbU7b
    public int eszJ2B0a() {
        return this.uTIfLNK0;
    }

    @Override // androidx.compose.foundation.pager.XbU7b
    public int getIndex() {
        return this.eszJ2B0a;
    }

    public final int ivfTYNl(CuakH3s9 cuakH3s9) {
        return this.zPJpxWz ? cuakH3s9.sxIF4R1() : cuakH3s9.yeAakhkZ();
    }

    public final void oZ7qYn(CuakH3s9.MY3jR mY3jR) {
        CuakH3s9.MY3jR mY3jR2;
        int iZPJpxWz;
        int iQLLw0g;
        if (this.uYRSwDm == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("position() should be called first");
        }
        int size = this.eLbhX59K.size();
        int i10 = 0;
        while (i10 < size) {
            CuakH3s9 cuakH3s9 = (CuakH3s9) this.eLbhX59K.get(i10);
            long jOsx7Pl0E = osx7Pl0E(i10);
            if (this.rjljd6i) {
                if (this.zPJpxWz) {
                    iZPJpxWz = fxz8mb.SFMiYa.zPJpxWz(jOsx7Pl0E);
                } else {
                    iZPJpxWz = (this.uYRSwDm - fxz8mb.SFMiYa.zPJpxWz(jOsx7Pl0E)) - ivfTYNl(cuakH3s9);
                }
                if (this.zPJpxWz) {
                    iQLLw0g = (this.uYRSwDm - fxz8mb.SFMiYa.qLLw0g(jOsx7Pl0E)) - ivfTYNl(cuakH3s9);
                } else {
                    iQLLw0g = fxz8mb.SFMiYa.qLLw0g(jOsx7Pl0E);
                }
                jOsx7Pl0E = fxz8mb.U080F.eszJ2B0a(iZPJpxWz, iQLLw0g);
            }
            long jUYRSwDm = fxz8mb.SFMiYa.uYRSwDm(jOsx7Pl0E, this.zDWsfFRp);
            if (this.zPJpxWz) {
                mY3jR2 = mY3jR;
                CuakH3s9.MY3jR.mK94T(mY3jR2, cuakH3s9, jUYRSwDm, 0.0f, null, 6, null);
            } else {
                mY3jR2 = mY3jR;
                CuakH3s9.MY3jR.oyaOvpOs(mY3jR2, cuakH3s9, jUYRSwDm, 0.0f, null, 6, null);
            }
            i10++;
            mY3jR = mY3jR2;
        }
    }

    public final long osx7Pl0E(int i10) {
        int[] iArr = this.q1ORKN;
        int i11 = i10 * 2;
        return fxz8mb.U080F.eszJ2B0a(iArr[i11], iArr[i11 + 1]);
    }

    public final void rjljd6i(int i10, int i11, int i12) {
        int iYeAakhkZ;
        this.uTIfLNK0 = i10;
        this.uYRSwDm = this.zPJpxWz ? i12 : i11;
        List list = this.eLbhX59K;
        int size = list.size();
        for (int i13 = 0; i13 < size; i13++) {
            CuakH3s9 cuakH3s9 = (CuakH3s9) list.get(i13);
            int i14 = i13 * 2;
            if (this.zPJpxWz) {
                int[] iArr = this.q1ORKN;
                androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcst = this.osx7Pl0E;
                if (aAnYcst == null) {
                    throw new IllegalArgumentException("null horizontalAlignment");
                }
                iArr[i14] = aAnYcst.eszJ2B0a(cuakH3s9.yeAakhkZ(), i11, this.oZ7qYn);
                this.q1ORKN[i14 + 1] = i10;
                iYeAakhkZ = cuakH3s9.sxIF4R1();
            } else {
                int[] iArr2 = this.q1ORKN;
                iArr2[i14] = i10;
                int i15 = i14 + 1;
                androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8 = this.dUI84;
                if (interfaceC0503RFQ3AA8 == null) {
                    throw new IllegalArgumentException("null verticalAlignment");
                }
                iArr2[i15] = interfaceC0503RFQ3AA8.eszJ2B0a(cuakH3s9.sxIF4R1(), i12);
                iYeAakhkZ = cuakH3s9.yeAakhkZ();
            }
            i10 += iYeAakhkZ;
        }
    }

    public Object zDWsfFRp() {
        return this.ivfTYNl;
    }

    public N1vNRFSd(int i10, int i11, List list, long j10, Object obj, androidx.compose.foundation.gestures.AliKj1I aliKj1I, androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcst, androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8, fxz8mb.AXWzg4r aXWzg4r, boolean z10) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
        this.eLbhX59K = list;
        this.zDWsfFRp = j10;
        this.ivfTYNl = obj;
        this.osx7Pl0E = aAnYcst;
        this.dUI84 = interfaceC0503RFQ3AA8;
        this.oZ7qYn = aXWzg4r;
        this.rjljd6i = z10;
        this.zPJpxWz = aliKj1I == androidx.compose.foundation.gestures.AliKj1I.Vertical;
        int size = list.size();
        int iMax = 0;
        for (int i12 = 0; i12 < size; i12++) {
            CuakH3s9 cuakH3s9 = (CuakH3s9) list.get(i12);
            iMax = Math.max(iMax, !this.zPJpxWz ? cuakH3s9.sxIF4R1() : cuakH3s9.yeAakhkZ());
        }
        this.qLLw0g = iMax;
        this.q1ORKN = new int[this.eLbhX59K.size() * 2];
        this.uYRSwDm = Integer.MIN_VALUE;
    }
}
