package androidx.compose.ui;

import fxz8mb.AXWzg4r;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class N1vNRFSd implements RFQ3AA8 {
    public final float aXYSYCVY;
    public final float eLbhX59K;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements RFQ3AA8.InterfaceC0503RFQ3AA8 {
        public final float eszJ2B0a;

        public AAnYcst(float f10) {
            this.eszJ2B0a = f10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AAnYcst) && Float.compare(this.eszJ2B0a, ((AAnYcst) obj).eszJ2B0a) == 0;
        }

        @Override // androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8
        public int eszJ2B0a(int i10, int i11) {
            return Math.round(((i11 - i10) / 2.0f) * (1 + this.eszJ2B0a));
        }

        public int hashCode() {
            return Float.hashCode(this.eszJ2B0a);
        }

        public String toString() {
            return "Vertical(bias=" + this.eszJ2B0a + ')';
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements RFQ3AA8.AAnYcst {
        public final float eszJ2B0a;

        public MY3jR(float f10) {
            this.eszJ2B0a = f10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MY3jR) && Float.compare(this.eszJ2B0a, ((MY3jR) obj).eszJ2B0a) == 0;
        }

        @Override // androidx.compose.ui.RFQ3AA8.AAnYcst
        public int eszJ2B0a(int i10, int i11, AXWzg4r aXWzg4r) {
            return Math.round(((i11 - i10) / 2.0f) * (1 + (aXWzg4r == AXWzg4r.Ltr ? this.eszJ2B0a : (-1) * this.eszJ2B0a)));
        }

        public int hashCode() {
            return Float.hashCode(this.eszJ2B0a);
        }

        public String toString() {
            return "Horizontal(bias=" + this.eszJ2B0a + ')';
        }
    }

    public N1vNRFSd(float f10, float f11) {
        this.aXYSYCVY = f10;
        this.eLbhX59K = f11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N1vNRFSd)) {
            return false;
        }
        N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
        return Float.compare(this.aXYSYCVY, n1vNRFSd.aXYSYCVY) == 0 && Float.compare(this.eLbhX59K, n1vNRFSd.eLbhX59K) == 0;
    }

    @Override // androidx.compose.ui.RFQ3AA8
    public long eszJ2B0a(long j10, long j11, AXWzg4r aXWzg4r) {
        float fDUI84 = (fxz8mb.NUIvmoc.dUI84(j11) - fxz8mb.NUIvmoc.dUI84(j10)) / 2.0f;
        float fOsx7Pl0E = (fxz8mb.NUIvmoc.osx7Pl0E(j11) - fxz8mb.NUIvmoc.osx7Pl0E(j10)) / 2.0f;
        float f10 = 1;
        return fxz8mb.U080F.eszJ2B0a(Math.round(fDUI84 * ((aXWzg4r == AXWzg4r.Ltr ? this.aXYSYCVY : (-1) * this.aXYSYCVY) + f10)), Math.round(fOsx7Pl0E * (f10 + this.eLbhX59K)));
    }

    public int hashCode() {
        return (Float.hashCode(this.aXYSYCVY) * 31) + Float.hashCode(this.eLbhX59K);
    }

    public String toString() {
        return "BiasAlignment(horizontalBias=" + this.aXYSYCVY + ", verticalBias=" + this.eLbhX59K + ')';
    }
}
