package p667vr;

import java.io.IOException;
import java.util.Hashtable;
import java.util.Vector;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Encoding;
import p211gr.JmXmcSi;
import p211gr.QChIE25g;
import p211gr.RkdvoZ;
import p211gr.XbU7b;
import p211gr.ZKBAd;
import p637ur.AAnYcst;
import p637ur.MY3jR;
import p637ur.N1vNRFSd;
import wt.AXWzg4r;

/* JADX INFO: loaded from: classes5.dex */
public abstract class LNd998w {
    public static void aXYSYCVY(N1vNRFSd n1vNRFSd, p637ur.LNd998w lNd998w, String str) {
        XbU7b xbU7b = new XbU7b(str, '=');
        lNd998w.ivfTYNl(n1vNRFSd.ivfTYNl(uYRSwDm(xbU7b, true).trim()), oyaOvpOs(uYRSwDm(xbU7b, false)));
    }

    public static String bsO5Vo(XbU7b xbU7b) {
        StringBuffer stringBuffer = new StringBuffer();
        int i10 = 0;
        if (!(xbU7b instanceof ZKBAd) || (xbU7b instanceof QChIE25g)) {
            try {
                stringBuffer.append('#');
                stringBuffer.append(xt.XbU7b.osx7Pl0E(xbU7b.toASN1Primitive().eLbhX59K(ASN1Encoding.DER)));
            } catch (IOException unused) {
                throw new IllegalArgumentException("Other value has no encoded form");
            }
        } else {
            String string = ((ZKBAd) xbU7b).getString();
            if (string.length() > 0 && string.charAt(0) == '#') {
                stringBuffer.append('\\');
            }
            stringBuffer.append(string);
        }
        int length = stringBuffer.length();
        int i11 = (stringBuffer.length() >= 2 && stringBuffer.charAt(0) == '\\' && stringBuffer.charAt(1) == '#') ? 2 : 0;
        while (i11 != length) {
            char cCharAt = stringBuffer.charAt(i11);
            if (cCharAt != '\"' && cCharAt != '\\' && cCharAt != '+' && cCharAt != ',') {
                switch (cCharAt) {
                    case ';':
                    case '<':
                    case '=':
                    case '>':
                        break;
                    default:
                        i11++;
                        break;
                }
            }
            stringBuffer.insert(i11, "\\");
            i11 += 2;
            length++;
        }
        if (stringBuffer.length() > 0) {
            while (stringBuffer.length() > i10 && stringBuffer.charAt(i10) == ' ') {
                stringBuffer.insert(i10, "\\");
                i10 += 2;
            }
        }
        for (int length2 = stringBuffer.length() - 1; length2 >= i10 && stringBuffer.charAt(length2) == ' '; length2--) {
            stringBuffer.insert(length2, '\\');
        }
        return stringBuffer.toString();
    }

    public static String dUI84(XbU7b xbU7b) {
        return oZ7qYn(bsO5Vo(xbU7b));
    }

    public static void eLbhX59K(N1vNRFSd n1vNRFSd, p637ur.LNd998w lNd998w, XbU7b xbU7b) {
        while (true) {
            String strAXYSYCVY = xbU7b.aXYSYCVY();
            if (strAXYSYCVY == null) {
                return;
            }
            if (strAXYSYCVY.indexOf(43) >= 0) {
                eszJ2B0a(n1vNRFSd, lNd998w, new XbU7b(strAXYSYCVY, '+'));
            } else {
                aXYSYCVY(n1vNRFSd, lNd998w, strAXYSYCVY);
            }
        }
    }

    public static void eszJ2B0a(N1vNRFSd n1vNRFSd, p637ur.LNd998w lNd998w, XbU7b xbU7b) {
        String strAXYSYCVY = xbU7b.aXYSYCVY();
        if (strAXYSYCVY == null) {
            throw new IllegalArgumentException("badly formatted directory string");
        }
        if (!xbU7b.eszJ2B0a()) {
            aXYSYCVY(n1vNRFSd, lNd998w, strAXYSYCVY);
            return;
        }
        Vector vector = new Vector();
        Vector vector2 = new Vector();
        do {
            rjljd6i(n1vNRFSd, vector, vector2, strAXYSYCVY);
            strAXYSYCVY = xbU7b.aXYSYCVY();
        } while (strAXYSYCVY != null);
        lNd998w.aXYSYCVY(jAM6dcNA(vector), rtsRj(vector2));
    }

    public static void ivfTYNl(StringBuffer stringBuffer, MY3jR mY3jR, Hashtable hashtable) {
        String strD3penA = (String) hashtable.get(mY3jR.ivfTYNl());
        if (strD3penA == null) {
            strD3penA = mY3jR.ivfTYNl().d3penA();
        }
        stringBuffer.append(strD3penA);
        stringBuffer.append('=');
        stringBuffer.append(bsO5Vo(mY3jR.dUI84()));
    }

    public static JmXmcSi[] jAM6dcNA(Vector vector) {
        int size = vector.size();
        JmXmcSi[] jmXmcSiArr = new JmXmcSi[size];
        for (int i10 = 0; i10 != size; i10++) {
            jmXmcSiArr[i10] = (JmXmcSi) vector.elementAt(i10);
        }
        return jmXmcSiArr;
    }

    public static AAnYcst[] mTWLV(String str, N1vNRFSd n1vNRFSd) {
        XbU7b xbU7b = new XbU7b(str);
        p637ur.LNd998w lNd998w = new p637ur.LNd998w(n1vNRFSd);
        eLbhX59K(n1vNRFSd, lNd998w, xbU7b);
        return lNd998w.osx7Pl0E().qLLw0g();
    }

    public static XbU7b n84TFkA9(String str, int i10) {
        int length = (str.length() - i10) / 2;
        byte[] bArr = new byte[length];
        for (int i11 = 0; i11 != length; i11++) {
            int i12 = (i11 * 2) + i10;
            char cCharAt = str.charAt(i12);
            char cCharAt2 = str.charAt(i12 + 1);
            bArr[i11] = (byte) (zPJpxWz(cCharAt2) | (zPJpxWz(cCharAt) << 4));
        }
        return RkdvoZ.sMxPLer(bArr);
    }

    public static String oZ7qYn(String str) {
        int i10 = 0;
        if (str.length() > 0 && str.charAt(0) == '#') {
            XbU7b xbU7bQ1ORKN = q1ORKN(str);
            if (xbU7bQ1ORKN instanceof ZKBAd) {
                str = ((ZKBAd) xbU7bQ1ORKN).getString();
            }
        }
        String strOZ7qYn = AXWzg4r.oZ7qYn(str);
        int length = strOZ7qYn.length();
        if (length < 2) {
            return strOZ7qYn;
        }
        int i11 = length - 1;
        while (i10 < i11 && strOZ7qYn.charAt(i10) == '\\' && strOZ7qYn.charAt(i10 + 1) == ' ') {
            i10 += 2;
        }
        int i12 = i10 + 1;
        int i13 = i11;
        while (i13 > i12 && strOZ7qYn.charAt(i13 - 1) == '\\' && strOZ7qYn.charAt(i13) == ' ') {
            i13 -= 2;
        }
        if (i10 > 0 || i13 < i11) {
            strOZ7qYn = strOZ7qYn.substring(i10, i13 + 1);
        }
        return rJCQt16(strOZ7qYn);
    }

    public static boolean osx7Pl0E(MY3jR mY3jR, MY3jR mY3jR2) {
        if (mY3jR == mY3jR2) {
            return true;
        }
        return mY3jR != null && mY3jR2 != null && mY3jR.ivfTYNl().mTWLV(mY3jR2.ivfTYNl()) && dUI84(mY3jR.dUI84()).equals(dUI84(mY3jR2.dUI84()));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0058  */
    public static String oyaOvpOs(String str) {
        int i10;
        if (str.length() == 0) {
            return str;
        }
        if (str.indexOf(92) < 0 && str.indexOf(34) < 0) {
            return str.trim();
        }
        StringBuffer stringBuffer = new StringBuffer(str.length());
        if (str.charAt(0) == '\\' && str.charAt(1) == '#') {
            stringBuffer.append("\\#");
            i10 = 2;
        } else {
            i10 = 0;
        }
        boolean z10 = false;
        int length = 0;
        boolean z11 = false;
        boolean z12 = false;
        char c10 = 0;
        while (i10 != str.length()) {
            char cCharAt = str.charAt(i10);
            if (cCharAt != ' ') {
                z12 = true;
            }
            if (cCharAt == '\"') {
                if (z10) {
                    stringBuffer.append(cCharAt);
                    z10 = false;
                } else {
                    z11 = !z11;
                }
            } else if (cCharAt == '\\' && !z10 && !z11) {
                length = stringBuffer.length();
                z10 = true;
            } else if (cCharAt != ' ' || z10 || z12) {
                if (!z10 || !uTIfLNK0(cCharAt)) {
                    stringBuffer.append(cCharAt);
                    z10 = false;
                } else if (c10 != 0) {
                    stringBuffer.append((char) ((zPJpxWz(c10) * 16) + zPJpxWz(cCharAt)));
                    z10 = false;
                    c10 = 0;
                } else {
                    c10 = cCharAt;
                }
            }
            i10++;
        }
        if (stringBuffer.length() > 0) {
            while (stringBuffer.charAt(stringBuffer.length() - 1) == ' ' && length != stringBuffer.length() - 1) {
                stringBuffer.setLength(stringBuffer.length() - 1);
            }
        }
        return stringBuffer.toString();
    }

    public static RkdvoZ q1ORKN(String str) {
        try {
            return RkdvoZ.sMxPLer(xt.XbU7b.eLbhX59K(str, 1, str.length() - 1));
        } catch (IOException e10) {
            throw new IllegalStateException("unknown encoding in name: " + e10);
        }
    }

    public static JmXmcSi qLLw0g(String str, Hashtable hashtable) {
        if (str.regionMatches(true, 0, "OID.", 0, 4)) {
            return new JmXmcSi(str.substring(4));
        }
        JmXmcSi jmXmcSiYiLiUsMh = JmXmcSi.yiLiUsMh(str);
        if (jmXmcSiYiLiUsMh != null) {
            return jmXmcSiYiLiUsMh;
        }
        JmXmcSi jmXmcSi = (JmXmcSi) hashtable.get(AXWzg4r.oZ7qYn(str));
        if (jmXmcSi != null) {
            return jmXmcSi;
        }
        throw new IllegalArgumentException("Unknown object id - " + str + " - passed to distinguished name");
    }

    public static String rJCQt16(String str) {
        if (str.indexOf("  ") < 0) {
            return str;
        }
        StringBuffer stringBuffer = new StringBuffer();
        char cCharAt = str.charAt(0);
        stringBuffer.append(cCharAt);
        for (int i10 = 1; i10 < str.length(); i10++) {
            char cCharAt2 = str.charAt(i10);
            if (cCharAt != ' ' || cCharAt2 != ' ') {
                stringBuffer.append(cCharAt2);
                cCharAt = cCharAt2;
            }
        }
        return stringBuffer.toString();
    }

    public static void rjljd6i(N1vNRFSd n1vNRFSd, Vector vector, Vector vector2, String str) {
        XbU7b xbU7b = new XbU7b(str, '=');
        String strUYRSwDm = uYRSwDm(xbU7b, true);
        String strUYRSwDm2 = uYRSwDm(xbU7b, false);
        JmXmcSi jmXmcSiIvfTYNl = n1vNRFSd.ivfTYNl(strUYRSwDm.trim());
        String strOyaOvpOs = oyaOvpOs(strUYRSwDm2);
        vector.addElement(jmXmcSiIvfTYNl);
        vector2.addElement(strOyaOvpOs);
    }

    public static String[] rtsRj(Vector vector) {
        int size = vector.size();
        String[] strArr = new String[size];
        for (int i10 = 0; i10 != size; i10++) {
            strArr[i10] = (String) vector.elementAt(i10);
        }
        return strArr;
    }

    public static boolean uTIfLNK0(char c10) {
        if ('0' <= c10 && c10 <= '9') {
            return true;
        }
        if ('a' > c10 || c10 > 'f') {
            return 'A' <= c10 && c10 <= 'F';
        }
        return true;
    }

    public static String uYRSwDm(XbU7b xbU7b, boolean z10) {
        String strAXYSYCVY = xbU7b.aXYSYCVY();
        if (strAXYSYCVY == null || xbU7b.eszJ2B0a() != z10) {
            throw new IllegalArgumentException("badly formatted directory string");
        }
        return strAXYSYCVY;
    }

    public static boolean yxejkub(AAnYcst aAnYcst, AAnYcst aAnYcst2) {
        if (aAnYcst.size() != aAnYcst2.size()) {
            return false;
        }
        MY3jR[] mY3jRArrQLLw0g = aAnYcst.qLLw0g();
        MY3jR[] mY3jRArrQLLw0g2 = aAnYcst2.qLLw0g();
        if (mY3jRArrQLLw0g.length != mY3jRArrQLLw0g2.length) {
            return false;
        }
        for (int i10 = 0; i10 != mY3jRArrQLLw0g.length; i10++) {
            if (!osx7Pl0E(mY3jRArrQLLw0g[i10], mY3jRArrQLLw0g2[i10])) {
                return false;
            }
        }
        return true;
    }

    public static void zDWsfFRp(StringBuffer stringBuffer, AAnYcst aAnYcst, Hashtable hashtable) {
        if (!aAnYcst.q1ORKN()) {
            if (aAnYcst.ivfTYNl() != null) {
                ivfTYNl(stringBuffer, aAnYcst.ivfTYNl(), hashtable);
                return;
            }
            return;
        }
        MY3jR[] mY3jRArrQLLw0g = aAnYcst.qLLw0g();
        boolean z10 = true;
        for (int i10 = 0; i10 != mY3jRArrQLLw0g.length; i10++) {
            if (z10) {
                z10 = false;
            } else {
                stringBuffer.append('+');
            }
            ivfTYNl(stringBuffer, mY3jRArrQLLw0g[i10], hashtable);
        }
    }

    public static int zPJpxWz(char c10) {
        if ('0' > c10 || c10 > '9') {
            return ('a' > c10 || c10 > 'f') ? c10 - '7' : c10 - 'W';
        }
        return c10 - '0';
    }
}
