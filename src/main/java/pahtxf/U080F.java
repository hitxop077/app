package pahtxf;

import androidx.camera.camera2.internal.compat.quirk.AutoFlashUnderExposedQuirk;
import androidx.camera.core.impl.DuA2vx;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class U080F {
    public boolean aXYSYCVY = false;
    public final boolean eszJ2B0a;

    public U080F(DuA2vx duA2vx) {
        this.eszJ2B0a = duA2vx.aXYSYCVY(AutoFlashUnderExposedQuirk.class) != null;
    }

    public void aXYSYCVY() {
        this.aXYSYCVY = true;
    }

    public boolean eLbhX59K(int i10) {
        return this.aXYSYCVY && i10 == 0 && this.eszJ2B0a;
    }

    public void eszJ2B0a() {
        this.aXYSYCVY = false;
    }
}
