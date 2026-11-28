package rzlbzik;

import com.google.common.base.O5Z56VT6;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Objects;
import kotlin.UByte;
import kotlin.io.ConstantsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class MY3jR {
    public static final MY3jR eszJ2B0a = new RFQ3AA8("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", '=');
    public static final MY3jR aXYSYCVY = new RFQ3AA8("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_", '=');
    public static final MY3jR eLbhX59K = new N1vNRFSd("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567", '=');
    public static final MY3jR zDWsfFRp = new N1vNRFSd("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV", '=');
    public static final MY3jR ivfTYNl = new AAnYcst("base16()", "0123456789ABCDEF");

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends N1vNRFSd {
        public final char[] oZ7qYn;

        public AAnYcst(String str, String str2) {
            this(new C2226MY3jR(str, str2.toCharArray()));
        }

        @Override // rzlbzik.MY3jR.N1vNRFSd, rzlbzik.MY3jR
        public void dUI84(Appendable appendable, byte[] bArr, int i10, int i11) throws IOException {
            O5Z56VT6.uYRSwDm(appendable);
            O5Z56VT6.jAM6dcNA(i10, i10 + i11, bArr.length);
            for (int i12 = 0; i12 < i11; i12++) {
                int i13 = bArr[i10 + i12] & UByte.MAX_VALUE;
                appendable.append(this.oZ7qYn[i13]);
                appendable.append(this.oZ7qYn[i13 | 256]);
            }
        }

        @Override // rzlbzik.MY3jR.N1vNRFSd, rzlbzik.MY3jR
        public int zDWsfFRp(byte[] bArr, CharSequence charSequence) throws LNd998w {
            O5Z56VT6.uYRSwDm(bArr);
            if (charSequence.length() % 2 == 1) {
                throw new LNd998w("Invalid input length " + charSequence.length());
            }
            int i10 = 0;
            int i11 = 0;
            while (i10 < charSequence.length()) {
                bArr[i11] = (byte) ((this.osx7Pl0E.eLbhX59K(charSequence.charAt(i10)) << 4) | this.osx7Pl0E.eLbhX59K(charSequence.charAt(i10 + 1)));
                i10 += 2;
                i11++;
            }
            return i11;
        }

        public AAnYcst(C2226MY3jR c2226MY3jR) {
            super(c2226MY3jR, null);
            this.oZ7qYn = new char[ConstantsKt.MINIMUM_BLOCK_SIZE];
            O5Z56VT6.zDWsfFRp(c2226MY3jR.aXYSYCVY.length == 16);
            for (int i10 = 0; i10 < 256; i10++) {
                this.oZ7qYn[i10] = c2226MY3jR.zDWsfFRp(i10 >>> 4);
                this.oZ7qYn[i10 | 256] = c2226MY3jR.zDWsfFRp(i10 & 15);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends IOException {
        public LNd998w(String str) {
            super(str);
        }
    }

    /* JADX INFO: renamed from: rzlbzik.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2226MY3jR {
        public final char[] aXYSYCVY;
        public final byte[] dUI84;
        public final int eLbhX59K;
        public final String eszJ2B0a;
        public final int ivfTYNl;
        public final boolean[] oZ7qYn;
        public final int osx7Pl0E;
        public final boolean rjljd6i;
        public final int zDWsfFRp;

        public C2226MY3jR(String str, char[] cArr) {
            this(str, cArr, aXYSYCVY(cArr), false);
        }

        public static byte[] aXYSYCVY(char[] cArr) {
            byte[] bArr = new byte[128];
            Arrays.fill(bArr, (byte) -1);
            for (int i10 = 0; i10 < cArr.length; i10++) {
                char c10 = cArr[i10];
                boolean z10 = true;
                O5Z56VT6.osx7Pl0E(c10 < 128, "Non-ASCII character: %s", c10);
                if (bArr[c10] != -1) {
                    z10 = false;
                }
                O5Z56VT6.osx7Pl0E(z10, "Duplicate character: %s", c10);
                bArr[c10] = (byte) i10;
            }
            return bArr;
        }

        public int eLbhX59K(char c10) throws LNd998w {
            if (c10 > 127) {
                throw new LNd998w("Unrecognized character: 0x" + Integer.toHexString(c10));
            }
            byte b10 = this.dUI84[c10];
            if (b10 != -1) {
                return b10;
            }
            if (c10 <= ' ' || c10 == 127) {
                throw new LNd998w("Unrecognized character: 0x" + Integer.toHexString(c10));
            }
            throw new LNd998w("Unrecognized character: " + c10);
        }

        public boolean equals(Object obj) {
            if (obj instanceof C2226MY3jR) {
                C2226MY3jR c2226MY3jR = (C2226MY3jR) obj;
                if (this.rjljd6i == c2226MY3jR.rjljd6i && Arrays.equals(this.aXYSYCVY, c2226MY3jR.aXYSYCVY)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Arrays.hashCode(this.aXYSYCVY) + (this.rjljd6i ? 1231 : 1237);
        }

        public boolean ivfTYNl(int i10) {
            return this.oZ7qYn[i10 % this.ivfTYNl];
        }

        public boolean osx7Pl0E(char c10) {
            byte[] bArr = this.dUI84;
            return c10 < bArr.length && bArr[c10] != -1;
        }

        public String toString() {
            return this.eszJ2B0a;
        }

        public char zDWsfFRp(int i10) {
            return this.aXYSYCVY[i10];
        }

        public C2226MY3jR(String str, char[] cArr, byte[] bArr, boolean z10) {
            this.eszJ2B0a = (String) O5Z56VT6.uYRSwDm(str);
            this.aXYSYCVY = (char[]) O5Z56VT6.uYRSwDm(cArr);
            try {
                int iIvfTYNl = lv5gyuq.MY3jR.ivfTYNl(cArr.length, RoundingMode.UNNECESSARY);
                this.zDWsfFRp = iIvfTYNl;
                int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(iIvfTYNl);
                int i10 = 1 << (3 - iNumberOfTrailingZeros);
                this.ivfTYNl = i10;
                this.osx7Pl0E = iIvfTYNl >> iNumberOfTrailingZeros;
                this.eLbhX59K = cArr.length - 1;
                this.dUI84 = bArr;
                boolean[] zArr = new boolean[i10];
                for (int i11 = 0; i11 < this.osx7Pl0E; i11++) {
                    zArr[lv5gyuq.MY3jR.aXYSYCVY(i11 * 8, this.zDWsfFRp, RoundingMode.CEILING)] = true;
                }
                this.oZ7qYn = zArr;
                this.rjljd6i = z10;
            } catch (ArithmeticException e10) {
                throw new IllegalArgumentException("Illegal alphabet length " + cArr.length, e10);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class N1vNRFSd extends MY3jR {
        public final Character dUI84;
        public final C2226MY3jR osx7Pl0E;

        public N1vNRFSd(String str, String str2, Character ch2) {
            this(new C2226MY3jR(str, str2.toCharArray()), ch2);
        }

        @Override // rzlbzik.MY3jR
        public void dUI84(Appendable appendable, byte[] bArr, int i10, int i11) throws IOException {
            O5Z56VT6.uYRSwDm(appendable);
            O5Z56VT6.jAM6dcNA(i10, i10 + i11, bArr.length);
            int i12 = 0;
            while (i12 < i11) {
                q1ORKN(appendable, bArr, i10 + i12, Math.min(this.osx7Pl0E.osx7Pl0E, i11 - i12));
                i12 += this.osx7Pl0E.osx7Pl0E;
            }
        }

        public boolean equals(Object obj) {
            if (obj instanceof N1vNRFSd) {
                N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
                if (this.osx7Pl0E.equals(n1vNRFSd.osx7Pl0E) && Objects.equals(this.dUI84, n1vNRFSd.dUI84)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return this.osx7Pl0E.hashCode() ^ Objects.hashCode(this.dUI84);
        }

        public void q1ORKN(Appendable appendable, byte[] bArr, int i10, int i11) throws IOException {
            O5Z56VT6.uYRSwDm(appendable);
            O5Z56VT6.jAM6dcNA(i10, i10 + i11, bArr.length);
            int i12 = 0;
            O5Z56VT6.zDWsfFRp(i11 <= this.osx7Pl0E.osx7Pl0E);
            long j10 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                j10 = (j10 | ((long) (bArr[i10 + i13] & UByte.MAX_VALUE))) << 8;
            }
            int i14 = ((i11 + 1) * 8) - this.osx7Pl0E.zDWsfFRp;
            while (i12 < i11 * 8) {
                C2226MY3jR c2226MY3jR = this.osx7Pl0E;
                appendable.append(c2226MY3jR.zDWsfFRp(((int) (j10 >>> (i14 - i12))) & c2226MY3jR.eLbhX59K));
                i12 += this.osx7Pl0E.zDWsfFRp;
            }
            if (this.dUI84 != null) {
                while (i12 < this.osx7Pl0E.osx7Pl0E * 8) {
                    appendable.append(this.dUI84.charValue());
                    i12 += this.osx7Pl0E.zDWsfFRp;
                }
            }
        }

        @Override // rzlbzik.MY3jR
        public CharSequence qLLw0g(CharSequence charSequence) {
            O5Z56VT6.uYRSwDm(charSequence);
            Character ch2 = this.dUI84;
            if (ch2 == null) {
                return charSequence;
            }
            char cCharValue = ch2.charValue();
            int length = charSequence.length() - 1;
            while (length >= 0 && charSequence.charAt(length) == cCharValue) {
                length--;
            }
            return charSequence.subSequence(0, length + 1);
        }

        @Override // rzlbzik.MY3jR
        public int rjljd6i(int i10) {
            return (int) (((((long) this.osx7Pl0E.zDWsfFRp) * ((long) i10)) + 7) / 8);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("BaseEncoding.");
            sb2.append(this.osx7Pl0E);
            if (8 % this.osx7Pl0E.zDWsfFRp != 0) {
                if (this.dUI84 == null) {
                    sb2.append(".omitPadding()");
                } else {
                    sb2.append(".withPadChar('");
                    sb2.append(this.dUI84);
                    sb2.append("')");
                }
            }
            return sb2.toString();
        }

        @Override // rzlbzik.MY3jR
        public int zDWsfFRp(byte[] bArr, CharSequence charSequence) throws LNd998w {
            C2226MY3jR c2226MY3jR;
            O5Z56VT6.uYRSwDm(bArr);
            CharSequence charSequenceQLLw0g = qLLw0g(charSequence);
            if (!this.osx7Pl0E.ivfTYNl(charSequenceQLLw0g.length())) {
                throw new LNd998w("Invalid input length " + charSequenceQLLw0g.length());
            }
            int i10 = 0;
            int i11 = 0;
            while (i10 < charSequenceQLLw0g.length()) {
                long jELbhX59K = 0;
                int i12 = 0;
                int i13 = 0;
                while (true) {
                    c2226MY3jR = this.osx7Pl0E;
                    if (i12 >= c2226MY3jR.ivfTYNl) {
                        break;
                    }
                    jELbhX59K <<= c2226MY3jR.zDWsfFRp;
                    if (i10 + i12 < charSequenceQLLw0g.length()) {
                        jELbhX59K |= (long) this.osx7Pl0E.eLbhX59K(charSequenceQLLw0g.charAt(i13 + i10));
                        i13++;
                    }
                    i12++;
                }
                int i14 = c2226MY3jR.osx7Pl0E;
                int i15 = (i14 * 8) - (i13 * c2226MY3jR.zDWsfFRp);
                int i16 = (i14 - 1) * 8;
                while (i16 >= i15) {
                    bArr[i11] = (byte) ((jELbhX59K >>> i16) & 255);
                    i16 -= 8;
                    i11++;
                }
                i10 += this.osx7Pl0E.ivfTYNl;
            }
            return i11;
        }

        @Override // rzlbzik.MY3jR
        public int zPJpxWz(int i10) {
            C2226MY3jR c2226MY3jR = this.osx7Pl0E;
            return c2226MY3jR.ivfTYNl * lv5gyuq.MY3jR.aXYSYCVY(i10, c2226MY3jR.osx7Pl0E, RoundingMode.CEILING);
        }

        public N1vNRFSd(C2226MY3jR c2226MY3jR, Character ch2) {
            this.osx7Pl0E = (C2226MY3jR) O5Z56VT6.uYRSwDm(c2226MY3jR);
            O5Z56VT6.zPJpxWz(ch2 == null || !c2226MY3jR.osx7Pl0E(ch2.charValue()), "Padding character %s was already in alphabet", ch2);
            this.dUI84 = ch2;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends N1vNRFSd {
        public RFQ3AA8(String str, String str2, Character ch2) {
            this(new C2226MY3jR(str, str2.toCharArray()), ch2);
        }

        @Override // rzlbzik.MY3jR.N1vNRFSd, rzlbzik.MY3jR
        public void dUI84(Appendable appendable, byte[] bArr, int i10, int i11) throws IOException {
            O5Z56VT6.uYRSwDm(appendable);
            int i12 = i10 + i11;
            O5Z56VT6.jAM6dcNA(i10, i12, bArr.length);
            while (i11 >= 3) {
                int i13 = i10 + 2;
                int i14 = ((bArr[i10 + 1] & UByte.MAX_VALUE) << 8) | ((bArr[i10] & UByte.MAX_VALUE) << 16);
                i10 += 3;
                int i15 = i14 | (bArr[i13] & UByte.MAX_VALUE);
                appendable.append(this.osx7Pl0E.zDWsfFRp(i15 >>> 18));
                appendable.append(this.osx7Pl0E.zDWsfFRp((i15 >>> 12) & 63));
                appendable.append(this.osx7Pl0E.zDWsfFRp((i15 >>> 6) & 63));
                appendable.append(this.osx7Pl0E.zDWsfFRp(i15 & 63));
                i11 -= 3;
            }
            if (i10 < i12) {
                q1ORKN(appendable, bArr, i10, i12 - i10);
            }
        }

        @Override // rzlbzik.MY3jR.N1vNRFSd, rzlbzik.MY3jR
        public int zDWsfFRp(byte[] bArr, CharSequence charSequence) throws LNd998w {
            O5Z56VT6.uYRSwDm(bArr);
            CharSequence charSequenceQLLw0g = qLLw0g(charSequence);
            if (!this.osx7Pl0E.ivfTYNl(charSequenceQLLw0g.length())) {
                throw new LNd998w("Invalid input length " + charSequenceQLLw0g.length());
            }
            int i10 = 0;
            int i11 = 0;
            while (i10 < charSequenceQLLw0g.length()) {
                int i12 = i10 + 2;
                int iELbhX59K = (this.osx7Pl0E.eLbhX59K(charSequenceQLLw0g.charAt(i10)) << 18) | (this.osx7Pl0E.eLbhX59K(charSequenceQLLw0g.charAt(i10 + 1)) << 12);
                int i13 = i11 + 1;
                bArr[i11] = (byte) (iELbhX59K >>> 16);
                if (i12 < charSequenceQLLw0g.length()) {
                    int i14 = i10 + 3;
                    int iELbhX59K2 = iELbhX59K | (this.osx7Pl0E.eLbhX59K(charSequenceQLLw0g.charAt(i12)) << 6);
                    int i15 = i11 + 2;
                    bArr[i13] = (byte) ((iELbhX59K2 >>> 8) & 255);
                    if (i14 < charSequenceQLLw0g.length()) {
                        i10 += 4;
                        i11 += 3;
                        bArr[i15] = (byte) ((iELbhX59K2 | this.osx7Pl0E.eLbhX59K(charSequenceQLLw0g.charAt(i14))) & 255);
                    } else {
                        i11 = i15;
                        i10 = i14;
                    }
                } else {
                    i11 = i13;
                    i10 = i12;
                }
            }
            return i11;
        }

        public RFQ3AA8(C2226MY3jR c2226MY3jR, Character ch2) {
            super(c2226MY3jR, ch2);
            O5Z56VT6.zDWsfFRp(c2226MY3jR.aXYSYCVY.length == 64);
        }
    }

    public static MY3jR eszJ2B0a() {
        return aXYSYCVY;
    }

    public static byte[] oZ7qYn(byte[] bArr, int i10) {
        if (i10 == bArr.length) {
            return bArr;
        }
        byte[] bArr2 = new byte[i10];
        System.arraycopy(bArr, 0, bArr2, 0, i10);
        return bArr2;
    }

    public final byte[] aXYSYCVY(CharSequence charSequence) {
        try {
            return eLbhX59K(charSequence);
        } catch (LNd998w e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public abstract void dUI84(Appendable appendable, byte[] bArr, int i10, int i11);

    public final byte[] eLbhX59K(CharSequence charSequence) {
        CharSequence charSequenceQLLw0g = qLLw0g(charSequence);
        byte[] bArr = new byte[rjljd6i(charSequenceQLLw0g.length())];
        return oZ7qYn(bArr, zDWsfFRp(bArr, charSequenceQLLw0g));
    }

    public String ivfTYNl(byte[] bArr) {
        return osx7Pl0E(bArr, 0, bArr.length);
    }

    public final String osx7Pl0E(byte[] bArr, int i10, int i11) {
        O5Z56VT6.jAM6dcNA(i10, i10 + i11, bArr.length);
        StringBuilder sb2 = new StringBuilder(zPJpxWz(i11));
        try {
            dUI84(sb2, bArr, i10, i11);
            return sb2.toString();
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }

    public abstract CharSequence qLLw0g(CharSequence charSequence);

    public abstract int rjljd6i(int i10);

    public abstract int zDWsfFRp(byte[] bArr, CharSequence charSequence);

    public abstract int zPJpxWz(int i10);
}
