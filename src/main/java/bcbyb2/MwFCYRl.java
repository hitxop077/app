package bcbyb2;

import com.google.android.gms.internal.measurement.HTS2B1Po;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class MwFCYRl {
    public static final /* synthetic */ int[] aXYSYCVY;
    public static final /* synthetic */ int[] eLbhX59K;
    public static final /* synthetic */ int[] eszJ2B0a;

    static {
        int[] iArr = new int[com.google.android.gms.internal.measurement.QKCGraM.LNd998w.values().length];
        eLbhX59K = iArr;
        try {
            iArr[com.google.android.gms.internal.measurement.QKCGraM.LNd998w.DENIED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            eLbhX59K[com.google.android.gms.internal.measurement.QKCGraM.LNd998w.GRANTED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        int[] iArr2 = new int[com.google.android.gms.internal.measurement.QKCGraM.N1vNRFSd.values().length];
        aXYSYCVY = iArr2;
        try {
            iArr2[com.google.android.gms.internal.measurement.QKCGraM.N1vNRFSd.AD_STORAGE.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            aXYSYCVY[com.google.android.gms.internal.measurement.QKCGraM.N1vNRFSd.ANALYTICS_STORAGE.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            aXYSYCVY[com.google.android.gms.internal.measurement.QKCGraM.N1vNRFSd.AD_USER_DATA.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            aXYSYCVY[com.google.android.gms.internal.measurement.QKCGraM.N1vNRFSd.AD_PERSONALIZATION.ordinal()] = 4;
        } catch (NoSuchFieldError unused6) {
        }
        int[] iArr3 = new int[HTS2B1Po.values().length];
        eszJ2B0a = iArr3;
        try {
            iArr3[HTS2B1Po.DEBUG.ordinal()] = 1;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            eszJ2B0a[HTS2B1Po.ERROR.ordinal()] = 2;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            eszJ2B0a[HTS2B1Po.WARN.ordinal()] = 3;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            eszJ2B0a[HTS2B1Po.VERBOSE.ordinal()] = 4;
        } catch (NoSuchFieldError unused10) {
        }
    }
}
