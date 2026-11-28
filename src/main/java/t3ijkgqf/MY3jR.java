package t3ijkgqf;

import android.graphics.Path;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class MY3jR {

    /* JADX INFO: renamed from: t3ijkgqf.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C2255MY3jR {
        public static Interpolator aXYSYCVY(Path path) {
            return new PathInterpolator(path);
        }

        public static Interpolator eszJ2B0a(float f10, float f11, float f12, float f13) {
            return new PathInterpolator(f10, f11, f12, f13);
        }
    }

    public static Interpolator aXYSYCVY(Path path) {
        return C2255MY3jR.aXYSYCVY(path);
    }

    public static Interpolator eszJ2B0a(float f10, float f11, float f12, float f13) {
        return C2255MY3jR.eszJ2B0a(f10, f11, f12, f13);
    }
}
