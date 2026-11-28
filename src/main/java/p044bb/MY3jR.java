package p044bb;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class MY3jR implements AAnYcst {
    @Override // p044bb.AAnYcst
    public double aXYSYCVY(double d10, double d11, double d12, double d13) {
        double d14;
        double d15 = d10 / (d13 / 2.0d);
        if (d15 < 1.0d) {
            d14 = (d12 / 2.0d) * d15 * d15 * d15;
        } else {
            double d16 = d15 - 2.0d;
            d14 = (d12 / 2.0d) * ((d16 * d16 * d16) + 2.0d);
        }
        return d14 + d11;
    }

    @Override // p044bb.AAnYcst
    public double eszJ2B0a(double d10, double d11, double d12, double d13) {
        double d14 = (d10 / d13) - 1.0d;
        return (d12 * ((d14 * d14 * d14) + 1.0d)) + d11;
    }
}
