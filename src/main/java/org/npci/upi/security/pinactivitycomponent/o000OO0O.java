package org.npci.upi.security.pinactivitycomponent;

import androidx.navigation.internal.BX.meAnPBps;
import com.appsflyer.AdRevenueScheme;
import com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Yul.fsCaRAQgJwKsm;
import java.math.BigInteger;
import java.security.KeyStore;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import net.one97.paytm.common.widgets.ylg.jGfEYZZVjlBl;
import net.one97.paytm.homepage.fragment.CP.aOrlEQzSQza;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.oauth.utils.Oyh.RMYshdd;
import net.one97.paytm.phoenix.provider.zRw.YiyAhAFssd;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class o000OO0O {
    public static final /* synthetic */ boolean OooOO0O = true;
    public final o00O00O OooO00o;
    public final o0OOO0o OooO0O0;
    public final String OooO0OO;
    public final oOO00O OooO0Oo;
    public boolean OooO0o;
    public String OooO0oO;
    public JSONObject OooO0oo;
    public boolean OooO0o0 = false;
    public final String OooO = "NPCI_CL_OFFLINE";
    public PublicKey OooOO0 = null;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public static class OooO00o extends Exception {
        public OooO00o(String str) {
            super(str);
        }
    }

    public o000OO0O(o00O00O o00o00o, o0OOO0o o0ooo0o, String str) {
        this.OooO00o = o00o00o;
        this.OooO0OO = str;
        this.OooO0O0 = o0ooo0o;
        this.OooO0Oo = oOO00O.OooO00o(o00o00o);
    }

    public final void OooO() throws OooO00o {
        try {
            JSONObject jSONObject = new JSONObject(this.OooO00o.OooO0OO("ClientRiskRules", "{\"ATC\":\"0\",\"OSN\":\"0\",\"PISC\":\"0\",\"PC1V\":\"0\",\"PC2V\":\"0\",\"PC3V\":\"0\",\"PC4V\":\"0\"}"));
            String strValueOf = String.valueOf(Integer.parseInt(jSONObject.optString("ATC", "0")) + 1);
            String strValueOf2 = String.valueOf(Integer.parseInt(jSONObject.optString("OSN", "0")) + 1);
            jSONObject.put("ATC", strValueOf);
            jSONObject.put("OSN", strValueOf2);
            this.OooO00o.OooO00o("ClientRiskRules", jSONObject.toString());
        } catch (JSONException e10) {
            o000Oo0.OooO0O0("NPCI_CL_OFFLINE", "updateOSNClientRiskRules JSONException : " + e10);
            throw new OooO00o("Exception during json operation");
        } catch (Exception e11) {
            o000Oo0.OooO0O0("NPCI_CL_OFFLINE", "updateOSNClientRiskRules Exception : " + e11);
            throw new OooO00o("Exception");
        }
    }

    public final double OooO00o(byte b10, double d10, double d11) {
        int i10 = (b10 >> 5) & 1;
        if (i10 == 0) {
            d10 += 1.0d;
        }
        return i10 == 1 ? d10 + d11 : d10;
    }

    public final Boolean OooO0O0(byte[] bArr, byte[] bArr2) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 4, bArr.length);
        if (bArrCopyOfRange.length != bArr2.length) {
            return Boolean.FALSE;
        }
        for (byte b10 : OooO00o(bArrCopyOfRange, bArr2)) {
            if (b10 != 0) {
                return Boolean.FALSE;
            }
        }
        return Boolean.TRUE;
    }

    public final JSONObject OooO0OO(JSONObject jSONObject) throws Throwable {
        try {
            boolean z10 = jSONObject.getBoolean("isDebit");
            double d10 = Double.parseDouble(jSONObject.getString("amount"));
            byte[] bArr = new byte[8];
            OooO00o(bArr, z10, d10);
            String strOooO00o = OooO00o(bArr);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("status", String.valueOf(o00000OO.OooO00o("Success")));
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("pvr", strOooO00o);
            jSONObject2.put("responseData", jSONObject3);
            this.OooO0Oo.OooO00o(new JSONObject().put("PVR", strOooO00o));
            this.OooO00o.OooO00o(Boolean.FALSE);
            return jSONObject2;
        } catch (JSONException e10) {
            o000Oo0.OooO0O0("NPCI_CL_OFFLINE", "checkTransferLimits JSONException : " + e10);
            throw new OooO00o("Exception during json operation");
        } catch (Exception e11) {
            o000Oo0.OooO0O0("NPCI_CL_OFFLINE", "checkTransferLimits Exception : " + e11);
            if (!(e11 instanceof OooO00o)) {
                throw new OooO00o("Exception");
            }
            String message = e11.getMessage();
            Objects.requireNonNull(message);
            throw new OooO00o(message);
        }
    }

    public final JSONObject OooO0Oo() throws OooO00o {
        try {
            JSONObject jSONObject = this.OooO0Oo.OooO0O0().getJSONObject("currentLogs");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("status", o00000OO.OooO00o("Success"));
            jSONObject2.put("responseData", new JSONObject().put("signature", jSONObject.getString(fsCaRAQgJwKsm.OhgoPNFhBHbRZVD)));
            return jSONObject2;
        } catch (JSONException e10) {
            o000Oo0.OooO0O0("NPCI_CL_OFFLINE", "reStartCredit JSONException : " + e10);
            throw new OooO00o("Exception during json operation");
        }
    }

    public final JSONObject OooO0o() throws OooO00o {
        oOO00O.OooO00o oooO00o;
        oOO00O.OooO00o OooO00o2 = this.OooO0Oo.OooO00o();
        JSONObject jSONObjectOooO0O0 = this.OooO0Oo.OooO0O0();
        if (oOO00O.OooO00o.IDLE == OooO00o2 || ((oooO00o = oOO00O.OooO00o.AWAITING_ACK) == OooO00o2 && jSONObjectOooO0O0.optBoolean("ICR", false))) {
            return OooO00o(jSONObjectOooO0O0, OooO00o2);
        }
        if (oOO00O.OooO00o.AWAITING_VAL == OooO00o2) {
            return OooO0Oo();
        }
        if (oooO00o == OooO00o2) {
            return OooO0o0();
        }
        throw new OooO00o("Conditions of use not satisfied");
    }

    public final JSONObject OooO0o0() throws OooO00o {
        try {
            JSONObject jSONObject = this.OooO0Oo.OooO0O0().getJSONObject("currentLogs");
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            jSONObject2.put("signature", jSONObject.getString("TRAS"));
            if (Objects.equals(this.OooO0OO, "ERUPEE")) {
                jSONObject2.put("tfr", new JSONObject().put("tokens", jSONObject.getJSONArray("tokens")));
            }
            jSONObject3.put("status", o00000OO.OooO00o("Success"));
            jSONObject3.put("responseData", jSONObject2);
            return jSONObject3;
        } catch (JSONException e10) {
            o000Oo0.OooO0O0("NPCI_CL_OFFLINE", "restartRequestValue JSONException : " + e10);
            throw new OooO00o("Exception during json operation");
        }
    }

    public final void OooO0oO() throws OooO00o {
        o000Oo0.OooO0O0("NPCI_CL_OFFLINE", "signatureNotValidCase Signature validation Failed");
        try {
            JSONObject jSONObject = new JSONObject(this.OooO00o.OooO0OO("ClientRiskRules", "{\"ATC\":\"0\",\"OSN\":\"0\",\"PISC\":\"0\",\"PC1V\":\"0\",\"PC2V\":\"0\",\"PC3V\":\"0\",\"PC4V\":\"0\"}"));
            jSONObject.put("PISC", String.valueOf(Integer.parseInt(jSONObject.optString("PISC", "0")) + 1));
            this.OooO00o.OooO00o("ClientRiskRules", jSONObject.toString(), Boolean.FALSE);
        } catch (JSONException e10) {
            o000Oo0.OooO0O0("NPCI_CL_OFFLINE", "signatureNotValidCase JSONException : " + e10);
            throw new OooO00o("Exception during json operation");
        } catch (Exception e11) {
            o000Oo0.OooO0O0("NPCI_CL_OFFLINE", "signatureNotValidCase Exception : " + e11);
            throw new OooO00o("Exception");
        }
    }

    public final JSONObject OooO0oo(JSONObject jSONObject) throws OooO00o {
        try {
            String string = jSONObject.getString("signature");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("responseData", new JSONObject());
            JSONObject jSONObject3 = new JSONObject();
            if (this.OooO0Oo.OooO00o() != oOO00O.OooO00o.AWAITING_VAL) {
                throw new OooO00o("Conditions of use not satisfied");
            }
            JSONObject jSONObjectOooO0O0 = this.OooO0Oo.OooO0O0();
            jSONObjectOooO0O0.getJSONObject("currentLogs").getJSONObject("TXND");
            StringBuilder sb2 = new StringBuilder(jSONObjectOooO0O0.getString("TXNDP"));
            if (Objects.equals(this.OooOO0, null)) {
                this.OooOO0 = this.OooO0O0.OooOOO(jSONObjectOooO0O0.getString("remotePublicKey"));
            }
            if (!this.OooO0O0.OooO0OO(sb2.toString(), string, this.OooOO0).booleanValue()) {
                OooO0oO();
                throw new OooO00o("Invalid transfer value signature");
            }
            jSONObject3.put("TRAS", string);
            sb2.append(string);
            OooO00o(Double.parseDouble(jSONObjectOooO0O0.getJSONObject("currentLogs").getJSONObject("TXND").getString("amount")), false);
            String strOooO00o = OooO00o(sb2.toString());
            sb2.append(strOooO00o);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("TXNDP", sb2.toString());
            this.OooO0Oo.OooO00o(oOO00O.OooO00o.IDLE);
            jSONObject3.put("ACKS", strOooO00o);
            this.OooO0Oo.OooO0O0(jSONObject3);
            jSONObject4.put("lastTxnAck", strOooO00o);
            this.OooO0Oo.OooO00o(jSONObject4);
            this.OooO0Oo.OooO00o(false);
            this.OooO00o.OooO00o(Boolean.TRUE);
            jSONObject2.getJSONObject("responseData").put("signature", strOooO00o);
            jSONObject2.put("status", o00000OO.OooO00o("Success"));
            return jSONObject2;
        } catch (JSONException e10) {
            o000Oo0.OooO0O0("NPCI_CL_OFFLINE", "transferValue JSONException : " + e10);
            throw new OooO00o("Exception during json operation");
        } catch (Exception e11) {
            o000Oo0.OooO0O0("NPCI_CL_OFFLINE", "transferValue Exception : " + e11);
            if (!(e11 instanceof OooO00o)) {
                throw new OooO00o("Exception");
            }
            String message = e11.getMessage();
            Objects.requireNonNull(message);
            throw new OooO00o(message);
        }
    }

    public final boolean OooO00o(byte b10, boolean z10) {
        int i10 = (b10 >> 6) & 3;
        return (i10 == 3) || (i10 == 1 && z10) || (i10 == 2 && !z10);
    }

    public JSONObject OooO00o(String str, String str2, JSONObject jSONObject) throws OooO00o {
        this.OooO0oO = str + "-OFFLINE";
        o000Oo0.OooO00o("NPCI_CL_OFFLINE", "Flow Type : " + str2);
        str2.getClass();
        if (!str2.equals("getPurseInfo")) {
            if (this.OooO0o0) {
                switch (str2) {
                    case "transferValue":
                        return OooO0oo(jSONObject);
                    case "startDebit":
                        return OooO0oO(jSONObject);
                    case "acknowledgeValue":
                        return OooO00o(jSONObject);
                    case "assertIdentity":
                        return OooO0O0(jSONObject);
                    case "verifyIdentity":
                        return OooO(jSONObject);
                    case "checkTransferLimits":
                        return OooO0OO(jSONObject);
                    case "requestValue":
                        return OooO0o0(jSONObject);
                    case "restartTransfer":
                        return OooO0o();
                    case "startCredit":
                        return OooO0o(jSONObject);
                    default:
                        throw new IllegalArgumentException();
                }
            }
            throw new OooO00o("Conditions of use not satisfied");
        }
        return OooO0OO();
    }

    public final String OooO0Oo(JSONObject jSONObject) throws OooO00o {
        try {
            return new StringBuilder(jSONObject.getString("payerId") + jSONObject.getString("payerSeq") + jSONObject.optString(SDKConstants.PAYER_VPA, "") + jSONObject.getString("payeeId") + jSONObject.getString("payeeSeq") + jSONObject.optString(SDKConstants.PAYEE_VPA, "") + jSONObject.getString("timestamp") + jSONObject.getString(PayUtility.CURRENCY) + jSONObject.getString("amount")).toString();
        } catch (JSONException e10) {
            o000Oo0.OooO0O0("NPCI_CL_OFFLINE", "generateSignaturePayload JSONException : " + e10);
            throw new OooO00o("Exception during json operation");
        }
    }

    public final JSONObject OooO0O0(JSONObject jSONObject) throws OooO00o {
        String str = "NPCI_CL_OFFLINE";
        try {
            try {
                String string = jSONObject.getString("challenge");
                if (this.OooO0Oo.OooO0O0().getJSONObject("offlineServerRiskRules").optBoolean("EOT", false)) {
                    String string2 = this.OooO0oo.getString("PID");
                    String string3 = this.OooO0oo.getString("PPT");
                    String string4 = this.OooO0oo.getString("PCUR");
                    String string5 = this.OooO0oo.getString("PCOU");
                    String string6 = this.OooO0oo.getString("PT");
                    String strOptString = this.OooO0oo.optString("PMCC", "");
                    try {
                        String strOooO0o0 = this.OooO0O0.OooO0o0(this.OooO00o.OooO0Oo("DeviceCertificateOffline"));
                        if (!Objects.equals(strOooO0o0, "")) {
                            String strOooO00o = OooO00o(this.OooO0O0.OooO0o0(string2 + string3 + string4 + string5 + string6 + strOptString + strOooO0o0 + string));
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("PID", string2);
                            jSONObject2.put("PPT", string3);
                            jSONObject2.put("PCUR", string4);
                            jSONObject2.put("PCOU", string5);
                            jSONObject2.put("PT", string6);
                            jSONObject2.put("PCERT", strOooO0o0);
                            jSONObject2.put("PS", strOooO00o);
                            if (strOptString != null && !"".equals(strOptString)) {
                                jSONObject2.put("PMCC", strOptString);
                            }
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put(YiyAhAFssd.KVic, string2);
                            jSONObject3.put("product", string3);
                            jSONObject3.put(PayUtility.CURRENCY, string4);
                            jSONObject3.put(AdRevenueScheme.COUNTRY, string5);
                            jSONObject3.put("type", string6);
                            jSONObject3.put("purseCertificate", strOooO0o0);
                            jSONObject3.put("signature", strOooO00o);
                            if (strOptString != null && !"".equals(strOptString)) {
                                jSONObject3.put("mcc", strOptString);
                            }
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.put("REMAC", string);
                            jSONObject4.put("LOCAD", jSONObject2);
                            this.OooO0Oo.OooO00o(jSONObject4);
                            this.OooO00o.OooO00o(Boolean.FALSE);
                            int iOooO00o = o00000OO.OooO00o("Success");
                            JSONObject jSONObject5 = new JSONObject();
                            jSONObject5.put("status", String.valueOf(iOooO00o));
                            jSONObject5.put("responseData", jSONObject3);
                            return jSONObject5;
                        }
                        o000Oo0.OooO0O0("NPCI_CL_OFFLINE", "assertIdentity purseCert Not Found");
                        throw new OooO00o("Conditions of use not satisfied");
                    } catch (JSONException e10) {
                        e = e10;
                        str = "NPCI_CL_OFFLINE";
                        o000Oo0.OooO0O0(str, "assertIdentity JSONException : " + e);
                        throw new OooO00o("Exception during json operation");
                    }
                }
                throw new OooO00o("Conditions of use not satisfied");
            } catch (Exception unused) {
                throw new OooO00o("Key Decryption failure");
            }
        } catch (JSONException e11) {
            e = e11;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final JSONObject OooO0o(JSONObject jSONObject) throws Throwable {
        String str;
        try {
            String string = jSONObject.getString("payerId");
            String string2 = jSONObject.getString("payerSeq");
            String string3 = jSONObject.getString("payeeId");
            String string4 = jSONObject.getString("payeeSeq");
            double d10 = Double.parseDouble(jSONObject.getString("amount"));
            str = "NPCI_CL_OFFLINE";
            try {
                this.OooO0Oo.OooO00o(false);
                JSONObject jSONObjectOooO0O0 = this.OooO0Oo.OooO0O0();
                JSONObject jSONObject2 = new JSONObject(this.OooO00o.OooO0Oo("ClientRiskRules"));
                boolean zEquals = string.equals(jSONObjectOooO0O0.getJSONObject("REMAD").getString("PID"));
                boolean zEquals2 = string3.equals(jSONObjectOooO0O0.getJSONObject("LOCAD").getString("PID"));
                boolean zEquals3 = string4.equals(jSONObject2.getString("OSN"));
                if (!zEquals || !zEquals2 || !zEquals3 || (this.OooO0OO.equals("UPI") && (!jSONObject.has(SDKConstants.PAYER_VPA) || !jSONObject.has(SDKConstants.PAYEE_VPA)))) {
                    throw new OooO00o("Conditions of use not satisfied");
                }
                if (jSONObject.getString(PayUtility.CURRENCY).equals(jSONObjectOooO0O0.getJSONObject("LOCAD").getString("PCUR"))) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("ICR", false);
                    byte[] bArr = new byte[8];
                    OooO00o(bArr, false, d10);
                    jSONObject3.put("PVR", OooO00o(bArr));
                    if (OooO0O0(bArr, OooO00o(this.OooO0oo.getInt("PACCD"))).booleanValue()) {
                        String strOooO = this.OooO0O0.OooO(string + "." + string2 + "." + jSONObjectOooO0O0.getString("REMAC") + "." + string3 + "." + string4 + "." + jSONObjectOooO0O0.getString("LOCAC"));
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put(SDKConstants.TXN_ID, strOooO);
                        jSONObject4.put("TXND", jSONObject);
                        jSONObject4.put("LOCAD", jSONObjectOooO0O0.getJSONObject("LOCAD"));
                        jSONObject4.put("REMAD", jSONObjectOooO0O0.getJSONObject("REMAD"));
                        jSONObject4.put("LOCAC", jSONObjectOooO0O0.getString("LOCAC"));
                        jSONObject4.put("REMAC", jSONObjectOooO0O0.getString("REMAC"));
                        jSONObject4.put("PSN", jSONObjectOooO0O0.getString("PSN"));
                        OooO();
                        String strOooO0Oo = OooO0Oo(jSONObject);
                        jSONObject4.put("PSN", jSONObjectOooO0O0.getString("PSN"));
                        String strOooO00o = OooO00o(strOooO0Oo);
                        jSONObject3.put("TXNDP", strOooO0Oo + strOooO00o);
                        this.OooO0Oo.OooO00o(jSONObject3);
                        jSONObject4.put("REQS", strOooO00o);
                        this.OooO0Oo.OooO0O0(jSONObject4);
                        this.OooO0Oo.OooO00o(oOO00O.OooO00o.AWAITING_VAL);
                        this.OooO00o.OooO00o(Boolean.TRUE);
                        JSONObject jSONObject5 = new JSONObject();
                        jSONObject5.put("txnId", strOooO);
                        jSONObject5.put("signature", strOooO00o);
                        JSONObject jSONObject6 = new JSONObject();
                        jSONObject6.put("responseData", jSONObject5);
                        jSONObject6.put("status", o00000OO.OooO00o("Success"));
                        return jSONObject6;
                    }
                    throw new OooO00o("Declined – purse action code");
                }
                throw new OooO00o("Incompatible purse currency");
            } catch (JSONException e10) {
                e = e10;
                o000Oo0.OooO0O0(str, "startCredit JSONException : " + e);
                throw new OooO00o("Exception during json operation");
            } catch (Exception e11) {
                e = e11;
                o000Oo0.OooO0O0(str, "startCredit Exception : " + e);
                if (e instanceof OooO00o) {
                    String message = e.getMessage();
                    Objects.requireNonNull(message);
                    throw new OooO00o(message);
                }
                throw new OooO00o("Exception");
            }
        } catch (JSONException e12) {
            e = e12;
            str = "NPCI_CL_OFFLINE";
        } catch (Exception e13) {
            e = e13;
            str = "NPCI_CL_OFFLINE";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final JSONObject OooO0oO(JSONObject jSONObject) throws Throwable {
        String str;
        String str2;
        try {
            String string = jSONObject.getString("payerId");
            String string2 = jSONObject.getString("payerSeq");
            String string3 = jSONObject.getString("payeeId");
            String string4 = jSONObject.getString("payeeSeq");
            double d10 = Double.parseDouble(jSONObject.getString("amount"));
            try {
                this.OooO0Oo.OooO00o(false);
                JSONObject jSONObjectOooO0O0 = this.OooO0Oo.OooO0O0();
                JSONObject jSONObject2 = new JSONObject(this.OooO00o.OooO0Oo("ClientRiskRules"));
                boolean zEquals = string.equals(jSONObjectOooO0O0.getJSONObject("LOCAD").getString("PID"));
                boolean zEquals2 = string2.equals(jSONObject2.getString("OSN"));
                boolean zEquals3 = string3.equals(jSONObjectOooO0O0.getJSONObject("REMAD").getString("PID"));
                try {
                    if (!zEquals || !zEquals2 || !zEquals3 || (this.OooO0OO.equals("UPI") && (!jSONObject.has(SDKConstants.PAYER_VPA) || !jSONObject.has(SDKConstants.PAYEE_VPA)))) {
                        throw new OooO00o("Conditions of use not satisfied");
                    }
                    if (!jSONObject.getString(PayUtility.CURRENCY).equals(jSONObjectOooO0O0.getJSONObject("LOCAD").getString("PCUR"))) {
                        throw new OooO00o("Incompatible purse currency");
                    }
                    if (d10 <= jSONObjectOooO0O0.getDouble(PayUtility.AVAILABLE_BALANCE)) {
                        byte[] bArr = new byte[8];
                        OooO00o(bArr, true, d10);
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("PVR", OooO00o(bArr));
                        jSONObject3.put("TXNDP", OooO0Oo(jSONObject));
                        jSONObject3.put("ICR", false);
                        if (OooO0O0(bArr, OooO00o(this.OooO0oo.getInt("PACDD"))).booleanValue()) {
                            this.OooO0Oo.OooO00o(jSONObject3);
                            String strOooO = this.OooO0O0.OooO(string + "." + string2 + "." + jSONObjectOooO0O0.getString("LOCAC") + "." + string3 + "." + string4 + "." + jSONObjectOooO0O0.getString("REMAC"));
                            this.OooO0Oo.OooO00o(oOO00O.OooO00o.AWAITING_REQ);
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.put(SDKConstants.TXN_ID, strOooO);
                            jSONObject4.put("TXND", jSONObject);
                            jSONObject4.put("LOCAD", jSONObjectOooO0O0.getJSONObject("LOCAD"));
                            jSONObject4.put("REMAD", jSONObjectOooO0O0.getJSONObject("REMAD"));
                            jSONObject4.put("LOCAC", jSONObjectOooO0O0.getString("LOCAC"));
                            jSONObject4.put("REMAC", jSONObjectOooO0O0.getString("REMAC"));
                            jSONObject4.put("PSN", jSONObjectOooO0O0.getString("PSN"));
                            this.OooO0Oo.OooO0O0(jSONObject4);
                            OooO();
                            this.OooO00o.OooO00o(Boolean.FALSE);
                            JSONObject jSONObject5 = new JSONObject();
                            jSONObject5.put("txnId", strOooO);
                            JSONObject jSONObject6 = new JSONObject();
                            jSONObject6.put("responseData", jSONObject5);
                            jSONObject6.put("status", o00000OO.OooO00o("Success"));
                            return jSONObject6;
                        }
                        o000Oo0.OooO0O0("NPCI_CL_OFFLINE", "startDebit PVR Validation Failed");
                        throw new OooO00o("Declined – purse action code");
                    }
                    throw new OooO00o("Insufficient funds");
                } catch (JSONException e10) {
                    e = e10;
                    str2 = zEquals2;
                } catch (Exception e11) {
                    e = e11;
                    str = zEquals2;
                    o000Oo0.OooO0O0(str, "startDebit Exception : " + e);
                    if (e instanceof OooO00o) {
                        String message = e.getMessage();
                        Objects.requireNonNull(message);
                        throw new OooO00o(message);
                    }
                    throw new OooO00o("Exception");
                }
            } catch (JSONException e12) {
                e = e12;
                str2 = "NPCI_CL_OFFLINE";
            } catch (Exception e13) {
                e = e13;
                str = "NPCI_CL_OFFLINE";
            }
        } catch (JSONException e14) {
            e = e14;
            str2 = "NPCI_CL_OFFLINE";
        } catch (Exception e15) {
            e = e15;
            str = "NPCI_CL_OFFLINE";
        }
        o000Oo0.OooO0O0(str2, "startDebit JSONException : " + e);
        throw new OooO00o("Exception during json operation");
    }

    public final JSONObject OooO(JSONObject jSONObject) throws Throwable {
        String str = "PCOU";
        if (this.OooO0o) {
            this.OooO0o = false;
            try {
                String string = jSONObject.getString("id");
                String string2 = jSONObject.getString("product");
                String string3 = jSONObject.getString(PayUtility.CURRENCY);
                String string4 = jSONObject.getString(AdRevenueScheme.COUNTRY);
                String string5 = jSONObject.getString("type");
                String strOptString = jSONObject.optString("mcc", "");
                String string6 = jSONObject.getString("purseCertificate");
                String string7 = jSONObject.getString("listKeyXmlPayload");
                try {
                    String string8 = this.OooO0Oo.OooO0O0().getString("LOCAC");
                    String string9 = jSONObject.getString("signature");
                    X509Certificate x509CertificateOooO00o = OooO00o(string7, this.OooO0O0.OooO0Oo(string6));
                    try {
                        if (string2.equals(this.OooO0oo.getString("PPT"))) {
                            if (string3.equals(this.OooO0oo.getString("PCUR"))) {
                                if (string4.equals(this.OooO0oo.getString("PCOU"))) {
                                    String strOooO0o0 = this.OooO0O0.OooO0o0(string + string2 + string3 + string4 + string5 + strOptString + string6 + string8);
                                    PublicKey publicKey = x509CertificateOooO00o.getPublicKey();
                                    this.OooOO0 = publicKey;
                                    if (this.OooO0O0.OooO0OO(strOooO0o0, string9, publicKey).booleanValue()) {
                                        JSONObject jSONObject2 = new JSONObject();
                                        jSONObject2.put("PID", string);
                                        jSONObject2.put("PPT", string2);
                                        jSONObject2.put("PCUR", string3);
                                        jSONObject2.put("PCOU", string4);
                                        jSONObject2.put("PT", string5);
                                        jSONObject2.put("PCERT", string6);
                                        jSONObject2.put("PS", string9);
                                        if (!"".equals(strOptString)) {
                                            jSONObject2.put("PMCC", strOptString);
                                        }
                                        String strOooO0OO = OooOO0O.OooO0OO(this.OooOO0.getEncoded(), 2);
                                        JSONObject jSONObject3 = new JSONObject();
                                        jSONObject3.put("remotePublicKey", strOooO0OO);
                                        jSONObject3.put("REMAD", jSONObject2);
                                        this.OooO0Oo.OooO00o(jSONObject3);
                                        this.OooO00o.OooO00o(Boolean.FALSE);
                                        int iOooO00o = o00000OO.OooO00o("Success");
                                        JSONObject jSONObject4 = new JSONObject();
                                        jSONObject4.put("status", String.valueOf(iOooO00o));
                                        jSONObject4.put("responseData", new JSONObject());
                                        return jSONObject4;
                                    }
                                    o000Oo0.OooO0O0("NPCI_CL_OFFLINE", "verifyIdentity verifyEcSignatureJNI false");
                                    throw new OooO00o("Invalid authentication signature");
                                }
                                throw new OooO00o("Incompatible purse country");
                            }
                            throw new OooO00o("Incompatible purse currency");
                        }
                        throw new OooO00o("Incompatible purse product type");
                    } catch (JSONException e10) {
                        e = e10;
                    } catch (Exception e11) {
                        e = e11;
                        o000Oo0.OooO0O0(str, "verifyIdentity Exception : " + e);
                        if (e instanceof OooO00o) {
                            String message = e.getMessage();
                            Objects.requireNonNull(message);
                            throw new OooO00o(message);
                        }
                        throw new OooO00o("Exception");
                    }
                } catch (JSONException e12) {
                    e = e12;
                    str = "NPCI_CL_OFFLINE";
                } catch (Exception e13) {
                    e = e13;
                    str = "NPCI_CL_OFFLINE";
                }
            } catch (JSONException e14) {
                e = e14;
                str = "NPCI_CL_OFFLINE";
            } catch (Exception e15) {
                e = e15;
                str = "NPCI_CL_OFFLINE";
            }
            o000Oo0.OooO0O0(str, "verifyIdentity JSONException : " + e);
            throw new OooO00o("Exception during json operation");
        }
        o000Oo0.OooO0O0("NPCI_CL_OFFLINE", "verifyIdentity purseChallenge Not Set");
        throw new OooO00o("Conditions of use not satisfied");
    }

    public final JSONObject OooO0o0(JSONObject jSONObject) throws OooO00o {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("responseData", new JSONObject());
            String string = jSONObject.getString("signature");
            if (this.OooO0Oo.OooO00o() == oOO00O.OooO00o.AWAITING_REQ) {
                JSONObject jSONObjectOooO0O0 = this.OooO0Oo.OooO0O0();
                JSONObject jSONObject3 = jSONObjectOooO0O0.getJSONObject("currentLogs").getJSONObject("TXND");
                String string2 = jSONObjectOooO0O0.getString("TXNDP");
                if (Objects.equals(this.OooOO0, null)) {
                    this.OooOO0 = this.OooO0O0.OooOOO(jSONObjectOooO0O0.getString("remotePublicKey"));
                }
                if (this.OooO0O0.OooO0OO(string2, string, this.OooOO0).booleanValue()) {
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("REQS", string);
                    StringBuilder sb2 = new StringBuilder(string2 + string);
                    OooO00o(Double.parseDouble(jSONObject3.getString("amount")), true);
                    String strOooO00o = OooO00o(sb2.toString());
                    sb2.append(strOooO00o);
                    this.OooO0Oo.OooO00o(new JSONObject().put("TXNDP", sb2.toString()));
                    jSONObject4.put("TRAS", strOooO00o);
                    this.OooO0Oo.OooO0O0(jSONObject4);
                    this.OooO0Oo.OooO00o(oOO00O.OooO00o.AWAITING_ACK);
                    this.OooO00o.OooO00o(Boolean.TRUE);
                    jSONObject2.getJSONObject("responseData").put("signature", strOooO00o);
                    jSONObject2.put("status", o00000OO.OooO00o("Success"));
                    return jSONObject2;
                }
                OooO0oO();
                throw new OooO00o("Invalid request value signature");
            }
            throw new OooO00o("Conditions of use not satisfied");
        } catch (JSONException e10) {
            o000Oo0.OooO0O0("NPCI_CL_OFFLINE", "requestValue JSONException : " + e10);
            throw new OooO00o("Exception during json operation");
        } catch (Exception e11) {
            o000Oo0.OooO0O0("NPCI_CL_OFFLINE", "requestValue Exception : " + e11);
            if (e11 instanceof OooO00o) {
                String message = e11.getMessage();
                Objects.requireNonNull(message);
                throw new OooO00o(message);
            }
            throw new OooO00o("Exception");
        }
    }

    public final JSONObject OooO00o(JSONObject jSONObject, oOO00O.OooO00o oooO00o) throws OooO00o {
        try {
            if (oOO00O.OooO00o.AWAITING_ACK == oooO00o && jSONObject.optBoolean("ICR", false)) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("currentLogs");
                JSONObject jSONObject3 = new JSONObject();
                JSONObject jSONObject4 = new JSONObject();
                jSONObject3.put("signature", jSONObject2.getString("TRASC"));
                jSONObject3.put("chg", new JSONObject().put(RMYshdd.fGHPfBwwEogi, jSONObject2.getJSONArray("cTokens")));
                jSONObject4.put("status", o00000OO.OooO00o("Success"));
                jSONObject4.put("responseData", jSONObject3);
                return jSONObject4;
            }
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("status", o00000OO.OooO00o("Success"));
            jSONObject5.put("responseData", new JSONObject().put("signature", jSONObject.getString("lastTxnAck")));
            return jSONObject5;
        } catch (JSONException e10) {
            o000Oo0.OooO0O0("NPCI_CL_OFFLINE", "restartTransferValue JSONException : " + e10);
            throw new OooO00o("Exception during json operation");
        }
    }

    public final JSONObject OooO0OO() throws OooO00o {
        double d10;
        double d11;
        double d12;
        double d13;
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            if (!o000oOoO.OooO00o().equals("81001") && !o000oOoO.OooO00o().equals("81002")) {
                JSONObject jSONObjectOooO00o = this.OooO0O0.OooO00o(this.OooO00o, this.OooO0OO, "riskRules", "signature");
                if (jSONObjectOooO00o.getBoolean("isSignatureVerified")) {
                    JSONObject jSONObject4 = jSONObjectOooO00o.getJSONObject("riskRules");
                    jSONObject3.put("offlineServerRiskRules", jSONObject4);
                    JSONObject jSONObject5 = new JSONObject(this.OooO00o.OooO0Oo("offlinePurseConfig"));
                    this.OooO0oo = jSONObject5;
                    o000Oo0.OooO0O0("purseConfig", jSONObject5.toString());
                    jSONObject.put("id", this.OooO0oo.get("PID"));
                    jSONObject.put(PayUtility.CURRENCY, this.OooO0oo.get("PCUR"));
                    jSONObject.put(AdRevenueScheme.COUNTRY, this.OooO0oo.get("PCOU"));
                    jSONObject.put("type", this.OooO0oo.get("PT"));
                    jSONObject.put("mcc", this.OooO0oo.opt("PMCC"));
                    jSONObject.put("product", this.OooO0oo.get("PPT"));
                    String strOptString = new JSONObject(this.OooO00o.OooO0OO("ClientRiskRules", "{}")).optString("OSN", "0");
                    jSONObject3.put("PSN", strOptString);
                    jSONObject.put("seq", strOptString);
                    oOO00O.OooO00o OooO00o2 = this.OooO0Oo.OooO00o();
                    String strOooO0O0 = OooO0O0();
                    jSONObject3.put("LOCAC", strOooO0O0);
                    this.OooO0o = true;
                    this.OooO0o0 = true;
                    jSONObject.put("challenge", strOooO0O0);
                    jSONObject.put("state", OooO00o2.toString());
                    int i10 = 0;
                    double d14 = 0.0d;
                    if (Objects.equals(this.OooO0OO, "ERUPEE")) {
                        o00O00[] o00o00ArrOooO00o = this.OooO00o.OooO00o(true);
                        int length = o00o00ArrOooO00o.length;
                        double d15 = 0.0d;
                        while (i10 < length) {
                            o00O00 o00o00 = o00o00ArrOooO00o[i10];
                            double d16 = Double.parseDouble(o00o00.OooOo0o());
                            if (o00o00.OooOo0O().equals("RCBDC")) {
                                d15 += d16;
                            }
                            i10++;
                        }
                        JSONObject jSONObjectOooO0o0 = this.OooO00o.OooO0o0();
                        String strOooO00o = OooO00o(d15 - (jSONObjectOooO0o0.getDouble("debitAmount") > 0.0d ? 0.0d + jSONObjectOooO0o0.getDouble("debitAmount") : 0.0d));
                        jSONObject.put(SFConstants.UPI_LITE_BALANCE, strOooO00o);
                        jSONObject3.put("offlineBalance", strOooO00o);
                        jSONObject3.put(PayUtility.AVAILABLE_BALANCE, strOooO00o);
                    } else {
                        double d17 = Double.parseDouble(jSONObject4.optString("BAL", "0.00"));
                        String strOooO0Oo = this.OooO00o.OooO0Oo("PendingTxn");
                        if (strOooO0Oo.equals("") || strOooO0Oo.equals(SFMiYa.SMS_CONSENT_LIST_V2)) {
                            d10 = 0.0d;
                            d11 = d17;
                            d12 = 0.0d;
                        } else {
                            JSONArray jSONArray = new JSONArray(strOooO0Oo);
                            d12 = 0.0d;
                            d11 = d17;
                            while (i10 < jSONArray.length()) {
                                if (jSONArray.getJSONObject(i10).getString("isCredit").equals(SDKConstants.FALSE)) {
                                    d12 += Double.parseDouble(jSONArray.getJSONObject(i10).getString("txnAmount"));
                                    d13 = d14;
                                } else {
                                    d13 = d14;
                                    if (jSONArray.getJSONObject(i10).getString("isCredit").equals("true")) {
                                        d11 += Double.parseDouble(jSONArray.getJSONObject(i10).getString("txnAmount"));
                                    }
                                }
                                i10++;
                                d14 = d13;
                            }
                            d10 = d14;
                        }
                        JSONObject jSONObjectOooO0o1 = this.OooO00o.OooO0o0();
                        if (jSONObjectOooO0o1.getDouble("debitAmount") > d10) {
                            d12 += jSONObjectOooO0o1.getDouble("debitAmount");
                        }
                        if (jSONObjectOooO0o1.getDouble("creditAmount") > d10) {
                            d11 += jSONObjectOooO0o1.getDouble("debitAmount");
                        }
                        double d18 = d17 - d12;
                        jSONObject.put(SFConstants.UPI_LITE_BALANCE, OooO00o(d18));
                        jSONObject3.put("offlineBalance", OooO00o(d11));
                        jSONObject3.put(PayUtility.AVAILABLE_BALANCE, OooO00o(d18));
                    }
                    this.OooO0Oo.OooO00o(jSONObject3);
                    this.OooO00o.OooO00o(Boolean.FALSE);
                    jSONObject2.put("status", String.valueOf(o00000OO.OooO00o("Success")));
                    jSONObject2.put("responseData", jSONObject);
                    return jSONObject2;
                }
                throw new OooO00o("Conditions of use not satisfied");
            }
            o000Oo0.OooO0O0("Check", "inside condition");
            throw new OooO00o("Exception");
        } catch (JSONException e10) {
            o000Oo0.OooO0O0("NPCI_CL_OFFLINE", "getPurseInfo JSONException : " + e10);
            throw new OooO00o("Exception during json operation");
        } catch (Exception e11) {
            o000Oo0.OooO0O0("NPCI_CL_OFFLINE", "getPurseInfo Exception : " + e11);
            if (e11 instanceof OooO00o) {
                String message = e11.getMessage();
                Objects.requireNonNull(message);
                throw new OooO00o(message);
            }
            throw new OooO00o("Exception");
        }
    }

    public final JSONObject OooO00o(JSONObject jSONObject) throws OooO00o {
        try {
            String string = jSONObject.getString("signature");
            if (this.OooO0Oo.OooO00o() == oOO00O.OooO00o.AWAITING_ACK) {
                JSONObject jSONObjectOooO0O0 = this.OooO0Oo.OooO0O0();
                String string2 = jSONObjectOooO0O0.getString("TXNDP");
                if (Objects.equals(this.OooOO0, null)) {
                    this.OooOO0 = this.OooO0O0.OooOOO(jSONObjectOooO0O0.getString("remotePublicKey"));
                }
                if (this.OooO0O0.OooO0OO(string2, string, this.OooOO0).booleanValue()) {
                    this.OooO0Oo.OooO0O0(new JSONObject().put("ACKS", string));
                    this.OooO0Oo.OooO00o(oOO00O.OooO00o.IDLE);
                    this.OooO0Oo.OooO00o(false);
                    this.OooO00o.OooO00o(Boolean.TRUE);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("status", o00000OO.OooO00o("Success"));
                    jSONObject2.put("responseData", new JSONObject());
                    return jSONObject2;
                }
                OooO0oO();
                throw new OooO00o("Invalid acknowledge value signature");
            }
            throw new OooO00o("Conditions of use not satisfied");
        } catch (JSONException e10) {
            o000Oo0.OooO0O0("NPCI_CL_OFFLINE", "acknowledgeValue JSONException : " + e10);
            throw new OooO00o("Exception during json operation");
        } catch (Exception e11) {
            o000Oo0.OooO0O0("NPCI_CL_OFFLINE", "acknowledgeValue Exception : " + e11);
            if (e11 instanceof OooO00o) {
                String message = e11.getMessage();
                Objects.requireNonNull(message);
                throw new OooO00o(message);
            }
            throw new OooO00o("Exception");
        }
    }

    public void OooO0oo() throws JSONException {
        JSONObject jSONObject = new JSONObject(this.OooO00o.OooO0OO("ClientRiskRules", "{\"ATC\":\"0\",\"OSN\":\"0\",\"PISC\":\"0\",\"PC1V\":\"0\",\"PC2V\":\"0\",\"PC3V\":\"0\",\"PC4V\":\"0\"}"));
        this.OooO0oo = new JSONObject(this.OooO00o.OooO0Oo("offlinePurseConfig"));
        JSONObject jSONObjectOooO0o0 = this.OooO00o.OooO0o0();
        jSONObject.put("PC1V", String.valueOf(OooO00o(Byte.parseByte(String.valueOf((int) ((byte) (Integer.parseInt(this.OooO0oo.optString("PC1C", "0")) & 255)))), Double.parseDouble(jSONObject.optString("PC1V", "0")), jSONObjectOooO0o0)));
        jSONObject.put("PC2V", String.valueOf(OooO00o(Byte.parseByte(String.valueOf((int) ((byte) (Integer.parseInt(this.OooO0oo.optString("PC2C", "0")) & 255)))), Double.parseDouble(jSONObject.optString("PC2V", "0")), jSONObjectOooO0o0)));
        jSONObject.put("PC3V", String.valueOf(OooO00o(Byte.parseByte(String.valueOf((int) ((byte) (Integer.parseInt(this.OooO0oo.optString("PC3C", "0")) & 255)))), Double.parseDouble(jSONObject.optString("PC3V", "0")), jSONObjectOooO0o0)));
        jSONObject.put("PC4V", String.valueOf(OooO00o(Byte.parseByte(String.valueOf((int) ((byte) (Integer.parseInt(this.OooO0oo.optString("PC4C", "0")) & 255)))), Double.parseDouble(jSONObject.optString("PC4V", "0")), jSONObjectOooO0o0)));
        jSONObject.put("PISC", "0");
        this.OooO00o.OooO00o("ClientRiskRules", jSONObject.toString());
    }

    public final X509Certificate OooO00o(String str, String str2) throws Throwable {
        try {
            JSONObject jSONObjectOooO0O0 = this.OooO0Oo.OooO0O0();
            o0000OO0 o0000oo0 = new o0000OO0(str);
            List listOooO0O0 = o0000oo0.OooO0O0();
            StringBuilder sb2 = new StringBuilder();
            Iterator it2 = listOooO0O0.iterator();
            while (it2.hasNext()) {
                sb2.append(((o0000O0O) it2.next()).OooO0O0());
            }
            if (jSONObjectOooO0O0.has("LOCAC") && this.OooO0O0.OooO00o(sb2.toString(), o0000oo0.OooO00o(), this.OooO0OO).booleanValue()) {
                try {
                    X509Certificate x509CertificateOooOO0 = this.OooO0O0.OooOO0(str2);
                    if (OooO00o(x509CertificateOooOO0, listOooO0O0)) {
                        return x509CertificateOooOO0;
                    }
                    throw new OooO00o("Invalid purse certificate");
                } catch (Exception e10) {
                    o000Oo0.OooO0O0("NPCI_CL_OFFLINE", "verifyIdentityValidations verifyPurseCert Exception : " + e10);
                    if (e10 instanceof OooO00o) {
                        throw e10;
                    }
                    throw new OooO00o("Invalid purse certificate");
                }
            }
            throw new OooO00o("Conditions of use not satisfied");
        } catch (Exception e11) {
            o000Oo0.OooO0O0("NPCI_CL_OFFLINE", "verifyIdentityValidations Exception : " + e11);
            if (e11 instanceof OooO00o) {
                throw ((OooO00o) e11);
            }
            throw new OooO00o("Conditions of use not satisfied");
        }
    }

    public final String OooO0O0() {
        byte[] bArr = new byte[8];
        new SecureRandom().nextBytes(bArr);
        return OooO00o(bArr);
    }

    public final boolean OooO00o(X509Certificate x509Certificate, List list) throws OooO00o {
        String strOooO0Oo;
        String strOooO0Oo2;
        if (list.size() != 0) {
            strOooO0Oo = null;
            strOooO0Oo2 = null;
            for (int i10 = 0; i10 < list.size(); i10++) {
                o0000O0O o0000o0o = (o0000O0O) list.get(i10);
                String strOooO00o = o0000o0o.OooO00o();
                strOooO00o.getClass();
                if (strOooO00o.equals("SECONDARY-OFFLINE")) {
                    strOooO0Oo2 = this.OooO0O0.OooO0Oo(o0000o0o.OooO0O0());
                } else if (strOooO00o.equals("PRIMARY-OFFLINE")) {
                    strOooO0Oo = this.OooO0O0.OooO0Oo(o0000o0o.OooO0O0());
                }
            }
        } else {
            strOooO0Oo = null;
            strOooO0Oo2 = null;
        }
        if (!Objects.equals(strOooO0Oo, null) && !Objects.equals(strOooO0Oo2, null)) {
            return this.OooO0O0.OooO00o(x509Certificate, strOooO0Oo, strOooO0Oo2).booleanValue() && this.OooO0O0.OooO00o(x509Certificate).booleanValue();
        }
        o000Oo0.OooO0O0("NPCI_CL_OFFLINE", "verifyPurseCert Offline Keys Not Found in listKeysXmlPayload");
        throw new OooO00o("Conditions of use not satisfied");
    }

    public final String OooO00o(String str) throws OooO00o {
        try {
            return this.OooO0O0.OooO0O0(str, this.OooO0oO, Boolean.TRUE);
        } catch (Exception e10) {
            o000Oo0.OooO0O0("NPCI_CL_OFFLINE", "signWithEC Exception : " + e10);
            throw new OooO00o("Exception");
        }
    }

    public final void OooO00o(byte[] bArr, boolean z10, double d10) throws Throwable {
        String str;
        String str2;
        for (int i10 = 0; i10 < 8; i10++) {
            try {
                try {
                    bArr[i10] = 0;
                } catch (JSONException e10) {
                    e = e10;
                    str2 = "NPCI_CL_OFFLINE";
                }
            } catch (Exception e11) {
                e = e11;
                str = "NPCI_CL_OFFLINE";
                o000Oo0.OooO0O0(str, "setPVR Exception : " + e);
                throw new OooO00o("Exception");
            }
        }
        if (!OooO00o()) {
            OooO00o(bArr, 8, 8, true);
        }
        try {
            JSONObject jSONObjectOooO0O0 = this.OooO0Oo.OooO0O0();
            X509Certificate x509CertificateOooOO0 = this.OooO0O0.OooOO0(this.OooO00o.OooO0Oo("DeviceCertificateOffline"));
            if (Objects.equals(x509CertificateOooOO0, null) || !this.OooO0O0.OooO00o(x509CertificateOooOO0).booleanValue()) {
                OooO00o(bArr, 8, 7, true);
            }
            JSONObject jSONObjectOptJSONObject = jSONObjectOooO0O0.optJSONObject("offlineServerRiskRules");
            if (!OooOO0O && jSONObjectOptJSONObject == null) {
                throw new AssertionError();
            }
            int i11 = Integer.parseInt(this.OooO0oo.optString("PTLLL", "0"));
            if (i11 != 0 && i11 <= this.OooO00o.OooO0o0("transactionLogs")) {
                OooO00o(bArr, 8, 6, true);
            }
            int i12 = Integer.parseInt(this.OooO0oo.optString("PELLL", "0"));
            if (i12 != 0 && i12 <= this.OooO00o.OooO0o0("exceptionLogs")) {
                OooO00o(bArr, 8, 5, true);
            }
            int i13 = Integer.parseInt(this.OooO0oo.optString("PNDOL", "0"));
            Date date = new Date();
            str2 = "NPCI_CL_OFFLINE";
            try {
                try {
                    Date date2 = new Date(Long.parseLong(jSONObjectOptJSONObject.getString("timestamp")));
                    if (i13 != 0) {
                        try {
                            if (OooO00o(date, date2) > i13) {
                                OooO00o(bArr, 8, 4, true);
                            }
                        } catch (JSONException e12) {
                            e = e12;
                        }
                    }
                    int i14 = Integer.parseInt(this.OooO0oo.optString("PISL", "0"));
                    JSONObject jSONObject = new JSONObject(this.OooO00o.OooO0Oo("ClientRiskRules"));
                    int i15 = Integer.parseInt(jSONObject.optString("PISC", "0"));
                    if (i14 != 0 && i14 < i15) {
                        OooO00o(bArr, 8, 3, true);
                    }
                    int i16 = Integer.parseInt(this.OooO0oo.optString("PATT", "0"));
                    double d11 = Double.parseDouble(jSONObjectOooO0O0.getString(PayUtility.AVAILABLE_BALANCE));
                    double d12 = Double.parseDouble(jSONObjectOooO0O0.getString("offlineBalance"));
                    if (i16 != 0 && d11 < i16) {
                        OooO00o(bArr, 8, 2, true);
                    }
                    if (z10 && d10 > 0.0d) {
                        if (d10 > d11) {
                            OooO00o(bArr, 7, 8, true);
                        }
                        double d13 = Double.parseDouble(this.OooO0oo.optString("PTDALL", "0.00"));
                        if (d13 != 0.0d && d10 > d13) {
                            OooO00o(bArr, 7, 7, true);
                        }
                        double d14 = Double.parseDouble(this.OooO0oo.optString("PTDAUL", "0.00"));
                        if (d14 != 0.0d && d10 > d14) {
                            OooO00o(bArr, 7, 6, true);
                        }
                        double d15 = Double.parseDouble(this.OooO0oo.optString("PTDCVML", "0.00"));
                        if (d15 != 0.0d && d10 > d15) {
                            OooO00o(bArr, 7, 5, true);
                        }
                    } else if (!z10 && d10 > 0.0d) {
                        double d16 = Double.parseDouble(this.OooO0oo.optString("PBL", "0.00"));
                        if (d16 != 0.0d && d12 + d10 > d16) {
                            OooO00o(bArr, 6, 8, true);
                        }
                        double d17 = Double.parseDouble(this.OooO0oo.optString("PTCALL", "0.00"));
                        if (d17 != 0.0d && d10 > d17) {
                            OooO00o(bArr, 6, 7, true);
                        }
                        double d18 = Double.parseDouble(this.OooO0oo.optString("PTCAUL", "0.00"));
                        if (d18 != 0.0d && d10 > d18) {
                            OooO00o(bArr, 6, 6, true);
                        }
                        double d19 = Double.parseDouble(this.OooO0oo.optString("PTCCVML", "0.00"));
                        if (d19 != 0.0d && d10 > d19) {
                            OooO00o(bArr, 6, 5, true);
                        }
                    }
                    byte b10 = Byte.parseByte(String.valueOf((int) ((byte) (Integer.parseInt(this.OooO0oo.optString("PC1C", "0")) & 255))));
                    double d20 = Double.parseDouble(jSONObject.optString("PC1V", "0"));
                    double d21 = Double.parseDouble(this.OooO0oo.optString("PC1LL", "2.00"));
                    double d22 = Double.parseDouble(this.OooO0oo.optString("PC1UL", "200.00"));
                    if (OooO00o(b10, z10)) {
                        str = str2;
                        try {
                            OooO00o(b10, d20, d21, d22, d10, bArr, 8);
                        } catch (JSONException e13) {
                            e = e13;
                        } catch (Exception e14) {
                            e = e14;
                            o000Oo0.OooO0O0(str, "setPVR Exception : " + e);
                            throw new OooO00o("Exception");
                        }
                    } else {
                        str = str2;
                    }
                    byte b11 = Byte.parseByte(String.valueOf((int) ((byte) (Integer.parseInt(this.OooO0oo.optString("PC2C", "0")) & 255))));
                    double d23 = Double.parseDouble(jSONObject.optString("PC2V", "0"));
                    double d24 = Double.parseDouble(this.OooO0oo.optString("PC2LL", "2.00"));
                    double d25 = Double.parseDouble(this.OooO0oo.optString("PC2UL", "200.00"));
                    if (OooO00o(b11, z10)) {
                        OooO00o(b11, d23, d24, d25, d10, bArr, 6);
                    }
                    byte b12 = Byte.parseByte(String.valueOf((int) ((byte) (Integer.parseInt(this.OooO0oo.optString("PC3C", "0")) & 255))));
                    double d26 = Double.parseDouble(jSONObject.optString("PC3V", "0"));
                    double d27 = Double.parseDouble(this.OooO0oo.optString("PC3LL", "2.00"));
                    double d28 = Double.parseDouble(this.OooO0oo.optString("PC3UL", "200.00"));
                    if (OooO00o(b12, z10)) {
                        OooO00o(b12, d26, d27, d28, d10, bArr, 4);
                    }
                    byte b13 = Byte.parseByte(String.valueOf((int) ((byte) (Integer.parseInt(this.OooO0oo.optString("PC4C", "0")) & 255))));
                    double d29 = Double.parseDouble(jSONObject.optString("PC4V", "0"));
                    double d30 = Double.parseDouble(this.OooO0oo.optString("PC4LL", "2.00"));
                    double d31 = Double.parseDouble(this.OooO0oo.optString("PC4UL", "200.00"));
                    if (OooO00o(b13, z10)) {
                        OooO00o(b13, d29, d30, d31, d10, bArr, 2);
                        return;
                    }
                    return;
                } catch (Exception e15) {
                    e = e15;
                    str = str2;
                }
            } catch (JSONException e16) {
                e = e16;
            }
        } catch (JSONException e17) {
            e = e17;
            str = "NPCI_CL_OFFLINE";
        }
        str2 = str;
        o000Oo0.OooO0O0(str2, "setPVR JSONException : " + e);
        throw new OooO00o("Exception during json operation");
    }

    public final void OooO00o(byte b10, double d10, double d11, double d12, double d13, byte[] bArr, int i10) {
        int i11 = (b10 >> 5) & 1;
        if (i11 == 0) {
            d10 += 1.0d;
        }
        if (i11 == 1) {
            d10 += d13;
        }
        if (d11 < d10) {
            OooO00o(bArr, 5, i10, true);
        }
        if (d12 < d10) {
            OooO00o(bArr, 5, i10 - 1, true);
        }
    }

    public final void OooO00o(double d10, boolean z10) throws OooO00o {
        try {
            JSONObject jSONObject = new JSONObject(this.OooO00o.OooO0Oo("ClientRiskRules"));
            byte b10 = Byte.parseByte(String.valueOf((int) ((byte) (Integer.parseInt(this.OooO0oo.optString(aOrlEQzSQza.VfQxT, "0")) & 255))));
            double d11 = Double.parseDouble(jSONObject.optString("PC1V", "0"));
            if (OooO00o(b10, z10)) {
                jSONObject.put("PC1V", String.valueOf(OooO00o(b10, d11, d10)));
            }
            byte b11 = Byte.parseByte(String.valueOf((int) ((byte) (Integer.parseInt(this.OooO0oo.optString("PC2C", "0")) & 255))));
            double d12 = Double.parseDouble(jSONObject.optString("PC2V", "0"));
            if (OooO00o(b11, z10)) {
                jSONObject.put("PC2V", String.valueOf(OooO00o(b11, d12, d10)));
            }
            byte b12 = Byte.parseByte(String.valueOf((int) ((byte) (Integer.parseInt(this.OooO0oo.optString("PC3C", "0")) & 255))));
            double d13 = Double.parseDouble(jSONObject.optString("PC3V", "0"));
            if (OooO00o(b12, z10)) {
                jSONObject.put("PC3V", String.valueOf(OooO00o(b12, d13, d10)));
            }
            byte b13 = Byte.parseByte(String.valueOf((int) ((byte) (Integer.parseInt(this.OooO0oo.optString("PC4C", "0")) & 255))));
            double d14 = Double.parseDouble(jSONObject.optString("PC4V", "0"));
            if (OooO00o(b13, z10)) {
                jSONObject.put("PC4V", String.valueOf(OooO00o(b13, d14, d10)));
            }
            this.OooO00o.OooO00o("ClientRiskRules", jSONObject.toString());
        } catch (JSONException e10) {
            o000Oo0.OooO0O0("NPCI_CL_OFFLINE", "updatePurseCounters JSONException : " + e10);
            throw new OooO00o("Exception during json operation");
        } catch (Exception e11) {
            o000Oo0.OooO0O0("NPCI_CL_OFFLINE", "updatePurseCounters Exception : " + e11);
            throw new OooO00o(meAnPBps.cXMZFiHGTAbqT);
        }
    }

    public final double OooO00o(byte b10, double d10, JSONObject jSONObject) throws JSONException {
        int i10 = (b10 >> 5) & 7;
        if (i10 == 2) {
            d10 = jSONObject.getDouble("debitCount");
        }
        if (i10 == 3) {
            d10 = jSONObject.getDouble("debitAmount");
        }
        if (i10 == 4) {
            d10 = jSONObject.getDouble("creditCount");
        }
        if (i10 == 5) {
            d10 = jSONObject.getDouble("creditAmount");
        }
        if (i10 == 6) {
            d10 = jSONObject.getDouble("debitCount") + jSONObject.getDouble("creditCount");
        }
        return i10 == 7 ? jSONObject.getDouble("debitAmount") + jSONObject.getDouble("creditAmount") : d10;
    }

    public final String OooO00o(byte[] bArr) {
        String string = new BigInteger(1, bArr).toString(16);
        int length = (bArr.length * 2) - string.length();
        if (length <= 0) {
            return string;
        }
        return String.format("%0" + length + "d", 0) + string;
    }

    public final byte[] OooO00o(int i10) {
        return new byte[]{(byte) (i10 >> 24), (byte) (i10 >> 16), (byte) (i10 >> 8), (byte) i10};
    }

    public final byte[] OooO00o(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length];
        for (int i10 = 0; i10 < bArr.length; i10++) {
            bArr3[i10] = (byte) (bArr[i10] & bArr2[i10]);
        }
        return bArr3;
    }

    public final boolean OooO00o() {
        try {
            KeyStore keyStore = KeyStore.getInstance(jGfEYZZVjlBl.ybpcjwjRajvvTwO);
            keyStore.load(null);
            return ((PrivateKey) keyStore.getKey(this.OooO0oO, null)) != null;
        } catch (Exception e10) {
            o000Oo0.OooO0O0("NPCI_CL_OFFLINE", "checkIfPrivateKeyExists Exception : " + e10);
            return false;
        }
    }

    public final int OooO00o(Date date, Date date2) {
        return (int) TimeUnit.DAYS.convert(date.getTime() - date2.getTime(), TimeUnit.MILLISECONDS);
    }

    public final void OooO00o(byte[] bArr, int i10, int i11, boolean z10) {
        byte b10 = (byte) (1 << (i11 - 1));
        if (z10) {
            int i12 = i10 - 1;
            bArr[i12] = (byte) (b10 | bArr[i12]);
        } else {
            int i13 = i10 - 1;
            bArr[i13] = (byte) ((~b10) & bArr[i13]);
        }
    }

    public static String OooO00o(double d10) {
        return new DecimalFormat("0.00").format(d10);
    }
}
