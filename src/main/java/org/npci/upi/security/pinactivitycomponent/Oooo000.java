package org.npci.upi.security.pinactivitycomponent;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.CJRWWalletKYCDetailsKeys;
import easypay.manager.Constants;
import java.nio.charset.StandardCharsets;
import java.security.KeyStore;
import java.security.NoSuchAlgorithmException;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import javax.crypto.KeyGenerator;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.npci.upi.security.pinactivitycomponent.Oooo000;
import p184g0.JD.AKXHYEfN;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public class Oooo000 extends AppCompatActivity {
    public static boolean OooOO0;
    public final String OooO00o;
    public final Context OooO0O0;
    public final oo0o0Oo OooO0OO;
    public final o0OOO0o OooO0Oo;
    public JSONObject OooO0o;
    public o00O00O OooO0o0;
    public ExecutorService OooO0oo;
    public o000OO0O OooO0oO = null;
    public int OooO = 0;

    public Oooo000(Context context, String str) {
        this.OooO0O0 = context;
        this.OooO00o = str;
        this.OooO0OO = oo0o0Oo.OooO00o(context, str);
        this.OooO0Oo = new o0OOO0o(context);
        OooO0oO();
    }

    public static boolean OooO0o0() {
        return OooOO0;
    }

    public final void OooO() throws JSONException {
        if (this.OooO0o.has("PC")) {
            o000Oo0.OooO0O0("Purse Config :" + this.OooO0o.getJSONObject("PC").toString());
            JSONObject jSONObject = new JSONObject(this.OooO0o0.OooO0OO("offlinePurseConfig", "{}"));
            JSONObject jSONObject2 = this.OooO0o.getJSONObject("PC");
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject.put(next, jSONObject2.getString(next));
            }
            this.OooO0o0.OooO00o("offlinePurseConfig", jSONObject.toString());
        }
    }

    public String OooO00o(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        String strOooO0OO = ((o00O000o) this.OooO0OO.OooO0O0().get(0)).OooO0OO();
        boolean zOooO0OO = OooO0OO(str5, str, str3, str2, str6);
        JSONObject jSONObject = new JSONObject();
        try {
            String str9 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS").format(new Date()) + "+05:30";
            if (zOooO0OO) {
                String strOooO0OO2 = OooOO0O.OooO0OO(this.OooO0Oo.OooO0O0((str + "|" + str2 + "|" + str3 + "|" + str4 + "|" + str9).getBytes(StandardCharsets.UTF_8), this.OooO0Oo.OooOOO0(strOooO0OO), OooOO0O.OooO00o(str6, 2)), 2);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(strOooO0OO2);
                sb2.append("|");
                sb2.append(str6);
                jSONObject.put("encryptedString", sb2.toString());
                jSONObject.put("type", str7);
                jSONObject.put("subtype", str8);
            } else {
                jSONObject.put("errorMsg", "Hmac invalid in getConsentData");
            }
        } catch (Exception e10) {
            o000Oo0.OooO00o(e10);
            o000Oo0.OooO0O0("GetConsentData :Exception while handling database calls in getConsentData");
            try {
                jSONObject.put("errorMsg", "TECHNICAL_ERROR");
            } catch (JSONException e11) {
                o000Oo0.OooO0O0(AddMoneyConstants.THIRD_PARTY_ERROR + e11.getLocalizedMessage());
            }
        }
        return jSONObject.toString();
    }

    public final String OooO0O0() throws NoSuchAlgorithmException {
        KeyGenerator keyGenerator = KeyGenerator.getInstance(Constants.ALGTHM_TYPE_AES);
        keyGenerator.init(256);
        return this.OooO0Oo.OooO00o(keyGenerator.generateKey().getEncoded());
    }

    public final String OooO0OO() throws NoSuchAlgorithmException {
        KeyGenerator keyGenerator = KeyGenerator.getInstance(Constants.ALGTHM_TYPE_AES);
        keyGenerator.init(256);
        return this.OooO0Oo.OooO00o(keyGenerator.generateKey().getEncoded());
    }

    public String OooO0Oo() {
        return this.OooO0Oo.OooOO0O(this.OooO00o);
    }

    public final /* synthetic */ void OooO0o() {
        try {
            System.currentTimeMillis();
            System.loadLibrary("SecureComponent");
            System.currentTimeMillis();
            OooOO0 = true;
        } catch (Exception unused) {
            OooOO0 = false;
            this.OooO0oo.shutdownNow();
            OooO0oO();
        }
    }

    public final void OooO0oO() {
        int i10 = this.OooO;
        if (i10 >= 3) {
            OooOO0 = false;
            return;
        }
        this.OooO = i10 + 1;
        ExecutorService executorService = this.OooO0oo;
        if (executorService != null) {
            executorService.shutdownNow();
        }
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: hu.U080F
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return Oooo000.OooO00o(runnable);
            }
        });
        this.OooO0oo = executorServiceNewSingleThreadExecutor;
        executorServiceNewSingleThreadExecutor.submit(new Runnable() { // from class: hu.VI3TfJlk
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.OooO0o();
            }
        });
    }

    public final void OooO0oo() {
        this.OooO0o0.OooO00o("PendingTxn", "");
    }

    public boolean OooO0Oo(String str, String str2, String str3) {
        try {
            String strOooO0O0 = OooO0O0(str, str2, str3);
            this.OooO0Oo.OooO00o(this.OooO0o0);
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            keyStore.deleteEntry(strOooO0O0);
            keyStore.deleteEntry(strOooO0O0 + "-OFFLINE");
            this.OooO0o0.OooO0oo();
            if (this.OooO00o.equals("ERUPEE")) {
                this.OooO0o0.OooO0Oo();
            }
            this.OooO0o0.OooO00o(Boolean.TRUE);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public boolean OooO0O0(String str, String str2, String str3, String str4, String str5) {
        o000Oo0.OooO00o("HMAC :" + str4);
        return OooO0OO(str4, str, str2, str3, str5);
    }

    public String OooO0OO(String str, String str2, String str3) {
        try {
            String strOooO0O0 = OooO0O0(str, str2, str3);
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            if (!keyStore.containsAlias(strOooO0O0)) {
                return "{\"status\":\"NO_BIND\"}";
            }
            JSONObject jSONObject = new JSONObject(this.OooO0o0.OooO0Oo("ServerRiskParams"));
            if (this.OooO0Oo.OooO00o(jSONObject, this.OooO00o, "riskRules", "signature").booleanValue()) {
                String strOooO0Oo = this.OooO0o0.OooO0Oo("PendingTxn");
                String str4 = SDKConstants.FALSE;
                if (!strOooO0Oo.isEmpty()) {
                    str4 = "true";
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("status", "BOUND");
                jSONObject2.put("syncRequired", str4);
                JSONObject jSONObjectOooO0OO = this.OooO0Oo.OooO0OO(jSONObject.getString("riskRules"));
                JSONObject jSONObject3 = new JSONObject();
                if (jSONObjectOooO0OO.has("LTL")) {
                    jSONObject3.put("LiteTransactionLimit", jSONObjectOooO0OO.optString("LTL"));
                } else if (jSONObjectOooO0OO.has("ETL")) {
                    jSONObject3.put("ErupeeTransactionLimit", jSONObjectOooO0OO.optString("ETL"));
                }
                jSONObject3.put("EnableOfflineTransaction", jSONObjectOooO0OO.optString("EOT"));
                jSONObject2.put("riskRules", jSONObject3);
                if (this.OooO00o.equals("ERUPEE")) {
                    try {
                        this.OooO0o0.OooO0oO();
                        jSONObject2.put(CJRWWalletKYCDetailsKeys.KYC_STATUS, this.OooO0o0.OooO0OO("KYCSTATUS", "NONE"));
                    } catch (Exception unused) {
                        OooO0Oo(str, str2, str3);
                        return "{\"status\":\"NO_BIND\"}";
                    }
                }
                return jSONObject2.toString();
            }
            return "{\"status\":\"NO_BIND\"}";
        } catch (Exception unused2) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00a7  */
    public boolean OooO0O0(String str, String str2, String str3, String str4) {
        byte b10;
        try {
            o0000OO0 o0000oo0 = new o0000OO0(str4);
            List listOooO0OO = o0000oo0.OooO0OO();
            StringBuilder sb2 = new StringBuilder();
            Iterator it2 = listOooO0OO.iterator();
            while (it2.hasNext()) {
                sb2.append(((o00O0000) it2.next()).OooO0O0());
            }
            if (this.OooO0Oo.OooO00o(sb2.toString(), o0000oo0.OooO0Oo(), this.OooO00o).booleanValue()) {
                OooO0O0(str, str2, str3);
                String strOooO0Oo = this.OooO0o0.OooO0Oo(Constants.ALGTHM_TYPE_AES + this.OooO00o);
                if (!listOooO0OO.isEmpty()) {
                    for (int i10 = 0; i10 < listOooO0OO.size(); i10++) {
                        o00O0000 o00o0000 = (o00O0000) listOooO0OO.get(i10);
                        String strOooO00o = o00o0000.OooO00o();
                        int iHashCode = strOooO00o.hashCode();
                        if (iHashCode != 79219825) {
                            if (iHashCode != 592942907) {
                                if (iHashCode == 1990764849 && strOooO00o.equals("DEVICE-CERT-OFFLINE")) {
                                    b10 = 2;
                                } else {
                                    b10 = -1;
                                }
                            } else if (strOooO00o.equals("DEVICE-CERT")) {
                                b10 = 1;
                            } else {
                                b10 = -1;
                            }
                        } else if (strOooO00o.equals("STATE")) {
                            b10 = 0;
                        } else {
                            b10 = -1;
                        }
                        if (b10 == 0) {
                            JSONObject jSONObject = new JSONObject(this.OooO0Oo.OooO0OO(o00o0000.OooO0O0(), strOooO0Oo));
                            this.OooO0o = this.OooO0Oo.OooO0OO(jSONObject.getString("riskRules"));
                            OooO0OO(jSONObject);
                        } else if (b10 == 1) {
                            this.OooO0o0.OooO00o("DeviceCertificate", this.OooO0Oo.OooO0OO(o00o0000.OooO0O0(), strOooO0Oo));
                        } else if (b10 == 2) {
                            this.OooO0o0.OooO00o("DeviceCertificateOffline", this.OooO0Oo.OooO0OO(o00o0000.OooO0O0(), strOooO0Oo));
                        }
                        this.OooO0o0.OooO00o(Boolean.TRUE);
                    }
                    return true;
                }
            }
            return false;
        } catch (Exception e10) {
            o000Oo0.OooO00o(e10);
            return false;
        }
    }

    public String OooO00o(String str, String str2) {
        String strOooO00o;
        String str3 = new SimpleDateFormat("dd/MM/yyyy").format((Date) new java.sql.Date(System.currentTimeMillis()));
        try {
            String strOooO0OO = OooO0OO();
            String strOooO0O0 = OooO0O0();
            o0OOO0o o0ooo0o = new o0OOO0o(this.OooO0O0);
            if (str.equalsIgnoreCase("initial")) {
                this.OooO0OO.OooO00o();
                this.OooO0OO.OooO00o(new o00O000o(strOooO0O0, strOooO0OO, str3));
                strOooO00o = o0ooo0o.OooO00o(strOooO0OO + "|" + strOooO0O0 + "|" + str2, o000O00O.OooO0O0(this.OooO00o));
                StringBuilder sb2 = new StringBuilder();
                sb2.append("K0 in Challenge :");
                sb2.append(strOooO0O0);
                o000Oo0.OooO00o(sb2.toString());
                o000Oo0.OooO00o("Token in Challenge :" + strOooO0OO);
            } else {
                String strOooO0OO2 = ((o00O000o) this.OooO0OO.OooO0O0().get(0)).OooO0OO();
                o000Oo0.OooO00o("K0 in Challenge :" + strOooO0O0);
                o000Oo0.OooO00o("Token in Challenge :" + strOooO0OO);
                byte[] bArrOooO0O0 = o0ooo0o.OooO0O0();
                String strOooO0OO3 = OooOO0O.OooO0OO(bArrOooO0O0, 2);
                strOooO00o = OooOO0O.OooO0OO(o0ooo0o.OooO0O0((strOooO0OO + "|" + strOooO0O0 + "|" + str2).getBytes(), o0ooo0o.OooOOO0(strOooO0OO2), bArrOooO0O0), 2) + "|" + strOooO0OO3;
                this.OooO0OO.OooO00o();
                this.OooO0OO.OooO00o(new o00O000o(strOooO0O0, strOooO0OO, str3));
            }
            o000Oo0.OooO00o("Challenge :" + strOooO00o);
        } catch (Exception e10) {
            o000Oo0.OooO0O0("Exception in getChallenge");
            o000Oo0.OooO00o(e10);
            strOooO00o = "";
        }
        return "2.3-v1.8|" + strOooO00o;
    }

    public final void OooO0O0(JSONObject jSONObject) throws Exception {
        if (jSONObject.has("denyList") && jSONObject.has("signatureDenyList")) {
            if (this.OooO0Oo.OooO00o(jSONObject.getString("denyList"), jSONObject.getString("signatureDenyList"), this.OooO00o).booleanValue()) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("denyList", jSONObject.getString("denyList"));
                jSONObject2.put("signatureDenyList", jSONObject.getString("signatureDenyList"));
                this.OooO0o0.OooO00o("ServerDenyList", jSONObject2.toString());
                return;
            }
            throw new Exception("denyList signature mismatch");
        }
    }

    public boolean OooO0OO(String str, String str2, String str3, String str4) {
        try {
            String str5 = str + "|" + str3 + "|" + str4;
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            if (keyStore.containsAlias(str5)) {
                keyStore.deleteEntry(str5);
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public final void OooO0OO(JSONObject jSONObject) throws Exception {
        this.OooO0oO = null;
        String strOooO0Oo = this.OooO0o0.OooO0Oo("ServerRiskParams");
        if (this.OooO0o0.OooO0Oo("ClientRiskRules").isEmpty()) {
            this.OooO0o0.OooO00o("ClientRiskRules", "{\"ATC\":\"0\",\"OSN\":\"0\",\"PISC\":\"0\",\"PC1V\":\"0\",\"PC2V\":\"0\",\"PC3V\":\"0\",\"PC4V\":\"0\"}");
        }
        if (strOooO0Oo.isEmpty()) {
            if (this.OooO00o.equals("ERUPEE") && this.OooO0o.has("tokens")) {
                OooO00o(this.OooO0o.getJSONObject("tokens"));
            }
            OooO0O0(jSONObject);
            OooO();
            OooO00o();
            this.OooO0o0.OooO00o("ServerRiskParams", jSONObject.toString());
            OooO0oo();
            return;
        }
        JSONObject jSONObject2 = new JSONObject(strOooO0Oo);
        if (this.OooO0Oo.OooO00o(jSONObject2, this.OooO00o, "riskRules", "signature").booleanValue()) {
            if (new java.sql.Date(Long.parseLong(this.OooO0o.getString("timestamp"))).after(new java.sql.Date(Long.parseLong(this.OooO0Oo.OooO0OO(jSONObject2.getString("riskRules")).getString("timestamp"))))) {
                if (this.OooO00o.equals("ERUPEE") && this.OooO0o.has("tokens")) {
                    OooO00o(this.OooO0o.getJSONObject("tokens"));
                }
                OooO0O0(jSONObject);
                OooO();
                OooO00o();
                this.OooO0o0.OooO00o("ServerRiskParams", jSONObject.toString());
                if (this.OooO00o.equals("ERUPEE") && this.OooO0o.has("KYCSTATUS")) {
                    this.OooO0o0.OooO00o("KYCSTATUS", this.OooO0o.getString("KYCSTATUS"));
                }
                OooO0oo();
                return;
            }
            throw new Exception("Could not update State");
        }
        throw new Exception("Could not update State");
    }

    public final String OooO0O0(String str, String str2, String str3) {
        String strOooO0O0 = this.OooO0Oo.OooO0O0(str2 + str + str3 + this.OooO00o);
        this.OooO0o0 = o00O00O.OooO00o(strOooO0O0, this.OooO0O0, this.OooO00o, str3);
        return strOooO0O0;
    }

    public String OooO00o(boolean z10) {
        try {
            JSONObject jSONObject = new JSONObject();
            int iOooO0O0 = o000oOoO.OooO0O0();
            if (!this.OooO0O0.getSharedPreferences("DataERUPEE", 0).getBoolean("EC_SUPPORTED", false)) {
                jSONObject.put("errorCode", "81003");
                iOooO0O0 = 0;
            } else if (iOooO0O0 == 0) {
                jSONObject.put("errorCode", o000oOoO.OooO00o());
            }
            jSONObject.put("status", Integer.toString(iOooO0O0));
            jSONObject.put("isLibraryLoaded", z10);
            return jSONObject.toString();
        } catch (JSONException e10) {
            o000Oo0.OooO0O0(e10.getMessage());
            return "";
        }
    }

    public boolean OooO00o(String str, String str2, String str3, String str4) {
        try {
            OooO0O0(str, str2, str3);
            JSONObject jSONObject = new JSONObject(this.OooO0Oo.OooO0OO(str4, this.OooO0o0.OooO0Oo(Constants.ALGTHM_TYPE_AES + this.OooO00o)));
            String string = jSONObject.getString("riskRules");
            if (!this.OooO0Oo.OooO00o(string, jSONObject.getString("signature"), this.OooO00o).booleanValue()) {
                return false;
            }
            JSONObject jSONObjectOooO0OO = this.OooO0Oo.OooO0OO(string);
            this.OooO0o = jSONObjectOooO0OO;
            if (jSONObjectOooO0OO.getString("ACSTATUS").equals("DA")) {
                OooO0Oo(str, str2, str3);
                return true;
            }
            OooO0OO(jSONObject);
            this.OooO0o0.OooO00o(Boolean.TRUE);
            return true;
        } catch (Exception e10) {
            o000Oo0.OooO00o(e10);
            return false;
        }
    }

    public final boolean OooO0OO(String str, String str2, String str3, String str4, String str5) {
        try {
            String strOooO0OO = this.OooO0OO.OooO0OO();
            o000Oo0.OooO00o("Token in CL :" + strOooO0OO);
            String strOooO0OO2 = OooOO0O.OooO0OO(this.OooO0Oo.OooO00o(OooOO0O.OooO00o(str, 0), this.OooO0Oo.OooOOO0(strOooO0OO), OooOO0O.OooO00o(str5, 2)), 0);
            String str6 = str2 + "|" + str3 + "|" + str4;
            o000Oo0.OooO00o("CL HMAC Msg :" + str6);
            String strOooO0OO3 = OooOO0O.OooO0OO(this.OooO0Oo.OooO00o(str6, str5), 0);
            o000Oo0.OooO00o("CL Hash :" + strOooO0OO3);
            return strOooO0OO3.equalsIgnoreCase(strOooO0OO2);
        } catch (Exception e10) {
            o000Oo0.OooO0O0("validateHMAC " + e10.getLocalizedMessage());
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00e5  */
    public String OooO00o(String str, String str2, String str3) {
        double d10;
        double d11;
        double d12;
        double d13;
        int i10;
        int i11;
        byte b10;
        try {
            OooO0O0(str, str2, str3);
            DecimalFormat decimalFormat = new DecimalFormat("0.00", new DecimalFormatSymbols(Locale.US));
            int i12 = 0;
            if (this.OooO00o.equals("ERUPEE")) {
                if (!OooO0OO(str, str2, str3).equals("{\"status\":\"NO_BIND\"}")) {
                    o00O00[] o00o00ArrOooO00o = this.OooO0o0.OooO00o(false);
                    JSONArray jSONArray = new JSONArray();
                    JSONArray jSONArray2 = new JSONArray();
                    JSONArray jSONArray3 = new JSONArray();
                    int length = o00o00ArrOooO00o.length;
                    double d14 = 0.0d;
                    while (i12 < length) {
                        o00O00 o00o00 = o00o00ArrOooO00o[i12];
                        JSONObject jSONObject = new JSONObject();
                        JSONObject jSONObject2 = new JSONObject();
                        o00O00[] o00o00Arr = o00o00ArrOooO00o;
                        jSONObject.put("serialNumber", o00o00.OooOOOo());
                        jSONObject.put("denomination", o00o00.OooOo0o());
                        jSONObject2.put("ruleId", o00o00.OooOo00());
                        jSONObject2.put("tokenType", o00o00.OooOo0O());
                        jSONObject.put(Item.KEY_TAG, jSONObject2);
                        if (o00o00.OooOOO().intValue() == 0) {
                            String strOooOo0O = o00o00.OooOo0O();
                            int iHashCode = strOooOo0O.hashCode();
                            i10 = i12;
                            i11 = length;
                            if (iHashCode != 75943278) {
                                if (iHashCode != 77790320) {
                                    if (iHashCode != 1870065455) {
                                        if (iHashCode == 1871912497 && strOooOo0O.equals("N-RCBDC")) {
                                            b10 = 3;
                                        } else {
                                            b10 = -1;
                                        }
                                    } else if (strOooOo0O.equals("N-PCBDC")) {
                                        b10 = 2;
                                    } else {
                                        b10 = -1;
                                    }
                                } else if (strOooOo0O.equals("RCBDC")) {
                                    b10 = 1;
                                } else {
                                    b10 = -1;
                                }
                            } else if (strOooOo0O.equals("PCBDC")) {
                                b10 = 0;
                            } else {
                                b10 = -1;
                            }
                            if (b10 == 0) {
                                jSONArray2.put(jSONObject);
                            } else if (b10 == 1) {
                                jSONObject.remove(Item.KEY_TAG);
                                jSONArray.put(jSONObject);
                            } else if (b10 == 2 || b10 == 3) {
                                jSONArray3.put(jSONObject);
                            }
                        } else {
                            i10 = i12;
                            i11 = length;
                            if (o00o00.OooOo0O().equals("RCBDC")) {
                                d14 += Double.parseDouble(o00o00.OooOo0o());
                            }
                        }
                        i12 = i10 + 1;
                        o00o00ArrOooO00o = o00o00Arr;
                        length = i11;
                    }
                    oOO00O ooo00oOooO00o = oOO00O.OooO00o(this.OooO0o0);
                    ooo00oOooO00o.OooO00o();
                    ooo00oOooO00o.OooO00o(true);
                    this.OooO0o0.OooO00o(Boolean.FALSE);
                    JSONObject jSONObjectOooO0o0 = this.OooO0o0.OooO0o0();
                    if (jSONObjectOooO0o0.getDouble("debitAmount") > 0.0d || jSONObjectOooO0o0.getDouble("creditAmount") > 0.0d) {
                        d12 = 0.0d + jSONObjectOooO0o0.getDouble("debitAmount");
                        d13 = 0.0d + jSONObjectOooO0o0.getDouble("creditAmount");
                    } else {
                        d12 = 0.0d;
                        d13 = 0.0d;
                    }
                    Object objOooO0OO = this.OooO0Oo.OooO0OO(this.OooO0o0);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("eRupeeWalletAddress", str3);
                    jSONObject3.put("retailTokens", jSONArray);
                    jSONObject3.put("pbtTokens", jSONArray2);
                    jSONObject3.put("offlineNonSpendableBalance", decimalFormat.format(d13));
                    jSONObject3.put("offlineSpendableBalance", decimalFormat.format(Math.max(d14 - d12, 0.0d)));
                    jSONObject3.put("pendingLogsCount", objOooO0OO);
                    return jSONObject3.toString();
                }
                throw new RuntimeException("Device is not Bound");
            }
            if (this.OooO00o.equals("UPI")) {
                JSONObject jSONObject4 = new JSONObject(this.OooO0o0.OooO0Oo("ServerRiskParams"));
                if (this.OooO0Oo.OooO00o(jSONObject4, this.OooO00o, "riskRules", "signature").booleanValue()) {
                    double d15 = Float.parseFloat(this.OooO0Oo.OooO0OO(jSONObject4.getString("riskRules")).optString("BAL", ""));
                    String strOooO0Oo = this.OooO0o0.OooO0Oo("PendingTxn");
                    JSONObject jSONObject5 = new JSONObject();
                    if (strOooO0Oo.isEmpty() || strOooO0Oo.equals(SFMiYa.SMS_CONSENT_LIST_V2)) {
                        d10 = 0.0d;
                    } else {
                        JSONArray jSONArray4 = new JSONArray(strOooO0Oo);
                        d10 = 0.0d;
                        for (int i13 = 0; i13 < jSONArray4.length(); i13++) {
                            if (jSONArray4.getJSONObject(i13).getString("isCredit").equals(SDKConstants.FALSE)) {
                                d10 += Double.parseDouble(jSONArray4.getJSONObject(i13).getString("txnAmount"));
                            }
                        }
                    }
                    oOO00O ooo00oOooO00o2 = oOO00O.OooO00o(this.OooO0o0);
                    ooo00oOooO00o2.OooO00o();
                    ooo00oOooO00o2.OooO00o(true);
                    this.OooO0o0.OooO00o(Boolean.FALSE);
                    JSONObject jSONObjectOooO0o1 = this.OooO0o0.OooO0o0();
                    if (jSONObjectOooO0o1.getDouble("debitAmount") > 0.0d || jSONObjectOooO0o1.getDouble("creditAmount") > 0.0d) {
                        d10 += jSONObjectOooO0o1.getDouble("debitAmount");
                        d11 = jSONObjectOooO0o1.getDouble("creditAmount") + 0.0d;
                    } else {
                        d11 = 0.0d;
                    }
                    JSONObject jSONObjectOooO0OO = this.OooO0Oo.OooO0OO(this.OooO0o0);
                    jSONObject5.put(SFConstants.UPI_LITE_BALANCE, decimalFormat.format(Math.max(d15 - d10, 0.0d)));
                    jSONObject5.put("nonSpendableBalance", decimalFormat.format(d11));
                    jSONObject5.put("pendingLogsCount", jSONObjectOooO0OO);
                    return String.format(Locale.US, jSONObject5.toString(), new Object[0]);
                }
            }
            return "";
        } catch (Exception e10) {
            o000Oo0.OooO00o(e10);
            return "";
        }
    }

    public final void OooO00o() throws JSONException, o000OO0O.OooO00o {
        boolean z10;
        if (this.OooO0o.has("CLD")) {
            JSONObject jSONObject = this.OooO0o.getJSONObject("CLD");
            String str = AKXHYEfN.TabfTx;
            boolean z11 = true;
            if (!jSONObject.has(str) || jSONObject.getJSONArray(str).length() <= 0) {
                z10 = false;
            } else {
                this.OooO0o0.OooO00o("transactionLogs", jSONObject.getJSONArray(str));
                z10 = true;
            }
            if (!jSONObject.has("Exception") || jSONObject.getJSONArray("Exception").length() <= 0) {
                z11 = z10;
            } else {
                this.OooO0o0.OooO00o("exceptionLogs", jSONObject.getJSONArray("Exception"));
            }
            if (z11) {
                if (this.OooO0oO == null) {
                    this.OooO0oO = new o000OO0O(this.OooO0o0, this.OooO0Oo, this.OooO00o);
                }
                this.OooO0oO.OooO0oo();
            }
        }
    }

    public final void OooO00o(JSONObject jSONObject) throws JSONException {
        if (jSONObject.has("removeTokens") && jSONObject.getJSONArray("removeTokens").length() > 0) {
            JSONArray jSONArray = jSONObject.getJSONArray("removeTokens");
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                arrayList.add(jSONArray.getString(i10));
            }
            if (!arrayList.isEmpty()) {
                this.OooO0o0.OooO00o(arrayList);
            }
        }
        if (jSONObject.has("addTokens") && jSONObject.getJSONArray("addTokens").length() > 0) {
            JSONArray jSONArray2 = jSONObject.getJSONArray("addTokens");
            for (int i11 = 0; i11 < jSONArray2.length(); i11++) {
                JSONObject jSONObject2 = jSONArray2.getJSONObject(i11);
                String strOptString = jSONObject2.optString(Item.KEY_TAG, "");
                o00O00 o00o00OooO0o = this.OooO0o0.OooO0o(jSONObject2.getString("id"));
                if (o00o00OooO0o == null) {
                    this.OooO0o0.OooO00o(jSONObject2);
                } else if (o00o00OooO0o.OooOOO0().equals(0)) {
                    this.OooO0o0.OooO0O0(o00o00OooO0o);
                } else if (!o00o00OooO0o.OooOo0O().equals("N-RCBDC") && !o00o00OooO0o.OooOo0O().equals("N-PCBDC")) {
                    if (!o00o00OooO0o.OooOo0().equals(this.OooO0Oo.OooO0O0(strOptString))) {
                        this.OooO0o0.OooO0O0(o00o00OooO0o.OooOOoo());
                        this.OooO0o0.OooO00o(jSONObject2);
                    }
                } else {
                    this.OooO0o0.OooO0O0(o00o00OooO0o.OooOOoo(), o00o00OooO0o.OooOo0O());
                }
            }
        }
        if (jSONObject.has("orgTokens") && this.OooO0Oo.OooO0O0(this.OooO0o0) == 0) {
            OooO00o(jSONObject.getJSONArray("orgTokens"));
        }
    }

    public final void OooO00o(JSONArray jSONArray) throws JSONException {
        HashMap map;
        HashMap map2 = new HashMap();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i10);
            map2.put(jSONObject.getString("id"), jSONObject);
        }
        HashMap map3 = new HashMap();
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray2 = new JSONArray();
        JSONArray jSONArray3 = new JSONArray();
        o00O00[] o00o00ArrOooOO0 = this.OooO0o0.OooOO0();
        int length = o00o00ArrOooOO0.length;
        int i11 = 0;
        while (i11 < length) {
            o00O00 o00o00 = o00o00ArrOooOO0[i11];
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("isAvailable", o00o00.OooOOO0());
            jSONObject2.put("tokenType", o00o00.OooOo0O());
            jSONObject2.put(Item.KEY_TAG, o00o00.OooOo0());
            map3.put(o00o00.OooOOoo(), jSONObject2);
            JSONObject jSONObject3 = (JSONObject) map2.get(o00o00.OooOOoo());
            if (jSONObject3 != null && o00o00.OooOOO0().intValue() == 0) {
                o00o00.OooO00o("UNLOCK");
                arrayList.add(o00o00);
            }
            if (o00o00.OooOOoo() != null && !map2.containsKey(o00o00.OooOOoo())) {
                o00o00.OooO00o("DELETE");
                arrayList.add(o00o00);
            }
            if (jSONObject3 != null) {
                String strOooOo0O = o00o00.OooOo0O();
                map = map2;
                if (Objects.equals(strOooOo0O, "N-RCBDC") || Objects.equals(strOooOo0O, "N-PCBDC")) {
                    if (strOooOo0O.equals("N-PCBDC")) {
                        o00o00.OooO0oO("PCBDC");
                    } else if (strOooOo0O.equals("N-RCBDC")) {
                        o00o00.OooO0oO("RCBDC");
                    }
                    o00o00.OooO00o("UPDATE_TOKEN_TYPE");
                    arrayList.add(o00o00);
                }
                if (!jSONObject2.getString(Item.KEY_TAG).equals(this.OooO0Oo.OooO0O0(jSONObject3.optString(Item.KEY_TAG, "")))) {
                    o00o00.OooO00o("DELETE");
                    arrayList.add(o00o00);
                    jSONArray2.put(jSONObject2);
                }
            } else {
                map = map2;
            }
            i11++;
            map2 = map;
        }
        this.OooO0OO.OooO0OO(arrayList);
        for (Map.Entry entry : map2.entrySet()) {
            if (((JSONObject) map3.get(entry.getKey())) == null) {
                jSONArray3.put(entry.getValue());
            }
        }
        if (jSONArray2.length() > 0) {
            for (int i12 = 0; i12 < jSONArray2.length(); i12++) {
                jSONArray3.put(jSONArray2.get(i12));
            }
        }
        if (jSONArray3.length() > 0) {
            this.OooO0o0.OooO00o(jSONArray3);
        }
    }

    public String OooO00o(String str, String str2, String str3, String str4, String str5) {
        int iOooO00o;
        String string = "{}";
        try {
            String strOooO0O0 = OooO0O0(str, str2, str3);
            if (this.OooO0oO == null) {
                this.OooO0oO = new o000OO0O(this.OooO0o0, this.OooO0Oo, this.OooO00o);
            }
            JSONObject jSONObjectOooO00o = this.OooO0oO.OooO00o(strOooO0O0, str4, new JSONObject(str5));
            iOooO00o = jSONObjectOooO00o.getInt("status");
            string = jSONObjectOooO00o.getJSONObject("responseData").toString();
        } catch (o000OO0O.OooO00o e10) {
            String message = e10.getMessage();
            Objects.requireNonNull(message);
            iOooO00o = o00000OO.OooO00o(message);
        } catch (Exception unused) {
            iOooO00o = o00000OO.OooO00o("Exception");
        }
        return "{\"status\":\"" + iOooO00o + "\",\"flowType\":\"" + str4 + "\",\"responseData\":" + string + "}";
    }

    public static /* synthetic */ Thread OooO00o(Runnable runnable) {
        Thread thread = new Thread(runnable);
        thread.setPriority(10);
        return thread;
    }
}
