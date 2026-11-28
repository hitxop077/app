package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraDevice;
import android.os.Handler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import nuw20tz.BcXKTU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class UvR31Td implements ZKBAd.MY3jR {
    public final Object aXYSYCVY;
    public final CameraDevice eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public final Handler eszJ2B0a;

        public MY3jR(Handler handler) {
            this.eszJ2B0a = handler;
        }
    }

    public UvR31Td(CameraDevice cameraDevice, Object obj) {
        this.eszJ2B0a = (CameraDevice) wodoxfe.HicDZW.dUI84(cameraDevice);
        this.aXYSYCVY = obj;
    }

    public static void aXYSYCVY(CameraDevice cameraDevice, List list) {
        String id2 = cameraDevice.getId();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            String strELbhX59K = ((n31mu2.JQAVH) it2.next()).eLbhX59K();
            if (strELbhX59K != null && !strELbhX59K.isEmpty()) {
                BcXKTU.q1ORKN("CameraDeviceCompat", "Camera " + id2 + ": Camera doesn't support physicalCameraId " + strELbhX59K + ". Ignoring.");
            }
        }
    }

    public static void eLbhX59K(CameraDevice cameraDevice, n31mu2.VI3TfJlk vI3TfJlk) {
        wodoxfe.HicDZW.dUI84(cameraDevice);
        wodoxfe.HicDZW.dUI84(vI3TfJlk);
        wodoxfe.HicDZW.dUI84(vI3TfJlk.ivfTYNl());
        List listELbhX59K = vI3TfJlk.eLbhX59K();
        if (listELbhX59K == null) {
            throw new IllegalArgumentException("Invalid output configurations");
        }
        if (vI3TfJlk.eszJ2B0a() == null) {
            throw new IllegalArgumentException("Invalid executor");
        }
        aXYSYCVY(cameraDevice, listELbhX59K);
    }

    public static List zDWsfFRp(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(((n31mu2.JQAVH) it2.next()).zDWsfFRp());
        }
        return arrayList;
    }
}
