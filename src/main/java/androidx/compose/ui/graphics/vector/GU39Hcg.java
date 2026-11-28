package androidx.compose.ui.graphics.vector;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class GU39Hcg {
    public final boolean aXYSYCVY;
    public final boolean eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends GU39Hcg {
        public static final AAnYcst eLbhX59K = new AAnYcst();

        /* JADX WARN: Illegal instructions before constructor call */
        public AAnYcst() {
            boolean z10 = false;
            super(z10, z10, 3, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS extends GU39Hcg {
        public final float eLbhX59K;

        /* JADX WARN: Illegal instructions before constructor call */
        public Bv3FS(float f10) {
            boolean z10 = false;
            super(z10, z10, 3, null);
            this.eLbhX59K = f10;
        }

        public final float eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Bv3FS) && Float.compare(this.eLbhX59K, ((Bv3FS) obj).eLbhX59K) == 0;
        }

        public int hashCode() {
            return Float.hashCode(this.eLbhX59K);
        }

        public String toString() {
            return "RelativeHorizontalTo(dx=" + this.eLbhX59K + ')';
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.graphics.vector.GU39Hcg$GU39Hcg, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0511GU39Hcg extends GU39Hcg {
        public final float eLbhX59K;
        public final float ivfTYNl;
        public final float osx7Pl0E;
        public final float zDWsfFRp;

        public C0511GU39Hcg(float f10, float f11, float f12, float f13) {
            super(true, false, 2, null);
            this.eLbhX59K = f10;
            this.zDWsfFRp = f11;
            this.ivfTYNl = f12;
            this.osx7Pl0E = f13;
        }

        public final float eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0511GU39Hcg)) {
                return false;
            }
            C0511GU39Hcg c0511GU39Hcg = (C0511GU39Hcg) obj;
            return Float.compare(this.eLbhX59K, c0511GU39Hcg.eLbhX59K) == 0 && Float.compare(this.zDWsfFRp, c0511GU39Hcg.zDWsfFRp) == 0 && Float.compare(this.ivfTYNl, c0511GU39Hcg.ivfTYNl) == 0 && Float.compare(this.osx7Pl0E, c0511GU39Hcg.osx7Pl0E) == 0;
        }

        public int hashCode() {
            return (((((Float.hashCode(this.eLbhX59K) * 31) + Float.hashCode(this.zDWsfFRp)) * 31) + Float.hashCode(this.ivfTYNl)) * 31) + Float.hashCode(this.osx7Pl0E);
        }

        public final float ivfTYNl() {
            return this.zDWsfFRp;
        }

        public final float osx7Pl0E() {
            return this.osx7Pl0E;
        }

        public String toString() {
            return "ReflectiveCurveTo(x1=" + this.eLbhX59K + ", y1=" + this.zDWsfFRp + ", x2=" + this.ivfTYNl + ", y2=" + this.osx7Pl0E + ')';
        }

        public final float zDWsfFRp() {
            return this.ivfTYNl;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Gyx10a extends GU39Hcg {
        public final float eLbhX59K;
        public final float zDWsfFRp;

        public Gyx10a(float f10, float f11) {
            super(false, true, true ? 1 : 0, null);
            this.eLbhX59K = f10;
            this.zDWsfFRp = f11;
        }

        public final float eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Gyx10a)) {
                return false;
            }
            Gyx10a gyx10a = (Gyx10a) obj;
            return Float.compare(this.eLbhX59K, gyx10a.eLbhX59K) == 0 && Float.compare(this.zDWsfFRp, gyx10a.zDWsfFRp) == 0;
        }

        public int hashCode() {
            return (Float.hashCode(this.eLbhX59K) * 31) + Float.hashCode(this.zDWsfFRp);
        }

        public String toString() {
            return "RelativeReflectiveQuadTo(dx=" + this.eLbhX59K + ", dy=" + this.zDWsfFRp + ')';
        }

        public final float zDWsfFRp() {
            return this.zDWsfFRp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends GU39Hcg {
        public final float eLbhX59K;
        public final float zDWsfFRp;

        public HicDZW(float f10, float f11) {
            super(false, true, true ? 1 : 0, null);
            this.eLbhX59K = f10;
            this.zDWsfFRp = f11;
        }

        public final float eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof HicDZW)) {
                return false;
            }
            HicDZW hicDZW = (HicDZW) obj;
            return Float.compare(this.eLbhX59K, hicDZW.eLbhX59K) == 0 && Float.compare(this.zDWsfFRp, hicDZW.zDWsfFRp) == 0;
        }

        public int hashCode() {
            return (Float.hashCode(this.eLbhX59K) * 31) + Float.hashCode(this.zDWsfFRp);
        }

        public String toString() {
            return "ReflectiveQuadTo(x=" + this.eLbhX59K + ", y=" + this.zDWsfFRp + ')';
        }

        public final float zDWsfFRp() {
            return this.zDWsfFRp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends GU39Hcg {
        public final boolean dUI84;
        public final float eLbhX59K;
        public final float ivfTYNl;
        public final float oZ7qYn;
        public final boolean osx7Pl0E;
        public final float rjljd6i;
        public final float zDWsfFRp;

        /* JADX WARN: Illegal instructions before constructor call */
        public JQAVH(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14) {
            boolean z12 = false;
            super(z12, z12, 3, null);
            this.eLbhX59K = f10;
            this.zDWsfFRp = f11;
            this.ivfTYNl = f12;
            this.osx7Pl0E = z10;
            this.dUI84 = z11;
            this.oZ7qYn = f13;
            this.rjljd6i = f14;
        }

        public final float dUI84() {
            return this.zDWsfFRp;
        }

        public final float eLbhX59K() {
            return this.oZ7qYn;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof JQAVH)) {
                return false;
            }
            JQAVH jqavh = (JQAVH) obj;
            return Float.compare(this.eLbhX59K, jqavh.eLbhX59K) == 0 && Float.compare(this.zDWsfFRp, jqavh.zDWsfFRp) == 0 && Float.compare(this.ivfTYNl, jqavh.ivfTYNl) == 0 && this.osx7Pl0E == jqavh.osx7Pl0E && this.dUI84 == jqavh.dUI84 && Float.compare(this.oZ7qYn, jqavh.oZ7qYn) == 0 && Float.compare(this.rjljd6i, jqavh.rjljd6i) == 0;
        }

        public int hashCode() {
            return (((((((((((Float.hashCode(this.eLbhX59K) * 31) + Float.hashCode(this.zDWsfFRp)) * 31) + Float.hashCode(this.ivfTYNl)) * 31) + Boolean.hashCode(this.osx7Pl0E)) * 31) + Boolean.hashCode(this.dUI84)) * 31) + Float.hashCode(this.oZ7qYn)) * 31) + Float.hashCode(this.rjljd6i);
        }

        public final float ivfTYNl() {
            return this.eLbhX59K;
        }

        public final boolean oZ7qYn() {
            return this.osx7Pl0E;
        }

        public final float osx7Pl0E() {
            return this.ivfTYNl;
        }

        public final boolean rjljd6i() {
            return this.dUI84;
        }

        public String toString() {
            return "RelativeArcTo(horizontalEllipseRadius=" + this.eLbhX59K + ", verticalEllipseRadius=" + this.zDWsfFRp + ", theta=" + this.ivfTYNl + ", isMoreThanHalf=" + this.osx7Pl0E + ", isPositiveArc=" + this.dUI84 + ", arcStartDx=" + this.oZ7qYn + ", arcStartDy=" + this.rjljd6i + ')';
        }

        public final float zDWsfFRp() {
            return this.rjljd6i;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends GU39Hcg {
        public final float eLbhX59K;

        /* JADX WARN: Illegal instructions before constructor call */
        public LNd998w(float f10) {
            boolean z10 = false;
            super(z10, z10, 3, null);
            this.eLbhX59K = f10;
        }

        public final float eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof LNd998w) && Float.compare(this.eLbhX59K, ((LNd998w) obj).eLbhX59K) == 0;
        }

        public int hashCode() {
            return Float.hashCode(this.eLbhX59K);
        }

        public String toString() {
            return "HorizontalTo(x=" + this.eLbhX59K + ')';
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends GU39Hcg {
        public final float dUI84;
        public final float eLbhX59K;
        public final float ivfTYNl;
        public final float oZ7qYn;
        public final float osx7Pl0E;
        public final float zDWsfFRp;

        public Lx1jI(float f10, float f11, float f12, float f13, float f14, float f15) {
            super(true, false, 2, null);
            this.eLbhX59K = f10;
            this.zDWsfFRp = f11;
            this.ivfTYNl = f12;
            this.osx7Pl0E = f13;
            this.dUI84 = f14;
            this.oZ7qYn = f15;
        }

        public final float dUI84() {
            return this.osx7Pl0E;
        }

        public final float eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Lx1jI)) {
                return false;
            }
            Lx1jI lx1jI = (Lx1jI) obj;
            return Float.compare(this.eLbhX59K, lx1jI.eLbhX59K) == 0 && Float.compare(this.zDWsfFRp, lx1jI.zDWsfFRp) == 0 && Float.compare(this.ivfTYNl, lx1jI.ivfTYNl) == 0 && Float.compare(this.osx7Pl0E, lx1jI.osx7Pl0E) == 0 && Float.compare(this.dUI84, lx1jI.dUI84) == 0 && Float.compare(this.oZ7qYn, lx1jI.oZ7qYn) == 0;
        }

        public int hashCode() {
            return (((((((((Float.hashCode(this.eLbhX59K) * 31) + Float.hashCode(this.zDWsfFRp)) * 31) + Float.hashCode(this.ivfTYNl)) * 31) + Float.hashCode(this.osx7Pl0E)) * 31) + Float.hashCode(this.dUI84)) * 31) + Float.hashCode(this.oZ7qYn);
        }

        public final float ivfTYNl() {
            return this.dUI84;
        }

        public final float oZ7qYn() {
            return this.oZ7qYn;
        }

        public final float osx7Pl0E() {
            return this.zDWsfFRp;
        }

        public String toString() {
            return "RelativeCurveTo(dx1=" + this.eLbhX59K + ", dy1=" + this.zDWsfFRp + ", dx2=" + this.ivfTYNl + ", dy2=" + this.osx7Pl0E + ", dx3=" + this.dUI84 + ", dy3=" + this.oZ7qYn + ')';
        }

        public final float zDWsfFRp() {
            return this.ivfTYNl;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends GU39Hcg {
        public final boolean dUI84;
        public final float eLbhX59K;
        public final float ivfTYNl;
        public final float oZ7qYn;
        public final boolean osx7Pl0E;
        public final float rjljd6i;
        public final float zDWsfFRp;

        /* JADX WARN: Illegal instructions before constructor call */
        public MY3jR(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14) {
            boolean z12 = false;
            super(z12, z12, 3, null);
            this.eLbhX59K = f10;
            this.zDWsfFRp = f11;
            this.ivfTYNl = f12;
            this.osx7Pl0E = z10;
            this.dUI84 = z11;
            this.oZ7qYn = f13;
            this.rjljd6i = f14;
        }

        public final float dUI84() {
            return this.zDWsfFRp;
        }

        public final float eLbhX59K() {
            return this.oZ7qYn;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Float.compare(this.eLbhX59K, mY3jR.eLbhX59K) == 0 && Float.compare(this.zDWsfFRp, mY3jR.zDWsfFRp) == 0 && Float.compare(this.ivfTYNl, mY3jR.ivfTYNl) == 0 && this.osx7Pl0E == mY3jR.osx7Pl0E && this.dUI84 == mY3jR.dUI84 && Float.compare(this.oZ7qYn, mY3jR.oZ7qYn) == 0 && Float.compare(this.rjljd6i, mY3jR.rjljd6i) == 0;
        }

        public int hashCode() {
            return (((((((((((Float.hashCode(this.eLbhX59K) * 31) + Float.hashCode(this.zDWsfFRp)) * 31) + Float.hashCode(this.ivfTYNl)) * 31) + Boolean.hashCode(this.osx7Pl0E)) * 31) + Boolean.hashCode(this.dUI84)) * 31) + Float.hashCode(this.oZ7qYn)) * 31) + Float.hashCode(this.rjljd6i);
        }

        public final float ivfTYNl() {
            return this.eLbhX59K;
        }

        public final boolean oZ7qYn() {
            return this.osx7Pl0E;
        }

        public final float osx7Pl0E() {
            return this.ivfTYNl;
        }

        public final boolean rjljd6i() {
            return this.dUI84;
        }

        public String toString() {
            return "ArcTo(horizontalEllipseRadius=" + this.eLbhX59K + ", verticalEllipseRadius=" + this.zDWsfFRp + ", theta=" + this.ivfTYNl + ", isMoreThanHalf=" + this.osx7Pl0E + ", isPositiveArc=" + this.dUI84 + ", arcStartX=" + this.oZ7qYn + ", arcStartY=" + this.rjljd6i + ')';
        }

        public final float zDWsfFRp() {
            return this.rjljd6i;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends GU39Hcg {
        public final float eLbhX59K;
        public final float zDWsfFRp;

        /* JADX WARN: Illegal instructions before constructor call */
        public N1vNRFSd(float f10, float f11) {
            boolean z10 = false;
            super(z10, z10, 3, null);
            this.eLbhX59K = f10;
            this.zDWsfFRp = f11;
        }

        public final float eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof N1vNRFSd)) {
                return false;
            }
            N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
            return Float.compare(this.eLbhX59K, n1vNRFSd.eLbhX59K) == 0 && Float.compare(this.zDWsfFRp, n1vNRFSd.zDWsfFRp) == 0;
        }

        public int hashCode() {
            return (Float.hashCode(this.eLbhX59K) * 31) + Float.hashCode(this.zDWsfFRp);
        }

        public String toString() {
            return "LineTo(x=" + this.eLbhX59K + ", y=" + this.zDWsfFRp + ')';
        }

        public final float zDWsfFRp() {
            return this.zDWsfFRp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class NUIvmoc extends GU39Hcg {
        public final float eLbhX59K;

        /* JADX WARN: Illegal instructions before constructor call */
        public NUIvmoc(float f10) {
            boolean z10 = false;
            super(z10, z10, 3, null);
            this.eLbhX59K = f10;
        }

        public final float eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof NUIvmoc) && Float.compare(this.eLbhX59K, ((NUIvmoc) obj).eLbhX59K) == 0;
        }

        public int hashCode() {
            return Float.hashCode(this.eLbhX59K);
        }

        public String toString() {
            return "RelativeVerticalTo(dy=" + this.eLbhX59K + ')';
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class O5Z56VT6 extends GU39Hcg {
        public final float eLbhX59K;

        /* JADX WARN: Illegal instructions before constructor call */
        public O5Z56VT6(float f10) {
            boolean z10 = false;
            super(z10, z10, 3, null);
            this.eLbhX59K = f10;
        }

        public final float eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof O5Z56VT6) && Float.compare(this.eLbhX59K, ((O5Z56VT6) obj).eLbhX59K) == 0;
        }

        public int hashCode() {
            return Float.hashCode(this.eLbhX59K);
        }

        public String toString() {
            return "VerticalTo(y=" + this.eLbhX59K + ')';
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends GU39Hcg {
        public final float dUI84;
        public final float eLbhX59K;
        public final float ivfTYNl;
        public final float oZ7qYn;
        public final float osx7Pl0E;
        public final float zDWsfFRp;

        public RFQ3AA8(float f10, float f11, float f12, float f13, float f14, float f15) {
            super(true, false, 2, null);
            this.eLbhX59K = f10;
            this.zDWsfFRp = f11;
            this.ivfTYNl = f12;
            this.osx7Pl0E = f13;
            this.dUI84 = f14;
            this.oZ7qYn = f15;
        }

        public final float dUI84() {
            return this.osx7Pl0E;
        }

        public final float eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RFQ3AA8)) {
                return false;
            }
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
            return Float.compare(this.eLbhX59K, rfq3aa8.eLbhX59K) == 0 && Float.compare(this.zDWsfFRp, rfq3aa8.zDWsfFRp) == 0 && Float.compare(this.ivfTYNl, rfq3aa8.ivfTYNl) == 0 && Float.compare(this.osx7Pl0E, rfq3aa8.osx7Pl0E) == 0 && Float.compare(this.dUI84, rfq3aa8.dUI84) == 0 && Float.compare(this.oZ7qYn, rfq3aa8.oZ7qYn) == 0;
        }

        public int hashCode() {
            return (((((((((Float.hashCode(this.eLbhX59K) * 31) + Float.hashCode(this.zDWsfFRp)) * 31) + Float.hashCode(this.ivfTYNl)) * 31) + Float.hashCode(this.osx7Pl0E)) * 31) + Float.hashCode(this.dUI84)) * 31) + Float.hashCode(this.oZ7qYn);
        }

        public final float ivfTYNl() {
            return this.dUI84;
        }

        public final float oZ7qYn() {
            return this.oZ7qYn;
        }

        public final float osx7Pl0E() {
            return this.zDWsfFRp;
        }

        public String toString() {
            return "CurveTo(x1=" + this.eLbhX59K + ", y1=" + this.zDWsfFRp + ", x2=" + this.ivfTYNl + ", y2=" + this.osx7Pl0E + ", x3=" + this.dUI84 + ", y3=" + this.oZ7qYn + ')';
        }

        public final float zDWsfFRp() {
            return this.ivfTYNl;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa extends GU39Hcg {
        public final float eLbhX59K;
        public final float zDWsfFRp;

        /* JADX WARN: Illegal instructions before constructor call */
        public SFMiYa(float f10, float f11) {
            boolean z10 = false;
            super(z10, z10, 3, null);
            this.eLbhX59K = f10;
            this.zDWsfFRp = f11;
        }

        public final float eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SFMiYa)) {
                return false;
            }
            SFMiYa sFMiYa = (SFMiYa) obj;
            return Float.compare(this.eLbhX59K, sFMiYa.eLbhX59K) == 0 && Float.compare(this.zDWsfFRp, sFMiYa.zDWsfFRp) == 0;
        }

        public int hashCode() {
            return (Float.hashCode(this.eLbhX59K) * 31) + Float.hashCode(this.zDWsfFRp);
        }

        public String toString() {
            return "RelativeMoveTo(dx=" + this.eLbhX59K + ", dy=" + this.zDWsfFRp + ')';
        }

        public final float zDWsfFRp() {
            return this.zDWsfFRp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class U080F extends GU39Hcg {
        public final float eLbhX59K;
        public final float ivfTYNl;
        public final float osx7Pl0E;
        public final float zDWsfFRp;

        public U080F(float f10, float f11, float f12, float f13) {
            super(false, true, true ? 1 : 0, null);
            this.eLbhX59K = f10;
            this.zDWsfFRp = f11;
            this.ivfTYNl = f12;
            this.osx7Pl0E = f13;
        }

        public final float eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof U080F)) {
                return false;
            }
            U080F u080f = (U080F) obj;
            return Float.compare(this.eLbhX59K, u080f.eLbhX59K) == 0 && Float.compare(this.zDWsfFRp, u080f.zDWsfFRp) == 0 && Float.compare(this.ivfTYNl, u080f.ivfTYNl) == 0 && Float.compare(this.osx7Pl0E, u080f.osx7Pl0E) == 0;
        }

        public int hashCode() {
            return (((((Float.hashCode(this.eLbhX59K) * 31) + Float.hashCode(this.zDWsfFRp)) * 31) + Float.hashCode(this.ivfTYNl)) * 31) + Float.hashCode(this.osx7Pl0E);
        }

        public final float ivfTYNl() {
            return this.zDWsfFRp;
        }

        public final float osx7Pl0E() {
            return this.osx7Pl0E;
        }

        public String toString() {
            return "RelativeQuadTo(dx1=" + this.eLbhX59K + ", dy1=" + this.zDWsfFRp + ", dx2=" + this.ivfTYNl + ", dy2=" + this.osx7Pl0E + ')';
        }

        public final float zDWsfFRp() {
            return this.ivfTYNl;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VI3TfJlk extends GU39Hcg {
        public final float eLbhX59K;
        public final float ivfTYNl;
        public final float osx7Pl0E;
        public final float zDWsfFRp;

        public VI3TfJlk(float f10, float f11, float f12, float f13) {
            super(true, false, 2, null);
            this.eLbhX59K = f10;
            this.zDWsfFRp = f11;
            this.ivfTYNl = f12;
            this.osx7Pl0E = f13;
        }

        public final float eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof VI3TfJlk)) {
                return false;
            }
            VI3TfJlk vI3TfJlk = (VI3TfJlk) obj;
            return Float.compare(this.eLbhX59K, vI3TfJlk.eLbhX59K) == 0 && Float.compare(this.zDWsfFRp, vI3TfJlk.zDWsfFRp) == 0 && Float.compare(this.ivfTYNl, vI3TfJlk.ivfTYNl) == 0 && Float.compare(this.osx7Pl0E, vI3TfJlk.osx7Pl0E) == 0;
        }

        public int hashCode() {
            return (((((Float.hashCode(this.eLbhX59K) * 31) + Float.hashCode(this.zDWsfFRp)) * 31) + Float.hashCode(this.ivfTYNl)) * 31) + Float.hashCode(this.osx7Pl0E);
        }

        public final float ivfTYNl() {
            return this.zDWsfFRp;
        }

        public final float osx7Pl0E() {
            return this.osx7Pl0E;
        }

        public String toString() {
            return "RelativeReflectiveCurveTo(dx1=" + this.eLbhX59K + ", dy1=" + this.zDWsfFRp + ", dx2=" + this.ivfTYNl + ", dy2=" + this.osx7Pl0E + ')';
        }

        public final float zDWsfFRp() {
            return this.ivfTYNl;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy extends GU39Hcg {
        public final float eLbhX59K;
        public final float zDWsfFRp;

        /* JADX WARN: Illegal instructions before constructor call */
        public VVpVRy(float f10, float f11) {
            boolean z10 = false;
            super(z10, z10, 3, null);
            this.eLbhX59K = f10;
            this.zDWsfFRp = f11;
        }

        public final float eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof VVpVRy)) {
                return false;
            }
            VVpVRy vVpVRy = (VVpVRy) obj;
            return Float.compare(this.eLbhX59K, vVpVRy.eLbhX59K) == 0 && Float.compare(this.zDWsfFRp, vVpVRy.zDWsfFRp) == 0;
        }

        public int hashCode() {
            return (Float.hashCode(this.eLbhX59K) * 31) + Float.hashCode(this.zDWsfFRp);
        }

        public String toString() {
            return "RelativeLineTo(dx=" + this.eLbhX59K + ", dy=" + this.zDWsfFRp + ')';
        }

        public final float zDWsfFRp() {
            return this.zDWsfFRp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends GU39Hcg {
        public final float eLbhX59K;
        public final float ivfTYNl;
        public final float osx7Pl0E;
        public final float zDWsfFRp;

        public W7Cnq5(float f10, float f11, float f12, float f13) {
            super(false, true, true ? 1 : 0, null);
            this.eLbhX59K = f10;
            this.zDWsfFRp = f11;
            this.ivfTYNl = f12;
            this.osx7Pl0E = f13;
        }

        public final float eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof W7Cnq5)) {
                return false;
            }
            W7Cnq5 w7Cnq5 = (W7Cnq5) obj;
            return Float.compare(this.eLbhX59K, w7Cnq5.eLbhX59K) == 0 && Float.compare(this.zDWsfFRp, w7Cnq5.zDWsfFRp) == 0 && Float.compare(this.ivfTYNl, w7Cnq5.ivfTYNl) == 0 && Float.compare(this.osx7Pl0E, w7Cnq5.osx7Pl0E) == 0;
        }

        public int hashCode() {
            return (((((Float.hashCode(this.eLbhX59K) * 31) + Float.hashCode(this.zDWsfFRp)) * 31) + Float.hashCode(this.ivfTYNl)) * 31) + Float.hashCode(this.osx7Pl0E);
        }

        public final float ivfTYNl() {
            return this.zDWsfFRp;
        }

        public final float osx7Pl0E() {
            return this.osx7Pl0E;
        }

        public String toString() {
            return "QuadTo(x1=" + this.eLbhX59K + ", y1=" + this.zDWsfFRp + ", x2=" + this.ivfTYNl + ", y2=" + this.osx7Pl0E + ')';
        }

        public final float zDWsfFRp() {
            return this.ivfTYNl;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends GU39Hcg {
        public final float eLbhX59K;
        public final float zDWsfFRp;

        /* JADX WARN: Illegal instructions before constructor call */
        public XbU7b(float f10, float f11) {
            boolean z10 = false;
            super(z10, z10, 3, null);
            this.eLbhX59K = f10;
            this.zDWsfFRp = f11;
        }

        public final float eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof XbU7b)) {
                return false;
            }
            XbU7b xbU7b = (XbU7b) obj;
            return Float.compare(this.eLbhX59K, xbU7b.eLbhX59K) == 0 && Float.compare(this.zDWsfFRp, xbU7b.zDWsfFRp) == 0;
        }

        public int hashCode() {
            return (Float.hashCode(this.eLbhX59K) * 31) + Float.hashCode(this.zDWsfFRp);
        }

        public String toString() {
            return "MoveTo(x=" + this.eLbhX59K + ", y=" + this.zDWsfFRp + ')';
        }

        public final float zDWsfFRp() {
            return this.zDWsfFRp;
        }
    }

    public /* synthetic */ GU39Hcg(boolean z10, boolean z11, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, z11);
    }

    public final boolean aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final boolean eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public GU39Hcg(boolean z10, boolean z11) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = z11;
    }

    public /* synthetic */ GU39Hcg(boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, null);
    }
}
