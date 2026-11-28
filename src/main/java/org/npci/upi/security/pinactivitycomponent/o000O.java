package org.npci.upi.security.pinactivitycomponent;

import android.content.Context;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class o000O {
    public static final String OooO0Oo = "org.npci.upi.security.pinactivitycomponent.o000O";
    public final Context OooO00o;
    public final String OooO0O0;
    public JSONArray OooO0OO;

    public o000O(Context context, String str) {
        this.OooO00o = context;
        this.OooO0OO = new JSONArray();
        this.OooO0O0 = str;
        byte[] bArrOooO00o = o0000.OooO00o("npci_otp_rules.json", context);
        if (bArrOooO00o != null) {
            try {
                this.OooO0OO = new JSONArray(new String(bArrOooO00o));
            } catch (Exception e10) {
                o000Oo0.OooO00o(OooO0Oo, e10);
            }
        }
    }

    public o000O0O0 OooO00o(int i10, String str, String str2) {
        for (int i11 = 0; i11 < this.OooO0OO.length(); i11++) {
            try {
                o000O0O0 o000o0o0OooO00o = OooO00o(i10, str2, str, this.OooO0OO.getJSONObject(i11));
                if (o000o0o0OooO00o != null) {
                    return o000o0o0OooO00o;
                }
            } catch (Exception e10) {
                o000Oo0.OooO00o(OooO0Oo, e10);
                return null;
            }
        }
        return null;
    }

    public final o000O0O0 OooO00o(int i10, String str, String str2, JSONObject jSONObject) {
        try {
            if (!OooO00o(str2, jSONObject.getJSONArray("sender")) || !OooO00o(str, jSONObject.getString("message"))) {
                return null;
            }
            Matcher matcher = Pattern.compile("\\b(\\d{4}|\\d{6}|\\d{8}|\\d{10}|\\d{12})\\b").matcher(str);
            o000O0O0 o000o0o0 = new o000O0O0();
            o000o0o0.OooO0O0(str);
            if (matcher.find() && matcher.groupCount() >= 0) {
                o000o0o0.OooO00o(matcher.group(0));
                oo0o0Oo oo0o0ooOooO00o = oo0o0Oo.OooO00o(this.OooO00o, this.OooO0O0);
                if (oo0o0ooOooO00o != null) {
                    if (!str.contains("Aadhaar") && !str.contains("AADHAAR")) {
                        oo0o0ooOooO00o.OooO00o("otp_type_bank", o000o0o0.OooO00o());
                        return o000o0o0;
                    }
                    oo0o0ooOooO00o.OooO00o("otp_type_aadhaar", o000o0o0.OooO00o());
                    return o000o0o0;
                }
            }
            return null;
        } catch (JSONException unused) {
        }
    }

    public final boolean OooO00o(String str, String str2) {
        return Pattern.compile(str2, 2).matcher(str).find();
    }

    public final boolean OooO00o(String str, JSONArray jSONArray) {
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            if (Pattern.compile(jSONArray.getString(i10), 2).matcher(str).find()) {
                return true;
            }
        }
        return false;
    }
}
