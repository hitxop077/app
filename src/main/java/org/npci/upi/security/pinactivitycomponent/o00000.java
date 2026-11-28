package org.npci.upi.security.pinactivitycomponent;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class o00000 {
    public final o0OoOo0 OooO00o;
    public final String OooO0O0;
    public final String OooO0OO = "NPCI-LITE";
    public final String OooO0Oo = "NPCI-ERUPEE";
    public final oo0o0Oo OooO0o0;

    public o00000(o0OoOo0 o0oooo0, oo0o0Oo oo0o0oo, String str) {
        this.OooO00o = o0oooo0;
        this.OooO0O0 = str;
        this.OooO0o0 = oo0o0oo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1 */
    public final o000O00 OooO00o(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        try {
            try {
                if (str7.equals("Lite")) {
                    o000O00 o000o00OooO00o = this.OooO00o.OooO00o("NPCI-LITE", str4, str5, str, str6, Boolean.TRUE);
                    o000o00OooO00o.setType(str2);
                    o000o00OooO00o.setSubType(str3);
                    o000o00OooO00o.getData().setEncryptedBase64String("2.3.lite-v1.8|" + o000o00OooO00o.getData().getEncryptedBase64String());
                    return o000o00OooO00o;
                }
                if (str7.equals("JweToken")) {
                    o000O00 o000o00OooO00o2 = this.OooO00o.OooO00o("NPCI-LITE", str4, str5, str, str6, Boolean.TRUE);
                    o000o00OooO00o2.setType(str2);
                    o000o00OooO00o2.setSubType(str3);
                    o000o00OooO00o2.getData().setEncryptedBase64String("2.4.token-v1.9_v1|" + o000o00OooO00o2.getData().getEncryptedBase64String());
                    return o000o00OooO00o2;
                }
                if (str7.equals("Token")) {
                    o000O00 o000o00OooO00o3 = this.OooO00o.OooO00o(this.OooO0O0, str4, str5, str, str6, Boolean.FALSE);
                    o000o00OooO00o3.setType(str2);
                    o000o00OooO00o3.setSubType(str3);
                    o000o00OooO00o3.getData().setEncryptedBase64String("2.4.token-v1.9_v1|" + o000o00OooO00o3.getData().getEncryptedBase64String());
                    return o000o00OooO00o3;
                }
                o000O00 o000o00OooO00o4 = this.OooO00o.OooO00o(this.OooO0O0, str4, str5, str, str6, Boolean.FALSE);
                o000o00OooO00o4.setType(str2);
                o000o00OooO00o4.setSubType(str3);
                o000o00OooO00o4.getData().setEncryptedBase64String("2.3-v1.8|" + o000o00OooO00o4.getData().getEncryptedBase64String());
                return o000o00OooO00o4;
            } catch (Exception unused) {
                o000Oo0.OooO0O0("Exception while encrypting data");
                return str;
            }
        } catch (Exception unused2) {
            str = 0;
        }
    }

    public String OooO0O0(JSONObject jSONObject, String str) {
        try {
            String strOooO00o = this.OooO0o0.OooO00o(jSONObject.getString("appId"), jSONObject.getString("deviceId"), jSONObject.getString("mobileNumber"));
            o000Oo0.OooO00o("K0 in encryptor", strOooO00o);
            return OooO00o(str, strOooO00o);
        } catch (JSONException unused) {
            o000Oo0.OooO0O0("JSONException while reading Salt");
            return null;
        }
    }

    public o000O00 OooO00o(String str, String str2, String str3, JSONObject jSONObject, String str4) {
        o000O00 o000o00OooO00o = null;
        try {
            String string = jSONObject.getString("txnId");
            String string2 = jSONObject.getString("credential");
            String strOooO00o = this.OooO0o0.OooO00o(jSONObject.getString("appId"), jSONObject.getString("deviceId"), jSONObject.getString("mobileNumber"));
            o000Oo0.OooO00o("K0 in Encryptor :" + strOooO00o);
            Matcher matcher = Pattern.compile("\\{([^}]*)\\}").matcher(str);
            StringBuffer stringBuffer = new StringBuffer();
            if (str2.equalsIgnoreCase("BIOAUTH") && (str3.equalsIgnoreCase("initial") || str3.equalsIgnoreCase("DS") || str3.equalsIgnoreCase("rotate"))) {
                o000O00 o000o00OooO00o2 = OooO00o(str, str2, str3, string, string2, strOooO00o, "Lite");
                o000Oo0.OooO00o("Message 1 :" + o000o00OooO00o2.getData().getEncryptedBase64String());
                return o000o00OooO00o2;
            }
            if (matcher.find()) {
                String strGroup = matcher.group();
                o000o00OooO00o = OooO00o(strGroup.substring(1, strGroup.length() - 1), str2, str3, string, string2, strOooO00o, str4);
                matcher.appendReplacement(stringBuffer, Matcher.quoteReplacement(o000o00OooO00o.getData().getEncryptedBase64String().replaceAll("\n", "")));
            }
            if (stringBuffer.length() > 0) {
                matcher.appendTail(stringBuffer);
            }
            if (o000o00OooO00o != null) {
                String string3 = stringBuffer.toString();
                o000Oo0.OooO00o("Encrypted Data: " + string3);
                o000o00OooO00o.getData().setEncryptedBase64String(string3);
            }
            return o000o00OooO00o;
        } catch (JSONException unused) {
            o000Oo0.OooO0O0("JSONException while reading Salt");
            return null;
        }
    }

    public final String OooO00o(String str, String str2) {
        String strOooO00o;
        try {
            strOooO00o = this.OooO00o.OooO00o(str, str2);
            try {
                return "2.3-v1.8|" + strOooO00o;
            } catch (Exception unused) {
                o000Oo0.OooO0O0("Exception while encrypting data");
                return strOooO00o;
            }
        } catch (Exception unused2) {
            strOooO00o = null;
        }
    }

    public String OooO00o(JSONObject jSONObject, String str) {
        o000Oo0.OooO00o("encryptPidData :" + str);
        String str2 = null;
        try {
            String strOooO00o = this.OooO0o0.OooO00o(jSONObject.getString("appId"), jSONObject.getString("deviceId"), jSONObject.getString("mobileNumber"));
            o000Oo0.OooO00o("K0 in encryptor :" + strOooO00o);
            try {
                str2 = "2.3-v1.8|" + this.OooO00o.OooO0O0(str, strOooO00o);
                o000Oo0.OooO00o("encryptPidData :" + str2);
                return str2;
            } catch (Exception unused) {
                o000Oo0.OooO0O0("Exception while encrypting data");
                return str2;
            }
        } catch (JSONException unused2) {
            o000Oo0.OooO0O0("JSONException while reading Salt");
            return null;
        }
    }
}
