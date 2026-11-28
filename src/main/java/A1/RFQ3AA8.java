package A1;

import com.google.zxing.JmXmcSi;
import com.google.zxing.W7Cnq5;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.UByte;
import kotlin.jvm.internal.IntCompanionObject;
import p729y1.GU39Hcg;
import p729y1.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class RFQ3AA8 {
    public static final int[] eszJ2B0a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[GU39Hcg.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[GU39Hcg.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[GU39Hcg.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[GU39Hcg.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[GU39Hcg.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static void aXYSYCVY(CharSequence charSequence, p095d1.MY3jR mY3jR) throws JmXmcSi {
        int length = charSequence.length();
        int i10 = 0;
        while (i10 < length) {
            int iMTWLV = mTWLV(charSequence.charAt(i10));
            if (iMTWLV == -1) {
                throw new JmXmcSi();
            }
            int i11 = i10 + 1;
            if (i11 < length) {
                int iMTWLV2 = mTWLV(charSequence.charAt(i11));
                if (iMTWLV2 == -1) {
                    throw new JmXmcSi();
                }
                mY3jR.eLbhX59K((iMTWLV * 45) + iMTWLV2, 11);
                i10 += 2;
            } else {
                mY3jR.eLbhX59K(iMTWLV, 6);
                i10 = i11;
            }
        }
    }

    public static boolean bsO5Vo(int i10, JQAVH jqavh, p729y1.XbU7b xbU7b) {
        return jqavh.oZ7qYn() - jqavh.osx7Pl0E(xbU7b).zDWsfFRp() >= (i10 + 7) / 8;
    }

    public static void dUI84(GU39Hcg gU39Hcg, p095d1.MY3jR mY3jR) {
        mY3jR.eLbhX59K(gU39Hcg.getBits(), 4);
    }

    public static void eLbhX59K(String str, GU39Hcg gU39Hcg, p095d1.MY3jR mY3jR, String str2) throws JmXmcSi {
        int i10 = MY3jR.eszJ2B0a[gU39Hcg.ordinal()];
        if (i10 == 1) {
            oZ7qYn(str, mY3jR);
            return;
        }
        if (i10 == 2) {
            aXYSYCVY(str, mY3jR);
        } else if (i10 == 3) {
            eszJ2B0a(str, mY3jR, str2);
        } else {
            if (i10 != 4) {
                throw new JmXmcSi("Invalid mode: ".concat(String.valueOf(gU39Hcg)));
            }
            ivfTYNl(str, mY3jR);
        }
    }

    public static void eszJ2B0a(String str, p095d1.MY3jR mY3jR, String str2) throws JmXmcSi {
        try {
            for (byte b10 : str.getBytes(str2)) {
                mY3jR.eLbhX59K(b10, 8);
            }
        } catch (UnsupportedEncodingException e10) {
            throw new JmXmcSi(e10);
        }
    }

    public static void ivfTYNl(String str, p095d1.MY3jR mY3jR) throws JmXmcSi {
        int i10;
        try {
            byte[] bytes = str.getBytes("Shift_JIS");
            int length = bytes.length;
            for (int i11 = 0; i11 < length; i11 += 2) {
                int i12 = ((bytes[i11] & UByte.MAX_VALUE) << 8) | (bytes[i11 + 1] & UByte.MAX_VALUE);
                int i13 = 33088;
                if (i12 >= 33088 && i12 <= 40956) {
                    i10 = i12 - i13;
                } else if (i12 < 57408 || i12 > 60351) {
                    i10 = -1;
                } else {
                    i13 = 49472;
                    i10 = i12 - i13;
                }
                if (i10 == -1) {
                    throw new JmXmcSi("Invalid byte sequence");
                }
                mY3jR.eLbhX59K(((i10 >> 8) * 192) + (i10 & 255), 13);
            }
        } catch (UnsupportedEncodingException e10) {
            throw new JmXmcSi(e10);
        }
    }

    public static p095d1.MY3jR jAM6dcNA(p095d1.MY3jR mY3jR, int i10, int i11, int i12) throws JmXmcSi {
        if (mY3jR.mTWLV() != i11) {
            throw new JmXmcSi("Number of bits and data bytes does not match");
        }
        ArrayList arrayList = new ArrayList(i12);
        int i13 = 0;
        int i14 = 0;
        int iMax = 0;
        int iMax2 = 0;
        while (i13 < i12) {
            int[] iArr = new int[1];
            int[] iArr2 = new int[1];
            int i15 = i10;
            int i16 = i11;
            int i17 = i12;
            rJCQt16(i15, i16, i17, i13, iArr, iArr2);
            int i18 = iArr[0];
            byte[] bArr = new byte[i18];
            mY3jR.bsO5Vo(i14 << 3, bArr, 0, i18);
            byte[] bArrYxejkub = yxejkub(bArr, iArr2[0]);
            arrayList.add(new A1.MY3jR(bArr, bArrYxejkub));
            iMax = Math.max(iMax, i18);
            iMax2 = Math.max(iMax2, bArrYxejkub.length);
            i14 += iArr[0];
            i13++;
            i10 = i15;
            i11 = i16;
            i12 = i17;
        }
        int i19 = i10;
        if (i11 != i14) {
            throw new JmXmcSi("Data bytes does not match offset");
        }
        p095d1.MY3jR mY3jR2 = new p095d1.MY3jR();
        for (int i20 = 0; i20 < iMax; i20++) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                byte[] bArrEszJ2B0a = ((A1.MY3jR) it2.next()).eszJ2B0a();
                if (i20 < bArrEszJ2B0a.length) {
                    mY3jR2.eLbhX59K(bArrEszJ2B0a[i20], 8);
                }
            }
        }
        for (int i21 = 0; i21 < iMax2; i21++) {
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                byte[] bArrAXYSYCVY = ((A1.MY3jR) it3.next()).aXYSYCVY();
                if (i21 < bArrAXYSYCVY.length) {
                    mY3jR2.eLbhX59K(bArrAXYSYCVY[i21], 8);
                }
            }
        }
        if (i19 == mY3jR2.mTWLV()) {
            return mY3jR2;
        }
        throw new JmXmcSi("Interleaving error: " + i19 + " and " + mY3jR2.mTWLV() + " differ.");
    }

    public static int mTWLV(int i10) {
        int[] iArr = eszJ2B0a;
        if (i10 < iArr.length) {
            return iArr[i10];
        }
        return -1;
    }

    public static void n84TFkA9(int i10, p095d1.MY3jR mY3jR) throws JmXmcSi {
        int i11 = i10 << 3;
        if (mY3jR.uYRSwDm() > i11) {
            throw new JmXmcSi("data bits cannot fit in the QR Code" + mY3jR.uYRSwDm() + " > " + i11);
        }
        for (int i12 = 0; i12 < 4 && mY3jR.uYRSwDm() < i11; i12++) {
            mY3jR.eszJ2B0a(false);
        }
        int iUYRSwDm = mY3jR.uYRSwDm() & 7;
        if (iUYRSwDm > 0) {
            while (iUYRSwDm < 8) {
                mY3jR.eszJ2B0a(false);
                iUYRSwDm++;
            }
        }
        int iMTWLV = i10 - mY3jR.mTWLV();
        for (int i13 = 0; i13 < iMTWLV; i13++) {
            mY3jR.eLbhX59K((i13 & 1) == 0 ? 236 : 17, 8);
        }
        if (mY3jR.uYRSwDm() != i11) {
            throw new JmXmcSi("Bits size does not equal capacity");
        }
    }

    public static void oZ7qYn(CharSequence charSequence, p095d1.MY3jR mY3jR) {
        int length = charSequence.length();
        int i10 = 0;
        while (i10 < length) {
            int iCharAt = charSequence.charAt(i10) - '0';
            int i11 = i10 + 2;
            if (i11 < length) {
                mY3jR.eLbhX59K((iCharAt * 100) + ((charSequence.charAt(i10 + 1) - '0') * 10) + (charSequence.charAt(i11) - '0'), 10);
                i10 += 3;
            } else {
                i10++;
                if (i10 < length) {
                    mY3jR.eLbhX59K((iCharAt * 10) + (charSequence.charAt(i10) - '0'), 7);
                    i10 = i11;
                } else {
                    mY3jR.eLbhX59K(iCharAt, 4);
                }
            }
        }
    }

    public static void osx7Pl0E(int i10, JQAVH jqavh, GU39Hcg gU39Hcg, p095d1.MY3jR mY3jR) throws JmXmcSi {
        int characterCountBits = gU39Hcg.getCharacterCountBits(jqavh);
        int i11 = 1 << characterCountBits;
        if (i10 < i11) {
            mY3jR.eLbhX59K(i10, characterCountBits);
            return;
        }
        throw new JmXmcSi(i10 + " is bigger than " + (i11 - 1));
    }

    public static JQAVH oyaOvpOs(p729y1.XbU7b xbU7b, GU39Hcg gU39Hcg, p095d1.MY3jR mY3jR, p095d1.MY3jR mY3jR2) {
        return uTIfLNK0(rjljd6i(gU39Hcg, mY3jR, mY3jR2, uTIfLNK0(rjljd6i(gU39Hcg, mY3jR, mY3jR2, JQAVH.rjljd6i(1)), xbU7b)), xbU7b);
    }

    public static GU39Hcg q1ORKN(String str, String str2) {
        if ("Shift_JIS".equals(str2) && rtsRj(str)) {
            return GU39Hcg.KANJI;
        }
        boolean z10 = false;
        boolean z11 = false;
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt >= '0' && cCharAt <= '9') {
                z11 = true;
            } else {
                if (mTWLV(cCharAt) == -1) {
                    return GU39Hcg.BYTE;
                }
                z10 = true;
            }
        }
        if (z10) {
            return GU39Hcg.ALPHANUMERIC;
        }
        return z11 ? GU39Hcg.NUMERIC : GU39Hcg.BYTE;
    }

    public static int qLLw0g(p095d1.MY3jR mY3jR, p729y1.XbU7b xbU7b, JQAVH jqavh, AAnYcst aAnYcst) throws JmXmcSi {
        int i10 = IntCompanionObject.MAX_VALUE;
        int i11 = -1;
        for (int i12 = 0; i12 < 8; i12++) {
            N1vNRFSd.eszJ2B0a(mY3jR, xbU7b, jqavh, i12, aAnYcst);
            int iZPJpxWz = zPJpxWz(aAnYcst);
            if (iZPJpxWz < i10) {
                i11 = i12;
                i10 = iZPJpxWz;
            }
        }
        return i11;
    }

    public static void rJCQt16(int i10, int i11, int i12, int i13, int[] iArr, int[] iArr2) throws JmXmcSi {
        if (i13 >= i12) {
            throw new JmXmcSi("Block ID too large");
        }
        int i14 = i10 % i12;
        int i15 = i12 - i14;
        int i16 = i10 / i12;
        int i17 = i16 + 1;
        int i18 = i11 / i12;
        int i19 = i18 + 1;
        int i20 = i16 - i18;
        int i21 = i17 - i19;
        if (i20 != i21) {
            throw new JmXmcSi("EC bytes mismatch");
        }
        if (i12 != i15 + i14) {
            throw new JmXmcSi("RS blocks mismatch");
        }
        if (i10 != ((i18 + i20) * i15) + ((i19 + i21) * i14)) {
            throw new JmXmcSi("Total bytes mismatch");
        }
        if (i13 < i15) {
            iArr[0] = i18;
            iArr2[0] = i20;
        } else {
            iArr[0] = i19;
            iArr2[0] = i21;
        }
    }

    public static int rjljd6i(GU39Hcg gU39Hcg, p095d1.MY3jR mY3jR, p095d1.MY3jR mY3jR2, JQAVH jqavh) {
        return mY3jR.uYRSwDm() + gU39Hcg.getCharacterCountBits(jqavh) + mY3jR2.uYRSwDm();
    }

    public static boolean rtsRj(String str) {
        try {
            byte[] bytes = str.getBytes("Shift_JIS");
            int length = bytes.length;
            if (length % 2 != 0) {
                return false;
            }
            for (int i10 = 0; i10 < length; i10 += 2) {
                int i11 = bytes[i10] & UByte.MAX_VALUE;
                if ((i11 < 129 || i11 > 159) && (i11 < 224 || i11 > 235)) {
                    return false;
                }
            }
            return true;
        } catch (UnsupportedEncodingException unused) {
            return false;
        }
    }

    public static JQAVH uTIfLNK0(int i10, p729y1.XbU7b xbU7b) throws JmXmcSi {
        for (int i11 = 1; i11 <= 40; i11++) {
            JQAVH jqavhRjljd6i = JQAVH.rjljd6i(i11);
            if (bsO5Vo(i10, jqavhRjljd6i, xbU7b)) {
                return jqavhRjljd6i;
            }
        }
        throw new JmXmcSi("Data too big");
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008d  */
    public static XbU7b uYRSwDm(String str, p729y1.XbU7b xbU7b, Map map) throws JmXmcSi {
        JQAVH jqavhOyaOvpOs;
        p095d1.LNd998w characterSetECIByName;
        boolean z10 = map != null && map.containsKey(W7Cnq5.CHARACTER_SET);
        String string = z10 ? map.get(W7Cnq5.CHARACTER_SET).toString() : "ISO-8859-1";
        GU39Hcg gU39HcgQ1ORKN = q1ORKN(str, string);
        p095d1.MY3jR mY3jR = new p095d1.MY3jR();
        GU39Hcg gU39Hcg = GU39Hcg.BYTE;
        if (gU39HcgQ1ORKN == gU39Hcg && z10 && (characterSetECIByName = p095d1.LNd998w.getCharacterSetECIByName(string)) != null) {
            zDWsfFRp(characterSetECIByName, mY3jR);
        }
        if (map != null) {
            W7Cnq5 w7Cnq5 = W7Cnq5.GS1_FORMAT;
            if (map.containsKey(w7Cnq5) && Boolean.valueOf(map.get(w7Cnq5).toString()).booleanValue()) {
                dUI84(GU39Hcg.FNC1_FIRST_POSITION, mY3jR);
            }
        }
        dUI84(gU39HcgQ1ORKN, mY3jR);
        p095d1.MY3jR mY3jR2 = new p095d1.MY3jR();
        eLbhX59K(str, gU39HcgQ1ORKN, mY3jR2, string);
        if (map != null) {
            W7Cnq5 w7Cnq6 = W7Cnq5.QR_VERSION;
            if (map.containsKey(w7Cnq6)) {
                jqavhOyaOvpOs = JQAVH.rjljd6i(Integer.parseInt(map.get(w7Cnq6).toString()));
                if (!bsO5Vo(rjljd6i(gU39HcgQ1ORKN, mY3jR, mY3jR2, jqavhOyaOvpOs), jqavhOyaOvpOs, xbU7b)) {
                    throw new JmXmcSi("Data too big for requested version");
                }
            } else {
                jqavhOyaOvpOs = oyaOvpOs(xbU7b, gU39HcgQ1ORKN, mY3jR, mY3jR2);
            }
        } else {
            jqavhOyaOvpOs = oyaOvpOs(xbU7b, gU39HcgQ1ORKN, mY3jR, mY3jR2);
        }
        p095d1.MY3jR mY3jR3 = new p095d1.MY3jR();
        mY3jR3.aXYSYCVY(mY3jR);
        osx7Pl0E(gU39HcgQ1ORKN == gU39Hcg ? mY3jR2.mTWLV() : str.length(), jqavhOyaOvpOs, gU39HcgQ1ORKN, mY3jR3);
        mY3jR3.aXYSYCVY(mY3jR2);
        JQAVH.AAnYcst aAnYcstOsx7Pl0E = jqavhOyaOvpOs.osx7Pl0E(xbU7b);
        int iOZ7qYn = jqavhOyaOvpOs.oZ7qYn() - aAnYcstOsx7Pl0E.zDWsfFRp();
        n84TFkA9(iOZ7qYn, mY3jR3);
        p095d1.MY3jR mY3jRJAM6dcNA = jAM6dcNA(mY3jR3, jqavhOyaOvpOs.oZ7qYn(), iOZ7qYn, aAnYcstOsx7Pl0E.eLbhX59K());
        XbU7b xbU7b2 = new XbU7b();
        xbU7b2.eLbhX59K(xbU7b);
        xbU7b2.osx7Pl0E(gU39HcgQ1ORKN);
        xbU7b2.dUI84(jqavhOyaOvpOs);
        int iIvfTYNl = jqavhOyaOvpOs.ivfTYNl();
        AAnYcst aAnYcst = new AAnYcst(iIvfTYNl, iIvfTYNl);
        int iQLLw0g = qLLw0g(mY3jRJAM6dcNA, xbU7b, jqavhOyaOvpOs, aAnYcst);
        xbU7b2.zDWsfFRp(iQLLw0g);
        N1vNRFSd.eszJ2B0a(mY3jRJAM6dcNA, xbU7b, jqavhOyaOvpOs, iQLLw0g, aAnYcst);
        xbU7b2.ivfTYNl(aAnYcst);
        return xbU7b2;
    }

    public static byte[] yxejkub(byte[] bArr, int i10) {
        int length = bArr.length;
        int[] iArr = new int[length + i10];
        for (int i11 = 0; i11 < length; i11++) {
            iArr[i11] = bArr[i11] & UByte.MAX_VALUE;
        }
        new p155f1.LNd998w(p155f1.MY3jR.q1ORKN).aXYSYCVY(iArr, i10);
        byte[] bArr2 = new byte[i10];
        for (int i12 = 0; i12 < i10; i12++) {
            bArr2[i12] = (byte) iArr[length + i12];
        }
        return bArr2;
    }

    public static void zDWsfFRp(p095d1.LNd998w lNd998w, p095d1.MY3jR mY3jR) {
        mY3jR.eLbhX59K(GU39Hcg.ECI.getBits(), 4);
        mY3jR.eLbhX59K(lNd998w.getValue(), 8);
    }

    public static int zPJpxWz(AAnYcst aAnYcst) {
        return LNd998w.eszJ2B0a(aAnYcst) + LNd998w.eLbhX59K(aAnYcst) + LNd998w.zDWsfFRp(aAnYcst) + LNd998w.ivfTYNl(aAnYcst);
    }
}
