package xcdch1g;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class XbU7b {
    public final int aXYSYCVY;
    public double eLbhX59K = -1.0d;
    public final double eszJ2B0a;
    public int zDWsfFRp;

    public XbU7b(double d10) {
        this.eszJ2B0a = d10;
        this.aXYSYCVY = d10 == 0.0d ? IntCompanionObject.MAX_VALUE : (int) Math.ceil(1.0d / d10);
    }

    public double aXYSYCVY() {
        return this.eLbhX59K;
    }

    public void eszJ2B0a(double d10) {
        double d11 = 1.0d - this.eszJ2B0a;
        int i10 = this.zDWsfFRp;
        if (i10 > this.aXYSYCVY) {
            this.eLbhX59K = Math.exp((Math.log(d10) * this.eszJ2B0a) + (Math.log(this.eLbhX59K) * d11));
        } else if (i10 > 0) {
            double d12 = i10;
            double d13 = (d11 * d12) / (d12 + 1.0d);
            this.eLbhX59K = Math.exp((Math.log(d10) * (1.0d - d13)) + (Math.log(this.eLbhX59K) * d13));
        } else {
            this.eLbhX59K = d10;
        }
        this.zDWsfFRp++;
    }
}
