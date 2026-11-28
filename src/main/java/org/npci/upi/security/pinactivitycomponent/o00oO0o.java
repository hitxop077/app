package org.npci.upi.security.pinactivitycomponent;

import android.content.Context;
import android.os.Bundle;
import easypay.manager.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import net.one97.paytm.common.entity.offline_pg.pgTransactionRequest.CJRPGTransactionRequestUtils;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class o00oO0o {
    public static final String OooOo = "o00oO0o";
    public JSONArray OooO;
    public Bundle OooO00o;
    public Context OooO0O0;
    public JSONObject OooO0OO;
    public JSONArray OooO0Oo;
    public JSONArray OooO0o;
    public JSONObject OooO0o0;
    public String OooO0oO;
    public JSONArray OooO0oo;
    public Boolean OooOO0;
    public OooOOOO OooOO0o;
    public int OooOOO;
    public final o0OOO0o OooOOO0;
    public boolean OooOOOO;
    public boolean OooOOOo;
    public boolean OooOOo;
    public boolean OooOOo0;
    public String OooOOoo;
    public String OooOo0;
    public String OooOo00;
    public Boolean OooOO0O = null;
    public final HashMap OooOo0O = new HashMap();
    public final JSONObject OooOo0o = new JSONObject();

    public o00oO0o(Bundle bundle, Context context) {
        String string;
        this.OooO0OO = null;
        this.OooO0Oo = null;
        this.OooO0o0 = null;
        this.OooO0o = null;
        this.OooO0oO = "en_US";
        this.OooOO0 = Boolean.FALSE;
        this.OooOOO = 2;
        this.OooOOOO = false;
        this.OooOOOo = false;
        this.OooOOo0 = false;
        this.OooOOo = false;
        this.OooOOoo = "";
        this.OooOo00 = "";
        this.OooOOO0 = new o0OOO0o(context);
        if (bundle != null) {
            this.OooO00o = bundle;
            this.OooO0O0 = context;
            try {
                String string2 = bundle.getString("configuration");
                this.OooOo0 = bundle.getString("serviceType");
                if (string2 != null) {
                    this.OooO0OO = new JSONObject(string2);
                }
                if (this.OooO0OO.has("resendAadhaarOTPFeature")) {
                    this.OooOOOO = this.OooO0OO.getBoolean("resendAadhaarOTPFeature");
                } else if (this.OooO0OO.has("resendIssuerOTPFeature")) {
                    this.OooOOOO = this.OooO0OO.getBoolean("resendIssuerOTPFeature");
                }
                if (this.OooO0OO.has("aadhaarResendOTPLimit")) {
                    int i10 = Integer.parseInt(this.OooO0OO.getString("aadhaarResendOTPLimit"));
                    this.OooOOO = i10;
                    if (i10 > 3) {
                        this.OooOOO = 3;
                    }
                } else if (this.OooO0OO.has("issuerResendOTPLimit")) {
                    int i11 = Integer.parseInt(this.OooO0OO.getString("issuerResendOTPLimit"));
                    this.OooOOO = i11;
                    if (i11 > 3) {
                        this.OooOOO = 3;
                    }
                } else {
                    this.OooOOO = 2;
                }
                if (this.OooOOOO && this.OooOOO <= 0) {
                    this.OooOOOO = false;
                }
                if (this.OooO0OO.has("captureCardDetails")) {
                    this.OooOOOo = this.OooO0OO.getBoolean("captureCardDetails");
                }
                if (this.OooO0OO.has("forgotUpiPINEnabled")) {
                    this.OooOOo0 = this.OooO0OO.getBoolean("forgotUpiPINEnabled");
                }
                if (this.OooO0OO.has("payerBankName")) {
                    this.OooOOoo = this.OooO0OO.getString("payerBankName");
                }
                String string3 = bundle.getString("controls");
                if (string3 != null && (string = new JSONObject(string3).getString("CredAllowed")) != null) {
                    this.OooO0Oo = new JSONArray(string);
                    OooOOOO();
                    JSONObject jSONObjectOptJSONObject = this.OooO0Oo.optJSONObject(0);
                    if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optString("subtype", "").equals(CJRPGTransactionRequestUtils.PAYER_UPI_MPIN)) {
                        this.OooOO0 = Boolean.TRUE;
                    }
                    if (this.OooO0Oo.length() == 1) {
                        String string4 = this.OooO0Oo.getJSONObject(0).getString("subtype");
                        if (this.OooOo0.equals("UPI")) {
                            if ((string4 != null && string4.equals("IDENTITY")) || string4.equals("SIGNATURE") || string4.equals("LOGS") || string4.equals("DS") || string4.equals("rotate")) {
                                this.OooOOo = true;
                            }
                        } else if (this.OooOo0.equals("ERUPEE") && string4 != null && string4.equals("IDENTITY")) {
                            this.OooOOo = true;
                        }
                    }
                }
                String string5 = bundle.getString("salt");
                if (string5 != null) {
                    this.OooO0o0 = new JSONObject(string5);
                }
                String string6 = bundle.getString("payInfo");
                if (string6 != null) {
                    this.OooO0o = new JSONArray(string6);
                    for (int i12 = 0; i12 < this.OooO0o.length(); i12++) {
                        try {
                            if (((JSONObject) this.OooO0o.get(i12)).optString("name", "").equals("account")) {
                                String strOptString = ((JSONObject) this.OooO0o.get(i12)).optString("value", "");
                                this.OooOo00 = strOptString;
                                this.OooOo00 = strOptString.substring(strOptString.length() - 4);
                                this.OooOo00 = "XXXX" + this.OooOo00;
                                break;
                            }
                            continue;
                        } catch (Exception e10) {
                            o000Oo0.OooO0O0(OooOo);
                            o000Oo0.OooO00o(e10);
                        }
                    }
                }
                String string7 = bundle.getString("languagePref");
                if (string7 != null) {
                    this.OooO0oO = string7;
                }
                try {
                    this.OooO0oo = this.OooO0o0.getJSONArray("credType");
                    this.OooO = this.OooO0o0.getJSONArray("txnId");
                } catch (Exception e11) {
                    o000Oo0.OooO0O0(OooOo);
                    o000Oo0.OooO00o(e11);
                }
            } catch (Exception e12) {
                o000Oo0.OooO0O0("ERR_CB");
                o000Oo0.OooO0O0(e12);
            }
        }
    }

    public JSONObject OooO() {
        return this.OooO0o0;
    }

    public void OooO00o(Context context) {
        o0000oo o0000ooVar = new o0000oo();
        try {
            this.OooOO0o = new OooOOOO(context, o0000ooVar);
            o0000ooVar.OooO00o(this.OooO00o, context);
        } catch (Exception e10) {
            o000Oo0.OooO0O0(e10);
            if (e10 instanceof OooOo00) {
                OooOo00 oooOo00 = (OooOo00) e10;
                ((GetCredential) context).OooO0O0(oooOo00.OooO00o(), oooOo00.OooO0O0());
                throw e10;
            }
            if (!(e10 instanceof o00O0O)) {
                ((GetCredential) context).OooO0O0("L16", Constants.UNKNOWN_ERROR);
                throw e10;
            }
            StringBuilder sb2 = new StringBuilder();
            o00O0O o00o0o = (o00O0O) e10;
            sb2.append(o00o0o.OooO00o());
            sb2.append("");
            ((GetCredential) context).OooO0O0(sb2.toString(), o00o0o.OooO0O0());
            throw e10;
        }
    }

    public JSONObject OooO0O0() {
        return this.OooO0OO;
    }

    public JSONArray OooO0OO() {
        return this.OooO0Oo;
    }

    public JSONObject OooO0Oo() {
        return this.OooOo0o;
    }

    public HashMap OooO0o() {
        return this.OooOo0O;
    }

    public JSONArray OooO0o0() {
        return this.OooO0oo;
    }

    public String OooO0oO() {
        return this.OooO0oO;
    }

    public JSONArray OooO0oo() {
        return this.OooO0o;
    }

    public String OooOO0() {
        return this.OooOo0;
    }

    public JSONArray OooOO0O() {
        return this.OooO;
    }

    public boolean OooOO0o() {
        return this.OooOOOo;
    }

    public Boolean OooOOO() {
        return this.OooOO0;
    }

    public boolean OooOOO0() {
        return this.OooOOo;
    }

    public final void OooOOOO() throws JSONException {
        ArrayList arrayList = new ArrayList();
        JSONObject jSONObject = null;
        JSONObject jSONObject2 = null;
        JSONObject jSONObject3 = null;
        JSONObject jSONObject4 = null;
        JSONObject jSONObject5 = null;
        JSONObject jSONObject6 = null;
        JSONObject jSONObject7 = null;
        JSONObject jSONObject8 = null;
        JSONObject jSONObject9 = null;
        JSONObject jSONObject10 = null;
        for (int i10 = 0; i10 < this.OooO0Oo.length(); i10++) {
            try {
                String strOptString = ((JSONObject) this.OooO0Oo.get(i10)).optString("subtype", "");
                if (strOptString.equals("ATM")) {
                    jSONObject = this.OooO0Oo.getJSONObject(i10);
                }
                if (strOptString.equals("ATMPIN")) {
                    jSONObject4 = this.OooO0Oo.getJSONObject(i10);
                }
                if (strOptString.matches("OTP|SMS|HOTP|TOTP")) {
                    jSONObject2 = this.OooO0Oo.getJSONObject(i10);
                }
                if (strOptString.equals(CJRPGTransactionRequestUtils.PAYER_UPI_MPIN)) {
                    jSONObject3 = this.OooO0Oo.getJSONObject(i10);
                }
                if (strOptString.equals("NMPIN")) {
                    jSONObject9 = this.OooO0Oo.getJSONObject(i10);
                }
                if (strOptString.equals("TPIN")) {
                    jSONObject5 = this.OooO0Oo.getJSONObject(i10);
                }
                if (strOptString.equals("NTPIN")) {
                    jSONObject6 = this.OooO0Oo.getJSONObject(i10);
                }
                if (strOptString.equals("AADHAAR")) {
                    jSONObject7 = this.OooO0Oo.getJSONObject(i10);
                    if (!this.OooO0OO.has("resendAadhaarOTPFeature")) {
                        this.OooOOOO = false;
                    }
                }
                if (strOptString.equals("PID")) {
                    jSONObject8 = this.OooO0Oo.getJSONObject(i10);
                    if (!this.OooO0OO.has("resendAadhaarOTPFeature")) {
                        this.OooOOOO = false;
                    }
                }
                if (strOptString.equals("initial") && !this.OooO0OO.has("resendAadhaarOTPFeature")) {
                    try {
                        this.OooOOOO = false;
                    } catch (Exception e10) {
                        e = e10;
                        o000Oo0.OooO00o(OooOo, e);
                    }
                }
                if (strOptString.equals("SIGNATURE")) {
                    jSONObject10 = this.OooO0Oo.getJSONObject(i10);
                }
            } catch (Exception e11) {
                e = e11;
            }
        }
        if (this.OooO0Oo.length() == 3 && jSONObject != null && jSONObject2 != null && jSONObject3 != null) {
            arrayList.add(jSONObject2);
            arrayList.add(jSONObject);
            arrayList.add(jSONObject3);
        }
        if (this.OooO0Oo.length() == 3 && jSONObject4 != null && jSONObject2 != null && jSONObject3 != null) {
            arrayList.add(jSONObject2);
            arrayList.add(jSONObject4);
            arrayList.add(jSONObject3);
        }
        if (this.OooO0Oo.length() == 2 && jSONObject6 != null && jSONObject2 != null) {
            arrayList.add(jSONObject2);
            arrayList.add(jSONObject6);
        }
        if (this.OooO0Oo.length() == 2 && jSONObject5 != null && jSONObject2 != null) {
            arrayList.add(jSONObject2);
            arrayList.add(jSONObject5);
        }
        if (this.OooO0Oo.length() == 2 && jSONObject6 != null && jSONObject5 != null) {
            arrayList.add(jSONObject5);
            arrayList.add(jSONObject6);
        }
        if (this.OooO0Oo.length() == 3 && jSONObject7 != null && jSONObject2 != null && jSONObject3 != null) {
            arrayList.add(jSONObject7);
            arrayList.add(jSONObject2);
            arrayList.add(jSONObject3);
        }
        if (this.OooO0Oo.length() == 3 && jSONObject8 != null) {
            arrayList.add(jSONObject2);
            arrayList.add(jSONObject3);
            arrayList.add(jSONObject8);
        }
        if (this.OooO0Oo.length() == 2 && jSONObject2 != null && jSONObject3 != null) {
            arrayList.add(jSONObject2);
            arrayList.add(jSONObject3);
        }
        if (this.OooO0Oo.length() == 2 && jSONObject3 != null && jSONObject9 != null) {
            arrayList.add(jSONObject3);
            arrayList.add(jSONObject9);
        }
        if (this.OooO0Oo.length() == 2 && jSONObject3 != null && jSONObject10 != null) {
            arrayList.add(jSONObject3);
            arrayList.add(jSONObject10);
        }
        if (this.OooO0Oo.length() == 2 && jSONObject5 != null && jSONObject10 != null) {
            arrayList.add(jSONObject5);
            arrayList.add(jSONObject10);
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.OooO0Oo = new JSONArray((Collection) arrayList);
    }

    public void OooO0O0(String str, String str2) {
        this.OooOo0O.put(str, str2);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0094 A[LOOP:1: B:16:0x008e->B:18:0x0094, LOOP_END] */
    public void OooO00o(HashMap map, String str) throws JSONException {
        String str2;
        String str3;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONArray jSONArray;
        JSONArray jSONArray2;
        int i10;
        OooOOOO oooOOOOOooO00o = ((GetCredential) this.OooO0O0).OooO0o().OooO00o();
        for (int i11 = 0; i11 < map.size(); i11++) {
            String strOptString = ((JSONObject) this.OooO0Oo.get(i11)).optString("subtype", "");
            String strOptString2 = ((JSONObject) this.OooO0Oo.get(i11)).optString("type", "");
            if (strOptString.equals(CJRPGTransactionRequestUtils.PAYER_UPI_MPIN)) {
                str3 = "UPI";
            } else {
                if (str.equals("Token") && Arrays.asList("IDENTITY", "SIGNATURE", "LOGS").contains(strOptString)) {
                    str3 = "JweToken";
                } else {
                    str2 = str;
                }
                this.OooO0o0.put("credential", map.get(strOptString));
                jSONObject = new JSONObject(this.OooO0o0.toString());
                jSONObject2 = new JSONObject();
                jSONArray = new JSONArray();
                jSONArray2 = this.OooO0o0.getJSONArray("credType");
                i10 = 0;
                while (i10 < jSONArray2.length()) {
                    jSONObject.put("txnId", this.OooO0o0.getJSONArray("txnId").get(i10));
                    jSONObject.put("credType", this.OooO0o0.getJSONArray("credType").get(i10));
                    jSONArray.put(oooOOOOOooO00o.OooO0OO().OooO00o(jSONObject));
                    int i12 = i10;
                    jSONObject2.put(jSONArray2.getString(i12), o0000O0.OooO00o(oooOOOOOooO00o.OooO00o().OooO00o(jSONArray.getString(i10), strOptString2, strOptString, jSONObject, str2)));
                    i10 = i12 + 1;
                }
                this.OooOo0O.put(strOptString, jSONObject2.toString());
            }
            str2 = str3;
            this.OooO0o0.put("credential", map.get(strOptString));
            jSONObject = new JSONObject(this.OooO0o0.toString());
            jSONObject2 = new JSONObject();
            jSONArray = new JSONArray();
            jSONArray2 = this.OooO0o0.getJSONArray("credType");
            i10 = 0;
            while (i10 < jSONArray2.length()) {
                jSONObject.put("txnId", this.OooO0o0.getJSONArray("txnId").get(i10));
                jSONObject.put("credType", this.OooO0o0.getJSONArray("credType").get(i10));
                jSONArray.put(oooOOOOOooO00o.OooO0OO().OooO00o(jSONObject));
                int i13 = i10;
                jSONObject2.put(jSONArray2.getString(i13), o0000O0.OooO00o(oooOOOOOooO00o.OooO00o().OooO00o(jSONArray.getString(i10), strOptString2, strOptString, jSONObject, str2)));
                i10 = i13 + 1;
            }
            this.OooOo0O.put(strOptString, jSONObject2.toString());
        }
        this.OooOo0O.put("clVersion", this.OooOOO0.OooOO0O(this.OooOo0));
        JSONObject jSONObject3 = this.OooO0OO;
        if (jSONObject3 != null ? Boolean.parseBoolean(jSONObject3.optString("getDeviceDetails", SDKConstants.FALSE)) : false) {
            this.OooOo0O.put("det", oooOOOOOooO00o.OooO00o().OooO0O0(this.OooO0o0, new o000000O(this.OooO0O0).OooO0O0()));
        }
        Bundle bundle = new Bundle();
        bundle.putSerializable("credBlocks", this.OooOo0O);
        oooOOOOOooO00o.OooO0O0().send(1, bundle);
        ((GetCredential) this.OooO0O0).finish();
    }

    public OooOOOO OooO00o() {
        return this.OooOO0o;
    }

    public void OooO00o(String str, String str2) {
        this.OooOo0o.put(str, str2);
    }
}
