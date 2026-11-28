package p254i8;

import com.paytmbank.erroranalytics.PaytmBankErrorAnalytics;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR implements D4KLUvX {
    public static MY3jR aXYSYCVY;
    public final ThreadPoolExecutor eszJ2B0a = new ThreadPoolExecutor(3, 10, 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());

    public static void eLbhX59K() {
        synchronized (MY3jR.class) {
            try {
                if (aXYSYCVY == null) {
                    aXYSYCVY = new MY3jR();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void aXYSYCVY(ZQB7k zQB7k) {
        try {
            this.eszJ2B0a.execute(new Lx1jI(zQB7k, new RFQ3AA8(new I1KGSb0S(IMpOqqn.eszJ2B0a().eszJ2B0a)), new YcaGN(new I1KGSb0S(IMpOqqn.eszJ2B0a().eszJ2B0a))));
        } catch (O5Z56VT6 e10) {
            if (e10.getMessage() != null) {
                e10.getMessage();
            }
            PaytmBankErrorAnalytics.Companion companion = PaytmBankErrorAnalytics.INSTANCE;
            e10.getMessage();
        } catch (Exception e11) {
            PaytmBankErrorAnalytics.Companion companion2 = PaytmBankErrorAnalytics.INSTANCE;
            e11.getMessage();
        }
    }

    public final void eszJ2B0a() {
        try {
            new AfGFIA(new RFQ3AA8(new I1KGSb0S(IMpOqqn.eszJ2B0a().eszJ2B0a))).eszJ2B0a();
        } catch (O5Z56VT6 e10) {
            if (e10.getMessage() != null) {
                e10.getMessage();
            }
            PaytmBankErrorAnalytics.Companion companion = PaytmBankErrorAnalytics.INSTANCE;
            e10.getMessage();
        } catch (Exception e11) {
            PaytmBankErrorAnalytics.Companion companion2 = PaytmBankErrorAnalytics.INSTANCE;
            e11.getMessage();
        }
    }
}
