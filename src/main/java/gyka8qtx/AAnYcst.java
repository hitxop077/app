package gyka8qtx;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AAnYcst {

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends AAnYcst {
        public double[] aXYSYCVY;
        public double eszJ2B0a;

        public MY3jR(double d10, double[] dArr) {
            this.eszJ2B0a = d10;
            this.aXYSYCVY = dArr;
        }

        @Override // gyka8qtx.AAnYcst
        public void dUI84(double d10, double[] dArr) {
            for (int i10 = 0; i10 < this.aXYSYCVY.length; i10++) {
                dArr[i10] = 0.0d;
            }
        }

        @Override // gyka8qtx.AAnYcst
        public double eLbhX59K(double d10, int i10) {
            return this.aXYSYCVY[i10];
        }

        @Override // gyka8qtx.AAnYcst
        public void ivfTYNl(double d10, float[] fArr) {
            int i10 = 0;
            while (true) {
                double[] dArr = this.aXYSYCVY;
                if (i10 >= dArr.length) {
                    return;
                }
                fArr[i10] = (float) dArr[i10];
                i10++;
            }
        }

        @Override // gyka8qtx.AAnYcst
        public double[] oZ7qYn() {
            return new double[]{this.eszJ2B0a};
        }

        @Override // gyka8qtx.AAnYcst
        public double osx7Pl0E(double d10, int i10) {
            return 0.0d;
        }

        @Override // gyka8qtx.AAnYcst
        public void zDWsfFRp(double d10, double[] dArr) {
            double[] dArr2 = this.aXYSYCVY;
            System.arraycopy(dArr2, 0, dArr, 0, dArr2.length);
        }
    }

    public static AAnYcst aXYSYCVY(int[] iArr, double[] dArr, double[][] dArr2) {
        return new gyka8qtx.MY3jR(iArr, dArr, dArr2);
    }

    public static AAnYcst eszJ2B0a(int i10, double[] dArr, double[][] dArr2) {
        if (dArr.length == 1) {
            i10 = 2;
        }
        if (i10 != 0) {
            return i10 != 2 ? new XbU7b(dArr, dArr2) : new MY3jR(dArr[0], dArr2[0]);
        }
        return new W7Cnq5(dArr, dArr2);
    }

    public abstract void dUI84(double d10, double[] dArr);

    public abstract double eLbhX59K(double d10, int i10);

    public abstract void ivfTYNl(double d10, float[] fArr);

    public abstract double[] oZ7qYn();

    public abstract double osx7Pl0E(double d10, int i10);

    public abstract void zDWsfFRp(double d10, double[] dArr);
}
