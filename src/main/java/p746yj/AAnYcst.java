package p746yj;

import android.content.Context;
import kotlin.collections.CollectionsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import p688wj.GU39Hcg;
import p688wj.HicDZW;
import p688wj.JQAVH;
import p688wj.Lx1jI;
import p688wj.N1vNRFSd;
import p688wj.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();

    public final void eszJ2B0a(Context context, String str, String str2, boolean z10, boolean z11, Boolean bool, Boolean bool2, boolean z12) {
        String string;
        String string2;
        String str3 = z10 ? "rollout_enabled" : "rollout_disabled";
        String str4 = z11 ? "block_unknown_enabled" : "block_unknown_disabled";
        String str5 = SDKConstants.UNKNOWN;
        if (bool == null || (string = bool.toString()) == null) {
            string = SDKConstants.UNKNOWN;
        }
        if (bool2 != null && (string2 = bool2.toString()) != null) {
            str5 = string2;
        }
        String str6 = str == null ? "" : str;
        if (str6.length() == 0) {
            str6 = "getUpiProfileDetails";
        }
        String str7 = str6;
        Qq2TyU2J.ivfTYNl(context, "upi_profile_availability_gate", "profile_availability_user_state", CollectionsKt.arrayListOf(str3, string, str5, String.valueOf(z12), str4), str2 != null ? str2 : "", str7, "TPAP_UPI");
        O0DWnU.eszJ2B0a("ProfileAvailGateAnalytics", "track rollout=" + str3 + " upiUser=" + string + " upiCircleVpaExists=" + str5 + " profileApiCalled=" + z12 + " blockUnknown=" + str4 + " screen=" + str7 + " requestTag=" + str2);
        if (context == null) {
            return;
        }
        O5Z56VT6.eszJ2B0a.eLbhX59K(context, HicDZW.LOCAL, GU39Hcg.ImplicitEvent, str7, z12 ? N1vNRFSd.SUCCESS : N1vNRFSd.FAIL, new Lx1jI("UpiPluginCommonRepository#getUpiProfileDetails", "rollout=" + str3 + " upiUser=" + string + " upiCircleVpaExists=" + str5 + " profileApiCalled=" + z12 + " blockUnknown=" + str4), new JQAVH("UpiPluginCommonRepository#getUpiProfileDetails"));
    }
}
