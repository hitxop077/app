package com.paytmbank.walletnew;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import net.one97.paytm.pluginupi.accountlinking.singlebank.viewmodel.uA.lkIInf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class X7A0Z9c {
    public static Map eszJ2B0a = new HashMap();

    static {
        TtSjNo ttSjNo = TtSjNo.GOOGLE;
        try {
            eszJ2B0a.put(ttSjNo, new PwmNtje(ttSjNo));
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (org.bouncycastle.openpgp.XbU7b e11) {
            e11.printStackTrace();
        }
    }

    public static Long eszJ2B0a(ByteArrayOutputStream byteArrayOutputStream, String str, TtSjNo ttSjNo, IFn8JoK iFn8JoK) throws Exception {
        ByteArrayInputStream byteArrayInputStream;
        boolean z10;
        PwmNtje pwmNtje = (PwmNtje) eszJ2B0a.get(ttSjNo);
        if (pwmNtje == null) {
            Objects.toString(ttSjNo);
            throw new Exception("Properties not found.");
        }
        if (pwmNtje.eszJ2B0a() == null || pwmNtje.eszJ2B0a().size() == 0) {
            Objects.toString(ttSjNo);
            throw new Exception("Passphrase and key not found.");
        }
        if (IFn8JoK.BASE64.equals(iFn8JoK)) {
            byteArrayInputStream = new ByteArrayInputStream(rzlbzik.MY3jR.eszJ2B0a().aXYSYCVY(str));
            z10 = false;
        } else {
            byteArrayInputStream = new ByteArrayInputStream(str.getBytes());
            z10 = true;
        }
        return Long.valueOf(I4xWns.eLbhX59K(byteArrayOutputStream, byteArrayInputStream, pwmNtje.eszJ2B0a(), Boolean.valueOf(z10)).aXYSYCVY());
    }

    public static String aXYSYCVY(String str, TtSjNo ttSjNo, Long l10, IFn8JoK iFn8JoK) throws Exception {
        PwmNtje pwmNtje = (PwmNtje) eszJ2B0a.get(ttSjNo);
        if (pwmNtje == null) {
            Objects.toString(ttSjNo);
            throw new Exception("Properties not found.");
        }
        if (pwmNtje.eszJ2B0a() == null || pwmNtje.eszJ2B0a().size() == 0) {
            Objects.toString(ttSjNo);
            throw new Exception(lkIInf.pdXKjZr);
        }
        if (l10 == null) {
            throw new Exception("Invalid keyID.");
        }
        org.bouncycastle.openpgp.NUIvmoc nUIvmocAXYSYCVY = I4xWns.aXYSYCVY(l10.longValue());
        if (nUIvmocAXYSYCVY == null) {
            throw new Exception("Public key not found for keyID : " + l10);
        }
        IFn8JoK iFn8JoK2 = IFn8JoK.ASCII_ARMORED;
        boolean zEquals = iFn8JoK2.equals(iFn8JoK);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        I4xWns.ivfTYNl(byteArrayOutputStream, str, nUIvmocAXYSYCVY, pwmNtje.eszJ2B0a(), Boolean.valueOf(zEquals));
        return iFn8JoK2.equals(iFn8JoK) ? new String(byteArrayOutputStream.toByteArray()) : new String(rzlbzik.MY3jR.eszJ2B0a().ivfTYNl(byteArrayOutputStream.toByteArray()));
    }
}
