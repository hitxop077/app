package p254i8;

import com.paytmbank.erroranalytics.PaytmBankErrorAnalytics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class AfGFIA {
    public final RFQ3AA8 eszJ2B0a;

    public AfGFIA(RFQ3AA8 rfq3aa8) {
        this.eszJ2B0a = rfq3aa8;
    }

    public static final void aXYSYCVY(AfGFIA afGFIA) {
        try {
            afGFIA.eszJ2B0a.eszJ2B0a();
        } catch (Exception e10) {
            e10.getMessage();
            PaytmBankErrorAnalytics.Companion companion = PaytmBankErrorAnalytics.INSTANCE;
            e10.toString();
        }
    }

    public final void eszJ2B0a() {
        VI3TfJlk.eszJ2B0a.execute(new Runnable() { // from class: i8.Qq2TyU2J
            @Override // java.lang.Runnable
            public final void run() {
                AfGFIA.aXYSYCVY(this.njNibPNp);
            }
        });
    }
}
