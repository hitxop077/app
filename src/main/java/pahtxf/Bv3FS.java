package pahtxf;

import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.ExtraCroppingQuirk;
import androidx.camera.core.impl.S9Hj6Bxi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class Bv3FS {
    public final ExtraCroppingQuirk eszJ2B0a;

    public Bv3FS() {
        this((ExtraCroppingQuirk) h0lz8lnm.N1vNRFSd.aXYSYCVY(ExtraCroppingQuirk.class));
    }

    public Size eszJ2B0a(Size size) {
        Size sizeDUI84;
        ExtraCroppingQuirk extraCroppingQuirk = this.eszJ2B0a;
        return (extraCroppingQuirk == null || (sizeDUI84 = extraCroppingQuirk.dUI84(S9Hj6Bxi.LNd998w.PRIV)) == null || sizeDUI84.getWidth() * sizeDUI84.getHeight() <= size.getWidth() * size.getHeight()) ? size : sizeDUI84;
    }

    public Bv3FS(ExtraCroppingQuirk extraCroppingQuirk) {
        this.eszJ2B0a = extraCroppingQuirk;
    }
}
