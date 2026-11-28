package M8;

import com.paytmbank.ppssdk.model.ppsEnum.BanKPPSBottomLogoType;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSCTATheme;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSPaymentInstrumentType;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSSourceVertical;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSTimeLineNodeStatus;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract /* synthetic */ class IxACKa {
    public static final /* synthetic */ int[] aXYSYCVY;
    public static final /* synthetic */ int[] eLbhX59K;
    public static final /* synthetic */ int[] eszJ2B0a;
    public static final /* synthetic */ int[] ivfTYNl;
    public static final /* synthetic */ int[] osx7Pl0E;
    public static final /* synthetic */ int[] zDWsfFRp;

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
        int[] iArr2 = new int[BankPPSTxnStatus.values().length];
        try {
            iArr2[BankPPSTxnStatus.SUCCESS.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[BankPPSTxnStatus.FAILURE.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[BankPPSTxnStatus.PENDING.ordinal()] = 3;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[BankPPSTxnStatus.DEEMED.ordinal()] = 4;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr2[BankPPSTxnStatus.PROCESSING.ordinal()] = 5;
        } catch (NoSuchFieldError unused9) {
        }
        aXYSYCVY = iArr2;
        int[] iArr3 = new int[BankPPSSourceVertical.values().length];
        try {
            iArr3[BankPPSSourceVertical.P2P.ordinal()] = 1;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr3[BankPPSSourceVertical.P2M.ordinal()] = 2;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr3[BankPPSSourceVertical.WALLET.ordinal()] = 3;
        } catch (NoSuchFieldError unused12) {
        }
        eLbhX59K = iArr3;
        int[] iArr4 = new int[BankPPSCTATheme.values().length];
        try {
            iArr4[BankPPSCTATheme.RECT_DEFAULT.ordinal()] = 1;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr4[BankPPSCTATheme.LINK.ordinal()] = 2;
        } catch (NoSuchFieldError unused14) {
        }
        zDWsfFRp = iArr4;
        int[] iArr5 = new int[BanKPPSBottomLogoType.values().length];
        try {
            iArr5[BanKPPSBottomLogoType.PPBL.ordinal()] = 1;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            iArr5[BanKPPSBottomLogoType.PPBL_UPI.ordinal()] = 2;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            iArr5[BanKPPSBottomLogoType.PPBL_UPI_RUPAY.ordinal()] = 3;
        } catch (NoSuchFieldError unused17) {
        }
        ivfTYNl = iArr5;
        int[] iArr6 = new int[BankPPSPaymentInstrumentType.values().length];
        try {
            iArr6[BankPPSPaymentInstrumentType.Upi.ordinal()] = 1;
        } catch (NoSuchFieldError unused18) {
        }
        try {
            iArr6[BankPPSPaymentInstrumentType.UpiCC.ordinal()] = 2;
        } catch (NoSuchFieldError unused19) {
        }
        try {
            iArr6[BankPPSPaymentInstrumentType.UpiLite.ordinal()] = 3;
        } catch (NoSuchFieldError unused20) {
        }
        try {
            iArr6[BankPPSPaymentInstrumentType.Wallet.ordinal()] = 4;
        } catch (NoSuchFieldError unused21) {
        }
        try {
            iArr6[BankPPSPaymentInstrumentType.ImpsNeftXfer.ordinal()] = 5;
        } catch (NoSuchFieldError unused22) {
        }
        try {
            iArr6[BankPPSPaymentInstrumentType.CardPostpayEmiNB.ordinal()] = 6;
        } catch (NoSuchFieldError unused23) {
        }
        try {
            iArr6[BankPPSPaymentInstrumentType.PpblNetbanking.ordinal()] = 7;
        } catch (NoSuchFieldError unused24) {
        }
        osx7Pl0E = iArr6;
    }
}
