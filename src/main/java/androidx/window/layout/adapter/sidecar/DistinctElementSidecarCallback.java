package androidx.window.layout.adapter.sidecar;

import android.os.IBinder;
import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarInterface;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class DistinctElementSidecarCallback implements SidecarInterface.SidecarCallback {
    public SidecarDeviceState aXYSYCVY;
    public final SidecarInterface.SidecarCallback ivfTYNl;
    public final ximl1q.MY3jR zDWsfFRp;
    public final Object eszJ2B0a = new Object();
    public final Map eLbhX59K = new WeakHashMap();

    public DistinctElementSidecarCallback(ximl1q.MY3jR mY3jR, SidecarInterface.SidecarCallback sidecarCallback) {
        this.zDWsfFRp = mY3jR;
        this.ivfTYNl = sidecarCallback;
    }

    public void onDeviceStateChanged(SidecarDeviceState sidecarDeviceState) {
        if (sidecarDeviceState == null) {
            return;
        }
        synchronized (this.eszJ2B0a) {
            try {
                if (this.zDWsfFRp.eszJ2B0a(this.aXYSYCVY, sidecarDeviceState)) {
                    return;
                }
                this.aXYSYCVY = sidecarDeviceState;
                this.ivfTYNl.onDeviceStateChanged(sidecarDeviceState);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void onWindowLayoutChanged(IBinder iBinder, SidecarWindowLayoutInfo sidecarWindowLayoutInfo) {
        synchronized (this.eszJ2B0a) {
            try {
                if (this.zDWsfFRp.zDWsfFRp((SidecarWindowLayoutInfo) this.eLbhX59K.get(iBinder), sidecarWindowLayoutInfo)) {
                    return;
                }
                this.eLbhX59K.put(iBinder, sidecarWindowLayoutInfo);
                this.ivfTYNl.onWindowLayoutChanged(iBinder, sidecarWindowLayoutInfo);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
