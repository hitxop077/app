package M8;

import com.paytmbank.ppssdk.model.ppsEnum.BankPPSSourceVertical;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract /* synthetic */ class GOAYge {
    public static final /* synthetic */ int[] eszJ2B0a;

    static {
        int[] iArr = new int[BankPPSSourceVertical.values().length];
        try {
            iArr[BankPPSSourceVertical.P2M.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[BankPPSSourceVertical.WALLET.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[BankPPSSourceVertical.P2P.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        eszJ2B0a = iArr;
    }
}
