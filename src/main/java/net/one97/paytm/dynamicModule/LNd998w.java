package net.one97.paytm.dynamicModule;

import android.content.Context;
import net.one97.paytm.R;
import net.one97.paytm.utils.PI2oT3rO;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class LNd998w {

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[RFQ3AA8.EnumC1620RFQ3AA8.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[RFQ3AA8.EnumC1620RFQ3AA8.NETWORK_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[RFQ3AA8.EnumC1620RFQ3AA8.INSUFFICIENT_STORAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[RFQ3AA8.EnumC1620RFQ3AA8.SERVICE_DIED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[RFQ3AA8.EnumC1620RFQ3AA8.ACCESS_DENIED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                eszJ2B0a[RFQ3AA8.EnumC1620RFQ3AA8.MODULE_UNAVAILABLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                eszJ2B0a[RFQ3AA8.EnumC1620RFQ3AA8.API_NOT_AVAILABLE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public static void aXYSYCVY(String str, String str2, Context context) {
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        PI2oT3rO.MY3jR mY3jR = new PI2oT3rO.MY3jR();
        mY3jR.ivfTYNl(str);
        n1vNRFSd.pIeOLUO0(str2);
        n1vNRFSd.oG3PNj(mY3jR);
        PI2oT3rO.qLLw0g(n1vNRFSd, PI2oT3rO.RFQ3AA8.DFMLog.stringValue, context);
    }

    public static String eszJ2B0a(Context context, RFQ3AA8.EnumC1620RFQ3AA8 enumC1620RFQ3AA8) {
        switch (MY3jR.eszJ2B0a[enumC1620RFQ3AA8.ordinal()]) {
            case 1:
                return context.getString(R.string.err_enable_network_heading);
            case 2:
                return context.getString(R.string.lbl_Insufficient_storage);
            case 3:
                return context.getString(R.string.error_something_went_wrong);
            case 4:
                return context.getString(R.string.error_dd_access_denied);
            case 5:
                return context.getString(R.string.dd_beta_error_message);
            case 6:
                return context.getString(R.string.dd_beta_error_message);
            default:
                return context.getString(R.string.error_something_went_wrong);
        }
    }
}
