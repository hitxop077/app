package M8;

import com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract /* synthetic */ class Y1YjOjK6 {
    public static final /* synthetic */ int[] eszJ2B0a;

    static {
        int[] iArr = new int[BankPPSTxnStatus.values().length];
        try {
            iArr[BankPPSTxnStatus.PROCESSING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[BankPPSTxnStatus.SUCCESS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[BankPPSTxnStatus.PENDING.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[BankPPSTxnStatus.DEEMED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[BankPPSTxnStatus.FAILURE.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        eszJ2B0a = iArr;
    }
}
