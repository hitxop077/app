package w1kfa9;

import androidx.camera.camera2.internal.compat.quirk.PreviewUnderExposureQuirk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class DVb0tc {

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[androidx.camera.core.impl.CkUmZ9.AAnYcst.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[androidx.camera.core.impl.CkUmZ9.AAnYcst.IMAGE_CAPTURE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[androidx.camera.core.impl.CkUmZ9.AAnYcst.VIDEO_CAPTURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[androidx.camera.core.impl.CkUmZ9.AAnYcst.STREAM_SHARING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[androidx.camera.core.impl.CkUmZ9.AAnYcst.PREVIEW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                eszJ2B0a[androidx.camera.core.impl.CkUmZ9.AAnYcst.IMAGE_ANALYSIS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static int aXYSYCVY(androidx.camera.core.impl.CkUmZ9.AAnYcst aAnYcst, int i10) {
        int i11 = MY3jR.eszJ2B0a[aAnYcst.ordinal()];
        if (i11 != 1) {
            return (i11 == 2 && h0lz8lnm.N1vNRFSd.aXYSYCVY(PreviewUnderExposureQuirk.class) == null) ? 3 : 1;
        }
        return i10 == 2 ? 5 : 1;
    }

    public static int eszJ2B0a(androidx.camera.core.impl.CkUmZ9.AAnYcst aAnYcst, int i10) {
        int i11 = MY3jR.eszJ2B0a[aAnYcst.ordinal()];
        if (i11 != 1) {
            return (i11 == 2 && h0lz8lnm.N1vNRFSd.aXYSYCVY(PreviewUnderExposureQuirk.class) == null) ? 3 : 1;
        }
        return i10 == 2 ? 5 : 2;
    }
}
