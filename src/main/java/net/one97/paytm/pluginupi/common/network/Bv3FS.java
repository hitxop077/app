package net.one97.paytm.pluginupi.common.network;

import Mj.UpiCredsAllowed;
import Mj.UpiLrnDetails;
import Mj.UpiSinglePspBankAccount;
import android.app.Application;
import android.content.Context;
import com.google.gson.JsonObject;
import java.util.Iterator;
import net.one97.paytm.common.entity.offline_pg.pgTransactionRequest.CJRPGTransactionRequestUtils;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.utils.FsJiNjAN;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.QLaNltKD;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class Bv3FS {
    public static JSONObject aXYSYCVY(UpiSinglePspBankAccount upiSinglePspBankAccount) {
        JSONObject jSONObjectZPJpxWz = zPJpxWz();
        if (upiSinglePspBankAccount.getPspLinkedAccount().getUpiCredsAllowed() == null) {
            return null;
        }
        try {
            for (UpiCredsAllowed upiCredsAllowed : upiSinglePspBankAccount.getPspLinkedAccount().getUpiCredsAllowed()) {
                if (upiCredsAllowed.getCredsAllowedSubtype().equalsIgnoreCase("ATMPIN")) {
                    jSONObjectZPJpxWz.put("type", upiCredsAllowed.getCredsAllowedType());
                    jSONObjectZPJpxWz.put("subtype", upiCredsAllowed.getCredsAllowedSubtype());
                    jSONObjectZPJpxWz.put("dType", upiCredsAllowed.getCredsAllowedDType());
                    jSONObjectZPJpxWz.put("dLength", upiCredsAllowed.getCredsAllowedDLength());
                }
            }
        } catch (JSONException e10) {
            ZKBAd.zDWsfFRp(e10);
        }
        return jSONObjectZPJpxWz;
    }

    public static String bsO5Vo(String str, String str2, Application application, String str3, String str4, String str5, byte[] bArr, String str6, String str7) {
        JsonObject jsonObject = new JsonObject();
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str3);
            sb2.append("|");
            sb2.append(str);
            sb2.append("|");
            sb2.append(ZTkvew3.yxejkub(application));
            sb2.append("|");
            sb2.append(ZTkvew3.fk0tr(application, Boolean.TRUE));
            sb2.append("|");
            sb2.append(ZTkvew3.c1pvtY(application));
            sb2.append("|");
            sb2.append(str5);
            sb2.append("|");
            sb2.append(str5);
            sb2.append("|");
            sb2.append("0.00");
            sb2.append("|");
            sb2.append(str6);
            sb2.append("|");
            sb2.append(str7);
            O0DWnU.eszJ2B0a("CLService", "trust :: " + ((Object) sb2));
            jsonObject.addProperty(str3, FsJiNjAN.eszJ2B0a(sb2.toString(), str2, str4, str3, bArr));
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
        }
        return jsonObject.toString();
    }

    public static String c1pvtY(Context context) {
        String strBsO5Vo = QLaNltKD.aXYSYCVY(context.getApplicationContext()).bsO5Vo("upi_plugin_list_keys_response", "", true);
        if (strBsO5Vo.equals("")) {
            return null;
        }
        return strBsO5Vo;
    }

    public static String dUI84() {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            jSONArray.put(mTWLV());
            jSONObject.put("CredAllowed", jSONArray);
        } catch (JSONException e10) {
            ZKBAd.zDWsfFRp(e10);
        }
        return jSONObject.toString();
    }

    public static String eLbhX59K(UpiSinglePspBankAccount upiSinglePspBankAccount) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = null;
        try {
            jSONObject = new JSONObject();
            try {
                jSONObject.put("payerBankName", upiSinglePspBankAccount.getBank());
                jSONObject.put("backgroundColor", "#FFFFFF");
                jSONObject.put("resendIssuerOTPFeature", UpiGTMLoader.pv6OM().r1Qlf());
                jSONObject.put("issuerResendOTPLimit", UpiGTMLoader.pv6OM().iQJlO());
                jSONObject.put("forgotUpiPINEnabled", UpiGTMLoader.pv6OM().k3b39g5());
                jSONObject.put("resendAadhaarOTPFeature", UpiGTMLoader.pv6OM().xtDvlagA());
                jSONObject.put("aadhaarResendOTPLimit", UpiGTMLoader.pv6OM().kuaYnerb());
                jSONObject.put("enableUserAuth", UpiGTMLoader.pv6OM().e0iijGfH());
                jSONObject.put("aadhaarResendOTPLimit", UpiGTMLoader.pv6OM().kuaYnerb());
            } catch (JSONException e10) {
                e = e10;
                jSONObject2 = jSONObject;
                ZKBAd.zDWsfFRp(e);
                jSONObject = jSONObject2;
            }
        } catch (JSONException e11) {
            e = e11;
        }
        return jSONObject.toString();
    }

    public static JSONObject eszJ2B0a(UpiSinglePspBankAccount upiSinglePspBankAccount) {
        JSONObject jSONObjectQLLw0g = qLLw0g();
        if (upiSinglePspBankAccount.getPspLinkedAccount().getUpiCredsAllowed() == null) {
            return null;
        }
        try {
            Iterator<UpiCredsAllowed> it2 = upiSinglePspBankAccount.getPspLinkedAccount().getUpiCredsAllowed().iterator();
            while (it2.hasNext()) {
                if (CJRPGTransactionRequestUtils.PAYER_UPI_MPIN.equalsIgnoreCase(it2.next().getCredsAllowedSubtype())) {
                    jSONObjectQLLw0g.put("type", SFMiYa.KEY_VAL_OTP);
                    jSONObjectQLLw0g.put("subtype", "AADHAAR");
                    jSONObjectQLLw0g.put("dType", "NUM");
                    jSONObjectQLLw0g.put("dLength", "6");
                }
            }
        } catch (JSONException e10) {
            ZKBAd.zDWsfFRp(e10);
        }
        return jSONObjectQLLw0g;
    }

    public static String ivfTYNl(UpiSinglePspBankAccount upiSinglePspBankAccount) {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            jSONArray.put(rJCQt16(upiSinglePspBankAccount));
            jSONArray.put(jAM6dcNA(upiSinglePspBankAccount));
            jSONObject.put("CredAllowed", jSONArray);
        } catch (JSONException e10) {
            ZKBAd.zDWsfFRp(e10);
        }
        return jSONObject.toString();
    }

    public static JSONObject jAM6dcNA(UpiSinglePspBankAccount upiSinglePspBankAccount) {
        JSONObject jSONObjectQ1ORKN = q1ORKN();
        if (upiSinglePspBankAccount.getPspLinkedAccount().getUpiCredsAllowed() == null) {
            return null;
        }
        try {
            for (UpiCredsAllowed upiCredsAllowed : upiSinglePspBankAccount.getPspLinkedAccount().getUpiCredsAllowed()) {
                if (upiCredsAllowed.getCredsAllowedSubtype().equalsIgnoreCase(CJRPGTransactionRequestUtils.PAYER_UPI_MPIN)) {
                    jSONObjectQ1ORKN.put("type", upiCredsAllowed.getCredsAllowedType());
                    jSONObjectQ1ORKN.put("subtype", "NMPIN");
                    jSONObjectQ1ORKN.put("dType", upiCredsAllowed.getCredsAllowedDType());
                    jSONObjectQ1ORKN.put("dLength", upiCredsAllowed.getCredsAllowedDLength());
                }
            }
        } catch (JSONException e10) {
            ZKBAd.zDWsfFRp(e10);
        }
        return jSONObjectQ1ORKN;
    }

    public static JSONObject mTWLV() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", "DEVICE");
            jSONObject.put("subtype", "IDENTITY");
            jSONObject.put("dType", "ALPH");
            jSONObject.put("dLength", "2048");
            return jSONObject;
        } catch (Exception e10) {
            ZKBAd.ivfTYNl(e10);
            return jSONObject;
        }
    }

    public static String n84TFkA9(String str, Context context, String str2, String str3, String str4, String str5, String str6, String str7) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = null;
        try {
            JSONObject jSONObject3 = new JSONObject();
            try {
                JSONArray jSONArray = new JSONArray();
                JSONArray jSONArray2 = new JSONArray();
                jSONArray.put(str);
                jSONArray2.put(str2);
                jSONObject3.put("txnId", jSONArray);
                jSONObject3.put("deviceId", ZTkvew3.c1pvtY(context));
                Object objValueOf = str7;
                if (str7 == null) {
                    objValueOf = Long.valueOf(System.currentTimeMillis());
                }
                jSONObject3.put("txnTimestamp", objValueOf);
                jSONObject3.put("accountRef", str6);
                jSONObject3.put("appId", ZTkvew3.yxejkub(context));
                jSONObject3.put("mobileNumber", ZTkvew3.fk0tr(context, Boolean.TRUE));
                jSONObject3.put("credType", jSONArray2);
                jSONObject3.put("random", str3);
                jSONObject3.put("txnAmount", str5);
                jSONObject3.put("payerAddr", str4);
                jSONObject3.put("payeeAddr", str4);
                jSONObject = jSONObject3;
            } catch (JSONException e10) {
                e = e10;
                jSONObject2 = jSONObject3;
                ZKBAd.zDWsfFRp(e);
                jSONObject = jSONObject2;
            }
        } catch (JSONException e11) {
            e = e11;
        }
        return jSONObject.toString();
    }

    public static String oZ7qYn(UpiSinglePspBankAccount upiSinglePspBankAccount) {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            jSONArray.put(rtsRj(upiSinglePspBankAccount));
            jSONArray.put(rJCQt16(upiSinglePspBankAccount));
            if (upiSinglePspBankAccount.getPspLinkedAccount().isFormat2Bank()) {
                jSONArray.put(aXYSYCVY(upiSinglePspBankAccount));
            }
            jSONObject.put("CredAllowed", jSONArray);
        } catch (JSONException e10) {
            ZKBAd.zDWsfFRp(e10);
        }
        return jSONObject.toString();
    }

    public static String osx7Pl0E(UpiSinglePspBankAccount upiSinglePspBankAccount) {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            jSONArray.put(rJCQt16(upiSinglePspBankAccount));
            jSONObject.put("CredAllowed", jSONArray);
        } catch (JSONException e10) {
            ZKBAd.zDWsfFRp(e10);
        }
        return jSONObject.toString();
    }

    public static String oyaOvpOs(String str, String str2) {
        JSONArray jSONArray = new JSONArray();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("name", "note");
            jSONObject.put("value", "Verify UPI PIN");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("name", "account");
            jSONObject2.put("value", str2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("name", "refId");
            jSONObject3.put("value", str);
            jSONArray.put(jSONObject);
            jSONArray.put(jSONObject2);
            jSONArray.put(jSONObject3);
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
        }
        return jSONArray.toString();
    }

    public static JSONObject q1ORKN() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", "PIN");
            jSONObject.put("subtype", "NMPIN");
            jSONObject.put("dType", "NUM | ALPH");
            jSONObject.put("dLength", "6");
            return jSONObject;
        } catch (JSONException e10) {
            ZKBAd.zDWsfFRp(e10);
            return jSONObject;
        }
    }

    public static JSONObject qLLw0g() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", "PIN");
            jSONObject.put("subtype", CJRPGTransactionRequestUtils.PAYER_UPI_MPIN);
            jSONObject.put("dType", "NUM | ALPH");
            jSONObject.put("dLength", "6");
            return jSONObject;
        } catch (JSONException e10) {
            ZKBAd.zDWsfFRp(e10);
            return jSONObject;
        }
    }

    public static JSONObject rJCQt16(UpiSinglePspBankAccount upiSinglePspBankAccount) {
        JSONObject jSONObjectQLLw0g = qLLw0g();
        if (upiSinglePspBankAccount.getPspLinkedAccount().getUpiCredsAllowed() == null) {
            return null;
        }
        try {
            for (UpiCredsAllowed upiCredsAllowed : upiSinglePspBankAccount.getPspLinkedAccount().getUpiCredsAllowed()) {
                if (CJRPGTransactionRequestUtils.PAYER_UPI_MPIN.equalsIgnoreCase(upiCredsAllowed.getCredsAllowedSubtype())) {
                    jSONObjectQLLw0g.put("type", upiCredsAllowed.getCredsAllowedType());
                    jSONObjectQLLw0g.put("subtype", upiCredsAllowed.getCredsAllowedSubtype());
                    jSONObjectQLLw0g.put("dType", upiCredsAllowed.getCredsAllowedDType());
                    jSONObjectQLLw0g.put("dLength", upiCredsAllowed.getCredsAllowedDLength());
                }
            }
        } catch (JSONException e10) {
            ZKBAd.zDWsfFRp(e10);
        }
        return jSONObjectQLLw0g;
    }

    public static String rjljd6i(UpiSinglePspBankAccount upiSinglePspBankAccount) {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            jSONArray.put(rtsRj(upiSinglePspBankAccount));
            jSONArray.put(rJCQt16(upiSinglePspBankAccount));
            jSONArray.put(eszJ2B0a(upiSinglePspBankAccount));
            jSONObject.put("CredAllowed", jSONArray);
        } catch (JSONException e10) {
            ZKBAd.zDWsfFRp(e10);
        }
        return jSONObject.toString();
    }

    public static JSONObject rtsRj(UpiSinglePspBankAccount upiSinglePspBankAccount) {
        JSONObject jSONObjectUTIfLNK0 = uTIfLNK0();
        if (upiSinglePspBankAccount.getPspLinkedAccount().getUpiCredsAllowed() == null) {
            return null;
        }
        try {
            for (UpiCredsAllowed upiCredsAllowed : upiSinglePspBankAccount.getPspLinkedAccount().getUpiCredsAllowed()) {
                if (upiCredsAllowed.getCredsAllowedSubtype().equalsIgnoreCase(SFMiYa.KEY_VAL_OTP) || upiCredsAllowed.getCredsAllowedSubtype().equalsIgnoreCase("SMS")) {
                    jSONObjectUTIfLNK0.put("type", upiCredsAllowed.getCredsAllowedType());
                    jSONObjectUTIfLNK0.put("subtype", upiCredsAllowed.getCredsAllowedSubtype());
                    jSONObjectUTIfLNK0.put("dType", upiCredsAllowed.getCredsAllowedDType());
                    jSONObjectUTIfLNK0.put("dLength", upiCredsAllowed.getCredsAllowedDLength());
                }
            }
        } catch (JSONException e10) {
            ZKBAd.zDWsfFRp(e10);
        }
        return jSONObjectUTIfLNK0;
    }

    public static String sMxPLer(String str, String str2, Context context, String str3, String str4, String str5, byte[] bArr) {
        JsonObject jsonObject = new JsonObject();
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str3);
            sb2.append("|");
            sb2.append(str);
            sb2.append("|");
            sb2.append(ZTkvew3.yxejkub(context));
            sb2.append("|");
            sb2.append(ZTkvew3.fk0tr(context, Boolean.TRUE));
            sb2.append("|");
            sb2.append(ZTkvew3.c1pvtY(context));
            sb2.append("|");
            sb2.append(str5);
            sb2.append("|");
            sb2.append(str5);
            sb2.append("|");
            sb2.append("0.00");
            O0DWnU.eszJ2B0a("CLService", "trust :: " + ((Object) sb2));
            jsonObject.addProperty(str3, FsJiNjAN.eszJ2B0a(sb2.toString(), str2, str4, str3, bArr));
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
        }
        return jsonObject.toString();
    }

    public static JSONObject uTIfLNK0() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", SFMiYa.KEY_VAL_OTP);
            jSONObject.put("subtype", "SMS");
            jSONObject.put("dType", "NUM | ALPH");
            jSONObject.put("dLength", "6");
            return jSONObject;
        } catch (JSONException e10) {
            ZKBAd.zDWsfFRp(e10);
            return jSONObject;
        }
    }

    public static String uYRSwDm() {
        return "NPCI";
    }

    public static String yxejkub() {
        return "en_US";
    }

    public static String zDWsfFRp(UpiLrnDetails upiLrnDetails) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = null;
        try {
            jSONObject = new JSONObject();
            try {
                jSONObject.put("payerBankName", upiLrnDetails.getSubTitle());
                jSONObject.put("backgroundColor", "#FFFFFF");
                jSONObject.put("enableOfflineTxn", false);
                jSONObject.put("enableUserAuth", UpiGTMLoader.pv6OM().e0iijGfH());
            } catch (JSONException e10) {
                e = e10;
                jSONObject2 = jSONObject;
                ZKBAd.zDWsfFRp(e);
                jSONObject = jSONObject2;
            }
        } catch (JSONException e11) {
            e = e11;
        }
        return jSONObject.toString();
    }

    public static JSONObject zPJpxWz() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", "PIN");
            jSONObject.put("subtype", "ATMPIN");
            jSONObject.put("dType", "NUM");
            jSONObject.put("dLength", "4");
            return jSONObject;
        } catch (JSONException e10) {
            ZKBAd.zDWsfFRp(e10);
            return jSONObject;
        }
    }
}
