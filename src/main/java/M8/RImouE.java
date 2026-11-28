package M8;

import com.paytmbank.ppssdk.model.ppsEnum.BankPPSCTATheme;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract /* synthetic */ class RImouE {
    public static final /* synthetic */ int[] eszJ2B0a;

    static {
        int[] iArr = new int[BankPPSCTATheme.values().length];
        try {
            iArr[BankPPSCTATheme.CIRCULAR_RECT_DEFAULT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[BankPPSCTATheme.CIRCULAR_RECT_HALLOW.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[BankPPSCTATheme.RECT_DEFAULT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[BankPPSCTATheme.RECT_HALLOW.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[BankPPSCTATheme.LINK.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        eszJ2B0a = iArr;
    }
}
