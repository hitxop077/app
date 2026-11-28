package org.npci.upi.security.pinactivitycomponent;

import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class o0OoOo0 {
    public static List OooO0o0;
    public final o0000OO0 OooO0O0;
    public final String OooO0OO;
    public String OooO0Oo = "";
    public final o0ooOOo OooO00o = new o0ooOOo();

    public o0OoOo0(String str, String str2) throws o00O0O {
        try {
            this.OooO0OO = str2;
            o0000OO0 o0000oo0 = new o0000OO0(str);
            this.OooO0O0 = o0000oo0;
            OooO0o0 = o0000oo0.OooO0O0();
            if (OooO00o().booleanValue()) {
            } else {
                throw new o00O0O(o00Oo0.KEYS_NOT_VALID);
            }
        } catch (o00O0O e10) {
            o000Oo0.OooO00o(e10);
            throw e10;
        } catch (Exception e11) {
            o000Oo0.OooO00o(e11);
            throw new o00O0O(o00Oo0.UNKNOWN_ERROR);
        }
    }

    public Boolean OooO00o() {
        StringBuilder sb2 = new StringBuilder();
        String strOooO00o = this.OooO0O0.OooO00o();
        Iterator it2 = OooO0o0.iterator();
        while (it2.hasNext()) {
            sb2.append(((o0000O0O) it2.next()).OooO0O0());
        }
        try {
            return this.OooO00o.OooO00o(sb2.toString(), strOooO00o, o00Ooo.OooO0O0(new String(OooOO0O.OooO00o(this.OooO0OO.equals("ERUPEE") ? "c2lnbmVyLWVydXBlZS5jcnQ=" : "c2lnbmVyLXVwaS5jcnQ=", 2))).getPublicKey());
        } catch (Exception unused) {
            return Boolean.FALSE;
        }
    }

    public final String OooO0O0(String str, String str2, String str3, String str4) throws o00O0O {
        StringBuilder sb2 = new StringBuilder(500);
        try {
            byte[] bArrOooO0O0 = this.OooO00o.OooO0O0();
            String strOooO0OO = OooOO0O.OooO0OO(bArrOooO0O0, 2);
            o0ooOOo o0ooooo = this.OooO00o;
            String strOooO0OO2 = OooOO0O.OooO0OO(o0ooooo.OooO0O0(o0ooooo.OooO00o(str3, strOooO0OO), this.OooO00o.OooO00o(str4), bArrOooO0O0), 2);
            sb2.append(str2);
            sb2.append("|");
            sb2.append(str);
            sb2.append("|");
            sb2.append(strOooO0OO2);
            sb2.append("|");
            sb2.append(strOooO0OO);
            return sb2.toString();
        } catch (Exception e10) {
            o000Oo0.OooO00o(e10);
            throw new o00O0O(o00Oo0.UNKNOWN_ERROR);
        }
    }

    public o000O00 OooO00o(String str, String str2, String str3, String str4, String str5, Boolean bool) {
        String strOooO0OO;
        if (str != null && str.isEmpty()) {
            throw new o00O0O(o00Oo0.KEY_CODE_EMPTY);
        }
        ArrayList arrayList = new ArrayList();
        for (o0000O0O o0000o0o : OooO0o0) {
            if (o0000o0o.OooO00o().equals(str)) {
                arrayList.add(o0000o0o);
            }
        }
        if (!arrayList.isEmpty()) {
            o0000O0O o0000o0o2 = (o0000O0O) arrayList.get(new SecureRandom().nextInt(arrayList.size()));
            this.OooO0Oo = o0000o0o2.OooO0O0();
            String strOooO0O0 = OooO0O0(str2, str3, str4, str5);
            if (bool.booleanValue()) {
                byte[] encoded = this.OooO00o.OooO00o().getEncoded();
                byte[] bArrOooO0O0 = this.OooO00o.OooO0O0();
                String strOooO0OO2 = OooOO0O.OooO0OO(bArrOooO0O0, 2);
                byte[] bArrOooO0O1 = this.OooO00o.OooO0O0(strOooO0O0.getBytes(), encoded, bArrOooO0O0);
                strOooO0OO = OooOO0O.OooO00o("eyJhbGciOiJSU0EtT0FFUCIsImVuYyI6IkEyNTZHQ00ifQ." + OooOO0O.OooO0OO(OooO00o(OooOO0O.OooO0OO(encoded, 0)), 2) + "." + strOooO0OO2 + "." + OooOO0O.OooO0OO(bArrOooO0O1, 2));
            } else {
                strOooO0OO = OooOO0O.OooO0OO(OooO00o(strOooO0O0), 2);
            }
            return new o000O00("", "", new o0Oo0oo(o0000o0o2.OooO0OO(), o0000o0o2.OooO00o(), strOooO0OO));
        }
        throw new o00O0O(o00Oo0.KEY_CODE_INVALID);
    }

    public final PublicKey OooO0O0(String str) {
        return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(OooOO0O.OooO00o(str.getBytes(StandardCharsets.UTF_8), 2)));
    }

    public String OooO0O0(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        try {
            byte[] bArrOooO0O0 = this.OooO00o.OooO0O0();
            String strOooO0OO = OooOO0O.OooO0OO(bArrOooO0O0, 2);
            sb2.append(OooOO0O.OooO0OO(this.OooO00o.OooO0O0(str.getBytes(), this.OooO00o.OooO00o(str2), bArrOooO0O0), 2));
            sb2.append("|");
            sb2.append(strOooO0OO);
        } catch (Exception e10) {
            o000Oo0.OooO00o(e10);
        }
        return sb2.toString();
    }

    public byte[] OooO00o(String str) {
        byte[] bytes = str.getBytes();
        try {
            PublicKey publicKeyOooO0O0 = OooO0O0(this.OooO0Oo);
            Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPwithSHA-256andMGF1Padding");
            cipher.init(1, publicKeyOooO0O0, new OAEPParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, PSource.PSpecified.DEFAULT));
            return cipher.doFinal(bytes);
        } catch (Exception e10) {
            o000Oo0.OooO00o(e10);
            return null;
        }
    }

    public void OooO00o(String str, String str2, String str3, String str4) {
        try {
            o0ooOOo o0ooooo = new o0ooOOo();
            byte[] bArrOooO00o = OooOO0O.OooO00o(str4, 2);
            if (OooOO0O.OooO0OO(o0ooooo.OooO00o(OooOO0O.OooO00o(str, 2), o0ooooo.OooO00o(str3), bArrOooO00o), 2).equalsIgnoreCase(OooOO0O.OooO0OO(o0ooooo.OooO00o(str2, str4), 2))) {
            } else {
                throw new o00O0O(o00Oo0.TRUST_NOT_VALID);
            }
        } catch (Exception e10) {
            o000Oo0.OooO00o(e10);
            throw new o00O0O(o00Oo0.UNKNOWN_ERROR);
        }
    }

    public String OooO00o(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        try {
            byte[] bArrOooO0O0 = this.OooO00o.OooO0O0();
            String strOooO0OO = OooOO0O.OooO0OO(bArrOooO0O0, 2);
            byte[] bArrOooO00o = this.OooO00o.OooO00o(str, strOooO0OO);
            o0ooOOo o0ooooo = this.OooO00o;
            String strOooO0OO2 = OooOO0O.OooO0OO(o0ooooo.OooO0O0(bArrOooO00o, o0ooooo.OooO00o(str2), bArrOooO0O0), 2);
            SecretKey secretKeyOooO00o = this.OooO00o.OooO00o();
            String strOooO0OO3 = OooOO0O.OooO0OO(this.OooO00o.OooO0O0(str.getBytes(), secretKeyOooO00o.getEncoded(), bArrOooO0O0), 2);
            String strOooO00o = this.OooO00o.OooO00o(OooOO0O.OooO0OO(secretKeyOooO00o.getEncoded(), 2), o000O00O.OooO0O0(this.OooO0OO));
            sb2.append(strOooO0OO2);
            sb2.append("|");
            sb2.append(strOooO0OO3);
            sb2.append("|");
            sb2.append(strOooO00o);
            sb2.append("|");
            sb2.append(strOooO0OO);
        } catch (Exception e10) {
            o000Oo0.OooO00o(e10);
        }
        return sb2.toString();
    }
}
