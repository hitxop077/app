package org.npci.upi.security.pinactivitycomponent;

import android.app.Activity;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import com.google.firebase.remoteconfig.ktx.rt.DxFIWmn;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import easypay.manager.Constants;
import java.security.KeyStore;
import java.util.HashMap;
import net.one97.paytm.common.entity.offline_pg.pgTransactionRequest.CJRPGTransactionRequestUtils;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class o000O000 {
    public KeyguardManager OooO;
    public final JSONObject OooO00o;
    public final Context OooO0O0;
    public final o0OOO0o OooO0OO;
    public String OooO0Oo;
    public JSONObject OooO0o;
    public final JSONObject OooO0o0;
    public JSONObject OooO0oO;
    public final o00O00O OooO0oo;
    public final String OooOO0;
    public final String OooOO0O;
    public final HashMap OooOO0o;
    public boolean OooOOO;
    public final o00oO0o OooOOO0;

    public o000O000(Context context, JSONObject jSONObject, String str, JSONObject jSONObject2) throws JSONException {
        this.OooOOO = false;
        this.OooO0O0 = context;
        this.OooO00o = jSONObject;
        this.OooOO0O = str;
        this.OooO0o0 = jSONObject2;
        this.OooOO0o = new HashMap();
        o0OOO0o o0ooo0o = new o0OOO0o(context);
        this.OooO0OO = o0ooo0o;
        String string = jSONObject.getString("accountRef");
        String strOooO0O0 = o0ooo0o.OooO0O0(jSONObject.getString("deviceId") + jSONObject.getString("mobileNumber") + string + str);
        this.OooOO0 = strOooO0O0;
        this.OooO0oo = o00O00O.OooO00o(strOooO0O0, context, str, string);
        this.OooOOO0 = ((GetCredential) context).OooO0o();
    }

    public HashMap OooO00o(Boolean bool, Boolean bool2, Boolean bool3) {
        try {
            this.OooO0OO.OooO00o(this.OooO0oo);
            this.OooO0oo.OooO();
            String strOooO0OO = OooOO0O.OooO0OO(this.OooO0OO.OooO00o().getEncoded(), 2);
            this.OooO0oo.OooO00o(Constants.ALGTHM_TYPE_AES + this.OooOO0O, strOooO0OO);
            this.OooO0oo.OooO00o(Boolean.FALSE);
            String str = strOooO0OO + "." + this.OooO0OO.OooO00o(this.OooOO0, bool) + "." + this.OooO0OO.OooOO0o(this.OooOO0);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(DxFIWmn.DLvnintpqEb, this.OooO0O0.getPackageName());
            if (bool2.booleanValue() && !bool3.booleanValue()) {
                OfflineNativeDefenderService.getInstance().enableProtector();
                String strOooO0o = this.OooO0OO.OooO0o(this.OooOO0 + "-OFFLINE");
                String strOooOO0o = this.OooO0OO.OooOO0o(this.OooOO0 + "-OFFLINE");
                jSONObject.put("OT", "".equals(this.OooO0oo.OooO0OO("DeviceCertificateOffline", "")) ? "0" : "1");
                str = str + "." + strOooO0o + "." + strOooOO0o;
            } else if (bool3.booleanValue() && !bool2.booleanValue()) {
                KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                keyStore.load(null);
                KeyStore.Entry entry = keyStore.getEntry(this.OooOO0 + "-OFFLINE", null);
                if (entry != null) {
                    str = str + "." + OooOO0O.OooO0OO(((KeyStore.PrivateKeyEntry) entry).getCertificate().getPublicKey().getEncoded(), 2) + "." + this.OooO0OO.OooOO0o(this.OooOO0 + "-OFFLINE");
                    jSONObject.put("cid", "true");
                }
            } else if (bool2.booleanValue() && bool3.booleanValue()) {
                throw new OooOo00("INVALID_REQUEST");
            }
            this.OooOO0o.put("IDENTITY", str + "." + this.OooO0OO.OooO0o0(jSONObject.toString()));
            if (this.OooOOO) {
                return this.OooOO0o;
            }
            this.OooOOO0.OooO00o(this.OooOO0o, "Lite");
            return new HashMap();
        } catch (Exception e10) {
            o000Oo0.OooO0O0("onboardingFlow :" + e10.getMessage());
            return new HashMap();
        }
    }

    public void OooO0O0(String str) {
        try {
            this.OooO0Oo = str;
            String strOooO0O0 = OooO0O0(OooOOO.OooO0OO.intValue());
            if (strOooO0O0 != null) {
                OooO0o();
                OooO00o("true");
                this.OooOO0o.put(CJRPGTransactionRequestUtils.PAYER_UPI_MPIN, str);
                this.OooOO0o.put("SIGNATURE", strOooO0O0);
                this.OooOOO0.OooO00o(this.OooOO0o, "Lite");
            }
        } catch (Exception unused) {
            ((GetCredential) this.OooO0O0).OooO0OO("TECHNICAL_ERROR");
        }
    }

    public final String OooO0OO() throws JSONException {
        String strOooO0Oo = this.OooO0oo.OooO0Oo(Constants.ALGTHM_TYPE_AES + this.OooOO0O);
        JSONObject jSONObject = new JSONObject(this.OooO0oO.toString());
        jSONObject.put("clientRiskRules", this.OooO0OO.OooO0o0(this.OooO0o.toString()));
        return this.OooO0OO.OooO0Oo(jSONObject.toString(), strOooO0Oo);
    }

    public void OooO0Oo() {
        int iOptInt = new JSONObject(this.OooO0oo.OooO0Oo("offlinePurseConfig")).optInt("PLBS", 1);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("clientRiskRules", this.OooO0oo.OooO0OO("ClientRiskRules", "{\"ATC\":\"0\",\"OSN\":\"0\",\"PISC\":\"0\",\"PC1V\":\"0\",\"PC2V\":\"0\",\"PC3V\":\"0\",\"PC4V\":\"0\"}"));
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("logs", this.OooO0oo.OooO00o(iOptInt));
        jSONObject2.put("riskParams", jSONObject);
        String strOooO0Oo = this.OooO0OO.OooO0Oo(jSONObject2.toString(), this.OooO0oo.OooO0Oo(Constants.ALGTHM_TYPE_AES + this.OooOO0O));
        String strOooO00o = OooO00o(strOooO0Oo, this.OooOO0, OooOOO.OooO0o.intValue());
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("logsData", strOooO0Oo);
        jSONObject3.put("signature", strOooO00o);
        this.OooOO0o.put("LOGS", this.OooO0OO.OooO0o0(jSONObject3.toString()));
        this.OooOOO0.OooO00o(this.OooOO0o, "Lite");
    }

    public final void OooO0o() throws JSONException {
        JSONObject jSONObject = this.OooO0o;
        jSONObject.put("ATC", String.valueOf(Integer.parseInt(jSONObject.getString("ATC")) + 1));
        this.OooO0oo.OooO00o("ClientRiskRules", this.OooO0o.toString());
    }

    public void OooO0o0() {
        OooO0O0(this.OooO0Oo);
    }

    public final boolean OooO0oO() throws JSONException {
        if (this.OooO0OO.OooO00o(this.OooO0oO, this.OooOO0O, "riskRules", "signature").booleanValue()) {
            JSONObject jSONObjectOooO0OO = this.OooO0OO.OooO0OO(this.OooO0oO.getString("riskRules"));
            float f10 = Float.parseFloat(this.OooO00o.getString("txnAmount"));
            float f11 = Float.parseFloat(jSONObjectOooO0OO.getString("LTL"));
            float f12 = Float.parseFloat(jSONObjectOooO0OO.getString("BAL"));
            String string = jSONObjectOooO0OO.getString("ACSTATUS");
            if (((f10 <= f11) & (f10 <= f12)) && string.equals(PaymentBankConstants.EXTRA_ALL_SLFD)) {
                return true;
            }
            if (string.equals(PaymentBankConstants.EXTRA_ALL_SLFD) & (f10 <= f12) & this.OooO00o.getString("payerAddr").equals(this.OooO00o.getString("payeeAddr"))) {
                return true;
            }
        }
        return false;
    }

    public final boolean OooO0oo() {
        try {
            this.OooO0OO.OooOO0(this.OooO0oo.OooO0Oo("DeviceCertificate")).checkValidity();
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public HashMap OooO0O0() throws JSONException {
        String strOooO0O0 = OooO0O0(OooOOO.OooO0Oo.intValue());
        if (strOooO0O0 != null) {
            OooO0o();
            OooO00o(SDKConstants.FALSE);
            this.OooOO0o.put("SIGNATURE", strOooO0O0);
            return this.OooOO0o;
        }
        return new HashMap();
    }

    public o000O000(Context context, o00oO0o o00oo0o, Boolean bool) throws JSONException {
        this.OooOOO = false;
        this.OooO0O0 = context;
        this.OooOOO0 = o00oo0o;
        JSONObject jSONObjectOooO = o00oo0o.OooO();
        this.OooO00o = jSONObjectOooO;
        String strOooOO0 = o00oo0o.OooOO0();
        this.OooOO0O = strOooOO0;
        this.OooO0o0 = o00oo0o.OooO0O0();
        this.OooOO0o = new HashMap();
        o0OOO0o o0ooo0o = new o0OOO0o(context);
        this.OooO0OO = o0ooo0o;
        String string = jSONObjectOooO.getString("accountRef");
        String strOooO0O0 = o0ooo0o.OooO0O0(jSONObjectOooO.getString("deviceId") + jSONObjectOooO.getString("mobileNumber") + string + strOooOO0);
        this.OooOO0 = strOooO0O0;
        this.OooO0oo = o00O00O.OooO00o(strOooO0O0, context, strOooOO0, string);
        this.OooOOO = bool.booleanValue();
    }

    public final String OooO0O0(int i10) throws JSONException {
        String string = this.OooO00o.getString("txnAmount");
        String str = (String) this.OooO00o.getJSONArray("txnId").get(0);
        String string2 = this.OooO00o.getString("txnTimestamp");
        String string3 = this.OooO00o.getString("payerLiteAccNumber");
        String string4 = this.OooO00o.getString("payeeAddr");
        String string5 = this.OooO00o.getString("appId");
        String string6 = this.OooO00o.getString("mobileNumber");
        String string7 = this.OooO00o.getString("deviceId");
        String strOooO0OO = OooO0OO();
        String strOooO00o = OooO00o(this.OooO0OO.OooO0o0(("1.0|" + string + "|" + str + "|" + string2 + "|" + string3 + "|" + string4 + "|" + string5 + "|" + string6 + "|" + string7) + "|" + strOooO0OO), this.OooOO0, i10);
        if (strOooO00o == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("riskParams", strOooO0OO);
        jSONObject.put("signature", strOooO00o);
        return this.OooO0OO.OooO0o0(jSONObject.toString());
    }

    public void OooO00o() {
        String strOooO0O0 = OooO0O0(OooOOO.OooO0Oo.intValue());
        if (strOooO0O0 != null) {
            OooO0o();
            OooO00o(SDKConstants.FALSE);
            this.OooOO0o.put("SIGNATURE", strOooO0O0);
            this.OooOOO0.OooO00o(this.OooOO0o, "Lite");
        }
    }

    public final void OooO00o(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("txnId", this.OooO00o.getJSONArray("txnId").get(0));
        jSONObject.put("txnAmount", this.OooO00o.getString("txnAmount"));
        jSONObject.put("isCredit", str);
        JSONArray jSONArray = new JSONArray(this.OooO0oo.OooO0OO("PendingTxn", SFMiYa.SMS_CONSENT_LIST_V2));
        jSONArray.put(jSONObject);
        this.OooO0oo.OooO00o("PendingTxn", jSONArray.toString());
        this.OooO0oo.OooO00o(Boolean.FALSE);
    }

    public final String OooO00o(String str, String str2, int i10) {
        try {
            return this.OooO0OO.OooO00o(str, str2, Boolean.FALSE);
        } catch (Exception unused) {
            OooO00o(i10);
            return null;
        }
    }

    public boolean OooO00o(Integer num) throws OooOo00 {
        this.OooO0OO.OooO00o(this.OooO0oo);
        this.OooO0oo.OooO00o(Boolean.FALSE);
        if (this.OooO0oo.OooO0Oo("PendingTxn").equals("")) {
            this.OooO0o = new JSONObject(this.OooO0oo.OooO0OO("ClientRiskRules", "{\"ATC\":\"0\",\"OSN\":\"0\",\"PISC\":\"0\",\"PC1V\":\"0\",\"PC2V\":\"0\",\"PC3V\":\"0\",\"PC4V\":\"0\"}"));
            this.OooO0oO = new JSONObject(this.OooO0oo.OooO0Oo("ServerRiskParams"));
            if (OooO0oo()) {
                if (num.equals(OooOOO.OooO0OO) || OooO0oO()) {
                    return true;
                }
                throw new OooOo00("INVALID_REQUEST");
            }
            throw new OooOo00("LITE_KEYS_ROTATION_NEEDED");
        }
        throw new OooOo00("SYNC_REQUIRED");
    }

    public final void OooO00o(int i10) {
        Context context;
        KeyguardManager keyguardManager = (KeyguardManager) this.OooO0O0.getSystemService("keyguard");
        this.OooO = keyguardManager;
        Intent intentCreateConfirmDeviceCredentialIntent = keyguardManager.createConfirmDeviceCredentialIntent(null, null);
        if (intentCreateConfirmDeviceCredentialIntent == null || (context = this.OooO0O0) == null || !(context instanceof Activity)) {
            return;
        }
        ((Activity) context).startActivityForResult(intentCreateConfirmDeviceCredentialIntent, i10);
    }
}
