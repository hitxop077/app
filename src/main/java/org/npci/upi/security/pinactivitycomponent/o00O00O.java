package org.npci.upi.security.pinactivitycomponent;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.navigation.internal.BX.meAnPBps;
import com.aa.util.encryption.AESHelper;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import kotlin.concurrent.internal.IXFl.pdEt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.modal.sfcommon.Item;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class o00O00O {
    public static o00O00O OooOO0O;
    public static String OooOO0o;
    public o0OOO0o OooO00o;
    public final Context OooO0OO;
    public SecretKey OooO0Oo;
    public SharedPreferences OooO0o;
    public final oo0o0Oo OooO0o0;
    public final String OooO0oO;
    public final String OooO0oo;
    public final String OooO0O0 = AESHelper.AES_GCM_ALGORITHM;
    public JSONObject OooO = null;
    public JSONObject OooOO0 = new JSONObject();

    public o00O00O(String str, Context context, String str2, String str3) throws NoSuchAlgorithmException, SignatureException, IOException, KeyStoreException, CertificateException {
        OooOO0o = str;
        this.OooO0OO = context;
        this.OooO00o = new o0OOO0o(context);
        this.OooO0oO = str2;
        this.OooO0oo = str3;
        this.OooO0o0 = oo0o0Oo.OooO00o(context, str2);
        this.OooO0o = context.getSharedPreferences("NPCICLVAULT", 0);
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            this.OooO0Oo = (SecretKey) keyStore.getKey(str + "-NPCI-Vault", null);
            Cipher.getInstance(AESHelper.AES_GCM_ALGORITHM).init(1, this.OooO0Oo);
        } catch (InvalidKeyException unused) {
            OooO0oo();
        }
    }

    public static o00O00O OooO00o(String str, Context context, String str2, String str3) {
        if (OooOO0O == null || !str.equals(OooOO0o)) {
            OooOO0O = new o00O00O(str, context, str2, str3);
        }
        return OooOO0O;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0078 A[Catch: all -> 0x001e, TryCatch #2 {, blocks: (B:4:0x0002, B:6:0x000a, B:11:0x0028, B:13:0x0032, B:15:0x0045, B:18:0x005d, B:20:0x0078, B:22:0x007b, B:23:0x008e, B:17:0x0055, B:10:0x0021), top: B:32:0x0002, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x007b A[Catch: all -> 0x001e, LOOP:0: B:21:0x0079->B:22:0x007b, LOOP_END, TryCatch #2 {, blocks: (B:4:0x0002, B:6:0x000a, B:11:0x0028, B:13:0x0032, B:15:0x0045, B:18:0x005d, B:20:0x0078, B:22:0x007b, B:23:0x008e, B:17:0x0055, B:10:0x0021), top: B:32:0x0002, inners: #0, #1 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:20:0x0078, please report this as an issue */
    public synchronized void OooO() {
        JSONObject jSONObject;
        o00O00[] o00o00ArrOooO00o = new o00O00[0];
        ArrayList arrayList = new ArrayList();
        String strOooO0OO = null;
        try {
            jSONObject = new JSONObject(OooO0OO("ClientRiskRules", "{\"ATC\":\"0\",\"OSN\":\"0\",\"PISC\":\"0\",\"PC1V\":\"0\",\"PC2V\":\"0\",\"PC3V\":\"0\",\"PC4V\":\"0\"}"));
            strOooO0OO = OooO0OO("DeviceCertificateOffline", null);
        } catch (JSONException unused) {
            jSONObject = new JSONObject("{\"ATC\":\"0\",\"OSN\":\"0\",\"PISC\":\"0\",\"PC1V\":\"0\",\"PC2V\":\"0\",\"PC3V\":\"0\",\"PC4V\":\"0\"}");
        }
        if (this.OooO0oO.equals("ERUPEE")) {
            try {
                o00o00ArrOooO00o = this.OooO0o0.OooO00o(new o00O00(this.OooO0oo, this.OooO0OO));
                for (o00O00 o00o00 : o00o00ArrOooO00o) {
                    o00o00.OooO0OO(OooO00o(o00o00.OooOOo()));
                }
            } catch (Exception unused2) {
                o00o00ArrOooO00o = new o00O00[0];
                OooO0Oo();
                OooO0OO();
            }
            OooO0oo();
            OooO00o("ClientRiskRules", jSONObject.toString());
            OooO00o("DeviceCertificateOffline", strOooO0OO);
            if (this.OooO0oO.equals("ERUPEE")) {
                for (o00O00 o00o01 : o00o00ArrOooO00o) {
                    o00o01.OooO0OO(OooO0OO(o00o01.OooOOo()));
                    arrayList.add(o00o01);
                }
                this.OooO0o0.OooO00o("UPDATE", arrayList);
            }
        } else {
            OooO0oo();
            OooO00o("ClientRiskRules", jSONObject.toString());
            OooO00o("DeviceCertificateOffline", strOooO0OO);
            if (this.OooO0oO.equals("ERUPEE")) {
                while (i < r3) {
                    o00o01.OooO0OO(OooO0OO(o00o01.OooOOo()));
                    arrayList.add(o00o01);
                }
                this.OooO0o0.OooO00o("UPDATE", arrayList);
            }
        }
        throw th;
    }

    public synchronized void OooO0O0(ArrayList arrayList) {
        this.OooO0o0.OooO0O0(arrayList);
    }

    public String OooO0OO(String str, String str2) {
        String strOooO0Oo = OooO0Oo(str);
        return strOooO0Oo.isEmpty() ? str2 : strOooO0Oo;
    }

    public String OooO0Oo(String str) {
        if (!Objects.equals(this.OooO, null)) {
            return this.OooO.optString(str, "");
        }
        try {
            String string = this.OooO0o.getString(OooOO0o, null);
            String string2 = this.OooO0o.getString(OooOO0o + "IV", null);
            String string3 = this.OooO0o.getString(OooOO0o + "-SIGNATURE", null);
            if (string != null && string2 != null && string3 != null) {
                if (this.OooO00o.OooO00o(OooOO0o, string, string2, string3, this.OooO0OO)) {
                    JSONObject jSONObject = new JSONObject(this.OooO00o.OooO00o(AESHelper.AES_GCM_ALGORITHM, string, this.OooO0Oo, string2));
                    this.OooO = jSONObject;
                    return jSONObject.optString(str, "");
                }
                OooO0oo();
            }
        } catch (Exception e10) {
            o000Oo0.OooO0O0("Vault getFromVault" + e10);
        }
        return "";
    }

    public synchronized o00O00 OooO0o(String str) {
        return this.OooO0o0.OooO0O0(new o00O00(this.OooO0oo, this.OooO0OO), str);
    }

    public int OooO0o0(String str) {
        try {
            OooO00o();
            return new JSONObject(OooO0Oo("OfflineLogs")).getJSONArray(str).length();
        } catch (Exception unused) {
            return 0;
        }
    }

    public synchronized o00O00[] OooO0oO() {
        return this.OooO0o0.OooO0O0(new o00O00(this.OooO0oo, this.OooO0OO));
    }

    public void OooO0oo() throws SignatureException {
        SecretKey secretKeyOooO0oo = this.OooO00o.OooO0oo(OooOO0o + "-NPCI-Vault");
        this.OooO0Oo = secretKeyOooO0oo;
        String[] strArrSplit = this.OooO00o.OooO00o(AESHelper.AES_GCM_ALGORITHM, "{}", secretKeyOooO0oo).split("\\|");
        String str = strArrSplit[0];
        String str2 = strArrSplit[1];
        try {
            String strOooO00o = this.OooO00o.OooO00o(OooOO0o, str, str2, Boolean.TRUE, this.OooO0OO);
            this.OooO = new JSONObject();
            this.OooO0o.edit().putString(OooOO0o, str).apply();
            this.OooO0o.edit().putString(OooOO0o + "IV", str2).apply();
            this.OooO0o.edit().putString(OooOO0o + "-SIGNATURE", strOooO00o).apply();
        } catch (Exception unused) {
            throw new SignatureException("Not Able to generate signature");
        }
    }

    public synchronized o00O00[] OooOO0() {
        return this.OooO0o0.OooO00o(new o00O00(this.OooO0oo, this.OooO0OO));
    }

    public synchronized void OooO0O0(o00O00 o00o00) {
        this.OooO0o0.OooO0Oo(o00o00);
    }

    public JSONObject OooO0o() throws o000OO0O.OooO00o {
        try {
            return new JSONObject(OooO0OO("vaultStateData", "{}"));
        } catch (JSONException unused) {
            throw new o000OO0O.OooO00o("Exception during json operation");
        }
    }

    public JSONObject OooO0oO(String str) throws o000OO0O.OooO00o {
        OooO00o();
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject(OooO0OO("vaultStateData", "{}"));
            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("currentLogs");
            if (jSONObjectOptJSONObject != null || jSONObjectOptJSONObject.length() != 0) {
                JSONObject jSONObject3 = new JSONObject(OooO0Oo("OfflineLogs"));
                jSONObject3.getJSONArray(str).put(jSONObjectOptJSONObject);
                jSONObject.put("OfflineLogs", String.valueOf(jSONObject3));
            }
            jSONObject2.put("currentLogs", new JSONObject());
            jSONObject.put("vaultStateData", String.valueOf(jSONObject2));
            return jSONObject;
        } catch (JSONException unused) {
            throw new o000OO0O.OooO00o("Exception during json operation");
        }
    }

    public synchronized void OooO0O0(String str) {
        this.OooO0o0.OooO00o(new o00O00(this.OooO0oo, this.OooO0OO), str);
    }

    public String OooO0OO(String str) {
        return this.OooO00o.OooO00o(AESHelper.AES_GCM_ALGORITHM, str, this.OooO0Oo);
    }

    public JSONObject OooO0o0() {
        String str;
        int i10;
        String str2 = "PID";
        JSONObject jSONObject = new JSONObject();
        try {
            OooO00o();
            JSONObject jSONObject2 = new JSONObject(OooO0Oo("OfflineLogs"));
            String[] strArr = {"transactionLogs", "exceptionLogs"};
            double d10 = 0.0d;
            double d11 = 0.0d;
            int i11 = 0;
            int i12 = 0;
            int i13 = 0;
            while (i13 < 2) {
                JSONArray jSONArray = jSONObject2.getJSONArray(strArr[i13]);
                JSONObject jSONObject3 = jSONObject2;
                int i14 = i11;
                int i15 = 0;
                while (i15 < jSONArray.length()) {
                    JSONObject jSONObject4 = jSONArray.getJSONObject(i15);
                    if (jSONObject4.has("LOCAD") && jSONObject4.has("TXND")) {
                        i10 = i15;
                        JSONObject jSONObject5 = jSONObject4.getJSONObject("LOCAD");
                        JSONObject jSONObject6 = jSONObject4.getJSONObject("TXND");
                        if (jSONObject5.has(str2) && jSONObject6.has("payerId") && jSONObject6.has("payeeId") && jSONObject6.has("amount")) {
                            String string = jSONObject5.getString(str2);
                            str = str2;
                            String string2 = jSONObject6.getString("payerId");
                            double d12 = jSONObject6.getDouble("amount");
                            if (string.equals(string2)) {
                                i12++;
                                d10 += d12;
                            } else if (string.equals(jSONObject6.getString("payeeId"))) {
                                i14++;
                                d11 += d12;
                            }
                        } else {
                            str = str2;
                        }
                    } else {
                        str = str2;
                        i10 = i15;
                    }
                    i15 = i10 + 1;
                    str2 = str;
                }
                i13++;
                jSONObject2 = jSONObject3;
                i11 = i14;
            }
            jSONObject.put("debitCount", i12);
            jSONObject.put("debitAmount", d10);
            jSONObject.put("creditCount", i11);
            jSONObject.put("creditAmount", d11);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public synchronized void OooO00o(String str, String str2, Boolean bool) {
        String strOooO00o;
        try {
            String string = this.OooO0o.getString(OooOO0o, null);
            String string2 = this.OooO0o.getString(OooOO0o + "IV", null);
            String string3 = this.OooO0o.getString(OooOO0o + "-SIGNATURE", null);
            if (string != null && string2 != null && string3 != null) {
                if (this.OooO00o.OooO00o(OooOO0o, string, string2, string3, this.OooO0OO)) {
                    o000Oo0.OooO0O0("setInVault - Vault Signature Valid");
                    strOooO00o = this.OooO00o.OooO00o(AESHelper.AES_GCM_ALGORITHM, string, this.OooO0Oo, string2);
                } else {
                    o000Oo0.OooO0O0("setInVault - Vault Signature Not Valid");
                    OooO0oo();
                    throw new SignatureException("Vault Signature not valid");
                }
            } else {
                strOooO00o = "{}";
            }
            try {
                this.OooO = new JSONObject(strOooO00o);
            } catch (JSONException unused) {
                this.OooO = new JSONObject();
            }
            this.OooO.put(str, str2);
            String[] strArrSplit = this.OooO00o.OooO00o(AESHelper.AES_GCM_ALGORITHM, this.OooO.toString(), this.OooO0Oo).split("\\|");
            String str3 = strArrSplit[0];
            String str4 = strArrSplit[1];
            try {
                String strOooO00o2 = this.OooO00o.OooO00o(OooOO0o, str3, str4, bool, this.OooO0OO);
                this.OooO0o.edit().putString(OooOO0o, str3).commit();
                this.OooO0o.edit().putString(OooOO0o + "IV", str4).commit();
                this.OooO0o.edit().putString(OooOO0o + "-SIGNATURE", strOooO00o2).commit();
            } catch (Exception unused2) {
                throw new SignatureException("Not Able to generate signature");
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void OooO0O0(String str, String str2) {
        try {
            if (str2.equals("N-PCBDC")) {
                str2 = "PCBDC";
            } else if (str2.equals("N-RCBDC")) {
                str2 = "RCBDC";
            }
            this.OooO0o0.OooO00o(new o00O00(this.OooO0oo, this.OooO0OO), str, str2);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void OooO0OO() {
        this.OooO0o0.OooO00o(this.OooO0oo);
    }

    public boolean OooO0OO(JSONObject jSONObject) throws o000OO0O.OooO00o {
        OooO0O0();
        try {
            JSONObject jSONObject2 = new JSONObject(OooO0Oo("vaultStateData"));
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject2.put(next, jSONObject.get(next));
            }
            OooO00o("vaultStateData", String.valueOf(jSONObject2));
            return true;
        } catch (JSONException unused) {
            throw new o000OO0O.OooO00o("Exception during json operation");
        }
    }

    public final JSONArray OooO0O0(JSONArray jSONArray) throws JSONException {
        JSONArray jSONArray2 = new JSONArray();
        HashMap map = new HashMap();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            StringBuilder sb2 = new StringBuilder();
            JSONObject jSONObject = jSONArray.getJSONObject(i10);
            sb2.append(jSONObject.getDouble("den"));
            String str = pdEt.bIcMs;
            if (jSONObject.has(str) && jSONObject.getJSONObject(str).has("tokenType")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(str);
                sb2.append(jSONObject2.getString("tokenType"));
                if (jSONObject2.has("ruleId")) {
                    sb2.append(jSONObject2.getString("ruleId"));
                }
            }
            if (map.containsKey(sb2.toString())) {
                JSONObject jSONObject3 = (JSONObject) map.get(sb2.toString());
                Objects.requireNonNull(jSONObject3);
                jSONObject3.put("qty", jSONObject3.getInt("qty") + jSONObject.getInt("qty"));
                map.put(sb2.toString(), jSONObject3);
            } else {
                map.put(sb2.toString(), jSONObject);
            }
        }
        Iterator it2 = map.values().iterator();
        while (it2.hasNext()) {
            jSONArray2.put((JSONObject) it2.next());
        }
        return jSONArray2;
    }

    public synchronized void OooO0Oo() {
        this.OooO0o0.OooO0O0(this.OooO0oo);
    }

    public boolean OooO0Oo(JSONObject jSONObject) throws o000OO0O.OooO00o {
        OooO0O0();
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                OooO00o(next, jSONObject.getString(next));
            }
            return true;
        } catch (JSONException unused) {
            throw new o000OO0O.OooO00o("Exception during json operation");
        }
    }

    public synchronized void OooO00o(JSONObject jSONObject, Boolean bool) {
        String strOooO00o;
        try {
            String string = this.OooO0o.getString(OooOO0o, null);
            String string2 = this.OooO0o.getString(OooOO0o + "IV", null);
            String string3 = this.OooO0o.getString(OooOO0o + "-SIGNATURE", null);
            if (string != null && string2 != null && string3 != null) {
                try {
                    if (this.OooO00o.OooO00o(OooOO0o, string, string2, string3, this.OooO0OO)) {
                        o000Oo0.OooO0O0("setInVaultMultiple - Vault Signature Valid");
                        strOooO00o = this.OooO00o.OooO00o(AESHelper.AES_GCM_ALGORITHM, string, this.OooO0Oo, string2);
                    } else {
                        o000Oo0.OooO0O0("setInVaultMultiple - Vault Signature Not Valid");
                        OooO0oo();
                        throw new SignatureException("Vault Signature not valid");
                    }
                } catch (Exception unused) {
                    this.OooO0Oo = this.OooO00o.OooO0oo(OooOO0o + "-NPCI-Vault");
                    strOooO00o = "{}";
                }
            } else {
                strOooO00o = "{}";
            }
            try {
                this.OooO = new JSONObject(strOooO00o);
            } catch (JSONException unused2) {
                this.OooO = new JSONObject();
            }
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                this.OooO.put(next, jSONObject.get(next));
            }
            String[] strArrSplit = this.OooO00o.OooO00o(AESHelper.AES_GCM_ALGORITHM, this.OooO.toString(), this.OooO0Oo).split("\\|");
            String str = strArrSplit[0];
            String str2 = strArrSplit[1];
            try {
                String strOooO00o2 = this.OooO00o.OooO00o(OooOO0o, str, str2, bool, this.OooO0OO);
                this.OooO0o.edit().putString(OooOO0o, str).commit();
                this.OooO0o.edit().putString(OooOO0o + "IV", str2).commit();
                this.OooO0o.edit().putString(OooOO0o + "-SIGNATURE", strOooO00o2).commit();
            } catch (Exception unused3) {
                throw new SignatureException("Not Able to generate signature");
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void OooO0O0() throws o000OO0O.OooO00o {
        try {
            String strOooO0Oo = OooO0Oo("vaultStateData");
            JSONObject jSONObject = new JSONObject();
            if ("".equals(strOooO0Oo)) {
                jSONObject.put("currentLogs", new JSONObject());
                OooO00o("vaultStateData", String.valueOf(jSONObject));
                return;
            }
            try {
                JSONObject jSONObject2 = new JSONObject(strOooO0Oo);
                try {
                    if (jSONObject2.has("currentLogs")) {
                    } else {
                        throw new Exception();
                    }
                } catch (Exception unused) {
                    jSONObject = jSONObject2;
                    jSONObject.put("currentLogs", new JSONObject());
                    OooO00o("vaultStateData", String.valueOf(jSONObject));
                }
            } catch (Exception unused2) {
            }
        } catch (JSONException unused3) {
            throw new o000OO0O.OooO00o("Exception during json operation");
        }
    }

    public boolean OooO0O0(JSONObject jSONObject) throws o000OO0O.OooO00o {
        OooO0O0();
        try {
            JSONObject jSONObject2 = new JSONObject(OooO0Oo("vaultStateData"));
            JSONObject jSONObject3 = jSONObject2.getJSONObject("currentLogs");
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject3.put(next, jSONObject.get(next));
            }
            OooO00o("vaultStateData", String.valueOf(jSONObject2));
            return true;
        } catch (JSONException unused) {
            throw new o000OO0O.OooO00o("Exception during json operation");
        }
    }

    public synchronized void OooO00o(String str, String str2) {
        this.OooO.put(str, str2);
        this.OooOO0.put(str, str2);
    }

    public synchronized void OooO00o(Boolean bool) {
        try {
            if (this.OooOO0.length() > 0) {
                OooO00o(this.OooOO0, bool);
                this.OooOO0 = new JSONObject();
                return;
            }
            return;
        } catch (SignatureException unused) {
            throw new OooOo00("INVALID_STATE");
        }
        throw th;
    }

    public String OooO00o(String str) {
        String[] strArrSplit = str.split("\\|");
        return this.OooO00o.OooO00o(AESHelper.AES_GCM_ALGORITHM, strArrSplit[0], this.OooO0Oo, strArrSplit[1]);
    }

    public synchronized void OooO00o(JSONObject jSONObject) {
        try {
            try {
                DecimalFormat decimalFormat = new DecimalFormat("0.00");
                String string = jSONObject.getString("id");
                String str = decimalFormat.format(Double.parseDouble(jSONObject.getString("value")));
                String string2 = jSONObject.getString("serialNo");
                String strOptString = jSONObject.optString(Item.KEY_TAG, "");
                JSONObject jSONObject2 = new JSONObject();
                if (jSONObject.has(Item.KEY_TAG)) {
                    jSONObject2 = this.OooO00o.OooO0OO(strOptString);
                }
                String strOptString2 = jSONObject2.optString("tokenType", "RCBDC");
                String strOptString3 = jSONObject2.optString("ruleId", SFMiYa.SMS_CONSENT_LIST_V2);
                String strOptString4 = jSONObject2.optString("isOfflineSpendable", SDKConstants.FALSE);
                o00O00 o00o00 = new o00O00(this.OooO0oo, this.OooO0OO);
                o00o00.OooO0Oo(string);
                o00o00.OooO0oo(str);
                o00o00.OooO0O0(string2);
                o00o00.OooO0oO(strOptString2);
                o00o00.OooO0o0(strOptString3);
                o00o00.OooO00o((Integer) 1);
                if ("true".equals(strOptString4)) {
                    o00o00.OooO0O0((Integer) 1);
                } else {
                    o00o00.OooO0O0((Integer) 0);
                }
                o00o00.OooO0o(this.OooO00o.OooO0O0(strOptString));
                o00o00.OooO0OO(OooO0OO(jSONObject.toString()));
                this.OooO0o0.OooO0OO(o00o00);
            } catch (JSONException unused) {
                o000Oo0.OooO0O0("Error insert tokens : Tokens can't be inserted in metadata table");
            } catch (Exception e10) {
                e10.getMessage();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void OooO00o(JSONArray jSONArray) {
        try {
            try {
                ArrayList arrayList = new ArrayList();
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i10);
                    DecimalFormat decimalFormat = new DecimalFormat("0.00");
                    String string = jSONObject.getString("id");
                    String str = decimalFormat.format(Double.parseDouble(jSONObject.getString("value")));
                    String string2 = jSONObject.getString("serialNo");
                    String strOptString = jSONObject.optString(Item.KEY_TAG, "");
                    JSONObject jSONObject2 = new JSONObject();
                    if (jSONObject.has(Item.KEY_TAG)) {
                        jSONObject2 = this.OooO00o.OooO0OO(strOptString);
                    }
                    String strOptString2 = jSONObject2.optString("tokenType", "RCBDC");
                    String strOptString3 = jSONObject2.optString("ruleId", SFMiYa.SMS_CONSENT_LIST_V2);
                    String strOptString4 = jSONObject2.optString("isOfflineSpendable", SDKConstants.FALSE);
                    o00O00 o00o00 = new o00O00(this.OooO0oo, this.OooO0OO);
                    o00o00.OooO0Oo(string);
                    o00o00.OooO0oo(str);
                    o00o00.OooO0O0(string2);
                    o00o00.OooO0oO(strOptString2);
                    o00o00.OooO0o0(strOptString3);
                    o00o00.OooO00o((Integer) 1);
                    if ("true".equals(strOptString4)) {
                        o00o00.OooO0O0((Integer) 1);
                    } else {
                        o00o00.OooO0O0((Integer) 0);
                    }
                    o00o00.OooO0o(this.OooO00o.OooO0O0(strOptString));
                    o00o00.OooO0OO(OooO0OO(jSONObject.toString()));
                    arrayList.add(o00o00);
                }
                this.OooO0o0.OooO00o(arrayList);
            } catch (JSONException unused) {
                o000Oo0.OooO0O0("Error insert tokens :Tokens can't be inserted in metadata table");
            } catch (Exception e10) {
                e10.getMessage();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void OooO00o(String str, ArrayList arrayList) {
        this.OooO0o0.OooO00o(str, arrayList);
    }

    public synchronized void OooO00o(ArrayList arrayList) {
        this.OooO0o0.OooO00o(new o00O00(this.OooO0oo, this.OooO0OO), arrayList);
    }

    public synchronized o00O00[] OooO00o(boolean z10) {
        return this.OooO0o0.OooO00o(new o00O00(this.OooO0oo, this.OooO0OO), z10);
    }

    public synchronized ArrayList OooO00o(JSONArray jSONArray, boolean z10, boolean z11) {
        o00O00[] o00o00ArrOooO00o;
        try {
            JSONArray jSONArrayOooO0O0 = OooO0O0(jSONArray);
            ArrayList arrayList = new ArrayList();
            int i10 = 0;
            for (int i11 = 0; i11 < jSONArrayOooO0O0.length(); i11++) {
                JSONObject jSONObject = jSONArrayOooO0O0.getJSONObject(i11);
                JSONObject jSONObject2 = new JSONObject();
                if (jSONObject.has(Item.KEY_TAG)) {
                    jSONObject2 = jSONObject.getJSONObject(Item.KEY_TAG);
                }
                int i12 = jSONObject.getInt("qty");
                i10 += i12;
                double d10 = jSONObject.getDouble("den");
                if (jSONObject2.optString(meAnPBps.MgZboRD, "RCBDC").equals("PCBDC")) {
                    o00o00ArrOooO00o = this.OooO0o0.OooO00o(i12, d10, jSONObject2.getJSONArray("ruleId").optString(0, SFMiYa.SMS_CONSENT_LIST_V2), new o00O00(this.OooO0oo, this.OooO0OO), z10);
                } else {
                    o00o00ArrOooO00o = this.OooO0o0.OooO00o(i12, d10, new o00O00(this.OooO0oo, this.OooO0OO), z10);
                }
                for (o00O00 o00o00 : o00o00ArrOooO00o) {
                    o00o00.OooO0OO(OooO00o(o00o00.OooOOo()));
                    OooO00o(o00o00);
                    arrayList.add(o00o00);
                }
            }
            if (i10 != arrayList.size()) {
                if (z11) {
                    OooO00o("UNLOCK", arrayList);
                }
                throw new OooOo00("INVALID_REQUEST");
            }
            if (!z11) {
                return arrayList;
            }
            OooO0O0(arrayList);
            return arrayList;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void OooO00o(o00O00 o00o00) throws OooOo00, InvalidKeyException, ParseException {
        JSONObject jSONObject = new JSONObject(o00o00.OooOOo());
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject.has(Item.KEY_TAG)) {
            jSONObject2 = this.OooO00o.OooO0OO(jSONObject.getString(Item.KEY_TAG));
        }
        boolean zEquals = o00o00.OooOOoo().equals(jSONObject.getString("id"));
        boolean z10 = Double.parseDouble(o00o00.OooOo0o()) == Double.parseDouble(jSONObject.getString("value"));
        boolean zEquals2 = o00o00.OooOo0O().equals(jSONObject2.optString("tokenType", "RCBDC"));
        boolean zEquals3 = o00o00.OooOo00().equals(jSONObject2.optString("ruleId", SFMiYa.SMS_CONSENT_LIST_V2));
        if (zEquals && z10 && zEquals2 && zEquals3) {
            if (jSONObject2.optString("tokenType", "RCBDC").equals("PCBDC")) {
                String strOptString = jSONObject2.optString("expirationTimestamp", "");
                if (strOptString.isEmpty()) {
                    return;
                }
                Date date = new SimpleDateFormat(CJRConstants.BANK_TIME_FORMAT_GENERIC).parse(strOptString.replace("T", " ").replace("Z", ""));
                Date date2 = new Date();
                Objects.requireNonNull(date);
                if (date.before(date2)) {
                    throw new OooOo00("SYNC_REQUIRED");
                }
                return;
            }
            return;
        }
        throw new InvalidKeyException("Selected Token is not Valid");
    }

    public final void OooO00o() throws o000OO0O.OooO00o {
        JSONObject jSONObject;
        boolean z10;
        try {
            try {
                String strOooO0Oo = OooO0Oo("OfflineLogs");
                JSONObject jSONObject2 = new JSONObject();
                if ("".equals(strOooO0Oo)) {
                    jSONObject2.put("exceptionLogs", new JSONArray());
                    jSONObject2.put("transactionLogs", new JSONArray());
                    OooO00o("OfflineLogs", String.valueOf(jSONObject2), Boolean.FALSE);
                    return;
                }
                boolean z11 = true;
                try {
                    jSONObject = new JSONObject(strOooO0Oo);
                    try {
                        if (jSONObject.has("transactionLogs")) {
                            z10 = false;
                        } else {
                            jSONObject.put("transactionLogs", new JSONArray());
                            z10 = true;
                        }
                        if (jSONObject.has("exceptionLogs")) {
                            z11 = z10;
                        } else {
                            jSONObject.put("exceptionLogs", new JSONArray());
                        }
                    } catch (Exception unused) {
                        jSONObject2 = jSONObject;
                        jSONObject2.put("exceptionLogs", new JSONArray());
                        jSONObject2.put("transactionLogs", new JSONArray());
                        jSONObject = jSONObject2;
                    }
                } catch (Exception unused2) {
                }
                if (z11) {
                    OooO00o("OfflineLogs", String.valueOf(jSONObject), Boolean.FALSE);
                }
            } catch (SignatureException unused3) {
                throw new o000OO0O.OooO00o("Invalid State");
            } catch (JSONException unused4) {
                throw new o000OO0O.OooO00o("Exception during json operation");
            }
        } catch (UnsupportedEncodingException | InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException unused5) {
            throw new o000OO0O.OooO00o("Key Encryption failure");
        }
    }

    public JSONObject OooO00o(int i10) throws OooOo00 {
        try {
            OooO00o();
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArrayOooO00o = OooO00o("transactionLogs", i10);
            JSONArray jSONArrayOooO00o2 = OooO00o("exceptionLogs", i10);
            if (jSONArrayOooO00o.length() + jSONArrayOooO00o2.length() != 0) {
                jSONObject.put("transactionLogs", jSONArrayOooO00o);
                jSONObject.put("exceptionLogs", jSONArrayOooO00o2);
                return jSONObject;
            }
            throw new OooOo00("No logs are present");
        } catch (JSONException | o000OO0O.OooO00o unused) {
            throw new OooOo00("TECHNICAL_ERROR");
        }
    }

    public final JSONArray OooO00o(String str, int i10) {
        JSONArray jSONArray = new JSONArray();
        try {
            String strOooO0Oo = OooO0Oo("OfflineLogs");
            if (!"".equals(strOooO0Oo)) {
                JSONArray jSONArray2 = new JSONObject(strOooO0Oo).getJSONArray(str);
                int length = jSONArray2.length();
                if (i10 == 0) {
                    i10 = length;
                }
                for (int i11 = 0; i11 < length && i11 < i10; i11++) {
                    jSONArray.put(jSONArray2.get(i11));
                }
            }
        } catch (JSONException unused) {
        }
        return jSONArray;
    }

    public void OooO00o(String str, JSONArray jSONArray) throws o000OO0O.OooO00o, JSONException {
        OooO00o();
        JSONObject jSONObject = new JSONObject(OooO0Oo("OfflineLogs"));
        JSONArray jSONArray2 = jSONObject.getJSONArray(str);
        int length = jSONArray2.length();
        HashSet hashSet = new HashSet();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            hashSet.add(Integer.valueOf(jSONArray.getInt(i10)));
        }
        JSONArray jSONArray3 = new JSONArray();
        for (int i11 = 0; i11 < length; i11++) {
            JSONObject jSONObject2 = jSONArray2.getJSONObject(i11);
            if (jSONObject2.has("LOCAD") && !hashSet.contains(Integer.valueOf(Integer.parseInt(jSONObject2.getString("PSN"))))) {
                jSONArray3.put(jSONObject2);
            }
        }
        jSONObject.put(str, jSONArray3);
        OooO00o("OfflineLogs", String.valueOf(jSONObject));
    }
}
