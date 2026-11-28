package pahtxf;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.compat.quirk.CaptureIntentPreviewQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailedForVideoSnapshotQuirk;
import androidx.camera.core.impl.DuA2vx;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class RkdvoZ {
    public final boolean aXYSYCVY;
    public final boolean eszJ2B0a;

    public RkdvoZ(DuA2vx duA2vx) {
        this.eszJ2B0a = CaptureIntentPreviewQuirk.osx7Pl0E(duA2vx);
        this.aXYSYCVY = duA2vx.eszJ2B0a(ImageCaptureFailedForVideoSnapshotQuirk.class);
    }

    public Map eszJ2B0a(int i10) {
        if (i10 == 3 && this.eszJ2B0a) {
            HashMap map = new HashMap();
            map.put(CaptureRequest.CONTROL_CAPTURE_INTENT, 1);
            return Collections.unmodifiableMap(map);
        }
        if (i10 != 4 || !this.aXYSYCVY) {
            return Collections.EMPTY_MAP;
        }
        HashMap map2 = new HashMap();
        map2.put(CaptureRequest.CONTROL_CAPTURE_INTENT, 2);
        return Collections.unmodifiableMap(map2);
    }
}
