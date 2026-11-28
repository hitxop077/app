package xdukyd3;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class HicDZW {
    public static final byte[] eszJ2B0a = {112, 114, 111, 0};
    public static final byte[] aXYSYCVY = {112, 114, 109, 0};

    public static void aNB31q(OutputStream outputStream, AAnYcst[] aAnYcstArr) throws IOException {
        byte[] bArrAXYSYCVY = aXYSYCVY(aAnYcstArr, JQAVH.aXYSYCVY);
        RFQ3AA8.jAM6dcNA(outputStream, aAnYcstArr.length);
        RFQ3AA8.uTIfLNK0(outputStream, bArrAXYSYCVY);
    }

    public static byte[] aXYSYCVY(AAnYcst[] aAnYcstArr, byte[] bArr) throws IOException {
        int i10 = 0;
        int iQLLw0g = 0;
        for (AAnYcst aAnYcst : aAnYcstArr) {
            iQLLw0g += RFQ3AA8.qLLw0g(zPJpxWz(aAnYcst.eszJ2B0a, aAnYcst.aXYSYCVY, bArr)) + 16 + (aAnYcst.ivfTYNl * 2) + aAnYcst.osx7Pl0E + qLLw0g(aAnYcst.dUI84);
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(iQLLw0g);
        if (Arrays.equals(bArr, JQAVH.eLbhX59K)) {
            int length = aAnYcstArr.length;
            while (i10 < length) {
                AAnYcst aAnYcst2 = aAnYcstArr[i10];
                egsKh(byteArrayOutputStream, aAnYcst2, zPJpxWz(aAnYcst2.eszJ2B0a, aAnYcst2.aXYSYCVY, bArr));
                z3luKc(byteArrayOutputStream, aAnYcst2);
                i10++;
            }
        } else {
            for (AAnYcst aAnYcst3 : aAnYcstArr) {
                egsKh(byteArrayOutputStream, aAnYcst3, zPJpxWz(aAnYcst3.eszJ2B0a, aAnYcst3.aXYSYCVY, bArr));
            }
            int length2 = aAnYcstArr.length;
            while (i10 < length2) {
                z3luKc(byteArrayOutputStream, aAnYcstArr[i10]);
                i10++;
            }
        }
        if (byteArrayOutputStream.size() == iQLLw0g) {
            return byteArrayOutputStream.toByteArray();
        }
        throw RFQ3AA8.eLbhX59K("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + iQLLw0g);
    }

    public static AAnYcst[] bsO5Vo(InputStream inputStream, byte[] bArr, int i10, AAnYcst[] aAnYcstArr) {
        if (inputStream.available() == 0) {
            return new AAnYcst[0];
        }
        if (i10 != aAnYcstArr.length) {
            throw RFQ3AA8.eLbhX59K("Mismatched number of dex files found in metadata");
        }
        for (int i11 = 0; i11 < i10; i11++) {
            RFQ3AA8.oZ7qYn(inputStream);
            String strOsx7Pl0E = RFQ3AA8.osx7Pl0E(inputStream, RFQ3AA8.oZ7qYn(inputStream));
            long jRjljd6i = RFQ3AA8.rjljd6i(inputStream);
            int iOZ7qYn = RFQ3AA8.oZ7qYn(inputStream);
            AAnYcst aAnYcstRjljd6i = rjljd6i(aAnYcstArr, strOsx7Pl0E);
            if (aAnYcstRjljd6i == null) {
                throw RFQ3AA8.eLbhX59K("Missing profile key: " + strOsx7Pl0E);
            }
            aAnYcstRjljd6i.zDWsfFRp = jRjljd6i;
            int[] iArrUYRSwDm = uYRSwDm(inputStream, iOZ7qYn);
            if (Arrays.equals(bArr, JQAVH.ivfTYNl)) {
                aAnYcstRjljd6i.ivfTYNl = iOZ7qYn;
                aAnYcstRjljd6i.oZ7qYn = iArrUYRSwDm;
            }
        }
        return aAnYcstArr;
    }

    public static AAnYcst[] c1pvtY(InputStream inputStream, byte[] bArr, String str) throws IOException {
        if (!Arrays.equals(bArr, JQAVH.aXYSYCVY)) {
            throw RFQ3AA8.eLbhX59K("Unsupported version");
        }
        int iZPJpxWz = RFQ3AA8.zPJpxWz(inputStream);
        byte[] bArrIvfTYNl = RFQ3AA8.ivfTYNl(inputStream, (int) RFQ3AA8.rjljd6i(inputStream), (int) RFQ3AA8.rjljd6i(inputStream));
        if (inputStream.read() > 0) {
            throw RFQ3AA8.eLbhX59K("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrIvfTYNl);
        try {
            AAnYcst[] aAnYcstArrEImdmIyv = eImdmIyv(byteArrayInputStream, str, iZPJpxWz);
            byteArrayInputStream.close();
            return aAnYcstArrEImdmIyv;
        } catch (Throwable th2) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public static void ceTXybVl(OutputStream outputStream, AAnYcst aAnYcst) throws IOException {
        byte[] bArr = new byte[qLLw0g(aAnYcst.dUI84)];
        for (Map.Entry entry : aAnYcst.rjljd6i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            if ((iIntValue2 & 2) != 0) {
                eTQUrp(bArr, 2, iIntValue, aAnYcst);
            }
            if ((iIntValue2 & 4) != 0) {
                eTQUrp(bArr, 4, iIntValue, aAnYcst);
            }
        }
        outputStream.write(bArr);
    }

    public static void d3penA(OutputStream outputStream, int i10, AAnYcst aAnYcst) throws IOException {
        byte[] bArr = new byte[q1ORKN(i10, aAnYcst.dUI84)];
        for (Map.Entry entry : aAnYcst.rjljd6i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            int i11 = 0;
            for (int i12 = 1; i12 <= 4; i12 <<= 1) {
                if (i12 != 1 && (i12 & i10) != 0) {
                    if ((i12 & iIntValue2) == i12) {
                        int i13 = (aAnYcst.dUI84 * i11) + iIntValue;
                        int i14 = i13 / 8;
                        bArr[i14] = (byte) ((1 << (i13 % 8)) | bArr[i14]);
                    }
                    i11++;
                }
            }
        }
        outputStream.write(bArr);
    }

    public static String dUI84(String str, String str2) {
        if ("!".equals(str2)) {
            return str.replace(SFMiYa.COLON, "!");
        }
        return SFMiYa.COLON.equals(str2) ? str.replace("!", SFMiYa.COLON) : str;
    }

    public static AAnYcst[] eImdmIyv(InputStream inputStream, String str, int i10) {
        if (inputStream.available() == 0) {
            return new AAnYcst[0];
        }
        AAnYcst[] aAnYcstArr = new AAnYcst[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            int iOZ7qYn = RFQ3AA8.oZ7qYn(inputStream);
            int iOZ7qYn2 = RFQ3AA8.oZ7qYn(inputStream);
            aAnYcstArr[i11] = new AAnYcst(str, RFQ3AA8.osx7Pl0E(inputStream, iOZ7qYn), RFQ3AA8.rjljd6i(inputStream), 0L, iOZ7qYn2, (int) RFQ3AA8.rjljd6i(inputStream), (int) RFQ3AA8.rjljd6i(inputStream), new int[iOZ7qYn2], new TreeMap());
        }
        for (int i12 = 0; i12 < i10; i12++) {
            AAnYcst aAnYcst = aAnYcstArr[i12];
            rJCQt16(inputStream, aAnYcst);
            aAnYcst.oZ7qYn = uYRSwDm(inputStream, aAnYcst.ivfTYNl);
            sMxPLer(inputStream, aAnYcst);
        }
        return aAnYcstArr;
    }

    public static Lx1jI eLbhX59K(AAnYcst[] aAnYcstArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i10 = 0;
        for (int i11 = 0; i11 < aAnYcstArr.length; i11++) {
            try {
                AAnYcst aAnYcst = aAnYcstArr[i11];
                RFQ3AA8.mTWLV(byteArrayOutputStream, i11);
                RFQ3AA8.mTWLV(byteArrayOutputStream, aAnYcst.ivfTYNl);
                i10 = i10 + 4 + (aAnYcst.ivfTYNl * 2);
                jdF33N(byteArrayOutputStream, aAnYcst);
            } catch (Throwable th2) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (i10 == byteArray.length) {
            Lx1jI lx1jI = new Lx1jI(LNd998w.CLASSES, i10, byteArray, true);
            byteArrayOutputStream.close();
            return lx1jI;
        }
        throw RFQ3AA8.eLbhX59K("Expected size " + i10 + ", does not match actual size " + byteArray.length);
    }

    public static void eTQUrp(byte[] bArr, int i10, int i11, AAnYcst aAnYcst) {
        int iUTIfLNK0 = uTIfLNK0(i10, i11, aAnYcst.dUI84);
        int i12 = iUTIfLNK0 / 8;
        bArr[i12] = (byte) ((1 << (iUTIfLNK0 % 8)) | bArr[i12]);
    }

    public static void egsKh(OutputStream outputStream, AAnYcst aAnYcst, String str) throws IOException {
        RFQ3AA8.mTWLV(outputStream, RFQ3AA8.qLLw0g(str));
        RFQ3AA8.mTWLV(outputStream, aAnYcst.ivfTYNl);
        RFQ3AA8.rJCQt16(outputStream, aAnYcst.osx7Pl0E);
        RFQ3AA8.rJCQt16(outputStream, aAnYcst.eLbhX59K);
        RFQ3AA8.rJCQt16(outputStream, aAnYcst.dUI84);
        RFQ3AA8.uYRSwDm(outputStream, str);
    }

    public static int eszJ2B0a(AAnYcst aAnYcst) {
        Iterator it2 = aAnYcst.rjljd6i.entrySet().iterator();
        int iIntValue = 0;
        while (it2.hasNext()) {
            iIntValue |= ((Integer) ((Map.Entry) it2.next()).getValue()).intValue();
        }
        return iIntValue;
    }

    public static void f4bPf(OutputStream outputStream, AAnYcst aAnYcst) throws IOException {
        int i10 = 0;
        for (Map.Entry entry : aAnYcst.rjljd6i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                RFQ3AA8.mTWLV(outputStream, iIntValue - i10);
                RFQ3AA8.mTWLV(outputStream, 0);
                i10 = iIntValue;
            }
        }
    }

    public static void fIz14cTt(OutputStream outputStream, AAnYcst[] aAnYcstArr) throws IOException {
        sVizei(outputStream, aAnYcstArr);
    }

    public static void fk0tr(OutputStream outputStream, byte[] bArr) throws IOException {
        outputStream.write(eszJ2B0a);
        outputStream.write(bArr);
    }

    public static Lx1jI gA0EO(AAnYcst[] aAnYcstArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            RFQ3AA8.mTWLV(byteArrayOutputStream, aAnYcstArr.length);
            int i10 = 2;
            for (AAnYcst aAnYcst : aAnYcstArr) {
                RFQ3AA8.rJCQt16(byteArrayOutputStream, aAnYcst.eLbhX59K);
                RFQ3AA8.rJCQt16(byteArrayOutputStream, aAnYcst.zDWsfFRp);
                RFQ3AA8.rJCQt16(byteArrayOutputStream, aAnYcst.dUI84);
                String strZPJpxWz = zPJpxWz(aAnYcst.eszJ2B0a, aAnYcst.aXYSYCVY, JQAVH.eszJ2B0a);
                int iQLLw0g = RFQ3AA8.qLLw0g(strZPJpxWz);
                RFQ3AA8.mTWLV(byteArrayOutputStream, iQLLw0g);
                i10 = i10 + 14 + iQLLw0g;
                RFQ3AA8.uYRSwDm(byteArrayOutputStream, strZPJpxWz);
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (i10 == byteArray.length) {
                Lx1jI lx1jI = new Lx1jI(LNd998w.DEX_FILES, i10, byteArray, false);
                byteArrayOutputStream.close();
                return lx1jI;
            }
            throw RFQ3AA8.eLbhX59K("Expected size " + i10 + ", does not match actual size " + byteArray.length);
        } catch (Throwable th2) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public static byte[] ivfTYNl(int i10, AAnYcst aAnYcst) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            d3penA(byteArrayOutputStream, i10, aAnYcst);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th2) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public static AAnYcst[] jAM6dcNA(InputStream inputStream, byte[] bArr, byte[] bArr2, AAnYcst[] aAnYcstArr) {
        if (Arrays.equals(bArr, JQAVH.osx7Pl0E)) {
            if (Arrays.equals(JQAVH.eszJ2B0a, bArr2)) {
                throw RFQ3AA8.eLbhX59K("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            }
            return rtsRj(inputStream, bArr, aAnYcstArr);
        }
        if (Arrays.equals(bArr, JQAVH.dUI84)) {
            return n84TFkA9(inputStream, bArr2, aAnYcstArr);
        }
        throw RFQ3AA8.eLbhX59K("Unsupported meta version");
    }

    public static void jdF33N(OutputStream outputStream, AAnYcst aAnYcst) throws IOException {
        int[] iArr = aAnYcst.oZ7qYn;
        int length = iArr.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int i12 = iArr[i10];
            RFQ3AA8.mTWLV(outputStream, i12 - i11);
            i10++;
            i11 = i12;
        }
    }

    public static int mK94T(int i10) {
        return (i10 + 7) & (-8);
    }

    public static byte[] mTWLV(InputStream inputStream, byte[] bArr) {
        if (Arrays.equals(bArr, RFQ3AA8.zDWsfFRp(inputStream, bArr.length))) {
            return RFQ3AA8.zDWsfFRp(inputStream, JQAVH.aXYSYCVY.length);
        }
        throw RFQ3AA8.eLbhX59K("Invalid magic");
    }

    public static void myMyVU(OutputStream outputStream, AAnYcst[] aAnYcstArr) throws IOException {
        RFQ3AA8.mTWLV(outputStream, aAnYcstArr.length);
        for (AAnYcst aAnYcst : aAnYcstArr) {
            String strZPJpxWz = zPJpxWz(aAnYcst.eszJ2B0a, aAnYcst.aXYSYCVY, JQAVH.ivfTYNl);
            RFQ3AA8.mTWLV(outputStream, RFQ3AA8.qLLw0g(strZPJpxWz));
            RFQ3AA8.mTWLV(outputStream, aAnYcst.rjljd6i.size());
            RFQ3AA8.mTWLV(outputStream, aAnYcst.oZ7qYn.length);
            RFQ3AA8.rJCQt16(outputStream, aAnYcst.eLbhX59K);
            RFQ3AA8.uYRSwDm(outputStream, strZPJpxWz);
            Iterator it2 = aAnYcst.rjljd6i.keySet().iterator();
            while (it2.hasNext()) {
                RFQ3AA8.mTWLV(outputStream, ((Integer) it2.next()).intValue());
            }
            for (int i10 : aAnYcst.oZ7qYn) {
                RFQ3AA8.mTWLV(outputStream, i10);
            }
        }
    }

    public static AAnYcst[] n84TFkA9(InputStream inputStream, byte[] bArr, AAnYcst[] aAnYcstArr) throws IOException {
        int iOZ7qYn = RFQ3AA8.oZ7qYn(inputStream);
        byte[] bArrIvfTYNl = RFQ3AA8.ivfTYNl(inputStream, (int) RFQ3AA8.rjljd6i(inputStream), (int) RFQ3AA8.rjljd6i(inputStream));
        if (inputStream.read() > 0) {
            throw RFQ3AA8.eLbhX59K("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrIvfTYNl);
        try {
            AAnYcst[] aAnYcstArrBsO5Vo = bsO5Vo(byteArrayInputStream, bArr, iOZ7qYn, aAnYcstArr);
            byteArrayInputStream.close();
            return aAnYcstArrBsO5Vo;
        } catch (Throwable th2) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public static void nyeBEo(InputStream inputStream) {
        RFQ3AA8.oZ7qYn(inputStream);
        int iZPJpxWz = RFQ3AA8.zPJpxWz(inputStream);
        if (iZPJpxWz == 6 || iZPJpxWz == 7) {
            return;
        }
        while (iZPJpxWz > 0) {
            RFQ3AA8.zPJpxWz(inputStream);
            for (int iZPJpxWz2 = RFQ3AA8.zPJpxWz(inputStream); iZPJpxWz2 > 0; iZPJpxWz2--) {
                RFQ3AA8.oZ7qYn(inputStream);
            }
            iZPJpxWz--;
        }
    }

    public static String oZ7qYn(String str) {
        int iIndexOf = str.indexOf("!");
        if (iIndexOf < 0) {
            iIndexOf = str.indexOf(SFMiYa.COLON);
        }
        return iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
    }

    public static byte[] osx7Pl0E(AAnYcst aAnYcst) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            f4bPf(byteArrayOutputStream, aAnYcst);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th2) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public static AAnYcst[] oyaOvpOs(InputStream inputStream, int i10, AAnYcst[] aAnYcstArr) {
        if (inputStream.available() == 0) {
            return new AAnYcst[0];
        }
        if (i10 != aAnYcstArr.length) {
            throw RFQ3AA8.eLbhX59K("Mismatched number of dex files found in metadata");
        }
        String[] strArr = new String[i10];
        int[] iArr = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            int iOZ7qYn = RFQ3AA8.oZ7qYn(inputStream);
            iArr[i11] = RFQ3AA8.oZ7qYn(inputStream);
            strArr[i11] = RFQ3AA8.osx7Pl0E(inputStream, iOZ7qYn);
        }
        for (int i12 = 0; i12 < i10; i12++) {
            AAnYcst aAnYcst = aAnYcstArr[i12];
            if (!aAnYcst.aXYSYCVY.equals(strArr[i12])) {
                throw RFQ3AA8.eLbhX59K("Order of dexfiles in metadata did not match baseline");
            }
            int i13 = iArr[i12];
            aAnYcst.ivfTYNl = i13;
            aAnYcst.oZ7qYn = uYRSwDm(inputStream, i13);
        }
        return aAnYcstArr;
    }

    public static int q1ORKN(int i10, int i11) {
        return mK94T(Integer.bitCount(i10 & (-2)) * i11) / 8;
    }

    public static int qLLw0g(int i10) {
        return mK94T(i10 * 2) / 8;
    }

    public static void rJCQt16(InputStream inputStream, AAnYcst aAnYcst) {
        int iAvailable = inputStream.available() - aAnYcst.osx7Pl0E;
        int iOZ7qYn = 0;
        while (inputStream.available() > iAvailable) {
            iOZ7qYn += RFQ3AA8.oZ7qYn(inputStream);
            aAnYcst.rjljd6i.put(Integer.valueOf(iOZ7qYn), 1);
            for (int iOZ7qYn2 = RFQ3AA8.oZ7qYn(inputStream); iOZ7qYn2 > 0; iOZ7qYn2--) {
                nyeBEo(inputStream);
            }
        }
        if (inputStream.available() != iAvailable) {
            throw RFQ3AA8.eLbhX59K("Read too much data during profile line parse");
        }
    }

    public static AAnYcst rjljd6i(AAnYcst[] aAnYcstArr, String str) {
        if (aAnYcstArr.length <= 0) {
            return null;
        }
        String strOZ7qYn = oZ7qYn(str);
        for (int i10 = 0; i10 < aAnYcstArr.length; i10++) {
            if (aAnYcstArr[i10].aXYSYCVY.equals(strOZ7qYn)) {
                return aAnYcstArr[i10];
            }
        }
        return null;
    }

    public static AAnYcst[] rtsRj(InputStream inputStream, byte[] bArr, AAnYcst[] aAnYcstArr) throws IOException {
        if (!Arrays.equals(bArr, JQAVH.osx7Pl0E)) {
            throw RFQ3AA8.eLbhX59K("Unsupported meta version");
        }
        int iZPJpxWz = RFQ3AA8.zPJpxWz(inputStream);
        byte[] bArrIvfTYNl = RFQ3AA8.ivfTYNl(inputStream, (int) RFQ3AA8.rjljd6i(inputStream), (int) RFQ3AA8.rjljd6i(inputStream));
        if (inputStream.read() > 0) {
            throw RFQ3AA8.eLbhX59K("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrIvfTYNl);
        try {
            AAnYcst[] aAnYcstArrOyaOvpOs = oyaOvpOs(byteArrayInputStream, iZPJpxWz, aAnYcstArr);
            byteArrayInputStream.close();
            return aAnYcstArrOyaOvpOs;
        } catch (Throwable th2) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public static void sMxPLer(InputStream inputStream, AAnYcst aAnYcst) {
        BitSet bitSetValueOf = BitSet.valueOf(RFQ3AA8.zDWsfFRp(inputStream, RFQ3AA8.eszJ2B0a(aAnYcst.dUI84 * 2)));
        int i10 = 0;
        while (true) {
            int i11 = aAnYcst.dUI84;
            if (i10 >= i11) {
                return;
            }
            int iYxejkub = yxejkub(bitSetValueOf, i10, i11);
            if (iYxejkub != 0) {
                Integer num = (Integer) aAnYcst.rjljd6i.get(Integer.valueOf(i10));
                if (num == null) {
                    num = 0;
                }
                aAnYcst.rjljd6i.put(Integer.valueOf(i10), Integer.valueOf(iYxejkub | num.intValue()));
            }
            i10++;
        }
    }

    public static void sVizei(OutputStream outputStream, AAnYcst[] aAnYcstArr) throws IOException {
        int length;
        ArrayList arrayList = new ArrayList(3);
        ArrayList arrayList2 = new ArrayList(3);
        arrayList.add(gA0EO(aAnYcstArr));
        arrayList.add(eLbhX59K(aAnYcstArr));
        arrayList.add(zDWsfFRp(aAnYcstArr));
        long length2 = ((long) JQAVH.eszJ2B0a.length) + ((long) eszJ2B0a.length) + 4 + ((long) (arrayList.size() * 16));
        RFQ3AA8.rJCQt16(outputStream, arrayList.size());
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            Lx1jI lx1jI = (Lx1jI) arrayList.get(i10);
            RFQ3AA8.rJCQt16(outputStream, lx1jI.eszJ2B0a.getValue());
            RFQ3AA8.rJCQt16(outputStream, length2);
            if (lx1jI.zDWsfFRp) {
                byte[] bArr = lx1jI.eLbhX59K;
                long length3 = bArr.length;
                byte[] bArrAXYSYCVY = RFQ3AA8.aXYSYCVY(bArr);
                arrayList2.add(bArrAXYSYCVY);
                RFQ3AA8.rJCQt16(outputStream, bArrAXYSYCVY.length);
                RFQ3AA8.rJCQt16(outputStream, length3);
                length = bArrAXYSYCVY.length;
            } else {
                arrayList2.add(lx1jI.eLbhX59K);
                RFQ3AA8.rJCQt16(outputStream, lx1jI.eLbhX59K.length);
                RFQ3AA8.rJCQt16(outputStream, 0L);
                length = lx1jI.eLbhX59K.length;
            }
            length2 += (long) length;
        }
        for (int i11 = 0; i11 < arrayList2.size(); i11++) {
            outputStream.write((byte[]) arrayList2.get(i11));
        }
    }

    public static void sgXstV(OutputStream outputStream, AAnYcst[] aAnYcstArr) throws IOException {
        RFQ3AA8.jAM6dcNA(outputStream, aAnYcstArr.length);
        for (AAnYcst aAnYcst : aAnYcstArr) {
            int size = aAnYcst.rjljd6i.size() * 4;
            String strZPJpxWz = zPJpxWz(aAnYcst.eszJ2B0a, aAnYcst.aXYSYCVY, JQAVH.zDWsfFRp);
            RFQ3AA8.mTWLV(outputStream, RFQ3AA8.qLLw0g(strZPJpxWz));
            RFQ3AA8.mTWLV(outputStream, aAnYcst.oZ7qYn.length);
            RFQ3AA8.rJCQt16(outputStream, size);
            RFQ3AA8.rJCQt16(outputStream, aAnYcst.eLbhX59K);
            RFQ3AA8.uYRSwDm(outputStream, strZPJpxWz);
            Iterator it2 = aAnYcst.rjljd6i.keySet().iterator();
            while (it2.hasNext()) {
                RFQ3AA8.mTWLV(outputStream, ((Integer) it2.next()).intValue());
                RFQ3AA8.mTWLV(outputStream, 0);
            }
            for (int i10 : aAnYcst.oZ7qYn) {
                RFQ3AA8.mTWLV(outputStream, i10);
            }
        }
    }

    public static int uTIfLNK0(int i10, int i11, int i12) {
        if (i10 == 1) {
            throw RFQ3AA8.eLbhX59K("HOT methods are not stored in the bitmap");
        }
        if (i10 == 2) {
            return i11;
        }
        if (i10 == 4) {
            return i11 + i12;
        }
        throw RFQ3AA8.eLbhX59K("Unexpected flag: " + i10);
    }

    public static int[] uYRSwDm(InputStream inputStream, int i10) {
        int[] iArr = new int[i10];
        int iOZ7qYn = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            iOZ7qYn += RFQ3AA8.oZ7qYn(inputStream);
            iArr[i11] = iOZ7qYn;
        }
        return iArr;
    }

    public static boolean wtGiK9b(OutputStream outputStream, byte[] bArr, AAnYcst[] aAnYcstArr) throws IOException {
        if (Arrays.equals(bArr, JQAVH.eszJ2B0a)) {
            fIz14cTt(outputStream, aAnYcstArr);
            return true;
        }
        if (Arrays.equals(bArr, JQAVH.aXYSYCVY)) {
            aNB31q(outputStream, aAnYcstArr);
            return true;
        }
        if (Arrays.equals(bArr, JQAVH.zDWsfFRp)) {
            sgXstV(outputStream, aAnYcstArr);
            return true;
        }
        if (Arrays.equals(bArr, JQAVH.eLbhX59K)) {
            ydGaB1bU(outputStream, aAnYcstArr);
            return true;
        }
        if (!Arrays.equals(bArr, JQAVH.ivfTYNl)) {
            return false;
        }
        myMyVU(outputStream, aAnYcstArr);
        return true;
    }

    public static void ydGaB1bU(OutputStream outputStream, AAnYcst[] aAnYcstArr) throws IOException {
        byte[] bArrAXYSYCVY = aXYSYCVY(aAnYcstArr, JQAVH.eLbhX59K);
        RFQ3AA8.jAM6dcNA(outputStream, aAnYcstArr.length);
        RFQ3AA8.uTIfLNK0(outputStream, bArrAXYSYCVY);
    }

    public static int yxejkub(BitSet bitSet, int i10, int i11) {
        int i12 = bitSet.get(uTIfLNK0(2, i10, i11)) ? 2 : 0;
        return bitSet.get(uTIfLNK0(4, i10, i11)) ? i12 | 4 : i12;
    }

    public static void z3luKc(OutputStream outputStream, AAnYcst aAnYcst) throws IOException {
        f4bPf(outputStream, aAnYcst);
        jdF33N(outputStream, aAnYcst);
        ceTXybVl(outputStream, aAnYcst);
    }

    public static Lx1jI zDWsfFRp(AAnYcst[] aAnYcstArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i10 = 0;
        for (int i11 = 0; i11 < aAnYcstArr.length; i11++) {
            try {
                AAnYcst aAnYcst = aAnYcstArr[i11];
                int iEszJ2B0a = eszJ2B0a(aAnYcst);
                byte[] bArrIvfTYNl = ivfTYNl(iEszJ2B0a, aAnYcst);
                byte[] bArrOsx7Pl0E = osx7Pl0E(aAnYcst);
                RFQ3AA8.mTWLV(byteArrayOutputStream, i11);
                int length = bArrIvfTYNl.length + 2 + bArrOsx7Pl0E.length;
                RFQ3AA8.rJCQt16(byteArrayOutputStream, length);
                RFQ3AA8.mTWLV(byteArrayOutputStream, iEszJ2B0a);
                byteArrayOutputStream.write(bArrIvfTYNl);
                byteArrayOutputStream.write(bArrOsx7Pl0E);
                i10 = i10 + 6 + length;
            } catch (Throwable th2) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (i10 == byteArray.length) {
            Lx1jI lx1jI = new Lx1jI(LNd998w.METHODS, i10, byteArray, true);
            byteArrayOutputStream.close();
            return lx1jI;
        }
        throw RFQ3AA8.eLbhX59K("Expected size " + i10 + ", does not match actual size " + byteArray.length);
    }

    public static String zPJpxWz(String str, String str2, byte[] bArr) {
        String strEszJ2B0a = JQAVH.eszJ2B0a(bArr);
        if (str.length() <= 0) {
            return dUI84(str2, strEszJ2B0a);
        }
        if (str2.equals("classes.dex")) {
            return str;
        }
        if (str2.contains("!") || str2.contains(SFMiYa.COLON)) {
            return dUI84(str2, strEszJ2B0a);
        }
        if (str2.endsWith(".apk")) {
            return str2;
        }
        return str + JQAVH.eszJ2B0a(bArr) + str2;
    }
}
