package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Size;
import androidx.camera.camera2.internal.compat.GMtmhHQ;
import androidx.camera.camera2.internal.compat.ZTkvew3;
import androidx.camera.core.impl.S104V;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import nuw20tz.BcXKTU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class CamcorderProfileResolutionQuirk implements S104V {
    public List aXYSYCVY = null;
    public final ZTkvew3 eszJ2B0a;

    public CamcorderProfileResolutionQuirk(GMtmhHQ gMtmhHQ) {
        this.eszJ2B0a = gMtmhHQ.ivfTYNl();
    }

    public static boolean oZ7qYn(GMtmhHQ gMtmhHQ) {
        Integer num = (Integer) gMtmhHQ.eszJ2B0a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        return num != null && num.intValue() == 2;
    }

    public List dUI84() {
        if (this.aXYSYCVY == null) {
            Size[] sizeArrDUI84 = this.eszJ2B0a.dUI84(34);
            this.aXYSYCVY = sizeArrDUI84 != null ? Arrays.asList((Size[]) sizeArrDUI84.clone()) : Collections.EMPTY_LIST;
            BcXKTU.eszJ2B0a("CamcorderProfileResolutionQuirk", "mSupportedResolutions = " + this.aXYSYCVY);
        }
        return new ArrayList(this.aXYSYCVY);
    }
}
