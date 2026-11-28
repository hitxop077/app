package w1kfa9;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class UhFXwfhx {
    public static boolean eszJ2B0a(androidx.camera.camera2.internal.compat.CWlPQz9u cWlPQz9u, String str) throws nuw20tz.ROakya {
        if ("robolectric".equals(Build.FINGERPRINT)) {
            return true;
        }
        try {
            int[] iArr = (int[]) cWlPQz9u.eLbhX59K(str).eszJ2B0a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
            if (iArr != null) {
                for (int i10 : iArr) {
                    if (i10 == 0) {
                        return true;
                    }
                }
            }
            return false;
        } catch (androidx.camera.camera2.internal.compat.GU39Hcg e10) {
            throw new nuw20tz.ROakya(S104V.eszJ2B0a(e10));
        }
    }
}
