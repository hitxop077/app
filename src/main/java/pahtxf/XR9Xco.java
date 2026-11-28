package pahtxf;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.compat.quirk.StillCaptureFlashStopRepeatingQuirk;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class XR9Xco {
    public final boolean eszJ2B0a;

    public XR9Xco() {
        this.eszJ2B0a = ((StillCaptureFlashStopRepeatingQuirk) h0lz8lnm.N1vNRFSd.aXYSYCVY(StillCaptureFlashStopRepeatingQuirk.class)) != null;
    }

    public boolean eszJ2B0a(List list, boolean z10) {
        if (this.eszJ2B0a && z10) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                int iIntValue = ((Integer) ((CaptureRequest) it2.next()).get(CaptureRequest.CONTROL_AE_MODE)).intValue();
                if (iIntValue == 2 || iIntValue == 3) {
                    return true;
                }
            }
        }
        return false;
    }
}
