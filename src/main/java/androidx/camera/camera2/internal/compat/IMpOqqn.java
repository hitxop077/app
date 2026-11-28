package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraCharacteristics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class IMpOqqn implements GMtmhHQ.MY3jR {
    public final CameraCharacteristics eszJ2B0a;

    public IMpOqqn(CameraCharacteristics cameraCharacteristics) {
        this.eszJ2B0a = cameraCharacteristics;
    }

    @Override // androidx.camera.camera2.internal.compat.GMtmhHQ.MY3jR
    public Object aXYSYCVY(CameraCharacteristics.Key key) {
        return this.eszJ2B0a.get(key);
    }

    @Override // androidx.camera.camera2.internal.compat.GMtmhHQ.MY3jR
    public CameraCharacteristics eszJ2B0a() {
        return this.eszJ2B0a;
    }
}
