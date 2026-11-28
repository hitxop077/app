package org.bouncycastle.jcajce.provider.asymmetric.dh;

import Or.JQAVH;
import java.math.BigInteger;
import wt.AXWzg4r;
import wt.MY3jR;
import wt.W7Cnq5;

/* JADX INFO: loaded from: classes5.dex */
class DHUtil {
    private static String generateKeyFingerprint(BigInteger bigInteger, JQAVH jqavh) {
        return new W7Cnq5(MY3jR.rJCQt16(bigInteger.toByteArray(), jqavh.osx7Pl0E().toByteArray(), jqavh.aXYSYCVY().toByteArray())).toString();
    }

    public static String privateKeyToString(String str, BigInteger bigInteger, JQAVH jqavh) {
        StringBuffer stringBuffer = new StringBuffer();
        String strZDWsfFRp = AXWzg4r.zDWsfFRp();
        BigInteger bigIntegerModPow = jqavh.aXYSYCVY().modPow(bigInteger, jqavh.osx7Pl0E());
        stringBuffer.append(str);
        stringBuffer.append(" Private Key [");
        stringBuffer.append(generateKeyFingerprint(bigIntegerModPow, jqavh));
        stringBuffer.append("]");
        stringBuffer.append(strZDWsfFRp);
        stringBuffer.append("              Y: ");
        stringBuffer.append(bigIntegerModPow.toString(16));
        stringBuffer.append(strZDWsfFRp);
        return stringBuffer.toString();
    }

    public static String publicKeyToString(String str, BigInteger bigInteger, JQAVH jqavh) {
        StringBuffer stringBuffer = new StringBuffer();
        String strZDWsfFRp = AXWzg4r.zDWsfFRp();
        stringBuffer.append(str);
        stringBuffer.append(" Public Key [");
        stringBuffer.append(generateKeyFingerprint(bigInteger, jqavh));
        stringBuffer.append("]");
        stringBuffer.append(strZDWsfFRp);
        stringBuffer.append("             Y: ");
        stringBuffer.append(bigInteger.toString(16));
        stringBuffer.append(strZDWsfFRp);
        return stringBuffer.toString();
    }
}
