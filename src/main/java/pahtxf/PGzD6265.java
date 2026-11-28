package pahtxf;

import androidx.camera.camera2.internal.compat.quirk.TorchFlashRequiredFor3aUpdateQuirk;
import androidx.camera.core.impl.DuA2vx;
import nuw20tz.BcXKTU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class PGzD6265 {
    public final TorchFlashRequiredFor3aUpdateQuirk eszJ2B0a;

    public PGzD6265(DuA2vx duA2vx) {
        this.eszJ2B0a = (TorchFlashRequiredFor3aUpdateQuirk) duA2vx.aXYSYCVY(TorchFlashRequiredFor3aUpdateQuirk.class);
    }

    public boolean eszJ2B0a() {
        TorchFlashRequiredFor3aUpdateQuirk torchFlashRequiredFor3aUpdateQuirk = this.eszJ2B0a;
        boolean z10 = torchFlashRequiredFor3aUpdateQuirk != null && torchFlashRequiredFor3aUpdateQuirk.zPJpxWz();
        BcXKTU.eszJ2B0a("UseFlashModeTorchFor3aUpdate", "shouldUseFlashModeTorch: " + z10);
        return z10;
    }
}
