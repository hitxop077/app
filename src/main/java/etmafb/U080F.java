package etmafb;

import android.view.View;
import java.util.Arrays;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class U080F implements Comparable {
    public static String[] kEFka3 = {"position", "x", "y", p497q7.SFMiYa.WIDTH, "height", "pathRotate"};
    public float bBHqyf;
    public LinkedHashMap cOkM2;
    public int ca3iT;
    public float fdmP9GD;
    public float gmzPK;
    public double[] lw3QOa;
    public gyka8qtx.RFQ3AA8 njNibPNp;
    public float pz7TsV;
    public double[] qLTwSRg;
    public int sRtu3PUY;
    public float vskcqLTQ;
    public float xINpNt2d;
    public VVpVRy xnFvJEz;
    public int ytgMq;
    public float zYD7SXW6;
    public int zigsCJW;
    public int vo5p9AUA = 0;
    public float dNE3s = Float.NaN;
    public float i2VlO = Float.NaN;

    public U080F() {
        int i10 = LNd998w.osx7Pl0E;
        this.zigsCJW = i10;
        this.ca3iT = i10;
        this.bBHqyf = Float.NaN;
        this.xnFvJEz = null;
        this.cOkM2 = new LinkedHashMap();
        this.sRtu3PUY = 0;
        this.lw3QOa = new double[18];
        this.qLTwSRg = new double[18];
    }

    public void bsO5Vo(float f10, float f11, float[] fArr, int[] iArr, double[] dArr, double[] dArr2) {
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        for (int i10 = 0; i10 < iArr.length; i10++) {
            float f16 = (float) dArr[i10];
            double d10 = dArr2[i10];
            int i11 = iArr[i10];
            if (i11 == 1) {
                f12 = f16;
            } else if (i11 == 2) {
                f14 = f16;
            } else if (i11 == 3) {
                f13 = f16;
            } else if (i11 == 4) {
                f15 = f16;
            }
        }
        float f17 = f12 - ((0.0f * f13) / 2.0f);
        float f18 = f14 - ((0.0f * f15) / 2.0f);
        fArr[0] = (f17 * (1.0f - f10)) + (((f13 * 1.0f) + f17) * f10) + 0.0f;
        fArr[1] = (f18 * (1.0f - f11)) + (((f15 * 1.0f) + f18) * f11) + 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void c1pvtY(float f10, View view, int[] iArr, double[] dArr, double[] dArr2, double[] dArr3, boolean z10) {
        float f11;
        float fSin = this.xINpNt2d;
        float fCos = this.fdmP9GD;
        float f12 = this.vskcqLTQ;
        float f13 = this.pz7TsV;
        if (iArr.length != 0 && this.lw3QOa.length <= iArr[iArr.length - 1]) {
            int i10 = iArr[iArr.length - 1] + 1;
            this.lw3QOa = new double[i10];
            this.qLTwSRg = new double[i10];
        }
        Arrays.fill(this.lw3QOa, Double.NaN);
        for (int i11 = 0; i11 < iArr.length; i11++) {
            double[] dArr4 = this.lw3QOa;
            int i12 = iArr[i11];
            dArr4[i12] = dArr[i11];
            this.qLTwSRg[i12] = dArr2[i11];
        }
        float f14 = Float.NaN;
        int i13 = 0;
        float f15 = 0.0f;
        float f16 = 0.0f;
        float f17 = 0.0f;
        float f18 = 0.0f;
        while (true) {
            double[] dArr5 = this.lw3QOa;
            if (i13 >= dArr5.length) {
                break;
            }
            if (Double.isNaN(dArr5[i13]) && (dArr3 == null || dArr3[i13] == 0.0d)) {
                f11 = f14;
            } else {
                double d10 = dArr3 != null ? dArr3[i13] : 0.0d;
                if (!Double.isNaN(this.lw3QOa[i13])) {
                    d10 = this.lw3QOa[i13] + d10;
                }
                f11 = f14;
                float f19 = (float) d10;
                float f20 = (float) this.qLTwSRg[i13];
                if (i13 == 1) {
                    f14 = f11;
                    f15 = f20;
                    fSin = f19;
                } else if (i13 == 2) {
                    f14 = f11;
                    f16 = f20;
                    fCos = f19;
                } else if (i13 == 3) {
                    f14 = f11;
                    f17 = f20;
                    f12 = f19;
                } else if (i13 == 4) {
                    f14 = f11;
                    f18 = f20;
                    f13 = f19;
                } else if (i13 == 5) {
                    f14 = f19;
                }
                i13++;
            }
            f14 = f11;
            i13++;
        }
        float f21 = f14;
        VVpVRy vVpVRy = this.xnFvJEz;
        if (vVpVRy != null) {
            float[] fArr = new float[2];
            float[] fArr2 = new float[2];
            vVpVRy.rjljd6i(f10, fArr, fArr2);
            float f22 = fArr[0];
            float f23 = fArr[1];
            float f24 = fArr2[0];
            float f25 = fArr2[1];
            double d11 = f22;
            double d12 = fSin;
            double d13 = fCos;
            fSin = (float) ((d11 + (Math.sin(d13) * d12)) - ((double) (f12 / 2.0f)));
            fCos = (float) ((((double) f23) - (Math.cos(d13) * d12)) - ((double) (f13 / 2.0f)));
            double d14 = f24;
            double d15 = f15;
            double dSin = d14 + (Math.sin(d13) * d15);
            double dCos = Math.cos(d13) * d12;
            double d16 = f16;
            float f26 = (float) (dSin + (dCos * d16));
            float fCos2 = (float) ((((double) f25) - (d15 * Math.cos(d13))) + (Math.sin(d13) * d12 * d16));
            if (dArr2.length >= 2) {
                dArr2[0] = f26;
                dArr2[1] = fCos2;
            }
            if (!Float.isNaN(f21)) {
                view.setRotation((float) (((double) f21) + Math.toDegrees(Math.atan2(fCos2, f26))));
            }
        } else if (!Float.isNaN(f21)) {
            view.setRotation((float) (((double) 0.0f) + ((double) f21) + Math.toDegrees(Math.atan2(f16 + (f18 / 2.0f), f15 + (f17 / 2.0f)))));
        }
        if (view instanceof RFQ3AA8) {
            ((RFQ3AA8) view).eszJ2B0a(fSin, fCos, f12 + fSin, f13 + fCos);
            return;
        }
        float f27 = fSin + 0.5f;
        int i14 = (int) f27;
        float f28 = fCos + 0.5f;
        int i15 = (int) f28;
        int i16 = (int) (f27 + f12);
        int i17 = (int) (f28 + f13);
        int i18 = i16 - i14;
        int i19 = i17 - i15;
        if (i18 != view.getMeasuredWidth() || i19 != view.getMeasuredHeight() || z10) {
            view.measure(View.MeasureSpec.makeMeasureSpec(i18, 1073741824), View.MeasureSpec.makeMeasureSpec(i19, 1073741824));
        }
        view.layout(i14, i15, i16, i17);
    }

    public final boolean dUI84(float f10, float f11) {
        if (Float.isNaN(f10) || Float.isNaN(f11)) {
            return Float.isNaN(f10) != Float.isNaN(f11);
        }
        return Math.abs(f10 - f11) > 1.0E-6f;
    }

    public void eImdmIyv(VVpVRy vVpVRy, U080F u080f) {
        double d10 = ((this.xINpNt2d + (this.vskcqLTQ / 2.0f)) - u080f.xINpNt2d) - (u080f.vskcqLTQ / 2.0f);
        double d11 = ((this.fdmP9GD + (this.pz7TsV / 2.0f)) - u080f.fdmP9GD) - (u080f.pz7TsV / 2.0f);
        this.xnFvJEz = vVpVRy;
        this.xINpNt2d = (float) Math.hypot(d11, d10);
        if (Float.isNaN(this.bBHqyf)) {
            this.fdmP9GD = (float) (Math.atan2(d11, d10) + 1.5707963267948966d);
        } else {
            this.fdmP9GD = (float) Math.toRadians(this.bBHqyf);
        }
    }

    public void eszJ2B0a(androidx.constraintlayout.widget.RFQ3AA8.MY3jR mY3jR) {
        this.njNibPNp = gyka8qtx.RFQ3AA8.eLbhX59K(mY3jR.zDWsfFRp.zDWsfFRp);
        androidx.constraintlayout.widget.RFQ3AA8.C0575RFQ3AA8 c0575rfq3aa8 = mY3jR.zDWsfFRp;
        this.zigsCJW = c0575rfq3aa8.ivfTYNl;
        this.ca3iT = c0575rfq3aa8.aXYSYCVY;
        this.dNE3s = c0575rfq3aa8.rjljd6i;
        this.vo5p9AUA = c0575rfq3aa8.osx7Pl0E;
        this.ytgMq = c0575rfq3aa8.eLbhX59K;
        this.i2VlO = mY3jR.eLbhX59K.ivfTYNl;
        this.bBHqyf = mY3jR.ivfTYNl.jdF33N;
        for (String str : mY3jR.dUI84.keySet()) {
            androidx.constraintlayout.widget.MY3jR mY3jR2 = (androidx.constraintlayout.widget.MY3jR) mY3jR.dUI84.get(str);
            if (mY3jR2 != null && mY3jR2.osx7Pl0E()) {
                this.cOkM2.put(str, mY3jR2);
            }
        }
    }

    public void jAM6dcNA(GU39Hcg gU39Hcg, U080F u080f, U080F u080f2) {
        float f10 = gU39Hcg.eszJ2B0a / 100.0f;
        this.gmzPK = f10;
        this.vo5p9AUA = gU39Hcg.zPJpxWz;
        float f11 = Float.isNaN(gU39Hcg.qLLw0g) ? f10 : gU39Hcg.qLLw0g;
        float f12 = Float.isNaN(gU39Hcg.q1ORKN) ? f10 : gU39Hcg.q1ORKN;
        float f13 = u080f2.vskcqLTQ - u080f.vskcqLTQ;
        float f14 = u080f2.pz7TsV - u080f.pz7TsV;
        this.zYD7SXW6 = this.gmzPK;
        if (!Float.isNaN(gU39Hcg.uTIfLNK0)) {
            f10 = gU39Hcg.uTIfLNK0;
        }
        float f15 = u080f.xINpNt2d;
        float f16 = u080f.vskcqLTQ;
        float f17 = u080f.fdmP9GD;
        float f18 = u080f.pz7TsV;
        float f19 = f10;
        float f20 = (u080f2.xINpNt2d + (u080f2.vskcqLTQ / 2.0f)) - ((f16 / 2.0f) + f15);
        float f21 = (u080f2.fdmP9GD + (u080f2.pz7TsV / 2.0f)) - ((f18 / 2.0f) + f17);
        float f22 = f20 * f19;
        float f23 = f13 * f11;
        float f24 = f23 / 2.0f;
        this.xINpNt2d = (int) ((f15 + f22) - f24);
        float f25 = f21 * f19;
        float f26 = f14 * f12;
        float f27 = f26 / 2.0f;
        this.fdmP9GD = (int) ((f17 + f25) - f27);
        this.vskcqLTQ = (int) (f16 + f23);
        this.pz7TsV = (int) (f18 + f26);
        float f28 = Float.isNaN(gU39Hcg.uYRSwDm) ? 0.0f : gU39Hcg.uYRSwDm;
        this.sRtu3PUY = 1;
        float f29 = (int) ((u080f.xINpNt2d + f22) - f24);
        float f30 = (int) ((u080f.fdmP9GD + f25) - f27);
        this.xINpNt2d = f29 + ((-f21) * f28);
        this.fdmP9GD = f30 + (f20 * f28);
        this.ca3iT = this.ca3iT;
        this.njNibPNp = gyka8qtx.RFQ3AA8.eLbhX59K(gU39Hcg.oZ7qYn);
        this.zigsCJW = gU39Hcg.rjljd6i;
    }

    public void n84TFkA9(float f10, float f11, float f12, float f13) {
        this.xINpNt2d = f10;
        this.fdmP9GD = f11;
        this.vskcqLTQ = f12;
        this.pz7TsV = f13;
    }

    public void oZ7qYn(U080F u080f, boolean[] zArr, String[] strArr, boolean z10) {
        boolean zDUI84 = dUI84(this.xINpNt2d, u080f.xINpNt2d);
        boolean zDUI85 = dUI84(this.fdmP9GD, u080f.fdmP9GD);
        zArr[0] = zArr[0] | dUI84(this.zYD7SXW6, u080f.zYD7SXW6);
        boolean z11 = zDUI84 | zDUI85 | z10;
        zArr[1] = zArr[1] | z11;
        zArr[2] = z11 | zArr[2];
        zArr[3] = zArr[3] | dUI84(this.vskcqLTQ, u080f.vskcqLTQ);
        zArr[4] = dUI84(this.pz7TsV, u080f.pz7TsV) | zArr[4];
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
    public int compareTo(U080F u080f) {
        return Float.compare(this.zYD7SXW6, u080f.zYD7SXW6);
    }

    public void oyaOvpOs(int i10, int i11, GU39Hcg gU39Hcg, U080F u080f, U080F u080f2) {
        float f10 = gU39Hcg.eszJ2B0a / 100.0f;
        this.gmzPK = f10;
        this.vo5p9AUA = gU39Hcg.zPJpxWz;
        float f11 = Float.isNaN(gU39Hcg.qLLw0g) ? f10 : gU39Hcg.qLLw0g;
        float f12 = Float.isNaN(gU39Hcg.q1ORKN) ? f10 : gU39Hcg.q1ORKN;
        float f13 = u080f2.vskcqLTQ;
        float f14 = u080f.vskcqLTQ;
        float f15 = u080f2.pz7TsV;
        float f16 = u080f.pz7TsV;
        this.zYD7SXW6 = this.gmzPK;
        float f17 = u080f.xINpNt2d;
        float f18 = u080f.fdmP9GD;
        float f19 = u080f2.xINpNt2d + (f13 / 2.0f);
        float f20 = u080f2.fdmP9GD + (f15 / 2.0f);
        float f21 = (f13 - f14) * f11;
        this.xINpNt2d = (int) ((f17 + ((f19 - ((f14 / 2.0f) + f17)) * f10)) - (f21 / 2.0f));
        float f22 = (f15 - f16) * f12;
        this.fdmP9GD = (int) ((f18 + ((f20 - (f18 + (f16 / 2.0f))) * f10)) - (f22 / 2.0f));
        this.vskcqLTQ = (int) (f14 + f21);
        this.pz7TsV = (int) (f16 + f22);
        this.sRtu3PUY = 2;
        if (!Float.isNaN(gU39Hcg.uTIfLNK0)) {
            this.xINpNt2d = (int) (gU39Hcg.uTIfLNK0 * ((int) (i10 - this.vskcqLTQ)));
        }
        if (!Float.isNaN(gU39Hcg.uYRSwDm)) {
            this.fdmP9GD = (int) (gU39Hcg.uYRSwDm * ((int) (i11 - this.pz7TsV)));
        }
        this.ca3iT = this.ca3iT;
        this.njNibPNp = gyka8qtx.RFQ3AA8.eLbhX59K(gU39Hcg.oZ7qYn);
        this.zigsCJW = gU39Hcg.rjljd6i;
    }

    public int q1ORKN(String str, double[] dArr, int i10) {
        androidx.constraintlayout.widget.MY3jR mY3jR = (androidx.constraintlayout.widget.MY3jR) this.cOkM2.get(str);
        int i11 = 0;
        if (mY3jR == null) {
            return 0;
        }
        if (mY3jR.dUI84() == 1) {
            dArr[i10] = mY3jR.zDWsfFRp();
            return 1;
        }
        int iDUI84 = mY3jR.dUI84();
        float[] fArr = new float[iDUI84];
        mY3jR.ivfTYNl(fArr);
        while (i11 < iDUI84) {
            dArr[i10] = fArr[i11];
            i11++;
            i10++;
        }
        return iDUI84;
    }

    public void qLLw0g(double d10, int[] iArr, double[] dArr, float[] fArr, double[] dArr2, float[] fArr2) {
        float f10;
        float fSin = this.xINpNt2d;
        float fCos = this.fdmP9GD;
        float f11 = this.vskcqLTQ;
        float f12 = this.pz7TsV;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        float f16 = 0.0f;
        for (int i10 = 0; i10 < iArr.length; i10++) {
            float f17 = (float) dArr[i10];
            float f18 = (float) dArr2[i10];
            int i11 = iArr[i10];
            if (i11 == 1) {
                fSin = f17;
                f13 = f18;
            } else if (i11 == 2) {
                fCos = f17;
                f15 = f18;
            } else if (i11 == 3) {
                f11 = f17;
                f14 = f18;
            } else if (i11 == 4) {
                f12 = f17;
                f16 = f18;
            }
        }
        float f19 = (f14 / 2.0f) + f13;
        float fCos2 = (f16 / 2.0f) + f15;
        VVpVRy vVpVRy = this.xnFvJEz;
        if (vVpVRy != null) {
            float[] fArr3 = new float[2];
            float[] fArr4 = new float[2];
            vVpVRy.rjljd6i(d10, fArr3, fArr4);
            float f20 = fArr3[0];
            float f21 = fArr3[1];
            float f22 = fArr4[0];
            float f23 = fArr4[1];
            f10 = 2.0f;
            double d11 = fSin;
            double d12 = fCos;
            fSin = (float) ((((double) f20) + (Math.sin(d12) * d11)) - ((double) (f11 / 2.0f)));
            fCos = (float) ((((double) f21) - (Math.cos(d12) * d11)) - ((double) (f12 / 2.0f)));
            double d13 = f13;
            double dSin = ((double) f22) + (Math.sin(d12) * d13);
            double d14 = f15;
            float fCos3 = (float) (dSin + (Math.cos(d12) * d14));
            fCos2 = (float) ((((double) f23) - (d13 * Math.cos(d12))) + (Math.sin(d12) * d14));
            f19 = fCos3;
        } else {
            f10 = 2.0f;
        }
        fArr[0] = fSin + (f11 / f10) + 0.0f;
        fArr[1] = fCos + (f12 / f10) + 0.0f;
        fArr2[0] = f19;
        fArr2[1] = fCos2;
    }

    public void rJCQt16(GU39Hcg gU39Hcg, U080F u080f, U080F u080f2) {
        float f10 = gU39Hcg.eszJ2B0a / 100.0f;
        this.gmzPK = f10;
        this.vo5p9AUA = gU39Hcg.zPJpxWz;
        float f11 = Float.isNaN(gU39Hcg.qLLw0g) ? f10 : gU39Hcg.qLLw0g;
        float f12 = Float.isNaN(gU39Hcg.q1ORKN) ? f10 : gU39Hcg.q1ORKN;
        float f13 = u080f2.vskcqLTQ;
        float f14 = u080f.vskcqLTQ;
        float f15 = u080f2.pz7TsV;
        float f16 = u080f.pz7TsV;
        this.zYD7SXW6 = this.gmzPK;
        float f17 = u080f.xINpNt2d;
        float f18 = u080f.fdmP9GD;
        float f19 = f10;
        float f20 = (u080f2.xINpNt2d + (f13 / 2.0f)) - ((f14 / 2.0f) + f17);
        float f21 = (u080f2.fdmP9GD + (f15 / 2.0f)) - (f18 + (f16 / 2.0f));
        float f22 = (f13 - f14) * f11;
        float f23 = f22 / 2.0f;
        this.xINpNt2d = (int) ((f17 + (f20 * f19)) - f23);
        float f24 = (f15 - f16) * f12;
        float f25 = f24 / 2.0f;
        this.fdmP9GD = (int) ((f18 + (f21 * f19)) - f25);
        this.vskcqLTQ = (int) (f14 + f22);
        this.pz7TsV = (int) (f16 + f24);
        float f26 = Float.isNaN(gU39Hcg.uTIfLNK0) ? f19 : gU39Hcg.uTIfLNK0;
        float f27 = Float.isNaN(gU39Hcg.mTWLV) ? 0.0f : gU39Hcg.mTWLV;
        if (!Float.isNaN(gU39Hcg.uYRSwDm)) {
            f19 = gU39Hcg.uYRSwDm;
        }
        float f28 = Float.isNaN(gU39Hcg.yxejkub) ? 0.0f : gU39Hcg.yxejkub;
        this.sRtu3PUY = 0;
        this.xINpNt2d = (int) (((u080f.xINpNt2d + (f26 * f20)) + (f28 * f21)) - f23);
        this.fdmP9GD = (int) (((u080f.fdmP9GD + (f20 * f27)) + (f21 * f19)) - f25);
        this.njNibPNp = gyka8qtx.RFQ3AA8.eLbhX59K(gU39Hcg.oZ7qYn);
        this.zigsCJW = gU39Hcg.rjljd6i;
    }

    public void rjljd6i(double[] dArr, int[] iArr) {
        float[] fArr = {this.zYD7SXW6, this.xINpNt2d, this.fdmP9GD, this.vskcqLTQ, this.pz7TsV, this.dNE3s};
        int i10 = 0;
        for (int i11 : iArr) {
            if (i11 < 6) {
                dArr[i10] = fArr[i11];
                i10++;
            }
        }
    }

    public void rtsRj(int i10, int i11, GU39Hcg gU39Hcg, U080F u080f, U080F u080f2) {
        float fMin;
        float f10;
        float f11 = gU39Hcg.eszJ2B0a / 100.0f;
        this.gmzPK = f11;
        this.vo5p9AUA = gU39Hcg.zPJpxWz;
        this.sRtu3PUY = gU39Hcg.rJCQt16;
        float f12 = Float.isNaN(gU39Hcg.qLLw0g) ? f11 : gU39Hcg.qLLw0g;
        float f13 = Float.isNaN(gU39Hcg.q1ORKN) ? f11 : gU39Hcg.q1ORKN;
        float f14 = u080f2.vskcqLTQ;
        float f15 = u080f.vskcqLTQ;
        float f16 = u080f2.pz7TsV;
        float f17 = u080f.pz7TsV;
        this.zYD7SXW6 = this.gmzPK;
        this.vskcqLTQ = (int) (f15 + ((f14 - f15) * f12));
        this.pz7TsV = (int) (f17 + ((f16 - f17) * f13));
        int i12 = gU39Hcg.rJCQt16;
        if (i12 == 1) {
            float f18 = Float.isNaN(gU39Hcg.uTIfLNK0) ? f11 : gU39Hcg.uTIfLNK0;
            float f19 = u080f2.xINpNt2d;
            float f20 = u080f.xINpNt2d;
            this.xINpNt2d = (f18 * (f19 - f20)) + f20;
            if (!Float.isNaN(gU39Hcg.uYRSwDm)) {
                f11 = gU39Hcg.uYRSwDm;
            }
            float f21 = u080f2.fdmP9GD;
            float f22 = u080f.fdmP9GD;
            this.fdmP9GD = (f11 * (f21 - f22)) + f22;
        } else if (i12 != 2) {
            float f23 = Float.isNaN(gU39Hcg.uTIfLNK0) ? f11 : gU39Hcg.uTIfLNK0;
            float f24 = u080f2.xINpNt2d;
            float f25 = u080f.xINpNt2d;
            this.xINpNt2d = (f23 * (f24 - f25)) + f25;
            if (!Float.isNaN(gU39Hcg.uYRSwDm)) {
                f11 = gU39Hcg.uYRSwDm;
            }
            float f26 = u080f2.fdmP9GD;
            float f27 = u080f.fdmP9GD;
            this.fdmP9GD = (f11 * (f26 - f27)) + f27;
        } else {
            if (Float.isNaN(gU39Hcg.uTIfLNK0)) {
                float f28 = u080f2.xINpNt2d;
                float f29 = u080f.xINpNt2d;
                fMin = ((f28 - f29) * f11) + f29;
            } else {
                fMin = Math.min(f13, f12) * gU39Hcg.uTIfLNK0;
            }
            this.xINpNt2d = fMin;
            if (Float.isNaN(gU39Hcg.uYRSwDm)) {
                float f30 = u080f2.fdmP9GD;
                float f31 = u080f.fdmP9GD;
                f10 = (f11 * (f30 - f31)) + f31;
            } else {
                f10 = gU39Hcg.uYRSwDm;
            }
            this.fdmP9GD = f10;
        }
        this.ca3iT = u080f.ca3iT;
        this.njNibPNp = gyka8qtx.RFQ3AA8.eLbhX59K(gU39Hcg.oZ7qYn);
        this.zigsCJW = gU39Hcg.rjljd6i;
    }

    public int uTIfLNK0(String str) {
        androidx.constraintlayout.widget.MY3jR mY3jR = (androidx.constraintlayout.widget.MY3jR) this.cOkM2.get(str);
        if (mY3jR == null) {
            return 0;
        }
        return mY3jR.dUI84();
    }

    public void uYRSwDm(int[] iArr, double[] dArr, float[] fArr, int i10) {
        float f10 = this.xINpNt2d;
        float fCos = this.fdmP9GD;
        float f11 = this.vskcqLTQ;
        float f12 = this.pz7TsV;
        for (int i11 = 0; i11 < iArr.length; i11++) {
            float f13 = (float) dArr[i11];
            int i12 = iArr[i11];
            if (i12 == 1) {
                f10 = f13;
            } else if (i12 == 2) {
                fCos = f13;
            } else if (i12 == 3) {
                f11 = f13;
            } else if (i12 == 4) {
                f12 = f13;
            }
        }
        VVpVRy vVpVRy = this.xnFvJEz;
        if (vVpVRy != null) {
            float fZPJpxWz = vVpVRy.zPJpxWz();
            float fQLLw0g = this.xnFvJEz.qLLw0g();
            double d10 = f10;
            double d11 = fCos;
            float fSin = (float) ((((double) fZPJpxWz) + (Math.sin(d11) * d10)) - ((double) (f11 / 2.0f)));
            fCos = (float) ((((double) fQLLw0g) - (d10 * Math.cos(d11))) - ((double) (f12 / 2.0f)));
            f10 = fSin;
        }
        float f14 = f11 + f10;
        float f15 = f12 + fCos;
        Float.isNaN(Float.NaN);
        Float.isNaN(Float.NaN);
        fArr[i10] = f10 + 0.0f;
        fArr[i10 + 1] = fCos + 0.0f;
        fArr[i10 + 2] = f14 + 0.0f;
        fArr[i10 + 3] = fCos + 0.0f;
        fArr[i10 + 4] = f14 + 0.0f;
        fArr[i10 + 5] = f15 + 0.0f;
        fArr[i10 + 6] = f10 + 0.0f;
        fArr[i10 + 7] = f15 + 0.0f;
    }

    public boolean yxejkub(String str) {
        return this.cOkM2.containsKey(str);
    }

    public void zPJpxWz(double d10, int[] iArr, double[] dArr, float[] fArr, int i10) {
        float fSin = this.xINpNt2d;
        float fCos = this.fdmP9GD;
        float f10 = this.vskcqLTQ;
        float f11 = this.pz7TsV;
        for (int i11 = 0; i11 < iArr.length; i11++) {
            float f12 = (float) dArr[i11];
            int i12 = iArr[i11];
            if (i12 == 1) {
                fSin = f12;
            } else if (i12 == 2) {
                fCos = f12;
            } else if (i12 == 3) {
                f10 = f12;
            } else if (i12 == 4) {
                f11 = f12;
            }
        }
        VVpVRy vVpVRy = this.xnFvJEz;
        if (vVpVRy != null) {
            float[] fArr2 = new float[2];
            vVpVRy.rjljd6i(d10, fArr2, new float[2]);
            float f13 = fArr2[0];
            float f14 = fArr2[1];
            double d11 = f13;
            double d12 = fSin;
            double d13 = fCos;
            fSin = (float) ((d11 + (Math.sin(d13) * d12)) - ((double) (f10 / 2.0f)));
            fCos = (float) ((((double) f14) - (d12 * Math.cos(d13))) - ((double) (f11 / 2.0f)));
        }
        fArr[i10] = fSin + (f10 / 2.0f) + 0.0f;
        fArr[i10 + 1] = fCos + (f11 / 2.0f) + 0.0f;
    }

    public U080F(int i10, int i11, GU39Hcg gU39Hcg, U080F u080f, U080F u080f2) {
        int i12 = LNd998w.osx7Pl0E;
        this.zigsCJW = i12;
        this.ca3iT = i12;
        this.bBHqyf = Float.NaN;
        this.xnFvJEz = null;
        this.cOkM2 = new LinkedHashMap();
        this.sRtu3PUY = 0;
        this.lw3QOa = new double[18];
        this.qLTwSRg = new double[18];
        if (u080f.ca3iT != LNd998w.osx7Pl0E) {
            rtsRj(i10, i11, gU39Hcg, u080f, u080f2);
            return;
        }
        int i13 = gU39Hcg.rJCQt16;
        if (i13 == 1) {
            jAM6dcNA(gU39Hcg, u080f, u080f2);
        } else if (i13 != 2) {
            rJCQt16(gU39Hcg, u080f, u080f2);
        } else {
            oyaOvpOs(i10, i11, gU39Hcg, u080f, u080f2);
        }
    }
}
