package androidx.camera.core.impl.utils;

import android.view.Surface;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class SurfaceUtil {

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public int eszJ2B0a = 0;
        public int aXYSYCVY = 0;
        public int eLbhX59K = 0;
    }

    static {
        System.loadLibrary("surface_util_jni");
    }

    public static MY3jR eszJ2B0a(Surface surface) {
        int[] iArrNativeGetSurfaceInfo = nativeGetSurfaceInfo(surface);
        MY3jR mY3jR = new MY3jR();
        mY3jR.eszJ2B0a = iArrNativeGetSurfaceInfo[0];
        mY3jR.aXYSYCVY = iArrNativeGetSurfaceInfo[1];
        mY3jR.eLbhX59K = iArrNativeGetSurfaceInfo[2];
        return mY3jR;
    }

    private static native int[] nativeGetSurfaceInfo(Surface surface);
}
