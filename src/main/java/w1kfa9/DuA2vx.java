package w1kfa9;

import android.hardware.camera2.CameraCaptureSession;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class DuA2vx {
    public static void aXYSYCVY(androidx.camera.core.impl.NUIvmoc nUIvmoc, List list) {
        if (nUIvmoc instanceof androidx.camera.core.impl.O5Z56VT6.MY3jR) {
            Iterator it2 = ((androidx.camera.core.impl.O5Z56VT6.MY3jR) nUIvmoc).ivfTYNl().iterator();
            while (it2.hasNext()) {
                aXYSYCVY((androidx.camera.core.impl.NUIvmoc) it2.next(), list);
            }
        } else if (nUIvmoc instanceof MHwrO) {
            list.add(((MHwrO) nUIvmoc).osx7Pl0E());
        } else {
            list.add(new Xad7syi(nUIvmoc));
        }
    }

    public static CameraCaptureSession.CaptureCallback eszJ2B0a(androidx.camera.core.impl.NUIvmoc nUIvmoc) {
        if (nUIvmoc == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        aXYSYCVY(nUIvmoc, arrayList);
        return arrayList.size() == 1 ? (CameraCaptureSession.CaptureCallback) arrayList.get(0) : ZnYtB8l.eszJ2B0a(arrayList);
    }
}
