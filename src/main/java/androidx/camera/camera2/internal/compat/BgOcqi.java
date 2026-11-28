package androidx.camera.camera2.internal.compat;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class BgOcqi extends ECK8f {
    public BgOcqi(Context context) {
        super(context, null);
    }

    public static boolean q1ORKN(Throwable th2) {
        StackTraceElement[] stackTrace;
        if (!th2.getClass().equals(RuntimeException.class) || (stackTrace = th2.getStackTrace()) == null || stackTrace.length < 0) {
            return false;
        }
        return "_enableShutterSound".equals(stackTrace[0].getMethodName());
    }

    public static BgOcqi zPJpxWz(Context context) {
        return new BgOcqi(context);
    }

    @Override // androidx.camera.camera2.internal.compat.ECK8f, androidx.camera.camera2.internal.compat.CWlPQz9u.AAnYcst
    public void aXYSYCVY(Executor executor, CameraManager.AvailabilityCallback availabilityCallback) {
        this.eszJ2B0a.registerAvailabilityCallback(executor, availabilityCallback);
    }

    @Override // androidx.camera.camera2.internal.compat.ECK8f, androidx.camera.camera2.internal.compat.CWlPQz9u.AAnYcst
    public void eLbhX59K(String str, Executor executor, CameraDevice.StateCallback stateCallback) throws GU39Hcg {
        try {
            this.eszJ2B0a.openCamera(str, executor, stateCallback);
        } catch (CameraAccessException e10) {
            throw GU39Hcg.toCameraAccessExceptionCompat(e10);
        } catch (IllegalArgumentException e11) {
        } catch (SecurityException e12) {
            throw e12;
        } catch (RuntimeException e13) {
            if (qLLw0g(e13)) {
                uTIfLNK0(e13);
            }
            throw e13;
        }
    }

    @Override // androidx.camera.camera2.internal.compat.ECK8f, androidx.camera.camera2.internal.compat.CWlPQz9u.AAnYcst
    public CameraCharacteristics ivfTYNl(String str) throws GU39Hcg {
        try {
            return super.ivfTYNl(str);
        } catch (RuntimeException e10) {
            if (qLLw0g(e10)) {
                uTIfLNK0(e10);
            }
            throw e10;
        }
    }

    @Override // androidx.camera.camera2.internal.compat.ECK8f, androidx.camera.camera2.internal.compat.CWlPQz9u.AAnYcst
    public void oZ7qYn(CameraManager.AvailabilityCallback availabilityCallback) {
        this.eszJ2B0a.unregisterAvailabilityCallback(availabilityCallback);
    }

    public final boolean qLLw0g(Throwable th2) {
        return Build.VERSION.SDK_INT == 28 && q1ORKN(th2);
    }

    public final void uTIfLNK0(Throwable th2) throws GU39Hcg {
        throw new GU39Hcg(GU39Hcg.CAMERA_UNAVAILABLE_DO_NOT_DISTURB, th2);
    }
}
