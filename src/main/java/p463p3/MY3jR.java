package p463p3;

import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.ArrayList;
import p760z3.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class MY3jR {
    public static void aXYSYCVY(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        if (context == null) {
            return;
        }
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(str4);
            arrayList.add(str5);
            arrayList.add(str6);
            arrayList.add(str7);
            eLbhX59K(context, str, str2, str3, arrayList, str8);
        } catch (Exception unused) {
        }
    }

    public static void eLbhX59K(Context context, String str, String str2, String str3, ArrayList arrayList, String str4) {
        if (context == null) {
            return;
        }
        try {
            RFQ3AA8.eszJ2B0a().oyaOvpOs().sendNewCustomGTMEventsWithMultipleLabel(context, str, str2, arrayList, str4, str3, CJRCommonNetworkCall.VerticalId.PAYTM_DISCOVERY.name());
        } catch (Exception unused) {
        }
    }

    public static void eszJ2B0a(Context context, String str, String str2, String str3, String str4, String str5, String str6) {
        if (context == null) {
            return;
        }
        try {
            RFQ3AA8.eszJ2B0a().oyaOvpOs().sendNewCustomGTMEvents(context, str, str2, str4, str5, str6, str3, CJRCommonNetworkCall.VerticalId.PAYTM_DISCOVERY.name());
        } catch (Exception unused) {
        }
    }

    public static void zDWsfFRp(Context context, String str) {
        if (context == null) {
            return;
        }
        try {
            RFQ3AA8.eszJ2B0a().oyaOvpOs().sendOpenScreenWithDeviceInfo(str, CJRCommonNetworkCall.VerticalId.PAYTM_DISCOVERY.name(), context);
        } catch (Exception unused) {
        }
    }
}
