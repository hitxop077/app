package androidx.core.view;

import android.graphics.Insets;
import android.os.Build;
import android.view.DisplayCutout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class NUIvmoc {
    public final DisplayCutout eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public static Insets eszJ2B0a(DisplayCutout displayCutout) {
            return displayCutout.getWaterfallInsets();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static int aXYSYCVY(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetLeft();
        }

        public static int eLbhX59K(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetRight();
        }

        public static int eszJ2B0a(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetBottom();
        }

        public static int zDWsfFRp(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetTop();
        }
    }

    public NUIvmoc(DisplayCutout displayCutout) {
        this.eszJ2B0a = displayCutout;
    }

    public static NUIvmoc osx7Pl0E(DisplayCutout displayCutout) {
        if (displayCutout == null) {
            return null;
        }
        return new NUIvmoc(displayCutout);
    }

    public int aXYSYCVY() {
        if (Build.VERSION.SDK_INT >= 28) {
            return MY3jR.aXYSYCVY(this.eszJ2B0a);
        }
        return 0;
    }

    public int eLbhX59K() {
        if (Build.VERSION.SDK_INT >= 28) {
            return MY3jR.eLbhX59K(this.eszJ2B0a);
        }
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || NUIvmoc.class != obj.getClass()) {
            return false;
        }
        return wodoxfe.LNd998w.eszJ2B0a(this.eszJ2B0a, ((NUIvmoc) obj).eszJ2B0a);
    }

    public int eszJ2B0a() {
        if (Build.VERSION.SDK_INT >= 28) {
            return MY3jR.eszJ2B0a(this.eszJ2B0a);
        }
        return 0;
    }

    public int hashCode() {
        DisplayCutout displayCutout = this.eszJ2B0a;
        if (displayCutout == null) {
            return 0;
        }
        return displayCutout.hashCode();
    }

    public xg1i86h.N1vNRFSd ivfTYNl() {
        return Build.VERSION.SDK_INT >= 30 ? xg1i86h.N1vNRFSd.ivfTYNl(AAnYcst.eszJ2B0a(this.eszJ2B0a)) : xg1i86h.N1vNRFSd.ivfTYNl;
    }

    public String toString() {
        return "DisplayCutoutCompat{" + this.eszJ2B0a + "}";
    }

    public int zDWsfFRp() {
        if (Build.VERSION.SDK_INT >= 28) {
            return MY3jR.zDWsfFRp(this.eszJ2B0a);
        }
        return 0;
    }
}
