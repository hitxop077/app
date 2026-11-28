package p746yj;

import android.content.Context;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AfGFIA {
    public static String aXYSYCVY;
    public static boolean eLbhX59K;
    public static final AfGFIA eszJ2B0a = new AfGFIA();
    public static final int ivfTYNl = 8;
    public static boolean zDWsfFRp;

    public static /* synthetic */ void osx7Pl0E(AfGFIA afGFIA, Context context, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str2 = "";
        }
        if ((i10 & 8) != 0) {
            str3 = "";
        }
        afGFIA.ivfTYNl(context, str, str2, str3, str4);
    }

    public static /* synthetic */ void zDWsfFRp(AfGFIA afGFIA, Context context, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str2 = "";
        }
        if ((i10 & 8) != 0) {
            str3 = "";
        }
        afGFIA.eLbhX59K(context, str, str2, str3, str4);
    }

    public final boolean aXYSYCVY() {
        return zDWsfFRp;
    }

    public final void dUI84(boolean z10) {
        eLbhX59K = z10;
    }

    public final void eLbhX59K(Context context, String action, String str, String str2, String screenName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Qq2TyU2J qq2TyU2J = Qq2TyU2J.eszJ2B0a;
        String str3 = zDWsfFRp ? "reset_upi_mpin" : "set_upi_mpin";
        String strEszJ2B0a = eszJ2B0a();
        boolean z10 = eLbhX59K;
        String str4 = SDKConstants.KEY_NULL;
        qq2TyU2J.osx7Pl0E(context, str3, action, CollectionsKt.arrayListOf(strEszJ2B0a, z10 ? "onboarding_flow" : SDKConstants.KEY_NULL, str == null ? "" : str, str2 != null ? str2 : ""), "", screenName, "TPAP_UPI");
        String str5 = zDWsfFRp ? "reset_upi_mpin" : "set_upi_mpin";
        String strEszJ2B0a2 = eszJ2B0a();
        if (eLbhX59K) {
            str4 = "onboarding_flow";
        }
        O0DWnU.ivfTYNl("AOTP_PULSE", "sendPulseOpenScreen:    CATEGORY - " + str5 + "    ACTION - " + action + "   LABEL1 - " + strEszJ2B0a2 + "   LABEL2 - " + str4 + "   LABEL3 - " + str + "   LABEL4 - " + str2 + "   SCREEN - " + screenName);
    }

    public final String eszJ2B0a() {
        String str = aXYSYCVY;
        return str == null ? "" : str;
    }

    public final void ivfTYNl(Context context, String action, String str, String str2, String screenName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        String str3 = zDWsfFRp ? "reset_upi_mpin" : "set_upi_mpin";
        String strEszJ2B0a = eszJ2B0a();
        boolean z10 = eLbhX59K;
        String str4 = SDKConstants.KEY_NULL;
        Qq2TyU2J.zDWsfFRp(context, str3, action, strEszJ2B0a, z10 ? "onboarding_flow" : SDKConstants.KEY_NULL, str == null ? "" : str, str2 == null ? "" : str2, "", screenName, "TPAP_UPI");
        String str5 = zDWsfFRp ? "reset_upi_mpin" : "set_upi_mpin";
        String strEszJ2B0a2 = eszJ2B0a();
        if (eLbhX59K) {
            str4 = "onboarding_flow";
        }
        O0DWnU.aXYSYCVY("AOTP_PULSE", "sendPulse        :    CATEGORY - " + str5 + "    ACTION - " + action + "   LABEL1 - " + strEszJ2B0a2 + "   LABEL2 - " + str4 + "   LABEL3 - " + str + "   LABEL4 - " + str2 + "   SCREEN - " + screenName);
    }

    public final void oZ7qYn(boolean z10) {
        zDWsfFRp = z10;
    }

    public final void rjljd6i(String selectedBank) {
        Intrinsics.checkNotNullParameter(selectedBank, "selectedBank");
        aXYSYCVY = selectedBank;
    }
}
