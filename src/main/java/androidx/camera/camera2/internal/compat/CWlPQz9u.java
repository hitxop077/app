package androidx.camera.camera2.internal.compat;

import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import android.os.Handler;
import android.util.ArrayMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class CWlPQz9u {
    public final Map aXYSYCVY = new ArrayMap(4);
    public final AAnYcst eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        static AAnYcst zDWsfFRp(Context context, Handler handler) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30) {
                return new Kuh1mAB7(context);
            }
            if (i10 >= 29) {
                return new FsJiNjAN(context);
            }
            return i10 >= 28 ? BgOcqi.zPJpxWz(context) : ECK8f.rjljd6i(context, handler);
        }

        void aXYSYCVY(Executor executor, CameraManager.AvailabilityCallback availabilityCallback);

        String[] dUI84();

        void eLbhX59K(String str, Executor executor, CameraDevice.StateCallback stateCallback);

        CameraManager eszJ2B0a();

        CameraCharacteristics ivfTYNl(String str);

        void oZ7qYn(CameraManager.AvailabilityCallback availabilityCallback);

        Set osx7Pl0E();
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class MY3jR extends CameraManager.AvailabilityCallback {
        public final CameraManager.AvailabilityCallback aXYSYCVY;
        public final Executor eszJ2B0a;
        public final Object eLbhX59K = new Object();
        public boolean zDWsfFRp = false;

        public MY3jR(Executor executor, CameraManager.AvailabilityCallback availabilityCallback) {
            this.eszJ2B0a = executor;
            this.aXYSYCVY = availabilityCallback;
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraAccessPrioritiesChanged() {
            synchronized (this.eLbhX59K) {
                try {
                    if (!this.zDWsfFRp) {
                        this.eszJ2B0a.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.QLaNltKD
                            @Override // java.lang.Runnable
                            public final void run() {
                                W7Cnq5.eszJ2B0a(this.njNibPNp.aXYSYCVY);
                            }
                        });
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraAvailable(final String str) {
            synchronized (this.eLbhX59K) {
                try {
                    if (!this.zDWsfFRp) {
                        this.eszJ2B0a.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.O0DWnU
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.njNibPNp.aXYSYCVY.onCameraAvailable(str);
                            }
                        });
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraUnavailable(final String str) {
            synchronized (this.eLbhX59K) {
                try {
                    if (!this.zDWsfFRp) {
                        this.eszJ2B0a.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.YcaGN
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.njNibPNp.aXYSYCVY.onCameraUnavailable(str);
                            }
                        });
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public void zDWsfFRp() {
            synchronized (this.eLbhX59K) {
                this.zDWsfFRp = true;
            }
        }
    }

    public CWlPQz9u(AAnYcst aAnYcst) {
        this.eszJ2B0a = aAnYcst;
    }

    public static CWlPQz9u aXYSYCVY(Context context, Handler handler) {
        return new CWlPQz9u(AAnYcst.zDWsfFRp(context, handler));
    }

    public static CWlPQz9u eszJ2B0a(Context context) {
        return aXYSYCVY(context, irvr1b.SFMiYa.eszJ2B0a());
    }

    public void dUI84(Executor executor, CameraManager.AvailabilityCallback availabilityCallback) {
        this.eszJ2B0a.aXYSYCVY(executor, availabilityCallback);
    }

    public GMtmhHQ eLbhX59K(String str) {
        GMtmhHQ gMtmhHQQLLw0g;
        synchronized (this.aXYSYCVY) {
            gMtmhHQQLLw0g = (GMtmhHQ) this.aXYSYCVY.get(str);
            if (gMtmhHQQLLw0g == null) {
                try {
                    gMtmhHQQLLw0g = GMtmhHQ.qLLw0g(this.eszJ2B0a.ivfTYNl(str), str);
                    this.aXYSYCVY.put(str, gMtmhHQQLLw0g);
                } catch (AssertionError e10) {
                    throw new GU39Hcg(GU39Hcg.CAMERA_CHARACTERISTICS_CREATION_ERROR, e10.getMessage(), e10);
                }
            }
        }
        return gMtmhHQQLLw0g;
    }

    public Set ivfTYNl() {
        return this.eszJ2B0a.osx7Pl0E();
    }

    public void oZ7qYn(CameraManager.AvailabilityCallback availabilityCallback) {
        this.eszJ2B0a.oZ7qYn(availabilityCallback);
    }

    public void osx7Pl0E(String str, Executor executor, CameraDevice.StateCallback stateCallback) {
        this.eszJ2B0a.eLbhX59K(str, executor, stateCallback);
    }

    public CameraManager rjljd6i() {
        return this.eszJ2B0a.eszJ2B0a();
    }

    public String[] zDWsfFRp() {
        return this.eszJ2B0a.dUI84();
    }
}
