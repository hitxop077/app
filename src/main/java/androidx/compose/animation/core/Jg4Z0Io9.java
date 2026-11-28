package androidx.compose.animation.core;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Jg4Z0Io9 {
    public double aXYSYCVY;
    public double eszJ2B0a;

    public Jg4Z0Io9(double d10, double d11) {
        this.eszJ2B0a = d10;
        this.aXYSYCVY = d11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Jg4Z0Io9)) {
            return false;
        }
        Jg4Z0Io9 jg4Z0Io9 = (Jg4Z0Io9) obj;
        return Double.compare(this.eszJ2B0a, jg4Z0Io9.eszJ2B0a) == 0 && Double.compare(this.aXYSYCVY, jg4Z0Io9.aXYSYCVY) == 0;
    }

    public int hashCode() {
        return (Double.hashCode(this.eszJ2B0a) * 31) + Double.hashCode(this.aXYSYCVY);
    }

    public final double ivfTYNl() {
        return this.aXYSYCVY;
    }

    public final double osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return "ComplexDouble(_real=" + this.eszJ2B0a + ", _imaginary=" + this.aXYSYCVY + ')';
    }
}
