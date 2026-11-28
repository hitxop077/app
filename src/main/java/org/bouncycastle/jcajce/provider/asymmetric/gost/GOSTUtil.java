package org.bouncycastle.jcajce.provider.asymmetric.gost;

import Or.CWlPQz9u;
import java.math.BigInteger;
import wt.AXWzg4r;
import wt.MY3jR;
import wt.W7Cnq5;

/* JADX INFO: loaded from: classes5.dex */
class GOSTUtil {
    private static String generateKeyFingerprint(BigInteger bigInteger, CWlPQz9u cWlPQz9u) {
        return new W7Cnq5(MY3jR.rJCQt16(bigInteger.toByteArray(), cWlPQz9u.aXYSYCVY().toByteArray(), cWlPQz9u.eszJ2B0a().toByteArray())).toString();
    }

    public static String privateKeyToString(String str, BigInteger bigInteger, CWlPQz9u cWlPQz9u) {
        StringBuffer stringBuffer = new StringBuffer();
        String strZDWsfFRp = AXWzg4r.zDWsfFRp();
        BigInteger bigIntegerModPow = cWlPQz9u.eszJ2B0a().modPow(bigInteger, cWlPQz9u.aXYSYCVY());
        stringBuffer.append(str);
        stringBuffer.append(" Private Key [");
        stringBuffer.append(generateKeyFingerprint(bigIntegerModPow, cWlPQz9u));
        stringBuffer.append("]");
        stringBuffer.append(strZDWsfFRp);
        stringBuffer.append("                  Y: ");
        stringBuffer.append(bigIntegerModPow.toString(16));
        stringBuffer.append(strZDWsfFRp);
        return stringBuffer.toString();
    }

    public static String publicKeyToString(String str, BigInteger bigInteger, CWlPQz9u cWlPQz9u) {
        StringBuffer stringBuffer = new StringBuffer();
        String strZDWsfFRp = AXWzg4r.zDWsfFRp();
        stringBuffer.append(str);
        stringBuffer.append(" Public Key [");
        stringBuffer.append(generateKeyFingerprint(bigInteger, cWlPQz9u));
        stringBuffer.append("]");
        stringBuffer.append(strZDWsfFRp);
        stringBuffer.append("                 Y: ");
        stringBuffer.append(bigInteger.toString(16));
        stringBuffer.append(strZDWsfFRp);
        return stringBuffer.toString();
    }
}
