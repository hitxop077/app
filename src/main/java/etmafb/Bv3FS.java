package etmafb;

import android.graphics.Rect;
import android.view.View;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class Bv3FS implements Comparable {
    public static String[] tEbMphw = {"position", "x", "y", p497q7.SFMiYa.WIDTH, "height", "pathRotate"};
    public int gmzPK;
    public float gzG2nSGx;
    public float kEFka3;
    public float lw3QOa;
    public float nhkrxQ;
    public float qLTwSRg;
    public gyka8qtx.RFQ3AA8 sRtu3PUY;
    public float njNibPNp = 1.0f;
    public int vo5p9AUA = 0;
    public boolean zYD7SXW6 = false;
    public float xINpNt2d = 0.0f;
    public float fdmP9GD = 0.0f;
    public float vskcqLTQ = 0.0f;
    public float pz7TsV = 0.0f;
    public float dNE3s = 1.0f;
    public float i2VlO = 1.0f;
    public float zigsCJW = Float.NaN;
    public float ca3iT = Float.NaN;
    public float bBHqyf = 0.0f;
    public float xnFvJEz = 0.0f;
    public float cOkM2 = 0.0f;
    public int ytgMq = 0;
    public float aunfN = Float.NaN;
    public float lxTJQA = Float.NaN;
    public int c7YX1WU9 = -1;
    public LinkedHashMap unpHX = new LinkedHashMap();
    public int jac3rpKK = 0;
    public double[] egwiL = new double[18];
    public double[] hPPIn = new double[18];

    public void dUI84(androidx.constraintlayout.widget.RFQ3AA8.MY3jR mY3jR) {
        androidx.constraintlayout.widget.RFQ3AA8.LNd998w lNd998w = mY3jR.eLbhX59K;
        int i10 = lNd998w.eLbhX59K;
        this.vo5p9AUA = i10;
        int i11 = lNd998w.aXYSYCVY;
        this.gmzPK = i11;
        this.njNibPNp = (i11 == 0 || i10 != 0) ? lNd998w.zDWsfFRp : 0.0f;
        androidx.constraintlayout.widget.RFQ3AA8.N1vNRFSd n1vNRFSd = mY3jR.osx7Pl0E;
        this.zYD7SXW6 = n1vNRFSd.uTIfLNK0;
        this.xINpNt2d = n1vNRFSd.uYRSwDm;
        this.fdmP9GD = n1vNRFSd.aXYSYCVY;
        this.vskcqLTQ = n1vNRFSd.eLbhX59K;
        this.pz7TsV = n1vNRFSd.zDWsfFRp;
        this.dNE3s = n1vNRFSd.ivfTYNl;
        this.i2VlO = n1vNRFSd.osx7Pl0E;
        this.zigsCJW = n1vNRFSd.dUI84;
        this.ca3iT = n1vNRFSd.oZ7qYn;
        this.bBHqyf = n1vNRFSd.zPJpxWz;
        this.xnFvJEz = n1vNRFSd.qLLw0g;
        this.cOkM2 = n1vNRFSd.q1ORKN;
        this.sRtu3PUY = gyka8qtx.RFQ3AA8.eLbhX59K(mY3jR.zDWsfFRp.zDWsfFRp);
        androidx.constraintlayout.widget.RFQ3AA8.C0575RFQ3AA8 c0575rfq3aa8 = mY3jR.zDWsfFRp;
        this.aunfN = c0575rfq3aa8.rjljd6i;
        this.ytgMq = c0575rfq3aa8.osx7Pl0E;
        this.c7YX1WU9 = c0575rfq3aa8.aXYSYCVY;
        this.lxTJQA = mY3jR.eLbhX59K.ivfTYNl;
        for (String str : mY3jR.dUI84.keySet()) {
            androidx.constraintlayout.widget.MY3jR mY3jR2 = (androidx.constraintlayout.widget.MY3jR) mY3jR.dUI84.get(str);
            if (mY3jR2.osx7Pl0E()) {
                this.unpHX.put(str, mY3jR2);
            }
        }
    }

    public void eszJ2B0a(HashMap map, int i10) {
        for (String str : map.keySet()) {
            lmnzse.LNd998w lNd998w = (lmnzse.LNd998w) map.get(str);
            str.getClass();
            switch (str) {
                case "rotationX":
                    lNd998w.eLbhX59K(i10, Float.isNaN(this.vskcqLTQ) ? 0.0f : this.vskcqLTQ);
                    break;
                case "rotationY":
                    lNd998w.eLbhX59K(i10, Float.isNaN(this.pz7TsV) ? 0.0f : this.pz7TsV);
                    break;
                case "translationX":
                    lNd998w.eLbhX59K(i10, Float.isNaN(this.bBHqyf) ? 0.0f : this.bBHqyf);
                    break;
                case "translationY":
                    lNd998w.eLbhX59K(i10, Float.isNaN(this.xnFvJEz) ? 0.0f : this.xnFvJEz);
                    break;
                case "translationZ":
                    lNd998w.eLbhX59K(i10, Float.isNaN(this.cOkM2) ? 0.0f : this.cOkM2);
                    break;
                case "progress":
                    lNd998w.eLbhX59K(i10, Float.isNaN(this.lxTJQA) ? 0.0f : this.lxTJQA);
                    break;
                case "scaleX":
                    lNd998w.eLbhX59K(i10, Float.isNaN(this.dNE3s) ? 1.0f : this.dNE3s);
                    break;
                case "scaleY":
                    lNd998w.eLbhX59K(i10, Float.isNaN(this.i2VlO) ? 1.0f : this.i2VlO);
                    break;
                case "transformPivotX":
                    lNd998w.eLbhX59K(i10, Float.isNaN(this.zigsCJW) ? 0.0f : this.zigsCJW);
                    break;
                case "transformPivotY":
                    lNd998w.eLbhX59K(i10, Float.isNaN(this.ca3iT) ? 0.0f : this.ca3iT);
                    break;
                case "rotation":
                    lNd998w.eLbhX59K(i10, Float.isNaN(this.fdmP9GD) ? 0.0f : this.fdmP9GD);
                    break;
                case "elevation":
                    lNd998w.eLbhX59K(i10, Float.isNaN(this.xINpNt2d) ? 0.0f : this.xINpNt2d);
                    break;
                case "transitionPathRotate":
                    lNd998w.eLbhX59K(i10, Float.isNaN(this.aunfN) ? 0.0f : this.aunfN);
                    break;
                case "alpha":
                    lNd998w.eLbhX59K(i10, Float.isNaN(this.njNibPNp) ? 1.0f : this.njNibPNp);
                    break;
                default:
                    if (!str.startsWith("CUSTOM")) {
                        break;
                    } else {
                        String str2 = str.split(",")[1];
                        if (this.unpHX.containsKey(str2)) {
                            androidx.constraintlayout.widget.MY3jR mY3jR = (androidx.constraintlayout.widget.MY3jR) this.unpHX.get(str2);
                            if (lNd998w instanceof lmnzse.LNd998w.AAnYcst) {
                                ((lmnzse.LNd998w.AAnYcst) lNd998w).rjljd6i(i10, mY3jR);
                            } else {
                                mY3jR.zDWsfFRp();
                                Objects.toString(lNd998w);
                            }
                        }
                        break;
                    }
                    break;
            }
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: oZ7qYn, reason: merged with bridge method [inline-methods] */
    public int compareTo(Bv3FS bv3FS) {
        return Float.compare(this.lw3QOa, bv3FS.lw3QOa);
    }

    public void osx7Pl0E(View view) {
        this.gmzPK = view.getVisibility();
        this.njNibPNp = view.getVisibility() != 0 ? 0.0f : view.getAlpha();
        this.zYD7SXW6 = false;
        this.xINpNt2d = view.getElevation();
        this.fdmP9GD = view.getRotation();
        this.vskcqLTQ = view.getRotationX();
        this.pz7TsV = view.getRotationY();
        this.dNE3s = view.getScaleX();
        this.i2VlO = view.getScaleY();
        this.zigsCJW = view.getPivotX();
        this.ca3iT = view.getPivotY();
        this.bBHqyf = view.getTranslationX();
        this.xnFvJEz = view.getTranslationY();
        this.cOkM2 = view.getTranslationZ();
    }

    public void q1ORKN(Rect rect, androidx.constraintlayout.widget.RFQ3AA8 rfq3aa8, int i10, int i11) {
        qLLw0g(rect.left, rect.top, rect.width(), rect.height());
        dUI84(rfq3aa8.jdF33N(i11));
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        return;
                    }
                }
            }
            float f10 = this.fdmP9GD + 90.0f;
            this.fdmP9GD = f10;
            if (f10 > 180.0f) {
                this.fdmP9GD = f10 - 360.0f;
                return;
            }
            return;
        }
        this.fdmP9GD -= 90.0f;
    }

    public void qLLw0g(float f10, float f11, float f12, float f13) {
        this.qLTwSRg = f10;
        this.kEFka3 = f11;
        this.nhkrxQ = f12;
        this.gzG2nSGx = f13;
    }

    public final boolean rjljd6i(float f10, float f11) {
        if (Float.isNaN(f10) || Float.isNaN(f11)) {
            return Float.isNaN(f10) != Float.isNaN(f11);
        }
        return Math.abs(f10 - f11) > 1.0E-6f;
    }

    public void uTIfLNK0(View view) {
        qLLw0g(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        osx7Pl0E(view);
    }

    public void zPJpxWz(Bv3FS bv3FS, HashSet hashSet) {
        if (rjljd6i(this.njNibPNp, bv3FS.njNibPNp)) {
            hashSet.add("alpha");
        }
        if (rjljd6i(this.xINpNt2d, bv3FS.xINpNt2d)) {
            hashSet.add("elevation");
        }
        int i10 = this.gmzPK;
        int i11 = bv3FS.gmzPK;
        if (i10 != i11 && this.vo5p9AUA == 0 && (i10 == 0 || i11 == 0)) {
            hashSet.add("alpha");
        }
        if (rjljd6i(this.fdmP9GD, bv3FS.fdmP9GD)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.aunfN) || !Float.isNaN(bv3FS.aunfN)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.lxTJQA) || !Float.isNaN(bv3FS.lxTJQA)) {
            hashSet.add("progress");
        }
        if (rjljd6i(this.vskcqLTQ, bv3FS.vskcqLTQ)) {
            hashSet.add("rotationX");
        }
        if (rjljd6i(this.pz7TsV, bv3FS.pz7TsV)) {
            hashSet.add("rotationY");
        }
        if (rjljd6i(this.zigsCJW, bv3FS.zigsCJW)) {
            hashSet.add("transformPivotX");
        }
        if (rjljd6i(this.ca3iT, bv3FS.ca3iT)) {
            hashSet.add("transformPivotY");
        }
        if (rjljd6i(this.dNE3s, bv3FS.dNE3s)) {
            hashSet.add("scaleX");
        }
        if (rjljd6i(this.i2VlO, bv3FS.i2VlO)) {
            hashSet.add("scaleY");
        }
        if (rjljd6i(this.bBHqyf, bv3FS.bBHqyf)) {
            hashSet.add("translationX");
        }
        if (rjljd6i(this.xnFvJEz, bv3FS.xnFvJEz)) {
            hashSet.add("translationY");
        }
        if (rjljd6i(this.cOkM2, bv3FS.cOkM2)) {
            hashSet.add("translationZ");
        }
    }
}
