package lmnzse;

import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class LNd998w extends gyka8qtx.JQAVH {

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst extends LNd998w {
        public SparseArray dUI84;
        public float[] oZ7qYn;
        public String osx7Pl0E;

        public AAnYcst(String str, SparseArray sparseArray) {
            this.osx7Pl0E = str.split(",")[1];
            this.dUI84 = sparseArray;
        }

        @Override // gyka8qtx.JQAVH
        public void eLbhX59K(int i10, float f10) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
        }

        @Override // gyka8qtx.JQAVH
        public void ivfTYNl(int i10) {
            int size = this.dUI84.size();
            int iDUI84 = ((androidx.constraintlayout.widget.MY3jR) this.dUI84.valueAt(0)).dUI84();
            double[] dArr = new double[size];
            this.oZ7qYn = new float[iDUI84];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, iDUI84);
            for (int i11 = 0; i11 < size; i11++) {
                int iKeyAt = this.dUI84.keyAt(i11);
                androidx.constraintlayout.widget.MY3jR mY3jR = (androidx.constraintlayout.widget.MY3jR) this.dUI84.valueAt(i11);
                dArr[i11] = ((double) iKeyAt) * 0.01d;
                mY3jR.ivfTYNl(this.oZ7qYn);
                int i12 = 0;
                while (true) {
                    float[] fArr = this.oZ7qYn;
                    if (i12 < fArr.length) {
                        dArr2[i11][i12] = fArr[i12];
                        i12++;
                    }
                }
            }
            this.eszJ2B0a = gyka8qtx.AAnYcst.eszJ2B0a(i10, dArr, dArr2);
        }

        @Override // lmnzse.LNd998w
        public void oZ7qYn(View view, float f10) {
            this.eszJ2B0a.ivfTYNl(f10, this.oZ7qYn);
            lmnzse.MY3jR.aXYSYCVY((androidx.constraintlayout.widget.MY3jR) this.dUI84.valueAt(0), view, this.oZ7qYn);
        }

        public void rjljd6i(int i10, androidx.constraintlayout.widget.MY3jR mY3jR) {
            this.dUI84.append(i10, mY3jR);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class Bv3FS extends LNd998w {
        @Override // lmnzse.LNd998w
        public void oZ7qYn(View view, float f10) {
            view.setScaleY(eszJ2B0a(f10));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class GU39Hcg extends LNd998w {
        @Override // lmnzse.LNd998w
        public void oZ7qYn(View view, float f10) {
            view.setRotation(eszJ2B0a(f10));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class HicDZW extends LNd998w {
        @Override // lmnzse.LNd998w
        public void oZ7qYn(View view, float f10) {
            view.setRotationX(eszJ2B0a(f10));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class JQAVH extends LNd998w {
        @Override // lmnzse.LNd998w
        public void oZ7qYn(View view, float f10) {
            view.setRotationY(eszJ2B0a(f10));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class Lx1jI extends LNd998w {
        @Override // lmnzse.LNd998w
        public void oZ7qYn(View view, float f10) {
            view.setScaleX(eszJ2B0a(f10));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends LNd998w {
        @Override // lmnzse.LNd998w
        public void oZ7qYn(View view, float f10) {
            view.setAlpha(eszJ2B0a(f10));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class N1vNRFSd extends LNd998w {
        @Override // lmnzse.LNd998w
        public void oZ7qYn(View view, float f10) {
            view.setPivotX(eszJ2B0a(f10));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 extends LNd998w {
        @Override // lmnzse.LNd998w
        public void oZ7qYn(View view, float f10) {
            view.setElevation(eszJ2B0a(f10));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class SFMiYa extends LNd998w {
        @Override // lmnzse.LNd998w
        public void oZ7qYn(View view, float f10) {
            view.setTranslationY(eszJ2B0a(f10));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class U080F extends LNd998w {
        @Override // lmnzse.LNd998w
        public void oZ7qYn(View view, float f10) {
            view.setTranslationZ(eszJ2B0a(f10));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class VVpVRy extends LNd998w {
        @Override // lmnzse.LNd998w
        public void oZ7qYn(View view, float f10) {
            view.setTranslationX(eszJ2B0a(f10));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class W7Cnq5 extends LNd998w {
        public boolean osx7Pl0E = false;

        @Override // lmnzse.LNd998w
        public void oZ7qYn(View view, float f10) {
            Method method;
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(eszJ2B0a(f10));
                return;
            }
            if (this.osx7Pl0E) {
                return;
            }
            try {
                method = view.getClass().getMethod("setProgress", Float.TYPE);
            } catch (NoSuchMethodException unused) {
                this.osx7Pl0E = true;
                method = null;
            }
            if (method != null) {
                try {
                    method.invoke(view, Float.valueOf(eszJ2B0a(f10)));
                } catch (IllegalAccessException | InvocationTargetException unused2) {
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class XbU7b extends LNd998w {
        @Override // lmnzse.LNd998w
        public void oZ7qYn(View view, float f10) {
            view.setPivotY(eszJ2B0a(f10));
        }
    }

    public static LNd998w dUI84(String str) {
        str.getClass();
        switch (str) {
            case "rotationX":
                return new HicDZW();
            case "rotationY":
                return new JQAVH();
            case "translationX":
                return new VVpVRy();
            case "translationY":
                return new SFMiYa();
            case "translationZ":
                return new U080F();
            case "progress":
                return new W7Cnq5();
            case "scaleX":
                return new Lx1jI();
            case "scaleY":
                return new Bv3FS();
            case "waveVariesBy":
                return new MY3jR();
            case "transformPivotX":
                return new N1vNRFSd();
            case "transformPivotY":
                return new XbU7b();
            case "rotation":
                return new GU39Hcg();
            case "elevation":
                return new RFQ3AA8();
            case "transitionPathRotate":
                return new C1551LNd998w();
            case "alpha":
                return new MY3jR();
            case "waveOffset":
                return new MY3jR();
            default:
                return null;
        }
    }

    public static LNd998w osx7Pl0E(String str, SparseArray sparseArray) {
        return new AAnYcst(str, sparseArray);
    }

    public abstract void oZ7qYn(View view, float f10);

    /* JADX INFO: renamed from: lmnzse.LNd998w$LNd998w, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C1551LNd998w extends LNd998w {
        public void rjljd6i(View view, float f10, double d10, double d11) {
            view.setRotation(eszJ2B0a(f10) + ((float) Math.toDegrees(Math.atan2(d11, d10))));
        }

        @Override // lmnzse.LNd998w
        public void oZ7qYn(View view, float f10) {
        }
    }
}
