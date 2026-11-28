package lmnzse;

import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class RFQ3AA8 extends gyka8qtx.N1vNRFSd {

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst extends RFQ3AA8 {
        public float[] oZ7qYn = new float[1];
        public androidx.constraintlayout.widget.MY3jR rjljd6i;

        @Override // lmnzse.RFQ3AA8
        public void dUI84(View view, float f10) {
            this.oZ7qYn[0] = eszJ2B0a(f10);
            lmnzse.MY3jR.aXYSYCVY(this.rjljd6i, view, this.oZ7qYn);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class Bv3FS extends RFQ3AA8 {
        @Override // lmnzse.RFQ3AA8
        public void dUI84(View view, float f10) {
            view.setTranslationY(eszJ2B0a(f10));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class GU39Hcg extends RFQ3AA8 {
        @Override // lmnzse.RFQ3AA8
        public void dUI84(View view, float f10) {
            view.setRotationY(eszJ2B0a(f10));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class HicDZW extends RFQ3AA8 {
        @Override // lmnzse.RFQ3AA8
        public void dUI84(View view, float f10) {
            view.setScaleX(eszJ2B0a(f10));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class JQAVH extends RFQ3AA8 {
        @Override // lmnzse.RFQ3AA8
        public void dUI84(View view, float f10) {
            view.setScaleY(eszJ2B0a(f10));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class Lx1jI extends RFQ3AA8 {
        @Override // lmnzse.RFQ3AA8
        public void dUI84(View view, float f10) {
            view.setTranslationX(eszJ2B0a(f10));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends RFQ3AA8 {
        @Override // lmnzse.RFQ3AA8
        public void dUI84(View view, float f10) {
            view.setAlpha(eszJ2B0a(f10));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class N1vNRFSd extends RFQ3AA8 {
        public boolean oZ7qYn = false;

        @Override // lmnzse.RFQ3AA8
        public void dUI84(View view, float f10) {
            Method method;
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(eszJ2B0a(f10));
                return;
            }
            if (this.oZ7qYn) {
                return;
            }
            try {
                method = view.getClass().getMethod("setProgress", Float.TYPE);
            } catch (NoSuchMethodException unused) {
                this.oZ7qYn = true;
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

    /* JADX INFO: renamed from: lmnzse.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C1553RFQ3AA8 extends RFQ3AA8 {
        @Override // lmnzse.RFQ3AA8
        public void dUI84(View view, float f10) {
            view.setElevation(eszJ2B0a(f10));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class VVpVRy extends RFQ3AA8 {
        @Override // lmnzse.RFQ3AA8
        public void dUI84(View view, float f10) {
            view.setTranslationZ(eszJ2B0a(f10));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class W7Cnq5 extends RFQ3AA8 {
        @Override // lmnzse.RFQ3AA8
        public void dUI84(View view, float f10) {
            view.setRotationX(eszJ2B0a(f10));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class XbU7b extends RFQ3AA8 {
        @Override // lmnzse.RFQ3AA8
        public void dUI84(View view, float f10) {
            view.setRotation(eszJ2B0a(f10));
        }
    }

    public static RFQ3AA8 osx7Pl0E(String str) {
        if (str.startsWith("CUSTOM")) {
            return new AAnYcst();
        }
        switch (str) {
            case "rotationX":
                return new W7Cnq5();
            case "rotationY":
                return new GU39Hcg();
            case "translationX":
                return new Lx1jI();
            case "translationY":
                return new Bv3FS();
            case "translationZ":
                return new VVpVRy();
            case "progress":
                return new N1vNRFSd();
            case "scaleX":
                return new HicDZW();
            case "scaleY":
                return new JQAVH();
            case "waveVariesBy":
                return new MY3jR();
            case "rotation":
                return new XbU7b();
            case "elevation":
                return new C1553RFQ3AA8();
            case "transitionPathRotate":
                return new LNd998w();
            case "alpha":
                return new MY3jR();
            case "waveOffset":
                return new MY3jR();
            default:
                return null;
        }
    }

    public abstract void dUI84(View view, float f10);

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w extends RFQ3AA8 {
        public void oZ7qYn(View view, float f10, double d10, double d11) {
            view.setRotation(eszJ2B0a(f10) + ((float) Math.toDegrees(Math.atan2(d11, d10))));
        }

        @Override // lmnzse.RFQ3AA8
        public void dUI84(View view, float f10) {
        }
    }
}
