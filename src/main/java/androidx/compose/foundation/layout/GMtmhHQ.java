package androidx.compose.foundation.layout;

import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class GMtmhHQ {
    public final int aXYSYCVY;
    public androidx.compose.ui.layout.CuakH3s9 dUI84;
    public final int eLbhX59K;
    public final ItX6BnZf.MY3jR eszJ2B0a;
    public int ivfTYNl;
    public androidx.compose.ui.layout.QChIE25g oZ7qYn;
    public androidx.compose.ui.layout.QChIE25g osx7Pl0E;
    public Function2 q1ORKN;
    public androidx.collection.Bv3FS qLLw0g;
    public androidx.compose.ui.layout.CuakH3s9 rjljd6i;
    public int zDWsfFRp = -1;
    public androidx.collection.Bv3FS zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ EY5bX $measurePolicy;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(EY5bX eY5bX) {
            super(1);
            this.$measurePolicy = eY5bX;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.layout.CuakH3s9) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.layout.CuakH3s9 cuakH3s9) {
            int iOsx7Pl0E;
            int iELbhX59K;
            if (cuakH3s9 != null) {
                EY5bX eY5bX = this.$measurePolicy;
                iOsx7Pl0E = eY5bX.osx7Pl0E(cuakH3s9);
                iELbhX59K = eY5bX.eLbhX59K(cuakH3s9);
            } else {
                iOsx7Pl0E = 0;
                iELbhX59K = 0;
            }
            GMtmhHQ.this.zPJpxWz = androidx.collection.Bv3FS.eszJ2B0a(androidx.collection.Bv3FS.aXYSYCVY(iOsx7Pl0E, iELbhX59K));
            GMtmhHQ.this.dUI84 = cuakH3s9;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[ItX6BnZf.MY3jR.values().length];
            try {
                iArr[ItX6BnZf.MY3jR.Visible.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ItX6BnZf.MY3jR.Clip.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ItX6BnZf.MY3jR.ExpandIndicator.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ItX6BnZf.MY3jR.ExpandOrCollapseIndicator.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function1 {
        final /* synthetic */ EY5bX $measurePolicy;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(EY5bX eY5bX) {
            super(1);
            this.$measurePolicy = eY5bX;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.layout.CuakH3s9) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.layout.CuakH3s9 cuakH3s9) {
            int iOsx7Pl0E;
            int iELbhX59K;
            if (cuakH3s9 != null) {
                EY5bX eY5bX = this.$measurePolicy;
                iOsx7Pl0E = eY5bX.osx7Pl0E(cuakH3s9);
                iELbhX59K = eY5bX.eLbhX59K(cuakH3s9);
            } else {
                iOsx7Pl0E = 0;
                iELbhX59K = 0;
            }
            GMtmhHQ.this.qLLw0g = androidx.collection.Bv3FS.eszJ2B0a(androidx.collection.Bv3FS.aXYSYCVY(iOsx7Pl0E, iELbhX59K));
            GMtmhHQ.this.rjljd6i = cuakH3s9;
        }
    }

    public GMtmhHQ(ItX6BnZf.MY3jR mY3jR, int i10, int i11) {
        this.eszJ2B0a = mY3jR;
        this.aXYSYCVY = i10;
        this.eLbhX59K = i11;
    }

    public final int dUI84() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GMtmhHQ)) {
            return false;
        }
        GMtmhHQ gMtmhHQ = (GMtmhHQ) obj;
        return this.eszJ2B0a == gMtmhHQ.eszJ2B0a && this.aXYSYCVY == gMtmhHQ.aXYSYCVY && this.eLbhX59K == gMtmhHQ.eLbhX59K;
    }

    public int hashCode() {
        return (((this.eszJ2B0a.hashCode() * 31) + Integer.hashCode(this.aXYSYCVY)) * 31) + Integer.hashCode(this.eLbhX59K);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0043 A[PHI: r12 r13
  0x0043: PHI (r12v10 androidx.compose.ui.layout.QChIE25g) = (r12v4 androidx.compose.ui.layout.QChIE25g), (r12v14 androidx.compose.ui.layout.QChIE25g) binds: [B:35:0x006d, B:20:0x003c] A[DONT_GENERATE, DONT_INLINE]
  0x0043: PHI (r13v3 androidx.collection.Bv3FS) = (r13v1 androidx.collection.Bv3FS), (r13v6 androidx.collection.Bv3FS) binds: [B:35:0x006d, B:20:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    public final IMpOqqn.MY3jR ivfTYNl(boolean z10, int i10, int i11) {
        androidx.compose.ui.layout.QChIE25g qChIE25g;
        androidx.collection.Bv3FS bv3FS;
        androidx.compose.ui.layout.CuakH3s9 cuakH3s9;
        androidx.compose.ui.layout.QChIE25g qChIE25g2;
        androidx.compose.ui.layout.CuakH3s9 cuakH3s10;
        int i12 = MY3jR.eszJ2B0a[this.eszJ2B0a.ordinal()];
        if (i12 == 1 || i12 == 2) {
            return null;
        }
        if (i12 != 3 && i12 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        if (z10) {
            Function2 function2 = this.q1ORKN;
            if (function2 == null || (qChIE25g = (androidx.compose.ui.layout.QChIE25g) function2.invoke(Boolean.TRUE, Integer.valueOf(oZ7qYn()))) == null) {
                qChIE25g = this.osx7Pl0E;
            }
            bv3FS = this.zPJpxWz;
            if (this.q1ORKN == null) {
                cuakH3s9 = this.dUI84;
                qChIE25g2 = qChIE25g;
                cuakH3s10 = cuakH3s9;
            } else {
                qChIE25g2 = qChIE25g;
                cuakH3s10 = null;
            }
        } else {
            if (i10 < this.aXYSYCVY - 1 || i11 < this.eLbhX59K) {
                qChIE25g = null;
            } else {
                Function2 function3 = this.q1ORKN;
                if (function3 == null || (qChIE25g = (androidx.compose.ui.layout.QChIE25g) function3.invoke(Boolean.FALSE, Integer.valueOf(oZ7qYn()))) == null) {
                    qChIE25g = this.oZ7qYn;
                }
            }
            bv3FS = this.qLLw0g;
            if (this.q1ORKN == null) {
                cuakH3s9 = this.rjljd6i;
                qChIE25g2 = qChIE25g;
                cuakH3s10 = cuakH3s9;
            } else {
                qChIE25g2 = qChIE25g;
                cuakH3s10 = null;
            }
        }
        if (qChIE25g2 == null) {
            return null;
        }
        Intrinsics.checkNotNull(bv3FS);
        return new IMpOqqn.MY3jR(qChIE25g2, cuakH3s10, bv3FS.rjljd6i(), false, 8, null);
    }

    public final int oZ7qYn() {
        int i10 = this.zDWsfFRp;
        if (i10 != -1) {
            return i10;
        }
        throw new IllegalStateException("Accessing noOfItemsShown before it is set. Are you calling this in the Composition phase, rather than in the draw phase? Consider our samples on how to use it during the draw phase or consider using ContextualFlowRow/ContextualFlowColumn which initializes this method in the composition phase.");
    }

    public final androidx.collection.Bv3FS osx7Pl0E(boolean z10, int i10, int i11) {
        int i12 = MY3jR.eszJ2B0a[this.eszJ2B0a.ordinal()];
        if (i12 != 1 && i12 != 2) {
            if (i12 != 3) {
                if (i12 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                if (z10) {
                    return this.zPJpxWz;
                }
                if (i10 + 1 < this.aXYSYCVY || i11 < this.eLbhX59K) {
                    return null;
                }
                return this.qLLw0g;
            }
            if (z10) {
                return this.zPJpxWz;
            }
        }
        return null;
    }

    public final void q1ORKN(EY5bX eY5bX, androidx.compose.ui.layout.QChIE25g qChIE25g, androidx.compose.ui.layout.QChIE25g qChIE25g2, long j10) {
        ZTkvew3 zTkvew3 = eY5bX.zDWsfFRp() ? ZTkvew3.Horizontal : ZTkvew3.Vertical;
        long jOsx7Pl0E = B7egvu.osx7Pl0E(B7egvu.ivfTYNl(B7egvu.eLbhX59K(j10, zTkvew3), 0, 0, 0, 0, 10, null), zTkvew3);
        if (qChIE25g != null) {
            AliKj1I.qLLw0g(qChIE25g, eY5bX, jOsx7Pl0E, new AAnYcst(eY5bX));
            this.osx7Pl0E = qChIE25g;
        }
        if (qChIE25g2 != null) {
            AliKj1I.qLLw0g(qChIE25g2, eY5bX, jOsx7Pl0E, new RFQ3AA8(eY5bX));
            this.oZ7qYn = qChIE25g2;
        }
    }

    public final void qLLw0g(int i10) {
        this.zDWsfFRp = i10;
    }

    public final ItX6BnZf.MY3jR rjljd6i() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return "FlowLayoutOverflowState(type=" + this.eszJ2B0a + ", minLinesToShowCollapse=" + this.aXYSYCVY + ", minCrossAxisSizeToShowCollapse=" + this.eLbhX59K + ')';
    }

    public final void uTIfLNK0(androidx.compose.ui.layout.Gyx10a gyx10a, androidx.compose.ui.layout.Gyx10a gyx10a2, boolean z10, long j10) {
        long jELbhX59K = B7egvu.eLbhX59K(j10, z10 ? ZTkvew3.Horizontal : ZTkvew3.Vertical);
        if (gyx10a != null) {
            int iRjljd6i = AliKj1I.rjljd6i(gyx10a, z10, fxz8mb.AAnYcst.qLLw0g(jELbhX59K));
            this.zPJpxWz = androidx.collection.Bv3FS.eszJ2B0a(androidx.collection.Bv3FS.aXYSYCVY(iRjljd6i, AliKj1I.osx7Pl0E(gyx10a, z10, iRjljd6i)));
            this.osx7Pl0E = gyx10a instanceof androidx.compose.ui.layout.QChIE25g ? (androidx.compose.ui.layout.QChIE25g) gyx10a : null;
            this.dUI84 = null;
        }
        if (gyx10a2 != null) {
            int iRjljd6i2 = AliKj1I.rjljd6i(gyx10a2, z10, fxz8mb.AAnYcst.qLLw0g(jELbhX59K));
            this.qLLw0g = androidx.collection.Bv3FS.eszJ2B0a(androidx.collection.Bv3FS.aXYSYCVY(iRjljd6i2, AliKj1I.osx7Pl0E(gyx10a2, z10, iRjljd6i2)));
            this.oZ7qYn = gyx10a2 instanceof androidx.compose.ui.layout.QChIE25g ? (androidx.compose.ui.layout.QChIE25g) gyx10a2 : null;
            this.rjljd6i = null;
        }
    }

    public final void zPJpxWz(int i10) {
        this.ivfTYNl = i10;
    }
}
