package androidx.camera.camera2.internal.compat;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Handler;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class ECK8f implements CWlPQz9u.AAnYcst {
    public final Object aXYSYCVY;
    public final CameraManager eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class MY3jR {
        public final Handler aXYSYCVY;
        public final Map eszJ2B0a = new HashMap();

        public MY3jR(Handler handler) {
            this.aXYSYCVY = handler;
        }
    }

    public ECK8f(Context context, Object obj) {
        this.eszJ2B0a = (CameraManager) context.getSystemService("camera");
        this.aXYSYCVY = obj;
    }

    public static ECK8f rjljd6i(Context context, Handler handler) {
        return new ECK8f(context, new MY3jR(handler));
    }

    @Override // androidx.camera.camera2.internal.compat.CWlPQz9u.AAnYcst
    public void aXYSYCVY(Executor executor, CameraManager.AvailabilityCallback availabilityCallback) {
        CWlPQz9u.MY3jR mY3jR;
        if (executor == null) {
            throw new IllegalArgumentException("executor was null");
        }
        MY3jR mY3jR2 = (MY3jR) this.aXYSYCVY;
        if (availabilityCallback != null) {
            synchronized (mY3jR2.eszJ2B0a) {
                try {
                    mY3jR = (CWlPQz9u.MY3jR) mY3jR2.eszJ2B0a.get(availabilityCallback);
                    if (mY3jR == null) {
                        mY3jR = new CWlPQz9u.MY3jR(executor, availabilityCallback);
                        mY3jR2.eszJ2B0a.put(availabilityCallback, mY3jR);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } else {
            mY3jR = null;
        }
        this.eszJ2B0a.registerAvailabilityCallback(mY3jR, mY3jR2.aXYSYCVY);
    }

    @Override // androidx.camera.camera2.internal.compat.CWlPQz9u.AAnYcst
    public String[] dUI84() throws GU39Hcg {
        try {
            return this.eszJ2B0a.getCameraIdList();
        } catch (CameraAccessException e10) {
            throw GU39Hcg.toCameraAccessExceptionCompat(e10);
        }
    }

    @Override // androidx.camera.camera2.internal.compat.CWlPQz9u.AAnYcst
    public void eLbhX59K(String str, Executor executor, CameraDevice.StateCallback stateCallback) throws GU39Hcg {
        wodoxfe.HicDZW.dUI84(executor);
        wodoxfe.HicDZW.dUI84(stateCallback);
        try {
            this.eszJ2B0a.openCamera(str, new ZKBAd.AAnYcst(executor, stateCallback), ((MY3jR) this.aXYSYCVY).aXYSYCVY);
        } catch (CameraAccessException e10) {
            throw GU39Hcg.toCameraAccessExceptionCompat(e10);
        }
    }

    @Override // androidx.camera.camera2.internal.compat.CWlPQz9u.AAnYcst
    public CameraManager eszJ2B0a() {
        return this.eszJ2B0a;
    }

    @Override // androidx.camera.camera2.internal.compat.CWlPQz9u.AAnYcst
    public CameraCharacteristics ivfTYNl(String str) throws GU39Hcg {
        try {
            return this.eszJ2B0a.getCameraCharacteristics(str);
        } catch (CameraAccessException e10) {
            throw GU39Hcg.toCameraAccessExceptionCompat(e10);
        }
    }

    @Override // androidx.camera.camera2.internal.compat.CWlPQz9u.AAnYcst
    public void oZ7qYn(CameraManager.AvailabilityCallback availabilityCallback) {
        CWlPQz9u.MY3jR mY3jR;
        if (availabilityCallback != null) {
            MY3jR mY3jR2 = (MY3jR) this.aXYSYCVY;
            synchronized (mY3jR2.eszJ2B0a) {
                mY3jR = (CWlPQz9u.MY3jR) mY3jR2.eszJ2B0a.remove(availabilityCallback);
            }
        } else {
            mY3jR = null;
        }
        if (mY3jR != null) {
            mY3jR.zDWsfFRp();
        }
        this.eszJ2B0a.unregisterAvailabilityCallback(mY3jR);
    }

    @Override // androidx.camera.camera2.internal.compat.CWlPQz9u.AAnYcst
    public Set osx7Pl0E() {
        return Collections.EMPTY_SET;
    }
}
