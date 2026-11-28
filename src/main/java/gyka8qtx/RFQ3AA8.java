package gyka8qtx;

import java.io.PrintStream;
import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class RFQ3AA8 {
    public static RFQ3AA8 aXYSYCVY = new RFQ3AA8();
    public static String[] eLbhX59K = {"standard", "accelerate", "decelerate", "linear"};
    public String eszJ2B0a = "identity";

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends RFQ3AA8 {
        public static double oZ7qYn = 0.01d;
        public static double rjljd6i = 1.0E-4d;
        public double dUI84;
        public double ivfTYNl;
        public double osx7Pl0E;
        public double zDWsfFRp;

        public MY3jR(String str) {
            this.eszJ2B0a = str;
            int iIndexOf = str.indexOf(40);
            int iIndexOf2 = str.indexOf(44, iIndexOf);
            this.zDWsfFRp = Double.parseDouble(str.substring(iIndexOf + 1, iIndexOf2).trim());
            int i10 = iIndexOf2 + 1;
            int iIndexOf3 = str.indexOf(44, i10);
            this.ivfTYNl = Double.parseDouble(str.substring(i10, iIndexOf3).trim());
            int i11 = iIndexOf3 + 1;
            int iIndexOf4 = str.indexOf(44, i11);
            this.osx7Pl0E = Double.parseDouble(str.substring(i11, iIndexOf4).trim());
            int i12 = iIndexOf4 + 1;
            this.dUI84 = Double.parseDouble(str.substring(i12, str.indexOf(41, i12)).trim());
        }

        @Override // gyka8qtx.RFQ3AA8
        public double aXYSYCVY(double d10) {
            double d11 = 0.5d;
            double d12 = 0.5d;
            while (d11 > rjljd6i) {
                d11 *= 0.5d;
                d12 = zDWsfFRp(d12) < d10 ? d12 + d11 : d12 - d11;
            }
            double d13 = d12 - d11;
            double d14 = d12 + d11;
            return (ivfTYNl(d14) - ivfTYNl(d13)) / (zDWsfFRp(d14) - zDWsfFRp(d13));
        }

        @Override // gyka8qtx.RFQ3AA8
        public double eszJ2B0a(double d10) {
            if (d10 <= 0.0d) {
                return 0.0d;
            }
            if (d10 >= 1.0d) {
                return 1.0d;
            }
            double d11 = 0.5d;
            double d12 = 0.5d;
            while (d11 > oZ7qYn) {
                d11 *= 0.5d;
                d12 = zDWsfFRp(d12) < d10 ? d12 + d11 : d12 - d11;
            }
            double d13 = d12 - d11;
            double dZDWsfFRp = zDWsfFRp(d13);
            double d14 = d12 + d11;
            double dZDWsfFRp2 = zDWsfFRp(d14);
            double dIvfTYNl = ivfTYNl(d13);
            return (((ivfTYNl(d14) - dIvfTYNl) * (d10 - dZDWsfFRp)) / (dZDWsfFRp2 - dZDWsfFRp)) + dIvfTYNl;
        }

        public final double ivfTYNl(double d10) {
            double d11 = 1.0d - d10;
            double d12 = 3.0d * d11;
            return (this.ivfTYNl * d11 * d12 * d10) + (this.dUI84 * d12 * d10 * d10) + (d10 * d10 * d10);
        }

        public final double zDWsfFRp(double d10) {
            double d11 = 1.0d - d10;
            double d12 = 3.0d * d11;
            return (this.zDWsfFRp * d11 * d12 * d10) + (this.osx7Pl0E * d12 * d10 * d10) + (d10 * d10 * d10);
        }
    }

    public static RFQ3AA8 eLbhX59K(String str) {
        if (str == null) {
            return null;
        }
        if (str.startsWith("cubic")) {
            return new MY3jR(str);
        }
        if (str.startsWith("spline")) {
            return new Bv3FS(str);
        }
        if (str.startsWith("Schlick")) {
            return new HicDZW(str);
        }
        switch (str) {
            case "accelerate":
                return new MY3jR("cubic(0.4, 0.05, 0.8, 0.7)");
            case "decelerate":
                return new MY3jR("cubic(0.0, 0.0, 0.2, 0.95)");
            case "anticipate":
                return new MY3jR("cubic(0.36, 0, 0.66, -0.56)");
            case "linear":
                return new MY3jR("cubic(1, 1, 0, 0)");
            case "overshoot":
                return new MY3jR("cubic(0.34, 1.56, 0.64, 1)");
            case "standard":
                return new MY3jR("cubic(0.4, 0.0, 0.2, 1)");
            default:
                PrintStream printStream = System.err;
                Arrays.toString(eLbhX59K);
                printStream.getClass();
                return aXYSYCVY;
        }
    }

    public double aXYSYCVY(double d10) {
        return 1.0d;
    }

    public String toString() {
        return this.eszJ2B0a;
    }

    public double eszJ2B0a(double d10) {
        return d10;
    }
}
