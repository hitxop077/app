package p254i8;

import com.paytmbank.erroranalytics.PaytmBankErrorAnalytics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class XbU7b {
    public final ZnYtB8l eszJ2B0a;

    public XbU7b(ZnYtB8l znYtB8l) {
        this.eszJ2B0a = znYtB8l;
    }

    public final synchronized void eszJ2B0a() {
        IJQvNt iJQvNt;
        try {
            try {
                int iEszJ2B0a = ((IJQvNt) this.eszJ2B0a).eszJ2B0a();
                if (1200 - iEszJ2B0a <= 0) {
                    int i10 = iEszJ2B0a - 1200;
                    if (i10 > 100) {
                        iJQvNt = (IJQvNt) this.eszJ2B0a;
                    } else {
                        iJQvNt = (IJQvNt) this.eszJ2B0a;
                        i10 = 100;
                    }
                    ((IJQvNt) this.eszJ2B0a).oZ7qYn(iJQvNt.rjljd6i(i10));
                    PaytmBankErrorAnalytics.Companion companion = PaytmBankErrorAnalytics.INSTANCE;
                    ((IJQvNt) this.eszJ2B0a).eszJ2B0a();
                }
            } catch (Exception e10) {
                PaytmBankErrorAnalytics.Companion companion2 = PaytmBankErrorAnalytics.INSTANCE;
                e10.toString();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
