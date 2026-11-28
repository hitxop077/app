package pahtxf;

import android.hardware.camera2.CaptureRequest;
import android.util.Rational;
import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.PreviewPixelHDRnetQuirk;
import androidx.camera.core.impl.EzDLb;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class VI3TfJlk {
    public static final Rational eszJ2B0a = new Rational(16, 9);

    public static void aXYSYCVY(Size size, EzDLb.AAnYcst aAnYcst) {
        if (((PreviewPixelHDRnetQuirk) h0lz8lnm.N1vNRFSd.aXYSYCVY(PreviewPixelHDRnetQuirk.class)) == null || eszJ2B0a(size, eszJ2B0a)) {
            return;
        }
        n0wir8t.MY3jR.C1570MY3jR c1570MY3jR = new n0wir8t.MY3jR.C1570MY3jR();
        c1570MY3jR.osx7Pl0E(CaptureRequest.TONEMAP_MODE, 2);
        aAnYcst.dUI84(c1570MY3jR.eszJ2B0a());
    }

    public static boolean eszJ2B0a(Size size, Rational rational) {
        return rational.equals(new Rational(size.getWidth(), size.getHeight()));
    }
}
