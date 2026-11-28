package w1kfa9;

import android.hardware.camera2.CameraDevice;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Sk4GIh {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends CameraDevice.StateCallback {
        public final List eszJ2B0a = new ArrayList();

        public MY3jR(List list) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                CameraDevice.StateCallback stateCallback = (CameraDevice.StateCallback) it2.next();
                if (!(stateCallback instanceof AAnYcst)) {
                    this.eszJ2B0a.add(stateCallback);
                }
            }
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(CameraDevice cameraDevice) {
            Iterator it2 = this.eszJ2B0a.iterator();
            while (it2.hasNext()) {
                ((CameraDevice.StateCallback) it2.next()).onClosed(cameraDevice);
            }
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice cameraDevice) {
            Iterator it2 = this.eszJ2B0a.iterator();
            while (it2.hasNext()) {
                ((CameraDevice.StateCallback) it2.next()).onDisconnected(cameraDevice);
            }
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice cameraDevice, int i10) {
            Iterator it2 = this.eszJ2B0a.iterator();
            while (it2.hasNext()) {
                ((CameraDevice.StateCallback) it2.next()).onError(cameraDevice, i10);
            }
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(CameraDevice cameraDevice) {
            Iterator it2 = this.eszJ2B0a.iterator();
            while (it2.hasNext()) {
                ((CameraDevice.StateCallback) it2.next()).onOpened(cameraDevice);
            }
        }
    }

    public static CameraDevice.StateCallback aXYSYCVY() {
        return new AAnYcst();
    }

    public static CameraDevice.StateCallback eszJ2B0a(List list) {
        if (list.isEmpty()) {
            return aXYSYCVY();
        }
        return list.size() == 1 ? (CameraDevice.StateCallback) list.get(0) : new MY3jR(list);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends CameraDevice.StateCallback {
        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(CameraDevice cameraDevice) {
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice cameraDevice) {
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(CameraDevice cameraDevice) {
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice cameraDevice, int i10) {
        }
    }
}
