package pahtxf;

import androidx.camera.camera2.internal.compat.quirk.ConfigureSurfaceToSecondarySessionFailQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewOrientationIncorrectQuirk;
import androidx.camera.camera2.internal.compat.quirk.TextureViewIsClosedQuirk;
import androidx.camera.core.impl.BcXKTU;
import androidx.camera.core.impl.DuA2vx;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class HicDZW {
    public final boolean aXYSYCVY;
    public final boolean eLbhX59K;
    public final boolean eszJ2B0a;

    public HicDZW(DuA2vx duA2vx, DuA2vx duA2vx2) {
        this.eszJ2B0a = duA2vx2.eszJ2B0a(TextureViewIsClosedQuirk.class);
        this.aXYSYCVY = duA2vx.eszJ2B0a(PreviewOrientationIncorrectQuirk.class);
        this.eLbhX59K = duA2vx.eszJ2B0a(ConfigureSurfaceToSecondarySessionFailQuirk.class);
    }

    public boolean aXYSYCVY() {
        return this.eszJ2B0a || this.aXYSYCVY || this.eLbhX59K;
    }

    public void eszJ2B0a(List list) {
        if (!aXYSYCVY() || list == null) {
            return;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ((BcXKTU) it2.next()).zDWsfFRp();
        }
        nuw20tz.BcXKTU.eszJ2B0a("ForceCloseDeferrableSurface", "deferrableSurface closed");
    }
}
