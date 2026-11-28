package org.npci.upi.security.pinactivitycomponent;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.UvR31Td;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import easypay.manager.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.modal.sfcommon.Item;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.npci.upi.security.services.CLResultReceiver;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class o00000O {
    public final JSONObject OooO;
    public final Context OooO00o;
    public final CLResultReceiver OooO0O0;
    public final HashMap OooO0OO;
    public final List OooO0Oo;
    public final o00O00O OooO0o;
    public final o00oO0o OooO0o0;
    public final String OooO0oO;
    public final JSONArray OooO0oo;
    public final JSONObject OooOO0;
    public final o0OOO0o OooOO0O;
    public final String OooOO0o;
    public KeyguardManager OooOOO;
    public boolean OooOOO0;
    public ArrayList OooOOOO;
    public boolean OooOOOo;

    /* JADX INFO: compiled from: Obfuscated */
    public class OooO implements o00oOoo {
        public OooO() {
        }

        @Override // org.npci.upi.security.pinactivitycomponent.o00oOoo
        public void OooO00o(String str) {
            try {
                o00000O.this.OooO0Oo(str);
            } catch (Exception e10) {
                o000Oo0.OooO00o(e10);
                o00000O.this.OooOO0();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class OooO00o implements org.npci.upi.security.pinactivitycomponent.OooO0O0 {
        public OooO00o() {
        }

        @Override // org.npci.upi.security.pinactivitycomponent.OooO0O0
        public void OooO00o(String str) {
            try {
                o00000O.this.OooO00o(str);
            } catch (Exception e10) {
                o000Oo0.OooO00o(e10);
                o00000O.this.OooOO0();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class OooO0O0 implements o000000 {
        public OooO0O0() {
        }

        @Override // org.npci.upi.security.pinactivitycomponent.o000000
        public void OooO00o(String str, String str2) {
            try {
                o00000O.this.OooO00o(str, str2);
            } catch (Exception e10) {
                o000Oo0.OooO00o(e10);
                o00000O.this.OooOO0();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class OooO0OO implements o00oOoo {
        public OooO0OO() {
        }

        @Override // org.npci.upi.security.pinactivitycomponent.o00oOoo
        public void OooO00o(String str) {
            try {
                o00000O.this.OooO0o0(str);
            } catch (Exception e10) {
                o000Oo0.OooO00o(e10);
                o00000O.this.OooOO0();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class OooO0o implements o00oOoo {
        public OooO0o() {
        }

        @Override // org.npci.upi.security.pinactivitycomponent.o00oOoo
        public void OooO00o(String str) {
            try {
                o00000O.this.OooO0OO(str);
            } catch (Exception e10) {
                o000Oo0.OooO00o(e10);
                o00000O.this.OooOO0();
            }
        }
    }

    public o00000O(Context context, o00oO0o o00oo0o, CLResultReceiver cLResultReceiver) throws JSONException {
        this.OooO0Oo = new ArrayList();
        this.OooOOO0 = false;
        this.OooOOOO = new ArrayList();
        this.OooOOOo = false;
        this.OooO00o = context;
        this.OooO0O0 = cLResultReceiver;
        String strOooOO0 = o00oo0o.OooOO0();
        this.OooO0oO = strOooOO0;
        this.OooO0OO = new HashMap();
        this.OooO0o0 = o00oo0o;
        this.OooO0oo = o00oo0o.OooO0OO();
        JSONObject jSONObjectOooO = o00oo0o.OooO();
        this.OooO = jSONObjectOooO;
        this.OooOO0 = o00oo0o.OooO0O0();
        o0OOO0o o0ooo0o = new o0OOO0o(context);
        this.OooOO0O = o0ooo0o;
        String string = jSONObjectOooO.getString("eRupeeWalletAddress");
        String strOooO0O0 = o0ooo0o.OooO0O0(jSONObjectOooO.getString("deviceId") + jSONObjectOooO.getString("mobileNumber") + string + strOooOO0);
        this.OooOO0o = strOooO0O0;
        this.OooO0o = o00O00O.OooO00o(strOooO0O0, context, strOooOO0, string);
    }

    public void OooO() {
        if (this.OooO0Oo.size() == 0) {
            OooOO0O();
            return;
        }
        if (((String) this.OooO0Oo.get(0)).equals("AADHAAR")) {
            OooO0OO();
            return;
        }
        if (((String) this.OooO0Oo.get(0)).equals("DEBITCARD")) {
            OooO0o0();
            return;
        }
        if (((String) this.OooO0Oo.get(0)).equals(SFMiYa.KEY_VAL_OTP)) {
            OooO0oO();
            return;
        }
        if (((String) this.OooO0Oo.get(0)).equals("TPIN")) {
            OooO0oo();
            return;
        }
        if (((String) this.OooO0Oo.get(0)).equals("SIGNATURE")) {
            OooO0Oo();
            return;
        }
        if (((String) this.OooO0Oo.get(0)).equals("NTPIN")) {
            OooO0o();
        } else if (((String) this.OooO0Oo.get(0)).equals("LOGS")) {
            OooOOO0();
        } else {
            this.OooO0Oo.remove(0);
            OooO();
        }
    }

    public final String OooO00o(String str, String str2, int i10) {
        try {
            return this.OooOO0O.OooO00o(str, str2, Boolean.FALSE);
        } catch (Exception unused) {
            OooO00o(i10);
            return null;
        }
    }

    public void OooO0O0() {
        for (int i10 = 0; i10 < this.OooO0oo.length(); i10++) {
            this.OooO0Oo.add(this.OooO0oo.getJSONObject(i10).getString("subtype"));
        }
        OooO();
    }

    public final void OooO0OO() {
        ((TextView) ((AppCompatActivity) this.OooO00o).findViewById(R.id.credential_header)).setText("KYC Verification");
        ((TextView) ((AppCompatActivity) this.OooO00o).findViewById(R.id.sub_header)).setText("Enter your Aadhaar details");
        org.npci.upi.security.pinactivitycomponent.OooO00o oooO00o = new org.npci.upi.security.pinactivitycomponent.OooO00o();
        oooO00o.OooO00o(new OooO00o());
        OooO00o(oooO00o);
    }

    public final void OooO0Oo() throws JSONException, OooOo00 {
        if (!this.OooOOO0 && !OooOOOo()) {
            throw new OooOo00("INVALID_REQUEST");
        }
        this.OooOOO0 = true;
        String strOooOOO = OooOOO();
        if (strOooOOO != null) {
            OooOOOO();
            OooO00o();
            OooO0O0(strOooOOO);
        }
    }

    public final void OooO0o() {
        ((TextView) ((AppCompatActivity) this.OooO00o).findViewById(R.id.credential_header)).setText("Set wallet PIN");
        ((TextView) ((AppCompatActivity) this.OooO00o).findViewById(R.id.sub_header)).setText("");
        oo000o oo000oVar = new oo000o();
        oo000oVar.OooO00o(new OooO0o());
        OooO00o(oo000oVar);
    }

    public final void OooO0o0() {
        ((TextView) ((AppCompatActivity) this.OooO00o).findViewById(R.id.credential_header)).setText("KYC Verification");
        ((TextView) ((AppCompatActivity) this.OooO00o).findViewById(R.id.sub_header)).setText("Enter Card Details");
        o0O0O00 o0o0o00 = new o0O0O00();
        o0o0o00.OooO00o(new OooO0O0());
        OooO00o(o0o0o00);
    }

    public final void OooO0oO() {
        ((TextView) ((AppCompatActivity) this.OooO00o).findViewById(R.id.credential_header)).setText("");
        ((TextView) ((AppCompatActivity) this.OooO00o).findViewById(R.id.sub_header)).setText("OTP Verification");
        o00000O0 o00000o0 = new o00000O0();
        o00000o0.OooO00o("Please enter your OTP");
        o00000o0.OooO00o(new OooO());
        OooO00o(o00000o0);
    }

    public final void OooO0oo() throws OooOo00 {
        if (this.OooO0Oo.contains("SIGNATURE")) {
            if (!OooOOOo()) {
                throw new OooOo00("INVALID_REQUEST");
            }
            this.OooOOO0 = true;
        }
        ((TextView) ((AppCompatActivity) this.OooO00o).findViewById(R.id.credential_header)).setText("Enter PIN");
        ((TextView) ((AppCompatActivity) this.OooO00o).findViewById(R.id.sub_header)).setText("");
        o00000O0 o00000o0 = new o00000O0();
        o00000o0.OooO00o("Please enter your 6 digit wallet PIN");
        o00000o0.OooO00o(new OooO0OO());
        OooO00o(o00000o0);
    }

    public final void OooOO0() {
        ((GetCredential) this.OooO00o).OooO0OO("TECHNICAL_ERROR");
    }

    public final void OooOO0O() throws JSONException {
        ((GetCredential) this.OooO00o).OooO0o().OooO00o(this.OooO0OO, "Token");
    }

    public final String OooOO0o() throws JSONException {
        String strOooO0OO = this.OooO0o.OooO0OO("ClientRiskRules", "{\"ATC\":\"0\",\"OSN\":\"0\",\"PISC\":\"0\",\"PC1V\":\"0\",\"PC2V\":\"0\",\"PC3V\":\"0\",\"PC4V\":\"0\"}");
        JSONArray jSONArray = new JSONArray();
        for (int i10 = 0; i10 < this.OooOOOO.size(); i10++) {
            jSONArray.put(new JSONObject(((o00O00) this.OooOOOO.get(i10)).OooOOo()));
        }
        JSONObject jSONObject = new JSONObject(this.OooO.getJSONObject("tokenDetails").toString());
        JSONArray jSONArray2 = jSONObject.getJSONArray("loadTokens");
        JSONArray jSONArray3 = jSONObject.getJSONArray("useTokens");
        for (int i11 = 0; i11 < jSONArray2.length(); i11++) {
            JSONObject jSONObject2 = jSONArray2.getJSONObject(i11);
            if (jSONObject2.has(Item.KEY_TAG)) {
                jSONObject2.put(Item.KEY_TAG, this.OooOO0O.OooO0o0(jSONObject2.getJSONObject(Item.KEY_TAG).toString()));
            }
        }
        for (int i12 = 0; i12 < jSONArray3.length(); i12++) {
            JSONObject jSONObject3 = jSONArray3.getJSONObject(i12);
            if (jSONObject3.has(Item.KEY_TAG)) {
                jSONObject3.put(Item.KEY_TAG, this.OooOO0O.OooO0o0(jSONObject3.getJSONObject(Item.KEY_TAG).toString()));
            }
        }
        JSONObject jSONObject4 = new JSONObject();
        JSONObject jSONObject5 = new JSONObject();
        jSONObject4.put("clientRiskRules", strOooO0OO);
        jSONObject5.put("tokenData", jSONObject);
        jSONObject5.put("useTokens", jSONArray);
        jSONObject4.put("tokens", jSONObject5);
        return this.OooOO0O.OooO0Oo(jSONObject4.toString(), this.OooO0o.OooO0Oo(Constants.ALGTHM_TYPE_AES + this.OooO0oO));
    }

    public final String OooOOO() throws JSONException {
        String string = this.OooO.getString("txnAmount");
        String str = (String) this.OooO.getJSONArray("txnId").get(0);
        String string2 = this.OooO.getString("txnTimestamp");
        String string3 = this.OooO.getString("eRupeeWalletAddress");
        String string4 = this.OooO.getString("payeeAddr");
        String string5 = this.OooO.getString("appId");
        String string6 = this.OooO.getString("mobileNumber");
        String string7 = this.OooO.getString("deviceId");
        String strOooOO0o = OooOO0o();
        String strOooO00o = OooO00o(this.OooOO0O.OooO0o0((string + "|" + str + "|" + string2 + "|" + string3 + "|" + string4 + "|" + string5 + "|" + string6 + "|" + string7) + "|" + strOooOO0o), this.OooOO0o, OooOOO.OooO0o0.intValue());
        if (strOooO00o == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("encryptedData", strOooOO0o);
        jSONObject.put("signature", "1.0|" + strOooO00o);
        return this.OooOO0O.OooO0o0(jSONObject.toString());
    }

    public void OooOOO0() {
        int iOptInt = new JSONObject(this.OooO0o.OooO0Oo("offlinePurseConfig")).optInt("PLBS", 1);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("clientRiskRules", this.OooO0o.OooO0OO("ClientRiskRules", "{\"ATC\":\"0\",\"OSN\":\"0\",\"PISC\":\"0\",\"PC1V\":\"0\",\"PC2V\":\"0\",\"PC3V\":\"0\",\"PC4V\":\"0\"}"));
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("logs", this.OooO0o.OooO00o(iOptInt));
        jSONObject2.put("riskParams", jSONObject);
        String strOooO0Oo = this.OooOO0O.OooO0Oo(jSONObject2.toString(), this.OooO0o.OooO0Oo(Constants.ALGTHM_TYPE_AES + this.OooO0oO));
        String strOooO00o = OooO00o(strOooO0Oo, this.OooOO0o, OooOOO.OooO0oO.intValue());
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("logsData", strOooO0Oo);
        jSONObject3.put("signature", strOooO00o);
        this.OooO0OO.put("LOGS", this.OooOO0O.OooO0o0(jSONObject3.toString()));
        OooOO0O();
    }

    public final void OooOOOO() throws JSONException {
        JSONObject jSONObject = new JSONObject(this.OooO0o.OooO0OO("ClientRiskRules", "{\"ATC\":\"0\",\"OSN\":\"0\",\"PISC\":\"0\",\"PC1V\":\"0\",\"PC2V\":\"0\",\"PC3V\":\"0\",\"PC4V\":\"0\"}"));
        jSONObject.put("ATC", String.valueOf(Integer.parseInt(jSONObject.getString("ATC")) + 1));
        this.OooO0o.OooO00o("ClientRiskRules", jSONObject.toString());
    }

    public boolean OooOOOo() throws JSONException, OooOo00 {
        this.OooOO0O.OooO00o(this.OooO0o);
        this.OooO0o.OooO00o(Boolean.FALSE);
        double d10 = Double.parseDouble(this.OooO.getString("txnAmount"));
        if (!this.OooO0o.OooO0Oo("PendingTxn").equals("")) {
            throw new OooOo00("SYNC_REQUIRED");
        }
        if (!OooOOo0()) {
            throw new OooOo00("ERUPEE_KEYS_ROTATION_NEEDED");
        }
        JSONObject jSONObject = new JSONObject(this.OooO0o.OooO0Oo("ServerRiskParams"));
        if (!this.OooOO0O.OooO00o(jSONObject, this.OooO0oO, "riskRules", "signature").booleanValue()) {
            return false;
        }
        JSONObject jSONObjectOooO0OO = this.OooOO0O.OooO0OO(jSONObject.getString("riskRules"));
        String string = jSONObjectOooO0OO.getString("ACSTATUS");
        JSONObject jSONObject2 = this.OooO.getJSONObject("tokenDetails");
        JSONArray jSONArray = jSONObject2.getJSONArray("loadTokens");
        JSONArray jSONArray2 = jSONObject2.getJSONArray("useTokens");
        double d11 = 0.0d;
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            JSONObject jSONObject3 = jSONArray.getJSONObject(i10);
            d11 += jSONObject3.getDouble("den") * ((double) jSONObject3.getInt("qty"));
        }
        int i11 = 0;
        double d12 = 0.0d;
        double d13 = 0.0d;
        while (i11 < jSONArray2.length()) {
            JSONObject jSONObject4 = jSONArray2.getJSONObject(i11);
            JSONObject jSONObject5 = new JSONObject();
            if (jSONObject4.has(Item.KEY_TAG)) {
                jSONObject5 = jSONObject4.getJSONObject(Item.KEY_TAG);
            }
            if (jSONObject5.optString("tokenType", "RCBDC").equals("PCBDC")) {
                d12 += jSONObject4.getDouble("den") * ((double) jSONObject4.getInt("qty"));
            } else {
                d13 += jSONObject4.getDouble("den") * ((double) jSONObject4.getInt("qty"));
            }
            i11++;
            jSONArray2 = jSONArray2;
        }
        JSONArray jSONArray3 = jSONArray2;
        if (d12 > 0.0d) {
            if (!Boolean.parseBoolean(this.OooOO0.optString("getDeviceDetails", SDKConstants.FALSE))) {
                throw new OooOo00("INVALID_REQUEST");
            }
            if (!this.OooOO0O.OooO00o(this.OooO00o).booleanValue()) {
                throw new OooOo00("LOCATION_PERMISSION_REQUIRED");
            }
        }
        if (jSONArray3.length() == 0 && d11 == d10 && d10 != 0.0d) {
            return true;
        }
        if (d10 == 0.0d && d13 + d12 == d11 && string.equals(PaymentBankConstants.EXTRA_ALL_SLFD)) {
            this.OooOOOO = this.OooO0o.OooO00o(jSONArray3, false, true);
            return true;
        }
        if (!string.equals(PaymentBankConstants.EXTRA_ALL_SLFD) || d10 == 0.0d) {
            return false;
        }
        double d14 = Double.parseDouble(jSONObjectOooO0OO.getString("ETL"));
        double d15 = Double.parseDouble(jSONObjectOooO0OO.getString("TAFP"));
        String string2 = this.OooO.getString("payerAddr");
        String string3 = this.OooO.getString("payeeAddr");
        this.OooOOOO = this.OooO0o.OooO00o(jSONArray3, false, true);
        double d16 = d13 + d12;
        double d17 = (d16 - d11) * 100.0d;
        double dRound = Math.round(d17) / 100.0d;
        double dRound2 = Math.round(d17) / 100.0d;
        double d18 = d11;
        double dRound3 = Math.round(d16 * 100.0d) / 100.0d;
        if (d10 <= d15 && dRound == d10) {
            return true;
        }
        if (d10 <= d14 && this.OooO0Oo.contains("TPIN") && dRound2 == d10) {
            return true;
        }
        return string3.equals(string2) && dRound3 == d10 && d18 == 0.0d;
    }

    public final boolean OooOOo0() {
        try {
            this.OooOO0O.OooOO0(this.OooO0o.OooO0Oo("DeviceCertificate")).checkValidity();
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public final void OooO00o(int i10) {
        Context context;
        KeyguardManager keyguardManager = (KeyguardManager) this.OooO00o.getSystemService("keyguard");
        this.OooOOO = keyguardManager;
        Intent intentCreateConfirmDeviceCredentialIntent = keyguardManager.createConfirmDeviceCredentialIntent(null, null);
        if (intentCreateConfirmDeviceCredentialIntent == null || (context = this.OooO00o) == null || !(context instanceof AppCompatActivity)) {
            return;
        }
        ((AppCompatActivity) context).startActivityForResult(intentCreateConfirmDeviceCredentialIntent, i10);
    }

    public final void OooO0O0(String str) {
        this.OooO0OO.put("SIGNATURE", str);
        this.OooOOO0 = false;
        this.OooO0Oo.remove(0);
        OooO();
    }

    public final void OooO00o() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("txnId", (String) this.OooO.getJSONArray("txnId").get(0));
        jSONObject.put("txnAmount", this.OooO.getString("txnAmount"));
        JSONArray jSONArray = new JSONArray(this.OooO0o.OooO0OO("PendingTxn", SFMiYa.SMS_CONSENT_LIST_V2));
        jSONArray.put(jSONObject);
        this.OooO0o.OooO00o("PendingTxn", jSONArray.toString());
        this.OooO0o.OooO00o(Boolean.FALSE);
    }

    public final void OooO0OO(String str) {
        this.OooO0OO.put("NTPIN", str);
        this.OooO0Oo.remove(0);
        OooO();
    }

    public final void OooO0Oo(String str) {
        this.OooO0OO.put(SFMiYa.KEY_VAL_OTP, str);
        this.OooO0Oo.remove(0);
        OooO();
    }

    public final void OooO0o0(String str) {
        this.OooO0OO.put("TPIN", str);
        this.OooO0Oo.remove(0);
        OooO();
    }

    public HashMap OooO00o(Boolean bool, Boolean bool2) {
        try {
            this.OooOO0O.OooO00o(this.OooO0o);
            this.OooO0o.OooO0OO();
            this.OooO0o.OooO();
            String strOooO0OO = OooOO0O.OooO0OO(this.OooOO0O.OooO00o().getEncoded(), 2);
            this.OooO0o.OooO00o(Constants.ALGTHM_TYPE_AES + this.OooO0oO, strOooO0OO);
            this.OooO0o.OooO00o(Boolean.FALSE);
            String str = strOooO0OO + "." + this.OooOO0O.OooO00o(this.OooOO0o, bool) + "." + this.OooOO0O.OooOO0o(this.OooOO0o);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appId", this.OooO00o.getPackageName());
            if (bool2.booleanValue()) {
                OfflineNativeDefenderService.getInstance().enableProtector();
                String strOooO0o = this.OooOO0O.OooO0o(this.OooOO0o + "-OFFLINE");
                String strOooOO0o = this.OooOO0O.OooOO0o(this.OooOO0o + "-OFFLINE");
                jSONObject.put("OT", !"".equals(this.OooO0o.OooO0OO("DeviceCertificateOffline", "")) ? 1 : 0);
                str = str + "." + strOooO0o + "." + strOooOO0o;
            }
            this.OooO0OO.put("IDENTITY", str + "." + this.OooOO0O.OooO0o0(jSONObject.toString()));
            if (this.OooOOOo) {
                return this.OooO0OO;
            }
            OooOO0O();
            return new HashMap();
        } catch (Exception e10) {
            o000Oo0.OooO0O0("onboarding", e10.getMessage());
            throw new OooOo00("TECHNICAL_ERROR");
        }
    }

    public o00000O(Context context, o00oO0o o00oo0o, boolean z10) throws JSONException {
        this.OooO0Oo = new ArrayList();
        this.OooOOO0 = false;
        this.OooOOOO = new ArrayList();
        this.OooOOOo = false;
        this.OooO00o = context;
        this.OooO0O0 = null;
        String strOooOO0 = o00oo0o.OooOO0();
        this.OooO0oO = strOooOO0;
        this.OooO0OO = new HashMap();
        this.OooO0o0 = o00oo0o;
        this.OooOOOo = z10;
        this.OooO0oo = o00oo0o.OooO0OO();
        JSONObject jSONObjectOooO = o00oo0o.OooO();
        this.OooO = jSONObjectOooO;
        this.OooOO0 = o00oo0o.OooO0O0();
        o0OOO0o o0ooo0o = new o0OOO0o(context);
        this.OooOO0O = o0ooo0o;
        String string = jSONObjectOooO.getString("eRupeeWalletAddress");
        String strOooO0O0 = o0ooo0o.OooO0O0(jSONObjectOooO.getString("deviceId") + jSONObjectOooO.getString("mobileNumber") + string + strOooOO0);
        this.OooOO0o = strOooO0O0;
        this.OooO0o = o00O00O.OooO00o(strOooO0O0, context, strOooOO0, string);
    }

    public final void OooO00o(Fragment fragment) {
        UvR31Td uvR31TdRtsRj = ((AppCompatActivity) this.OooO00o).getSupportFragmentManager().rtsRj();
        uvR31TdRtsRj.oyaOvpOs(R.id.credential_fragment_container, fragment);
        uvR31TdRtsRj.qLLw0g();
    }

    public final void OooO00o(String str) {
        this.OooO0OO.put("AADHAAR", str);
        this.OooO0Oo.remove(0);
        OooO();
    }

    public final void OooO00o(String str, String str2) {
        this.OooO0OO.put("DEBITCARD", str + "." + str2);
        this.OooO0Oo.remove(0);
        OooO();
    }
}
