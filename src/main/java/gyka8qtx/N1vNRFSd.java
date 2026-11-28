package gyka8qtx;

import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class N1vNRFSd {
    public AAnYcst aXYSYCVY;
    public String eLbhX59K;
    public gyka8qtx.AAnYcst eszJ2B0a;
    public int zDWsfFRp = 0;
    public String ivfTYNl = null;
    public int osx7Pl0E = 0;
    public ArrayList dUI84 = new ArrayList();

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public GU39Hcg aXYSYCVY;
        public double[] dUI84;
        public final int eLbhX59K;
        public final int eszJ2B0a;
        public final int ivfTYNl;
        public float mTWLV;
        public float[] oZ7qYn;
        public float[] osx7Pl0E;
        public int q1ORKN;
        public float[] qLLw0g;
        public float[] rjljd6i;
        public gyka8qtx.AAnYcst uTIfLNK0;
        public double[] uYRSwDm;
        public double[] yxejkub;
        public final int zDWsfFRp;
        public float[] zPJpxWz;

        public AAnYcst(int i10, String str, int i11, int i12) {
            GU39Hcg gU39Hcg = new GU39Hcg();
            this.aXYSYCVY = gU39Hcg;
            this.eLbhX59K = 0;
            this.zDWsfFRp = 1;
            this.ivfTYNl = 2;
            this.q1ORKN = i10;
            this.eszJ2B0a = i11;
            gU39Hcg.dUI84(i10, str);
            this.osx7Pl0E = new float[i12];
            this.dUI84 = new double[i12];
            this.oZ7qYn = new float[i12];
            this.rjljd6i = new float[i12];
            this.zPJpxWz = new float[i12];
            this.qLLw0g = new float[i12];
        }

        public double aXYSYCVY(float f10) {
            gyka8qtx.AAnYcst aAnYcst = this.uTIfLNK0;
            if (aAnYcst != null) {
                aAnYcst.zDWsfFRp(f10, this.uYRSwDm);
            } else {
                double[] dArr = this.uYRSwDm;
                dArr[0] = this.rjljd6i[0];
                dArr[1] = this.zPJpxWz[0];
                dArr[2] = this.osx7Pl0E[0];
            }
            double[] dArr2 = this.uYRSwDm;
            return dArr2[0] + (this.aXYSYCVY.ivfTYNl(f10, dArr2[1]) * this.uYRSwDm[2]);
        }

        public void eLbhX59K(float f10) {
            this.mTWLV = f10;
            double[][] dArr = (double[][]) Array.newInstance((Class<?>) Double.TYPE, this.dUI84.length, 3);
            float[] fArr = this.osx7Pl0E;
            this.uYRSwDm = new double[fArr.length + 2];
            this.yxejkub = new double[fArr.length + 2];
            if (this.dUI84[0] > 0.0d) {
                this.aXYSYCVY.eszJ2B0a(0.0d, this.oZ7qYn[0]);
            }
            double[] dArr2 = this.dUI84;
            int length = dArr2.length - 1;
            if (dArr2[length] < 1.0d) {
                this.aXYSYCVY.eszJ2B0a(1.0d, this.oZ7qYn[length]);
            }
            for (int i10 = 0; i10 < dArr.length; i10++) {
                double[] dArr3 = dArr[i10];
                dArr3[0] = this.rjljd6i[i10];
                dArr3[1] = this.zPJpxWz[i10];
                dArr3[2] = this.osx7Pl0E[i10];
                this.aXYSYCVY.eszJ2B0a(this.dUI84[i10], this.oZ7qYn[i10]);
            }
            this.aXYSYCVY.osx7Pl0E();
            double[] dArr4 = this.dUI84;
            if (dArr4.length > 1) {
                this.uTIfLNK0 = gyka8qtx.AAnYcst.eszJ2B0a(0, dArr4, dArr);
            } else {
                this.uTIfLNK0 = null;
            }
        }

        public double eszJ2B0a(float f10) {
            gyka8qtx.AAnYcst aAnYcst = this.uTIfLNK0;
            if (aAnYcst != null) {
                double d10 = f10;
                aAnYcst.dUI84(d10, this.yxejkub);
                this.uTIfLNK0.zDWsfFRp(d10, this.uYRSwDm);
            } else {
                double[] dArr = this.yxejkub;
                dArr[0] = 0.0d;
                dArr[1] = 0.0d;
                dArr[2] = 0.0d;
            }
            double d11 = f10;
            double dIvfTYNl = this.aXYSYCVY.ivfTYNl(d11, this.uYRSwDm[1]);
            double dZDWsfFRp = this.aXYSYCVY.zDWsfFRp(d11, this.uYRSwDm[1], this.yxejkub[1]);
            double[] dArr2 = this.yxejkub;
            return dArr2[0] + (dIvfTYNl * dArr2[2]) + (dZDWsfFRp * this.uYRSwDm[2]);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Comparator {
        public MY3jR() {
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
            android.support.v4.media.MY3jR.eszJ2B0a(obj);
            android.support.v4.media.MY3jR.eszJ2B0a(obj2);
            return eszJ2B0a(null, null);
        }

        public int eszJ2B0a(RFQ3AA8 rfq3aa8, RFQ3AA8 rfq3aa9) {
            throw null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 {
    }

    public float aXYSYCVY(float f10) {
        return (float) this.aXYSYCVY.eszJ2B0a(f10);
    }

    public void eLbhX59K(String str) {
        this.eLbhX59K = str;
    }

    public float eszJ2B0a(float f10) {
        return (float) this.aXYSYCVY.aXYSYCVY(f10);
    }

    public boolean ivfTYNl() {
        return this.osx7Pl0E == 1;
    }

    public String toString() {
        String str = this.eLbhX59K;
        new DecimalFormat("##.##");
        Iterator it2 = this.dUI84.iterator();
        if (!it2.hasNext()) {
            return str;
        }
        android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append("[");
        throw null;
    }

    public void zDWsfFRp(float f10) {
        int size = this.dUI84.size();
        if (size == 0) {
            return;
        }
        Collections.sort(this.dUI84, new MY3jR());
        double[] dArr = new double[size];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, 3);
        this.aXYSYCVY = new AAnYcst(this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, size);
        Iterator it2 = this.dUI84.iterator();
        if (it2.hasNext()) {
            android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
            throw null;
        }
        this.aXYSYCVY.eLbhX59K(f10);
        this.eszJ2B0a = gyka8qtx.AAnYcst.eszJ2B0a(0, dArr, dArr2);
    }
}
