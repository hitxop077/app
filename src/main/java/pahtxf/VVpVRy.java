package pahtxf;

import android.graphics.PointF;
import androidx.camera.camera2.internal.compat.quirk.AfRegionFlipHorizontallyQuirk;
import androidx.camera.core.impl.DuA2vx;
import nuw20tz.ZIAa4n;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class VVpVRy {
    public final DuA2vx eszJ2B0a;

    public VVpVRy(DuA2vx duA2vx) {
        this.eszJ2B0a = duA2vx;
    }

    public PointF eszJ2B0a(ZIAa4n zIAa4n, int i10) {
        return (i10 == 1 && this.eszJ2B0a.eszJ2B0a(AfRegionFlipHorizontallyQuirk.class)) ? new PointF(1.0f - zIAa4n.eLbhX59K(), zIAa4n.zDWsfFRp()) : new PointF(zIAa4n.eLbhX59K(), zIAa4n.zDWsfFRp());
    }
}
