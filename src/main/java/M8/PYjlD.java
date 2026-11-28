package M8;

import com.paytmbank.ppssdk.model.ppsEnum.BankPPSUITheme;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract /* synthetic */ class PYjlD {
    public static final /* synthetic */ int[] eszJ2B0a;

    static {
        int[] iArr = new int[BankPPSUITheme.values().length];
        try {
            iArr[BankPPSUITheme.MINIMILISTIC.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[BankPPSUITheme.UNIFIEDCARD.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[BankPPSUITheme.UNIFIEDSHEET.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        eszJ2B0a = iArr;
    }
}
