package On;

import android.content.Context;
import android.text.TextUtils;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AAnYcst {
    public static String aXYSYCVY(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String strTrim = str.trim();
        if (!strTrim.endsWith(".0") && !strTrim.endsWith(".00")) {
            return strTrim;
        }
        String[] strArrSplit = strTrim.split("\\.");
        return strArrSplit.length > 0 ? strArrSplit[0] : strTrim;
    }

    public static void eszJ2B0a(Context context, CJROrderSummary cJROrderSummary) {
        if (context == null || cJROrderSummary == null || cJROrderSummary.getPaymentInfo() == null || cJROrderSummary.getPaymentInfo().size() <= 0 || TextUtils.isEmpty(cJROrderSummary.getPaymentInfo().get(0).getTransactionNumber())) {
            return;
        }
        LNd998w.eLbhX59K(String.valueOf(cJROrderSummary.getPaymentInfo().get(0).getPgAmount()), cJROrderSummary.getPaymentInfo().get(0).getTransactionNumber());
    }
}
