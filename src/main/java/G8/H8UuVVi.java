package G8;

import android.content.Context;
import com.paytmbank.paymentsBank.utils.PaymentsBankHelper;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class H8UuVVi {
    public static void aXYSYCVY(Context context, String str, String str2, ArrayList arrayList, String str3, String str4, String str5) {
        PaymentsBankHelper.getImplListener().sendCustomGTMEventsNew(context, str, str2, arrayList, str3, str4, str5);
    }

    public static void eLbhX59K(String str, HashMap map, Context context) {
        PaymentsBankHelper.getImplListener().sendCustomEventWithMap(str, map, context);
    }

    public static void eszJ2B0a(Context context, String str, String str2, String str3, String str4, String str5, String str6) {
        PaymentsBankHelper.getImplListener().sendCustomGTMEvents(context, str, str2, str3, str4, str5, str6);
    }
}
