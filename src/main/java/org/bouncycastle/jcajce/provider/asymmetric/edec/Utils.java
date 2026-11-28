package org.bouncycastle.jcajce.provider.asymmetric.edec;

import Or.AAnYcst;
import Or.AfGFIA;
import Or.BcXKTU;
import Or.ZIAa4n;
import Or.ZKBAd;
import wt.AXWzg4r;
import wt.W7Cnq5;
import xt.XbU7b;

/* JADX INFO: loaded from: classes5.dex */
class Utils {
    private static String generateKeyFingerprint(byte[] bArr) {
        return new W7Cnq5(bArr).toString();
    }

    public static boolean isValidPrefix(byte[] bArr, byte[] bArr2) {
        if (bArr2.length < bArr.length) {
            return !isValidPrefix(bArr, bArr);
        }
        int i10 = 0;
        for (int i11 = 0; i11 != bArr.length; i11++) {
            i10 |= bArr[i11] ^ bArr2[i11];
        }
        return i10 == 0;
    }

    public static String keyToString(String str, String str2, AAnYcst aAnYcst) {
        byte[] encoded;
        StringBuffer stringBuffer = new StringBuffer();
        String strZDWsfFRp = AXWzg4r.zDWsfFRp();
        if (aAnYcst instanceof ZIAa4n) {
            encoded = ((ZIAa4n) aAnYcst).getEncoded();
        } else if (aAnYcst instanceof AfGFIA) {
            encoded = ((AfGFIA) aAnYcst).getEncoded();
        } else {
            encoded = aAnYcst instanceof BcXKTU ? ((BcXKTU) aAnYcst).getEncoded() : ((ZKBAd) aAnYcst).getEncoded();
        }
        stringBuffer.append(str2);
        stringBuffer.append(" ");
        stringBuffer.append(str);
        stringBuffer.append(" [");
        stringBuffer.append(generateKeyFingerprint(encoded));
        stringBuffer.append("]");
        stringBuffer.append(strZDWsfFRp);
        stringBuffer.append("    public data: ");
        stringBuffer.append(XbU7b.osx7Pl0E(encoded));
        stringBuffer.append(strZDWsfFRp);
        return stringBuffer.toString();
    }
}
