package M8;

import com.paytmbank.ppssdk.model.ppsEnum.BankPPSCTAType;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract /* synthetic */ class MwFCYRl {
    public static final /* synthetic */ int[] eszJ2B0a;

    static {
        int[] iArr = new int[BankPPSCTAType.values().length];
        try {
            iArr[BankPPSCTAType.DEFAULT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[BankPPSCTAType.INLINE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        eszJ2B0a = iArr;
    }
}
