package pahtxf;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.compat.quirk.ImageCapturePixelHDRPlusQuirk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class Lx1jI {
    public void eszJ2B0a(int i10, n0wir8t.MY3jR.C1570MY3jR c1570MY3jR) {
        if (((ImageCapturePixelHDRPlusQuirk) h0lz8lnm.N1vNRFSd.aXYSYCVY(ImageCapturePixelHDRPlusQuirk.class)) == null) {
            return;
        }
        if (i10 == 0) {
            c1570MY3jR.osx7Pl0E(CaptureRequest.CONTROL_ENABLE_ZSL, Boolean.TRUE);
        } else {
            if (i10 != 1) {
                return;
            }
            c1570MY3jR.osx7Pl0E(CaptureRequest.CONTROL_ENABLE_ZSL, Boolean.FALSE);
        }
    }
}
