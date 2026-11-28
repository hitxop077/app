package n31mu2;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.os.Build;
import androidx.camera.camera2.internal.compat.GMtmhHQ;
import java.util.Set;
import nuw20tz.AfGFIA;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XbU7b {
    public final MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface MY3jR {
        Set aXYSYCVY();

        Set eLbhX59K(AfGFIA afGFIA);

        DynamicRangeProfiles eszJ2B0a();
    }

    public XbU7b(MY3jR mY3jR) {
        this.eszJ2B0a = mY3jR;
    }

    public static XbU7b eszJ2B0a(GMtmhHQ gMtmhHQ) {
        XbU7b xbU7bIvfTYNl = Build.VERSION.SDK_INT >= 33 ? ivfTYNl(n0wir8t.Lx1jI.eszJ2B0a(gMtmhHQ.eszJ2B0a(CameraCharacteristics.REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES))) : null;
        return xbU7bIvfTYNl == null ? GU39Hcg.eszJ2B0a : xbU7bIvfTYNl;
    }

    public static XbU7b ivfTYNl(DynamicRangeProfiles dynamicRangeProfiles) {
        if (dynamicRangeProfiles == null) {
            return null;
        }
        wodoxfe.HicDZW.zPJpxWz(Build.VERSION.SDK_INT >= 33, "DynamicRangeProfiles can only be converted to DynamicRangesCompat on API 33 or higher.");
        return new XbU7b(new W7Cnq5(dynamicRangeProfiles));
    }

    public Set aXYSYCVY(AfGFIA afGFIA) {
        return this.eszJ2B0a.eLbhX59K(afGFIA);
    }

    public Set eLbhX59K() {
        return this.eszJ2B0a.aXYSYCVY();
    }

    public DynamicRangeProfiles zDWsfFRp() {
        wodoxfe.HicDZW.zPJpxWz(Build.VERSION.SDK_INT >= 33, "DynamicRangesCompat can only be converted to DynamicRangeProfiles on API 33 or higher.");
        return this.eszJ2B0a.eszJ2B0a();
    }
}
