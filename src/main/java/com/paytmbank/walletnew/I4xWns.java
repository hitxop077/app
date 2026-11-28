package com.paytmbank.walletnew;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.Security;
import java.util.Map;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class I4xWns {
    public static String aXYSYCVY = "[\"B22AFCAF32B20616\" , \"23FD9961F6C22B34\" , \"9B91893E04288B9B\" , \"683D94F0EBE67336\" , \"DDB08BF52C498442\",\"C1A65269610D4243\",\"1BD4E782B0EFE917\",\"EEE94F673BBBF0E5\",\"E28E9E3F3B1EF54C\",\"9DC308C166D6B7DA\",\"CF1F28E4AC162C1B\",\"45451883AD4EF8F3\"]";
    public static String eLbhX59K = "E0EB68B5C501DD0D";
    public static String eszJ2B0a = "[\"s!95$PrGHhq&l3y69Fk\" ,\"s!95$PrGHhq&l3y69Fk\",\"s!95$PrGHhq&l3y69Fk\",\"s!95$PrGHhq&l3y69Fk\",\"s!95$PrGHhq&l3y69Fk\",\"s!95$PrGHhq&l3y69Fk\",\"s!95$PrGHhq&l3y69Fk\",\"s!95$PrGHhq&l3y69Fk\",\"s!95$PrGHhq&l3y69Fk\",\"s!95$PrGHhq&l3y69Fk\",\"s!95$PrGHhq&l3y69Fk\",\"s!95$PrGHhq&l3y69Fk\"]";
    public static org.bouncycastle.openpgp.JmXmcSi ivfTYNl;
    public static org.bouncycastle.openpgp.LksRT6 osx7Pl0E;
    public static final int[] zDWsfFRp = {19, 18, 17, 16};

    public static org.bouncycastle.openpgp.NUIvmoc aXYSYCVY(long j10) {
        if (ivfTYNl.aXYSYCVY(j10)) {
            return ivfTYNl.zDWsfFRp(j10);
        }
        return null;
    }

    public static org.bouncycastle.openpgp.NUIvmoc eLbhX59K(ByteArrayOutputStream byteArrayOutputStream, ByteArrayInputStream byteArrayInputStream, Map map, Boolean bool) throws org.bouncycastle.openpgp.XbU7b, IOException {
        Security.addProvider(new BouncyCastleProvider());
        JdrFMi jdrFMi = new JdrFMi();
        if (bool.booleanValue()) {
            jdrFMi.osx7Pl0E(byteArrayInputStream);
        }
        org.bouncycastle.openpgp.N1vNRFSd n1vNRFSdDUI84 = jdrFMi.dUI84(byteArrayInputStream);
        if (n1vNRFSdDUI84 == null) {
            throw new org.bouncycastle.openpgp.XbU7b("Unable to decrypt message. Invalid format. No encrypted List found.");
        }
        org.bouncycastle.openpgp.NUIvmoc nUIvmocZDWsfFRp = null;
        for (int i10 = 0; !jdrFMi.eszJ2B0a().booleanValue() && i10 != n1vNRFSdDUI84.size(); i10++) {
            try {
                org.bouncycastle.openpgp.O5Z56VT6 o5z56vt6IvfTYNl = jdrFMi.ivfTYNl(n1vNRFSdDUI84, osx7Pl0E, map);
                nUIvmocZDWsfFRp = jdrFMi.zDWsfFRp(byteArrayOutputStream, o5z56vt6IvfTYNl, jdrFMi.eLbhX59K(byteArrayOutputStream, jdrFMi.aXYSYCVY(o5z56vt6IvfTYNl)));
            } catch (Exception unused) {
            }
        }
        if (byteArrayOutputStream == null || !jdrFMi.eszJ2B0a().booleanValue()) {
            throw new org.bouncycastle.openpgp.XbU7b("Unable to decrypt the message. Not a single proper encrypted data found.");
        }
        return nUIvmocZDWsfFRp;
    }

    public static org.bouncycastle.openpgp.Gyx10a eszJ2B0a(org.bouncycastle.openpgp.XR9Xco xR9Xco, Map map) {
        String str;
        if (xR9Xco == null || (str = (String) map.get(Long.valueOf(xR9Xco.zDWsfFRp()))) == null) {
            return null;
        }
        return xR9Xco.eLbhX59K(new Fs.RFQ3AA8(new Fs.W7Cnq5()).eszJ2B0a(str.toCharArray()));
    }

    public static void ivfTYNl(OutputStream outputStream, String str, org.bouncycastle.openpgp.NUIvmoc nUIvmoc, Map map, Boolean bool) throws Exception {
        Security.addProvider(new BouncyCastleProvider());
        if (bool.booleanValue()) {
            outputStream = new p754yr.AAnYcst(outputStream);
        }
        D49PXsbM d49PXsbM = new D49PXsbM();
        d49PXsbM.eLbhX59K(nUIvmoc, outputStream);
        d49PXsbM.zDWsfFRp(osx7Pl0E, map);
        d49PXsbM.ivfTYNl();
        d49PXsbM.aXYSYCVY(str);
        d49PXsbM.eszJ2B0a();
        outputStream.close();
    }

    public static void osx7Pl0E(InputStream inputStream) {
        osx7Pl0E = new org.bouncycastle.openpgp.LksRT6(org.bouncycastle.openpgp.ZKBAd.aXYSYCVY(inputStream), new Gs.MY3jR());
    }

    public static void zDWsfFRp(InputStream inputStream) {
        ivfTYNl = new Ds.MY3jR(org.bouncycastle.openpgp.ZKBAd.aXYSYCVY(inputStream));
    }
}
