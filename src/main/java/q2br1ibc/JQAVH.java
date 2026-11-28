package q2br1ibc;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.internal.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class JQAVH {
    public static N1vNRFSd aXYSYCVY() {
        return new VVpVRy();
    }

    public static W7Cnq5 eLbhX59K() {
        return new W7Cnq5();
    }

    public static N1vNRFSd eszJ2B0a(int i10) {
        if (i10 != 0) {
            return i10 != 1 ? aXYSYCVY() : new XbU7b();
        }
        return new VVpVRy();
    }

    public static void ivfTYNl(View view) {
        Drawable background = view.getBackground();
        if (background instanceof HicDZW) {
            osx7Pl0E(view, (HicDZW) background);
        }
    }

    public static void osx7Pl0E(View view, HicDZW hicDZW) {
        if (hicDZW.rrOpSI()) {
            hicDZW.baBvqf(ZKBAd.uTIfLNK0(view));
        }
    }

    public static void zDWsfFRp(View view, float f10) {
        Drawable background = view.getBackground();
        if (background instanceof HicDZW) {
            ((HicDZW) background).akPTh9t(f10);
        }
    }
}
