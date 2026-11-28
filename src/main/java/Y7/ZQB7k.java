package Y7;

import com.paytmbank.commontools.securesharedprefs.SharedPrefType;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class ZQB7k {
    public static final /* synthetic */ int[] eszJ2B0a;

    static {
        int[] iArr = new int[SharedPrefType.values().length];
        try {
            iArr[SharedPrefType.STRING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[SharedPrefType.INT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[SharedPrefType.BOOLEAN.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[SharedPrefType.LONG.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[SharedPrefType.FLOAT.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        eszJ2B0a = iArr;
    }
}
