package pahtxf;

import androidx.camera.camera2.internal.compat.quirk.CrashWhenTakingPhotoWithAutoFlashAEModeQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailWithAutoFlashQuirk;
import androidx.camera.core.impl.DuA2vx;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MY3jR {
    public final boolean aXYSYCVY;
    public final boolean eszJ2B0a;

    public MY3jR(DuA2vx duA2vx) {
        this.eszJ2B0a = duA2vx.eszJ2B0a(ImageCaptureFailWithAutoFlashQuirk.class);
        this.aXYSYCVY = h0lz8lnm.N1vNRFSd.aXYSYCVY(CrashWhenTakingPhotoWithAutoFlashAEModeQuirk.class) != null;
    }

    public int eszJ2B0a(int i10) {
        if ((this.eszJ2B0a || this.aXYSYCVY) && i10 == 2) {
            return 1;
        }
        return i10;
    }
}
