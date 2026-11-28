package androidx.camera.core.internal.compat.quirk;

import androidx.camera.core.impl.DuA2vx;
import androidx.camera.core.impl.S104V;
import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface SurfaceProcessingQuirk extends S104V {
    static boolean eLbhX59K(DuA2vx duA2vx) {
        Iterator it2 = duA2vx.eLbhX59K(SurfaceProcessingQuirk.class).iterator();
        while (it2.hasNext()) {
            if (((SurfaceProcessingQuirk) it2.next()).aXYSYCVY()) {
                return true;
            }
        }
        return false;
    }

    default boolean aXYSYCVY() {
        return true;
    }
}
