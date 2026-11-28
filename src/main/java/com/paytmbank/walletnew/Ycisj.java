package com.paytmbank.walletnew;

import android.content.Context;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.widgets.ylg.jGfEYZZVjlBl;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Ycisj {
    public static final Ycisj eszJ2B0a = new Ycisj();

    public final MwFCYRl eszJ2B0a(Context context, String str, String str2, String str3, String str4, String str5, HQRREN hqrren, SKLHgO6 sKLHgO6) {
        String strRjljd6i;
        String stringFromGTM = PassbookHelper.getImplListener().getStringFromGTM("PaytmCashLedgerSearchAPI", AddMoneyGTMConstants.BANK_PASSBOOK_USER_TRANSACTION_HISTORY_URL);
        HashMap map = new HashMap();
        String bankSSOToken = PassbookHelper.getImplListener().getBankSSOToken();
        if (bankSSOToken == null || (strRjljd6i = com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a.rjljd6i(bankSSOToken)) == null) {
            strRjljd6i = "";
        }
        map.put("ssotoken", strRjljd6i);
        map.put("Content-Type", "application/json");
        map.put(jGfEYZZVjlBl.TXlWFRqzO, "gzip");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.put("from", str);
            jSONObject.put("startLimit", str2);
            jSONObject.put("to", str3);
            jSONObject.put("payeeId", str4);
            jSONObject.put("lastLimit", str5);
            jSONObject.put("txnMessage", "SUCCESS");
            jSONObject2.put("request", jSONObject);
        } catch (JSONException unused) {
        }
        QpOuCt qpOuCt = new QpOuCt();
        Map mapAXYSYCVY = SSyfW.eszJ2B0a.aXYSYCVY();
        Intrinsics.checkNotNull(mapAXYSYCVY);
        return new MwFCYRl(stringFromGTM, hqrren, sKLHgO6, qpOuCt, mapAXYSYCVY, map, jSONObject2.toString(), PBCommonNetworkCall.MethodType.POST, PBCommonNetworkCall.VerticalId.PB_WALLET, PBCommonNetworkCall.UserFacing.USER_FACING, Ycisj.class.getName());
    }
}
