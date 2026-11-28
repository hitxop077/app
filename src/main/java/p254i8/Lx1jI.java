package p254i8;

import android.content.Context;
import com.paytmbank.erroranalytics.PaytmBankErrorAnalytics;
import com.paytmbank.erroranalytics.models.PBHawkEyeConfigErrorSdk;
import kotlin.jvm.internal.Intrinsics;
import p497q7.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Lx1jI implements Runnable {
    public final YcaGN gmzPK;
    public final ZQB7k njNibPNp;
    public final RFQ3AA8 vo5p9AUA;

    public Lx1jI(ZQB7k zQB7k, RFQ3AA8 rfq3aa8, YcaGN ycaGN) {
        this.njNibPNp = zQB7k;
        this.vo5p9AUA = rfq3aa8;
        this.gmzPK = ycaGN;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            ZQB7k zQB7k = this.njNibPNp;
            if (zQB7k.aXYSYCVY == null) {
                PaytmBankErrorAnalytics.Companion companion = PaytmBankErrorAnalytics.INSTANCE;
                return;
            }
            PBHawkEyeConfigErrorSdk pBHawkEyeConfigErrorSdkEszJ2B0a = this.gmzPK.eszJ2B0a.eszJ2B0a();
            Context context = this.vo5p9AUA.eszJ2B0a.eszJ2B0a;
            Intrinsics.checkNotNullParameter(context, "context");
            String strZ3luKc = LNd998w.z3luKc(context);
            Intrinsics.checkNotNullExpressionValue(strZ3luKc, "getNetworkType(...)");
            VX4rr vX4rrEszJ2B0a = AAnYcst.eszJ2B0a(zQB7k, pBHawkEyeConfigErrorSdkEszJ2B0a, strZ3luKc);
            this.vo5p9AUA.aXYSYCVY(vX4rrEszJ2B0a);
            PaytmBankErrorAnalytics.Companion companion2 = PaytmBankErrorAnalytics.INSTANCE;
            this.vo5p9AUA.eLbhX59K(vX4rrEszJ2B0a);
            this.vo5p9AUA.eszJ2B0a.aXYSYCVY();
        } catch (Exception e10) {
            if (e10.getMessage() != null) {
                e10.getMessage();
            }
            PaytmBankErrorAnalytics.Companion companion3 = PaytmBankErrorAnalytics.INSTANCE;
            e10.toString();
        }
    }
}
