package org.npci.upi.security.pinactivitycomponent;

import android.content.Context;
import android.os.Bundle;
import android.os.ResultReceiver;
import easypay.manager.Constants;
import java.util.Locale;
import net.one97.paytm.common.entity.offline_pg.pgTransactionRequest.CJRPGTransactionRequestUtils;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class o0000oo {
    public static ResultReceiver OooOO0O;
    public oo0o0Oo OooO;
    public String OooO00o;
    public String OooO0O0;
    public JSONObject OooO0OO;
    public JSONObject OooO0Oo;
    public JSONArray OooO0o;
    public JSONObject OooO0o0;
    public Locale OooO0oO;
    public o0OoOo0 OooO0oo;
    public JSONArray OooOO0;

    public void OooO00o(Bundle bundle, Context context) throws OooOo00, o00O0O {
        int i10;
        String string = bundle.getString("serviceType");
        this.OooO = oo0o0Oo.OooO00o(context, string);
        try {
            OooO0o();
            try {
                String string2 = bundle.getString("keyCode");
                this.OooO00o = string2;
                if (string2 == null || string2.isEmpty()) {
                    throw new OooOo00(context, "L06", "l06.message");
                }
                o000Oo0.OooO00o(this.OooO00o);
                try {
                    String string3 = bundle.getString("keyXmlPayload");
                    this.OooO0O0 = string3;
                    if (string3 == null || string3.isEmpty()) {
                        throw new OooOo00(context, "L08", "l08.message");
                    }
                    o000Oo0.OooO00o(this.OooO0O0);
                    this.OooO0oo = new o0OoOo0(this.OooO0O0, string);
                    try {
                        String string4 = bundle.getString("controls");
                        if (string4 == null || string4.isEmpty()) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("type", "PIN");
                            jSONObject.put("subtype", CJRPGTransactionRequestUtils.PAYER_UPI_MPIN);
                            jSONObject.put("dType", "NUM|ALPH");
                            jSONObject.put("dLength", 6);
                            JSONArray jSONArray = new JSONArray();
                            jSONArray.put(jSONObject);
                            JSONObject jSONObject2 = new JSONObject();
                            this.OooO0OO = jSONObject2;
                            jSONObject2.put("CredAllowed", jSONArray);
                        } else {
                            o000Oo0.OooO00o("Controls Received :" + string4);
                            if (string4.contains("AADHAAR") && string4.contains("ATMPIN")) {
                                throw new OooOo00(context, "L32", "l32.message");
                            }
                            this.OooO0OO = new JSONObject(string4);
                        }
                        if (string4 != null && !this.OooO0O0.contains("NPCI-LITE") && (string4.contains("BIOAUTH") || string4.contains("ARQC") || string4.contains("IDENTITY"))) {
                            throw new OooOo00("L40", "Lite or Biometric key not found");
                        }
                        try {
                            String string5 = bundle.getString("salt");
                            JSONObject jSONObject3 = new JSONObject(string5);
                            if (string5 == null || string5.isEmpty()) {
                                throw new OooOo00(context, "L12", "l12.message");
                            }
                            if (!jSONObject3.has("credType")) {
                                throw new OooOo00(context, "L24", "l24.message");
                            }
                            if (!(jSONObject3.get("credType") instanceof JSONArray)) {
                                throw new OooOo00(context, "L27", "l27.message");
                            }
                            JSONArray jSONArray2 = jSONObject3.getJSONArray("credType");
                            if (jSONArray2.length() < 1) {
                                throw new OooOo00(context, "L24", "l24.message");
                            }
                            if (jSONArray2.length() > 2) {
                                throw new OooOo00(context, "L24", "l24.message");
                            }
                            boolean z10 = true;
                            for (int i11 = 0; i11 < jSONArray2.length(); i11++) {
                                int i12 = 0;
                                while (i12 < this.OooOO0.length()) {
                                    if (jSONArray2.getString(i11).equals(this.OooOO0.getString(i12))) {
                                        z10 = true;
                                        break;
                                    } else {
                                        i12++;
                                        z10 = false;
                                    }
                                }
                            }
                            if (!z10) {
                                throw new OooOo00(context, "L30", "l30.message");
                            }
                            boolean z11 = false;
                            for (int i13 = 0; i13 < jSONArray2.length(); i13++) {
                                if (jSONArray2.getString(i13).equals("reqBalChk")) {
                                    z11 = true;
                                }
                            }
                            if (z11) {
                                boolean z12 = false;
                                for (int i14 = 0; i14 < jSONArray2.length(); i14++) {
                                    if (jSONArray2.getString(i14).equals("pay") || jSONArray2.getString(i14).equals(SDKConstants.PUSH_FROM_COLLECT)) {
                                        z12 = true;
                                    }
                                }
                                if (!z12) {
                                    throw new OooOo00(context, "L25", "l25.message");
                                }
                            }
                            if (!jSONObject3.has("txnId")) {
                                throw new OooOo00(context, "L31", "l31.message");
                            }
                            if (!(jSONObject3.get("txnId") instanceof JSONArray)) {
                                throw new OooOo00(context, "L27", "l27.message");
                            }
                            JSONArray jSONArray3 = jSONObject3.getJSONArray("txnId");
                            if (jSONArray3.length() != jSONArray2.length()) {
                                throw new OooOo00(context, "L28", "l28.message");
                            }
                            if (jSONArray3.length() > 1 && jSONArray3.length() <= 2 && jSONArray3.getString(0).equals(jSONArray3.getString(1))) {
                                throw new OooOo00(context, "L29", "l29.message");
                            }
                            o000Oo0.OooO00o("Common Library", string5);
                            this.OooO0o0 = new JSONObject(string5);
                            try {
                                String string6 = bundle.getString("configuration");
                                if (string6 == null || string6.isEmpty()) {
                                    i10 = 0;
                                    o000Oo0.OooO00o("Configuration is not received");
                                } else {
                                    o000Oo0.OooO00o("Configuration Received :" + string6);
                                    this.OooO0Oo = new JSONObject(string6);
                                    if (jSONArray2.length() == 1) {
                                        i10 = 0;
                                        if (jSONArray2.optString(0).equals("reqUserAuth") && (!this.OooO0Oo.has("message") || this.OooO0Oo.getString("message").isEmpty())) {
                                            throw new OooOo00("INVALID_REQUEST");
                                        }
                                    } else {
                                        i10 = 0;
                                    }
                                }
                                try {
                                    String string7 = bundle.getString("trust");
                                    if (string7 == null || string7.isEmpty()) {
                                        throw new OooOo00(context, "L17", "l17.message");
                                    }
                                    JSONObject jSONObject4 = new JSONObject(string7);
                                    o000Oo0.OooO00o(string7);
                                    for (int i15 = i10; i15 < jSONArray2.length(); i15++) {
                                        OooO00o(context, jSONArray2.getString(i15), jSONArray3.getString(i15), jSONObject4.getString(jSONArray2.getString(i15)));
                                    }
                                    try {
                                        String string8 = bundle.getString("payInfo");
                                        if (string8 == null || string8.isEmpty()) {
                                            o000Oo0.OooO00o("Pay Info not received");
                                        } else {
                                            o000Oo0.OooO00o("Pay Info Received" + string8);
                                            this.OooO0o = new JSONArray(string8);
                                        }
                                        try {
                                            String string9 = bundle.getString("languagePref");
                                            this.OooO0oO = new Locale((string9 == null || string9.isEmpty()) ? "en_US" : string9);
                                            o000Oo0.OooO00o(string9);
                                        } catch (Exception unused) {
                                            throw new OooOo00(context, "L15", "l15.message");
                                        }
                                    } catch (Exception unused2) {
                                        throw new OooOo00(context, "L14", "l14.message");
                                    }
                                } catch (OooOo00 e10) {
                                    throw e10;
                                } catch (o00O0O e11) {
                                    throw e11;
                                } catch (Exception unused3) {
                                    throw new o00O0O(o00Oo0.TRUST_NOT_VALID);
                                }
                            } catch (Exception e12) {
                                if (e12 instanceof OooOo00) {
                                    OooOo00 oooOo00 = (OooOo00) e12;
                                    if (oooOo00.OooO00o() != null && !oooOo00.OooO00o().isEmpty()) {
                                        throw new OooOo00(oooOo00.OooO00o());
                                    }
                                }
                                throw new OooOo00(context, "L11", "l11.message", e12);
                            }
                        } catch (OooOo00 e13) {
                            throw e13;
                        } catch (Exception e14) {
                            throw new OooOo00(context, "L13", "l13.message", e14);
                        }
                    } catch (OooOo00 e15) {
                        throw e15;
                    } catch (Exception e16) {
                        throw new OooOo00(context, "L10", "l10.message", e16);
                    }
                } catch (OooOo00 e17) {
                    throw e17;
                } catch (o00O0O e18) {
                    o000Oo0.OooO0O0("CommonLibraryException :" + e18.getMessage());
                    throw e18;
                } catch (Exception e19) {
                    throw new OooOo00(context, "L09", "l09.message", e19);
                }
            } catch (OooOo00 e20) {
                throw e20;
            } catch (Exception e21) {
                throw new OooOo00(context, "L07", "l07.message", e21);
            }
        } catch (Exception e22) {
            throw new OooOo00(context, "L07", "l07.message", e22);
        }
    }

    public oo0o0Oo OooO0O0() {
        return this.OooO;
    }

    public String OooO0OO() {
        return this.OooO00o;
    }

    public Locale OooO0Oo() {
        return this.OooO0oO;
    }

    public final void OooO0o() {
        JSONArray jSONArray = new JSONArray();
        this.OooOO0 = jSONArray;
        jSONArray.put("setMpin");
        this.OooOO0.put("pay");
        this.OooOO0.put(SDKConstants.PUSH_FROM_COLLECT);
        this.OooOO0.put("reqBalChk");
        this.OooOO0.put("reqBalEnq");
        this.OooOO0.put("changeMpin");
        this.OooOO0.put("mandate");
        this.OooOO0.put("binding");
        this.OooOO0.put("kyc");
        this.OooOO0.put("setTpin");
        this.OooOO0.put("changeTpin");
        this.OooOO0.put("logs");
        this.OooOO0.put("clsync");
        this.OooOO0.put("walletsync");
        this.OooOO0.put("mandateUpiLite");
        this.OooOO0.put("upiCircle");
        this.OooOO0.put("setBioAuth");
        this.OooOO0.put("auth");
        this.OooOO0.put("setInternationalFlow");
        this.OooOO0.put("reqUserAuth");
    }

    public ResultReceiver OooO0o0() {
        return OooOO0O;
    }

    public final void OooO00o(Context context, String str, String str2, String str3) throws o00O0O {
        String strOptString = this.OooO0o0.optString("txnAmount");
        String strOptString2 = this.OooO0o0.optString("appId");
        String strOptString3 = this.OooO0o0.optString("deviceId");
        String strOptString4 = this.OooO0o0.optString("mobileNumber");
        String strOptString5 = this.OooO0o0.optString("payerAddr");
        String strOptString6 = this.OooO0o0.optString("payeeAddr");
        String strOptString7 = this.OooO0o0.optString("accountRef");
        String strOptString8 = this.OooO0o0.optString("payerLiteAccNumber");
        String strOptString9 = this.OooO0o0.optString("txnTimestamp");
        String strOptString10 = this.OooO0o0.optString("eRupeeWalletAddress");
        JSONObject jSONObjectOptJSONObject = this.OooO0o0.optJSONObject("tokenDetails");
        String strOptString11 = this.OooO0o0.optString("random");
        String strOptString12 = this.OooO0o0.optString(SDKConstants.PG_BIO_AUTH_REF);
        try {
            StringBuilder sb2 = new StringBuilder(Constants.ACTION_PASSWORD_VIEWER_WITHOUT_SUBMIT_BTN);
            if (str != null && !str.isEmpty()) {
                sb2.append(str);
                sb2.append("|");
            }
            if (str2 != null && !str2.isEmpty()) {
                sb2.append(str2);
                sb2.append("|");
            }
            if (strOptString2 != null && !strOptString2.isEmpty()) {
                sb2.append(strOptString2);
                sb2.append("|");
            }
            if (strOptString4 != null && !strOptString4.isEmpty()) {
                sb2.append(strOptString4);
                sb2.append("|");
            }
            if (strOptString3 != null && !strOptString3.isEmpty()) {
                sb2.append(strOptString3);
                sb2.append("|");
            }
            if (strOptString5 != null && !strOptString5.isEmpty()) {
                sb2.append(strOptString5);
                sb2.append("|");
            }
            if (strOptString6 != null && !strOptString6.isEmpty()) {
                sb2.append(strOptString6);
                sb2.append("|");
            }
            if (strOptString != null && !strOptString.isEmpty()) {
                sb2.append(strOptString);
                sb2.append("|");
            }
            if (strOptString7 != null && !strOptString7.isEmpty()) {
                sb2.append(strOptString7);
                sb2.append("|");
            }
            if (strOptString8 != null && !strOptString8.isEmpty()) {
                sb2.append(strOptString8);
                sb2.append("|");
            }
            if (strOptString9 != null && !strOptString9.isEmpty()) {
                sb2.append(strOptString9);
                sb2.append("|");
            }
            if (strOptString10 != null && !strOptString10.isEmpty()) {
                sb2.append(strOptString10);
                sb2.append("|");
            }
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() != 0) {
                sb2.append(jSONObjectOptJSONObject.toString());
                sb2.append("|");
            }
            if (strOptString12 != null && !strOptString12.isEmpty()) {
                sb2.append(strOptString12);
                sb2.append("|");
            }
            int iLastIndexOf = sb2.lastIndexOf("|");
            if (iLastIndexOf != -1 && iLastIndexOf == sb2.length() - 1) {
                sb2.deleteCharAt(iLastIndexOf);
            }
            String strOooO0OO = this.OooO.OooO0OO();
            o000Oo0.OooO00o("CL Trust Token in validateTrust", strOooO0OO);
            o000Oo0.OooO00o("CL Trust Param Message", sb2.toString());
            this.OooO0oo.OooO00o(str3, sb2.toString(), strOooO0OO, strOptString11);
        } catch (Exception unused) {
            throw new o00O0O(o00Oo0.TRUST_NOT_VALID);
        }
    }

    public o0OoOo0 OooO00o() {
        return this.OooO0oo;
    }

    public static void OooO00o(CLServerResultReceiver cLServerResultReceiver) {
        OooOO0O = cLServerResultReceiver;
    }
}
