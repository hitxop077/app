package com.paytmbank.walletnew;

import android.app.Activity;
import android.webkit.URLUtil;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import com.paytmbank.walletnew.passbook.beans.CJRP2BStatus;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class U8IuGi0 {
    public static final U8IuGi0 eszJ2B0a = new U8IuGi0();

    public final void eszJ2B0a(Activity activity, HQRREN responseListener, SKLHgO6 sKLHgO6) {
        Intrinsics.checkNotNullParameter(responseListener, "responseListener");
        if (activity == null) {
            return;
        }
        String stringFromGTM = PassbookHelper.getImplListener().getStringFromGTM(AddMoneyGTMConstants.KEY_P2B_STATUS);
        if (stringFromGTM == null) {
            stringFromGTM = "";
        }
        if (URLUtil.isValidUrl(stringFromGTM)) {
            String strAXYSYCVY = p497q7.Lx1jI.aXYSYCVY(activity, stringFromGTM);
            HashMap map = new HashMap();
            map.put("ssotoken", p497q7.VVpVRy.zDWsfFRp(activity));
            map.put("Content-Type", "application/json");
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("txnType", "PAYER_TO_BANK_TRANSFER");
                jSONObject.put("request", jSONObject2);
                jSONObject.put("ipAddress", CJRWalletConstants.WALLET_IP_ADDRESS_VALUE);
                jSONObject.put("platformName", "PayTM");
                jSONObject.put("operationType", "P2B_TRANSFER");
                jSONObject.put("channel", "MP-ANDROID");
                String strANB31q = p497q7.Lx1jI.aNB31q(activity);
                Intrinsics.checkNotNullExpressionValue(strANB31q, "getAppVersionName(...)");
                jSONObject.put("version", strANB31q);
            } catch (JSONException unused) {
            }
            HTkVBZ3.eszJ2B0a(activity.getApplicationContext()).aXYSYCVY(new MwFCYRl(strAXYSYCVY, responseListener, sKLHgO6, new CJRP2BStatus(), null, map, jSONObject.toString(), PBCommonNetworkCall.MethodType.POST, PBCommonNetworkCall.VerticalId.PB_WALLET, PBCommonNetworkCall.UserFacing.SILENT, U8IuGi0.class.getName()));
        }
    }
}
