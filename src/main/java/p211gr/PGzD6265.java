package p211gr;

import java.io.ByteArrayOutputStream;
import java.math.BigInteger;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: classes5.dex */
public class PGzD6265 extends RkdvoZ {
    public static final UvR31Td gmzPK = new MY3jR(PGzD6265.class, 13);
    public static final ConcurrentMap zYD7SXW6 = new ConcurrentHashMap();
    public final byte[] njNibPNp;
    public String vo5p9AUA;

    public static class MY3jR extends UvR31Td {
        public MY3jR(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // p211gr.UvR31Td
        public RkdvoZ zDWsfFRp(BcXKTU bcXKTU) {
            return PGzD6265.fk0tr(bcXKTU.egsKh(), false);
        }
    }

    public PGzD6265(byte[] bArr, String str) {
        this.njNibPNp = bArr;
        this.vo5p9AUA = str;
    }

    public static void aNB31q(ByteArrayOutputStream byteArrayOutputStream, BigInteger bigInteger) {
        int iBitLength = (bigInteger.bitLength() + 6) / 7;
        if (iBitLength == 0) {
            byteArrayOutputStream.write(0);
            return;
        }
        byte[] bArr = new byte[iBitLength];
        int i10 = iBitLength - 1;
        for (int i11 = i10; i11 >= 0; i11--) {
            bArr[i11] = (byte) (bigInteger.intValue() | 128);
            bigInteger = bigInteger.shiftRight(7);
        }
        bArr[i10] = (byte) (bArr[i10] & ByteCompanionObject.MAX_VALUE);
        byteArrayOutputStream.write(bArr, 0, iBitLength);
    }

    public static boolean ceTXybVl(byte[] bArr) {
        if (bArr.length < 1) {
            return false;
        }
        boolean z10 = true;
        for (int i10 = 0; i10 < bArr.length; i10++) {
            if (z10 && (bArr[i10] & UByte.MAX_VALUE) == 128) {
                return false;
            }
            z10 = (bArr[i10] & ByteCompanionObject.MIN_VALUE) == 0;
        }
        return z10;
    }

    public static boolean d3penA(String str, int i10) {
        int length = str.length();
        int i11 = 0;
        while (true) {
            int i12 = length - 1;
            if (i12 < i10) {
                return i11 != 0 && (i11 <= 1 || str.charAt(length) != '0');
            }
            char cCharAt = str.charAt(i12);
            if (cCharAt == '.') {
                if (i11 == 0 || (i11 > 1 && str.charAt(length) == '0')) {
                    return false;
                }
                i11 = 0;
            } else {
                if ('0' > cCharAt || cCharAt > '9') {
                    return false;
                }
                i11++;
            }
            length = i12;
        }
    }

    public static PGzD6265 fk0tr(byte[] bArr, boolean z10) {
        nyeBEo(bArr.length);
        PGzD6265 pGzD6265 = (PGzD6265) zYD7SXW6.get(new JmXmcSi.AAnYcst(bArr));
        if (pGzD6265 != null) {
            return pGzD6265;
        }
        if (!ceTXybVl(bArr)) {
            throw new IllegalArgumentException("invalid relative OID contents");
        }
        if (z10) {
            bArr = wt.MY3jR.oZ7qYn(bArr);
        }
        return new PGzD6265(bArr, null);
    }

    public static String myMyVU(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        boolean z10 = true;
        BigInteger bigIntegerShiftLeft = null;
        long j10 = 0;
        for (int i10 = 0; i10 != bArr.length; i10++) {
            byte b10 = bArr[i10];
            if (j10 <= 72057594037927808L) {
                long j11 = j10 + ((long) (b10 & ByteCompanionObject.MAX_VALUE));
                if ((b10 & ByteCompanionObject.MIN_VALUE) == 0) {
                    if (z10) {
                        z10 = false;
                    } else {
                        stringBuffer.append('.');
                    }
                    stringBuffer.append(j11);
                    j10 = 0;
                } else {
                    j10 = j11 << 7;
                }
            } else {
                if (bigIntegerShiftLeft == null) {
                    bigIntegerShiftLeft = BigInteger.valueOf(j10);
                }
                BigInteger bigIntegerOr = bigIntegerShiftLeft.or(BigInteger.valueOf(b10 & ByteCompanionObject.MAX_VALUE));
                if ((b10 & ByteCompanionObject.MIN_VALUE) == 0) {
                    if (z10) {
                        z10 = false;
                    } else {
                        stringBuffer.append('.');
                    }
                    stringBuffer.append(bigIntegerOr);
                    bigIntegerShiftLeft = null;
                    j10 = 0;
                } else {
                    bigIntegerShiftLeft = bigIntegerOr.shiftLeft(7);
                }
            }
        }
        return stringBuffer.toString();
    }

    public static void nyeBEo(int i10) {
        if (i10 > 4096) {
            throw new IllegalArgumentException("exceeded relative OID contents length limit");
        }
    }

    public static byte[] sgXstV(String str) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Wl27nX2 wl27nX2 = new Wl27nX2(str);
        while (wl27nX2.eszJ2B0a()) {
            String strAXYSYCVY = wl27nX2.aXYSYCVY();
            if (strAXYSYCVY.length() <= 18) {
                ydGaB1bU(byteArrayOutputStream, Long.parseLong(strAXYSYCVY));
            } else {
                aNB31q(byteArrayOutputStream, new BigInteger(strAXYSYCVY));
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static void wtGiK9b(String str) {
        if (str == null) {
            throw new NullPointerException("'identifier' cannot be null");
        }
        if (str.length() > 16383) {
            throw new IllegalArgumentException("exceeded relative OID contents length limit");
        }
        if (d3penA(str, 0)) {
            return;
        }
        throw new IllegalArgumentException("string " + str + " not a valid relative OID");
    }

    public static void ydGaB1bU(ByteArrayOutputStream byteArrayOutputStream, long j10) {
        byte[] bArr = new byte[9];
        int i10 = 8;
        bArr[8] = (byte) (((int) j10) & 127);
        while (j10 >= 128) {
            j10 >>= 7;
            i10--;
            bArr[i10] = (byte) (((int) j10) | 128);
        }
        byteArrayOutputStream.write(bArr, i10, 9 - i10);
    }

    @Override // p211gr.RkdvoZ
    public boolean dUI84() {
        return false;
    }

    public synchronized String egsKh() {
        try {
            if (this.vo5p9AUA == null) {
                this.vo5p9AUA = myMyVU(this.njNibPNp);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.vo5p9AUA;
    }

    @Override // p211gr.RkdvoZ, p211gr.O5Z56VT6
    public int hashCode() {
        return wt.MY3jR.z3luKc(this.njNibPNp);
    }

    @Override // p211gr.RkdvoZ
    public void ivfTYNl(H8UuVVi h8UuVVi, boolean z10) {
        h8UuVVi.yxejkub(z10, 13, this.njNibPNp);
    }

    @Override // p211gr.RkdvoZ
    public int q1ORKN(boolean z10) {
        return H8UuVVi.dUI84(z10, this.njNibPNp.length);
    }

    public String toString() {
        return egsKh();
    }

    @Override // p211gr.RkdvoZ
    public boolean zDWsfFRp(RkdvoZ rkdvoZ) {
        if (this == rkdvoZ) {
            return true;
        }
        if (rkdvoZ instanceof PGzD6265) {
            return wt.MY3jR.eLbhX59K(this.njNibPNp, ((PGzD6265) rkdvoZ).njNibPNp);
        }
        return false;
    }
}
