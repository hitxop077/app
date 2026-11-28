package Bj;

import Ej.N1vNRFSd;
import Mj.UpiBankPspDetail;
import Mj.UpiSinglePspBankAccount;
import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.utils.Gyx10a;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import org.json.JSONObject;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final String aXYSYCVY() {
        String strAhxwvx7 = UpiGTMLoader.pv6OM().ahxwvx7();
        Intrinsics.checkNotNullExpressionValue(strAhxwvx7, "getUpiBalanceEnquiryStatus(...)");
        return strAhxwvx7;
    }

    public final String eLbhX59K(Context context, UpiSinglePspBankAccount bankDetails, N1vNRFSd userMpinDetails) {
        String vpa;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bankDetails, "bankDetails");
        Intrinsics.checkNotNullParameter(userMpinDetails, "userMpinDetails");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mobile", Gyx10a.eszJ2B0a.eImdmIyv(context));
            UpiBankPspDetail pspLinkedAccount = bankDetails.getPspLinkedAccount();
            if (pspLinkedAccount == null || (vpa = pspLinkedAccount.getVpa()) == null) {
                vpa = "";
            }
            jSONObject.put("vpa", vpa);
            jSONObject.put("mpin", userMpinDetails.getMpin());
            jSONObject.put("bioAuthCred", userMpinDetails.getBioAuthCred());
            jSONObject.put(HicDZW.KEY_ACC_REF_ID, bankDetails.getDerivedAccRefId());
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
        }
        jSONObject.toString();
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final String eszJ2B0a() {
        String strMnnFu = UpiGTMLoader.pv6OM().mnnFu();
        Intrinsics.checkNotNullExpressionValue(strMnnFu, "getUpiBalanceEnquiryUrl(...)");
        return strMnnFu;
    }
}
