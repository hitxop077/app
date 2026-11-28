package lmnzse;

import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import gyka8qtx.U080F;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class XbU7b extends U080F {

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst extends XbU7b {
        public float[] mTWLV;
        public String q1ORKN;
        public SparseArray uTIfLNK0;
        public SparseArray uYRSwDm = new SparseArray();
        public float[] yxejkub;

        public AAnYcst(String str, SparseArray sparseArray) {
            this.q1ORKN = str.split(",")[1];
            this.uTIfLNK0 = sparseArray;
        }

        @Override // lmnzse.XbU7b
        public boolean oZ7qYn(View view, float f10, long j10, gyka8qtx.LNd998w lNd998w) {
            this.eszJ2B0a.ivfTYNl(f10, this.yxejkub);
            float[] fArr = this.yxejkub;
            float f11 = fArr[fArr.length - 2];
            float f12 = fArr[fArr.length - 1];
            long j11 = j10 - this.rjljd6i;
            if (Float.isNaN(this.zPJpxWz)) {
                float fEszJ2B0a = lNd998w.eszJ2B0a(view, this.q1ORKN, 0);
                this.zPJpxWz = fEszJ2B0a;
                if (Float.isNaN(fEszJ2B0a)) {
                    this.zPJpxWz = 0.0f;
                }
            }
            float f13 = (float) ((((double) this.zPJpxWz) + ((j11 * 1.0E-9d) * ((double) f11))) % 1.0d);
            this.zPJpxWz = f13;
            this.rjljd6i = j10;
            float fEszJ2B0a2 = eszJ2B0a(f13);
            this.oZ7qYn = false;
            int i10 = 0;
            while (true) {
                float[] fArr2 = this.mTWLV;
                if (i10 >= fArr2.length) {
                    break;
                }
                boolean z10 = this.oZ7qYn;
                float f14 = this.yxejkub[i10];
                this.oZ7qYn = z10 | (((double) f14) != 0.0d);
                fArr2[i10] = (f14 * fEszJ2B0a2) + f12;
                i10++;
            }
            lmnzse.MY3jR.aXYSYCVY((androidx.constraintlayout.widget.MY3jR) this.uTIfLNK0.valueAt(0), view, this.mTWLV);
            if (f11 != 0.0f) {
                this.oZ7qYn = true;
            }
            return this.oZ7qYn;
        }

        @Override // gyka8qtx.U080F
        public void zDWsfFRp(int i10) {
            int size = this.uTIfLNK0.size();
            int iDUI84 = ((androidx.constraintlayout.widget.MY3jR) this.uTIfLNK0.valueAt(0)).dUI84();
            double[] dArr = new double[size];
            int i11 = iDUI84 + 2;
            this.yxejkub = new float[i11];
            this.mTWLV = new float[iDUI84];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, i11);
            for (int i12 = 0; i12 < size; i12++) {
                int iKeyAt = this.uTIfLNK0.keyAt(i12);
                androidx.constraintlayout.widget.MY3jR mY3jR = (androidx.constraintlayout.widget.MY3jR) this.uTIfLNK0.valueAt(i12);
                float[] fArr = (float[]) this.uYRSwDm.valueAt(i12);
                dArr[i12] = ((double) iKeyAt) * 0.01d;
                mY3jR.ivfTYNl(this.yxejkub);
                int i13 = 0;
                while (true) {
                    float[] fArr2 = this.yxejkub;
                    if (i13 < fArr2.length) {
                        dArr2[i12][i13] = fArr2[i13];
                        i13++;
                    }
                }
                double[] dArr3 = dArr2[i12];
                dArr3[iDUI84] = fArr[0];
                dArr3[iDUI84 + 1] = fArr[1];
            }
            this.eszJ2B0a = gyka8qtx.AAnYcst.eszJ2B0a(i10, dArr, dArr2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class Bv3FS extends XbU7b {
        @Override // lmnzse.XbU7b
        public boolean oZ7qYn(View view, float f10, long j10, gyka8qtx.LNd998w lNd998w) {
            view.setTranslationY(ivfTYNl(f10, j10, view, lNd998w));
            return this.oZ7qYn;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class GU39Hcg extends XbU7b {
        @Override // lmnzse.XbU7b
        public boolean oZ7qYn(View view, float f10, long j10, gyka8qtx.LNd998w lNd998w) {
            view.setRotationY(ivfTYNl(f10, j10, view, lNd998w));
            return this.oZ7qYn;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class HicDZW extends XbU7b {
        @Override // lmnzse.XbU7b
        public boolean oZ7qYn(View view, float f10, long j10, gyka8qtx.LNd998w lNd998w) {
            view.setScaleX(ivfTYNl(f10, j10, view, lNd998w));
            return this.oZ7qYn;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class JQAVH extends XbU7b {
        @Override // lmnzse.XbU7b
        public boolean oZ7qYn(View view, float f10, long j10, gyka8qtx.LNd998w lNd998w) {
            view.setScaleY(ivfTYNl(f10, j10, view, lNd998w));
            return this.oZ7qYn;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w extends XbU7b {
        @Override // lmnzse.XbU7b
        public boolean oZ7qYn(View view, float f10, long j10, gyka8qtx.LNd998w lNd998w) {
            return this.oZ7qYn;
        }

        public boolean rjljd6i(View view, gyka8qtx.LNd998w lNd998w, float f10, long j10, double d10, double d11) {
            view.setRotation(ivfTYNl(f10, j10, view, lNd998w) + ((float) Math.toDegrees(Math.atan2(d11, d10))));
            return this.oZ7qYn;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class Lx1jI extends XbU7b {
        @Override // lmnzse.XbU7b
        public boolean oZ7qYn(View view, float f10, long j10, gyka8qtx.LNd998w lNd998w) {
            view.setTranslationX(ivfTYNl(f10, j10, view, lNd998w));
            return this.oZ7qYn;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends XbU7b {
        @Override // lmnzse.XbU7b
        public boolean oZ7qYn(View view, float f10, long j10, gyka8qtx.LNd998w lNd998w) {
            view.setAlpha(ivfTYNl(f10, j10, view, lNd998w));
            return this.oZ7qYn;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class N1vNRFSd extends XbU7b {
        public boolean q1ORKN = false;

        @Override // lmnzse.XbU7b
        public boolean oZ7qYn(View view, float f10, long j10, gyka8qtx.LNd998w lNd998w) {
            N1vNRFSd n1vNRFSd;
            Method method;
            if (view instanceof MotionLayout) {
                n1vNRFSd = this;
                ((MotionLayout) view).setProgress(n1vNRFSd.ivfTYNl(f10, j10, view, lNd998w));
            } else {
                n1vNRFSd = this;
                if (n1vNRFSd.q1ORKN) {
                    return false;
                }
                try {
                    method = view.getClass().getMethod("setProgress", Float.TYPE);
                } catch (NoSuchMethodException unused) {
                    n1vNRFSd.q1ORKN = true;
                    method = null;
                }
                if (method != null) {
                    try {
                        method.invoke(view, Float.valueOf(n1vNRFSd.ivfTYNl(f10, j10, view, lNd998w)));
                    } catch (IllegalAccessException | InvocationTargetException unused2) {
                    }
                }
            }
            return n1vNRFSd.oZ7qYn;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 extends XbU7b {
        @Override // lmnzse.XbU7b
        public boolean oZ7qYn(View view, float f10, long j10, gyka8qtx.LNd998w lNd998w) {
            view.setElevation(ivfTYNl(f10, j10, view, lNd998w));
            return this.oZ7qYn;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class VVpVRy extends XbU7b {
        @Override // lmnzse.XbU7b
        public boolean oZ7qYn(View view, float f10, long j10, gyka8qtx.LNd998w lNd998w) {
            view.setTranslationZ(ivfTYNl(f10, j10, view, lNd998w));
            return this.oZ7qYn;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class W7Cnq5 extends XbU7b {
        @Override // lmnzse.XbU7b
        public boolean oZ7qYn(View view, float f10, long j10, gyka8qtx.LNd998w lNd998w) {
            view.setRotationX(ivfTYNl(f10, j10, view, lNd998w));
            return this.oZ7qYn;
        }
    }

    /* JADX INFO: renamed from: lmnzse.XbU7b$XbU7b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C1554XbU7b extends XbU7b {
        @Override // lmnzse.XbU7b
        public boolean oZ7qYn(View view, float f10, long j10, gyka8qtx.LNd998w lNd998w) {
            view.setRotation(ivfTYNl(f10, j10, view, lNd998w));
            return this.oZ7qYn;
        }
    }

    public static XbU7b dUI84(String str, long j10) {
        XbU7b w7Cnq5;
        str.getClass();
        switch (str) {
            case "rotationX":
                w7Cnq5 = new W7Cnq5();
                break;
            case "rotationY":
                w7Cnq5 = new GU39Hcg();
                break;
            case "translationX":
                w7Cnq5 = new Lx1jI();
                break;
            case "translationY":
                w7Cnq5 = new Bv3FS();
                break;
            case "translationZ":
                w7Cnq5 = new VVpVRy();
                break;
            case "progress":
                w7Cnq5 = new N1vNRFSd();
                break;
            case "scaleX":
                w7Cnq5 = new HicDZW();
                break;
            case "scaleY":
                w7Cnq5 = new JQAVH();
                break;
            case "rotation":
                w7Cnq5 = new C1554XbU7b();
                break;
            case "elevation":
                w7Cnq5 = new RFQ3AA8();
                break;
            case "transitionPathRotate":
                w7Cnq5 = new LNd998w();
                break;
            case "alpha":
                w7Cnq5 = new MY3jR();
                break;
            default:
                return null;
        }
        w7Cnq5.aXYSYCVY(j10);
        return w7Cnq5;
    }

    public static XbU7b osx7Pl0E(String str, SparseArray sparseArray) {
        return new AAnYcst(str, sparseArray);
    }

    public float ivfTYNl(float f10, long j10, View view, gyka8qtx.LNd998w lNd998w) {
        this.eszJ2B0a.ivfTYNl(f10, this.dUI84);
        float[] fArr = this.dUI84;
        float f11 = fArr[1];
        if (f11 == 0.0f) {
            this.oZ7qYn = false;
            return fArr[2];
        }
        if (Float.isNaN(this.zPJpxWz)) {
            float fEszJ2B0a = lNd998w.eszJ2B0a(view, this.osx7Pl0E, 0);
            this.zPJpxWz = fEszJ2B0a;
            if (Float.isNaN(fEszJ2B0a)) {
                this.zPJpxWz = 0.0f;
            }
        }
        float f12 = (float) ((((double) this.zPJpxWz) + (((j10 - this.rjljd6i) * 1.0E-9d) * ((double) f11))) % 1.0d);
        this.zPJpxWz = f12;
        lNd998w.aXYSYCVY(view, this.osx7Pl0E, 0, f12);
        this.rjljd6i = j10;
        float f13 = this.dUI84[0];
        float fEszJ2B0a2 = (eszJ2B0a(this.zPJpxWz) * f13) + this.dUI84[2];
        this.oZ7qYn = (f13 == 0.0f && f11 == 0.0f) ? false : true;
        return fEszJ2B0a2;
    }

    public abstract boolean oZ7qYn(View view, float f10, long j10, gyka8qtx.LNd998w lNd998w);
}
