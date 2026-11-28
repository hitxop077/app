package M8;

import com.paytmbank.ppssdk.model.ppsEnum.BankPPSTimeLineNodeStatus;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract /* synthetic */ class ZSCv5 {
    public static final /* synthetic */ int[] eszJ2B0a;

    static {
        int[] iArr = new int[BankPPSTimeLineNodeStatus.values().length];
        try {
            iArr[BankPPSTimeLineNodeStatus.SUCCESS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[BankPPSTimeLineNodeStatus.FAILED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[BankPPSTimeLineNodeStatus.PENDING.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[BankPPSTimeLineNodeStatus.FUTURE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        eszJ2B0a = iArr;
    }
}
