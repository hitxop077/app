package androidx.camera.camera2.internal.compat;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class FsJiNjAN extends BgOcqi {
    public FsJiNjAN(Context context) {
        super(context);
    }

    @Override // androidx.camera.camera2.internal.compat.BgOcqi, androidx.camera.camera2.internal.compat.ECK8f, androidx.camera.camera2.internal.compat.CWlPQz9u.AAnYcst
    public void eLbhX59K(String str, Executor executor, CameraDevice.StateCallback stateCallback) throws GU39Hcg {
        try {
            this.eszJ2B0a.openCamera(str, executor, stateCallback);
        } catch (CameraAccessException e10) {
            throw GU39Hcg.toCameraAccessExceptionCompat(e10);
        }
    }

    @Override // androidx.camera.camera2.internal.compat.BgOcqi, androidx.camera.camera2.internal.compat.ECK8f, androidx.camera.camera2.internal.compat.CWlPQz9u.AAnYcst
    public CameraCharacteristics ivfTYNl(String str) throws GU39Hcg {
        try {
            return this.eszJ2B0a.getCameraCharacteristics(str);
        } catch (CameraAccessException e10) {
            throw GU39Hcg.toCameraAccessExceptionCompat(e10);
        }
    }
}
