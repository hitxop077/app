package androidx.compose.ui.graphics.colorspace;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LksRT6 {
    public final double aXYSYCVY;
    public final double dUI84;
    public final double eLbhX59K;
    public final double eszJ2B0a;
    public final double ivfTYNl;
    public final double osx7Pl0E;
    public final double zDWsfFRp;

    public LksRT6(double d10, double d11, double d12, double d13, double d14, double d15, double d16) {
        this.eszJ2B0a = d10;
        this.aXYSYCVY = d11;
        this.eLbhX59K = d12;
        this.zDWsfFRp = d13;
        this.ivfTYNl = d14;
        this.osx7Pl0E = d15;
        this.dUI84 = d16;
        if (Double.isNaN(d11) || Double.isNaN(d12) || Double.isNaN(d13) || Double.isNaN(d14) || Double.isNaN(d15) || Double.isNaN(d16) || Double.isNaN(d10)) {
            throw new IllegalArgumentException("Parameters cannot be NaN");
        }
        if (d14 < 0.0d || d14 > 1.0d) {
            throw new IllegalArgumentException("Parameter d must be in the range [0..1], was " + d14);
        }
        if (d14 == 0.0d && (d11 == 0.0d || d10 == 0.0d)) {
            throw new IllegalArgumentException("Parameter a or g is zero, the transfer function is constant");
        }
        if (d14 >= 1.0d && d13 == 0.0d) {
            throw new IllegalArgumentException("Parameter c is zero, the transfer function is constant");
        }
        if ((d11 == 0.0d || d10 == 0.0d) && d13 == 0.0d) {
            throw new IllegalArgumentException("Parameter a or g is zero, and c is zero, the transfer function is constant");
        }
        if (d13 < 0.0d) {
            throw new IllegalArgumentException("The transfer function must be increasing");
        }
        if (d11 < 0.0d || d10 < 0.0d) {
            throw new IllegalArgumentException("The transfer function must be positive or increasing");
        }
    }

    public final double aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final double dUI84() {
        return this.eszJ2B0a;
    }

    public final double eLbhX59K() {
        return this.zDWsfFRp;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LksRT6)) {
            return false;
        }
        LksRT6 lksRT6 = (LksRT6) obj;
        return Double.compare(this.eszJ2B0a, lksRT6.eszJ2B0a) == 0 && Double.compare(this.aXYSYCVY, lksRT6.aXYSYCVY) == 0 && Double.compare(this.eLbhX59K, lksRT6.eLbhX59K) == 0 && Double.compare(this.zDWsfFRp, lksRT6.zDWsfFRp) == 0 && Double.compare(this.ivfTYNl, lksRT6.ivfTYNl) == 0 && Double.compare(this.osx7Pl0E, lksRT6.osx7Pl0E) == 0 && Double.compare(this.dUI84, lksRT6.dUI84) == 0;
    }

    public final double eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return (((((((((((Double.hashCode(this.eszJ2B0a) * 31) + Double.hashCode(this.aXYSYCVY)) * 31) + Double.hashCode(this.eLbhX59K)) * 31) + Double.hashCode(this.zDWsfFRp)) * 31) + Double.hashCode(this.ivfTYNl)) * 31) + Double.hashCode(this.osx7Pl0E)) * 31) + Double.hashCode(this.dUI84);
    }

    public final double ivfTYNl() {
        return this.osx7Pl0E;
    }

    public final double osx7Pl0E() {
        return this.dUI84;
    }

    public String toString() {
        return "TransferParameters(gamma=" + this.eszJ2B0a + ", a=" + this.aXYSYCVY + ", b=" + this.eLbhX59K + ", c=" + this.zDWsfFRp + ", d=" + this.ivfTYNl + ", e=" + this.osx7Pl0E + ", f=" + this.dUI84 + ')';
    }

    public final double zDWsfFRp() {
        return this.ivfTYNl;
    }

    public /* synthetic */ LksRT6(double d10, double d11, double d12, double d13, double d14, double d15, double d16, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(d10, d11, d12, d13, d14, (i10 & 32) != 0 ? 0.0d : d15, (i10 & 64) != 0 ? 0.0d : d16);
    }
}
