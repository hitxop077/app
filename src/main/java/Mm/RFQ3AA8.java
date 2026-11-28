package Mm;

import D7.GU39Hcg;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class RFQ3AA8 {
    public static D7.RFQ3AA8 aXYSYCVY;
    public static D7.RFQ3AA8 eLbhX59K;
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

    public final void aXYSYCVY(HashMap map) {
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                D7.RFQ3AA8 rfq3aa8 = aXYSYCVY;
                if (rfq3aa8 != null) {
                    rfq3aa8.aXYSYCVY(str, str2);
                }
            }
        }
        if (map != null) {
            map.toString();
        }
        D7.RFQ3AA8 rfq3aa9 = aXYSYCVY;
        if (rfq3aa9 != null) {
            rfq3aa9.eszJ2B0a(true);
        }
        aXYSYCVY = null;
    }

    public final void eLbhX59K() {
        D7.RFQ3AA8 rfq3aa8EszJ2B0a = eszJ2B0a("QR_DETECTED_TO_CASHIER_PAGE_LAUNCH");
        eLbhX59K = rfq3aa8EszJ2B0a;
        if (rfq3aa8EszJ2B0a != null) {
            rfq3aa8EszJ2B0a.uTIfLNK0("QR_DETECTED_TO_CASHIER_PAGE_LAUNCH");
        }
    }

    public final D7.RFQ3AA8 eszJ2B0a(String str) {
        return D7.RFQ3AA8.rjljd6i.aXYSYCVY(new GU39Hcg(str, "scanpay", CollectionsKt.listOf(D7.MY3jR.FIREBASE), PostPaymentConstants.OFFLINE_PAYMENTS));
    }
}
