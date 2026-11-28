package p254i8;

import android.content.Context;
import com.paytmbank.erroranalytics.PaytmBankErrorAnalytics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class ZKBAd {
    public static ZKBAd aXYSYCVY;
    public final Context eszJ2B0a;

    public ZKBAd(Context context) {
        this.eszJ2B0a = context;
    }

    public static void eszJ2B0a(Context context) {
        try {
            synchronized (ZKBAd.class) {
                try {
                    if (aXYSYCVY == null) {
                        aXYSYCVY = new ZKBAd(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (IllegalStateException e10) {
            if (e10.getMessage() != null) {
                e10.getMessage();
            }
            PaytmBankErrorAnalytics.Companion companion = PaytmBankErrorAnalytics.INSTANCE;
            e10.toString();
            throw new O5Z56VT6("Can not initialize JobManager");
        }
    }
}
