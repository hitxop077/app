package org.npci.upi.security.pinactivitycomponent;

import Ac.RFQ3AA8;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class o00O000 {
    public final OooOOOO OooO00o;

    public o00O000(OooOOOO oooOOOO) {
        this.OooO00o = oooOOOO;
    }

    public String OooO00o(JSONObject jSONObject) {
        String strOooO00o;
        if (jSONObject.optString("credType", "").equalsIgnoreCase("auth")) {
            strOooO00o = OooO00o("MTQ=");
        } else if (jSONObject.has("eRupeeWalletAddress")) {
            strOooO00o = OooO00o("MS03LTItMTEtMTI=");
        } else {
            strOooO00o = jSONObject.optString("isP2mTxn").equals("true") ? OooO00o("MTM=") : OooO00o("MS03LTItNA==");
        }
        o000Oo0.OooO00o("Common Library", "Salt Format: " + strOooO00o);
        o000Oo0.OooO00o("Common Library", "Temp Salt Format: " + strOooO00o);
        if (strOooO00o == null || strOooO00o.isEmpty()) {
            return null;
        }
        Matcher matcher = Pattern.compile("\\[([^\\]]*)\\]").matcher(strOooO00o);
        StringBuffer stringBuffer = new StringBuffer(1000);
        while (matcher.find()) {
            String strGroup = matcher.group();
            matcher.appendReplacement(stringBuffer, Matcher.quoteReplacement(jSONObject.optString(strGroup.substring(1, strGroup.length() - 1))));
        }
        matcher.appendTail(stringBuffer);
        String string = stringBuffer.toString();
        o000Oo0.OooO00o("Common Library", "Output Salt: " + string);
        return string;
    }

    public final String OooO00o(String str) {
        String str2 = "";
        for (String str3 : new String(OooOO0O.OooO00o(str, -1)).split(RFQ3AA8.GTM_CONSTANTS_SEPERATER)) {
            str2 = str2 + this.OooO00o.OooO0O0(str3);
        }
        return new String(OooOO0O.OooO00o(str2, -1));
    }
}
