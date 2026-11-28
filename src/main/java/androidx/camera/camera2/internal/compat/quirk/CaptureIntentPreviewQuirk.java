package androidx.camera.camera2.internal.compat.quirk;

import androidx.camera.core.impl.DuA2vx;
import androidx.camera.core.impl.S104V;
import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public interface CaptureIntentPreviewQuirk extends S104V {
    static boolean osx7Pl0E(DuA2vx duA2vx) {
        Iterator it2 = duA2vx.eLbhX59K(CaptureIntentPreviewQuirk.class).iterator();
        while (it2.hasNext()) {
            if (((CaptureIntentPreviewQuirk) it2.next()).eszJ2B0a()) {
                return true;
            }
        }
        return false;
    }

    default boolean eszJ2B0a() {
        return true;
    }
}
