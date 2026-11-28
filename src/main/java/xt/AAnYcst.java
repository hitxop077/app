package xt;

import java.io.IOException;
import java.io.OutputStream;
import kotlin.UByte;
import kotlin.io.encoding.Base64;

/* JADX INFO: loaded from: classes5.dex */
public class AAnYcst implements LNd998w {
    public final byte[] eszJ2B0a = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
    public byte aXYSYCVY = Base64.padSymbol;
    public final byte[] eLbhX59K = new byte[128];

    public AAnYcst() {
        zDWsfFRp();
    }

    public int aXYSYCVY(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        int i13 = (i10 + i11) - 2;
        int i14 = i10;
        int i15 = i12;
        while (i14 < i13) {
            byte b10 = bArr[i14];
            int i16 = i14 + 2;
            int i17 = bArr[i14 + 1] & UByte.MAX_VALUE;
            i14 += 3;
            byte b11 = bArr[i16];
            int i18 = b11 & UByte.MAX_VALUE;
            byte[] bArr3 = this.eszJ2B0a;
            bArr2[i15] = bArr3[(b10 >>> 2) & 63];
            bArr2[i15 + 1] = bArr3[((b10 << 4) | (i17 >>> 4)) & 63];
            int i19 = i15 + 3;
            bArr2[i15 + 2] = bArr3[((i17 << 2) | (i18 >>> 6)) & 63];
            i15 += 4;
            bArr2[i19] = bArr3[b11 & 63];
        }
        int i20 = i11 - (i14 - i10);
        if (i20 == 1) {
            int i21 = bArr[i14] & UByte.MAX_VALUE;
            byte[] bArr4 = this.eszJ2B0a;
            bArr2[i15] = bArr4[(i21 >>> 2) & 63];
            bArr2[i15 + 1] = bArr4[(i21 << 4) & 63];
            int i22 = i15 + 3;
            byte b12 = this.aXYSYCVY;
            bArr2[i15 + 2] = b12;
            i15 += 4;
            bArr2[i22] = b12;
        } else if (i20 == 2) {
            int i23 = bArr[i14] & UByte.MAX_VALUE;
            int i24 = bArr[i14 + 1] & UByte.MAX_VALUE;
            byte[] bArr5 = this.eszJ2B0a;
            bArr2[i15] = bArr5[(i23 >>> 2) & 63];
            bArr2[i15 + 1] = bArr5[((i23 << 4) | (i24 >>> 4)) & 63];
            int i25 = i15 + 3;
            bArr2[i15 + 2] = bArr5[(i24 << 2) & 63];
            i15 += 4;
            bArr2[i25] = this.aXYSYCVY;
        }
        return i15 - i12;
    }

    @Override // xt.LNd998w
    public int decode(String str, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[54];
        int length = str.length();
        while (length > 0 && eLbhX59K(str.charAt(length - 1))) {
            length--;
        }
        if (length == 0) {
            return 0;
        }
        int i10 = length;
        int i11 = 0;
        while (i10 > 0 && i11 != 4) {
            if (!eLbhX59K(str.charAt(i10 - 1))) {
                i11++;
            }
            i10--;
        }
        int iIvfTYNl = ivfTYNl(str, 0, i10);
        int i12 = 0;
        int i13 = 0;
        while (iIvfTYNl < i10) {
            int i14 = iIvfTYNl + 1;
            byte b10 = this.eLbhX59K[str.charAt(iIvfTYNl)];
            int iIvfTYNl2 = ivfTYNl(str, i14, i10);
            int i15 = iIvfTYNl2 + 1;
            byte b11 = this.eLbhX59K[str.charAt(iIvfTYNl2)];
            int iIvfTYNl3 = ivfTYNl(str, i15, i10);
            int i16 = iIvfTYNl3 + 1;
            byte b12 = this.eLbhX59K[str.charAt(iIvfTYNl3)];
            int iIvfTYNl4 = ivfTYNl(str, i16, i10);
            int i17 = iIvfTYNl4 + 1;
            byte b13 = this.eLbhX59K[str.charAt(iIvfTYNl4)];
            if ((b10 | b11 | b12 | b13) < 0) {
                throw new IOException("invalid characters encountered in base64 data");
            }
            bArr[i12] = (byte) ((b10 << 2) | (b11 >> 4));
            int i18 = i12 + 2;
            bArr[i12 + 1] = (byte) ((b11 << 4) | (b12 >> 2));
            i12 += 3;
            bArr[i18] = (byte) ((b12 << 6) | b13);
            i13 += 3;
            if (i12 == 54) {
                outputStream.write(bArr);
                i12 = 0;
            }
            iIvfTYNl = ivfTYNl(str, i17, i10);
        }
        if (i12 > 0) {
            outputStream.write(bArr, 0, i12);
        }
        int iIvfTYNl5 = ivfTYNl(str, iIvfTYNl, length);
        int iIvfTYNl6 = ivfTYNl(str, iIvfTYNl5 + 1, length);
        int iIvfTYNl7 = ivfTYNl(str, iIvfTYNl6 + 1, length);
        return i13 + eszJ2B0a(outputStream, str.charAt(iIvfTYNl5), str.charAt(iIvfTYNl6), str.charAt(iIvfTYNl7), str.charAt(ivfTYNl(str, iIvfTYNl7 + 1, length)));
    }

    public final boolean eLbhX59K(char c10) {
        return c10 == '\n' || c10 == '\r' || c10 == '\t' || c10 == ' ';
    }

    @Override // xt.LNd998w
    public int encode(byte[] bArr, int i10, int i11, OutputStream outputStream) throws IOException {
        if (i11 < 0) {
            return 0;
        }
        byte[] bArr2 = new byte[72];
        int i12 = i10;
        int i13 = i11;
        while (i13 > 0) {
            int iMin = Math.min(54, i13);
            byte[] bArr3 = bArr;
            outputStream.write(bArr2, 0, aXYSYCVY(bArr3, i12, iMin, bArr2, 0));
            i12 += iMin;
            i13 -= iMin;
            bArr = bArr3;
        }
        return ((i11 + 2) / 3) * 4;
    }

    public final int eszJ2B0a(OutputStream outputStream, char c10, char c11, char c12, char c13) throws IOException {
        char c14 = this.aXYSYCVY;
        if (c12 == c14) {
            if (c13 != c14) {
                throw new IOException("invalid characters encountered at end of base64 data");
            }
            byte[] bArr = this.eLbhX59K;
            byte b10 = bArr[c10];
            byte b11 = bArr[c11];
            if ((b10 | b11) < 0) {
                throw new IOException("invalid characters encountered at end of base64 data");
            }
            outputStream.write((b10 << 2) | (b11 >> 4));
            return 1;
        }
        if (c13 == c14) {
            byte[] bArr2 = this.eLbhX59K;
            byte b12 = bArr2[c10];
            byte b13 = bArr2[c11];
            byte b14 = bArr2[c12];
            if ((b12 | b13 | b14) < 0) {
                throw new IOException("invalid characters encountered at end of base64 data");
            }
            outputStream.write((b12 << 2) | (b13 >> 4));
            outputStream.write((b13 << 4) | (b14 >> 2));
            return 2;
        }
        byte[] bArr3 = this.eLbhX59K;
        byte b15 = bArr3[c10];
        byte b16 = bArr3[c11];
        byte b17 = bArr3[c12];
        byte b18 = bArr3[c13];
        if ((b15 | b16 | b17 | b18) < 0) {
            throw new IOException("invalid characters encountered at end of base64 data");
        }
        outputStream.write((b15 << 2) | (b16 >> 4));
        outputStream.write((b16 << 4) | (b17 >> 2));
        outputStream.write((b17 << 6) | b18);
        return 3;
    }

    @Override // xt.LNd998w
    public int getEncodedLength(int i10) {
        return ((i10 + 2) / 3) * 4;
    }

    public final int ivfTYNl(String str, int i10, int i11) {
        while (i10 < i11 && eLbhX59K(str.charAt(i10))) {
            i10++;
        }
        return i10;
    }

    public final int osx7Pl0E(byte[] bArr, int i10, int i11) {
        while (i10 < i11 && eLbhX59K((char) bArr[i10])) {
            i10++;
        }
        return i10;
    }

    public void zDWsfFRp() {
        int i10 = 0;
        int i11 = 0;
        while (true) {
            byte[] bArr = this.eLbhX59K;
            if (i11 >= bArr.length) {
                break;
            }
            bArr[i11] = -1;
            i11++;
        }
        while (true) {
            byte[] bArr2 = this.eszJ2B0a;
            if (i10 >= bArr2.length) {
                return;
            }
            this.eLbhX59K[bArr2[i10]] = (byte) i10;
            i10++;
        }
    }

    @Override // xt.LNd998w
    public int decode(byte[] bArr, int i10, int i11, OutputStream outputStream) throws IOException {
        byte[] bArr2 = new byte[54];
        int i12 = i10 + i11;
        while (i12 > i10 && eLbhX59K((char) bArr[i12 - 1])) {
            i12--;
        }
        if (i12 == 0) {
            return 0;
        }
        int i13 = i12;
        int i14 = 0;
        while (i13 > i10 && i14 != 4) {
            if (!eLbhX59K((char) bArr[i13 - 1])) {
                i14++;
            }
            i13--;
        }
        int iOsx7Pl0E = osx7Pl0E(bArr, i10, i13);
        int i15 = 0;
        int i16 = 0;
        while (iOsx7Pl0E < i13) {
            int i17 = iOsx7Pl0E + 1;
            byte b10 = this.eLbhX59K[bArr[iOsx7Pl0E]];
            int iOsx7Pl0E2 = osx7Pl0E(bArr, i17, i13);
            int i18 = iOsx7Pl0E2 + 1;
            byte b11 = this.eLbhX59K[bArr[iOsx7Pl0E2]];
            int iOsx7Pl0E3 = osx7Pl0E(bArr, i18, i13);
            int i19 = iOsx7Pl0E3 + 1;
            byte b12 = this.eLbhX59K[bArr[iOsx7Pl0E3]];
            int iOsx7Pl0E4 = osx7Pl0E(bArr, i19, i13);
            int i20 = iOsx7Pl0E4 + 1;
            byte b13 = this.eLbhX59K[bArr[iOsx7Pl0E4]];
            if ((b10 | b11 | b12 | b13) < 0) {
                throw new IOException("invalid characters encountered in base64 data");
            }
            bArr2[i15] = (byte) ((b10 << 2) | (b11 >> 4));
            int i21 = i15 + 2;
            bArr2[i15 + 1] = (byte) ((b11 << 4) | (b12 >> 2));
            i15 += 3;
            bArr2[i21] = (byte) ((b12 << 6) | b13);
            if (i15 == 54) {
                outputStream.write(bArr2);
                i15 = 0;
            }
            i16 += 3;
            iOsx7Pl0E = osx7Pl0E(bArr, i20, i13);
        }
        if (i15 > 0) {
            outputStream.write(bArr2, 0, i15);
        }
        int iOsx7Pl0E5 = osx7Pl0E(bArr, iOsx7Pl0E, i12);
        int iOsx7Pl0E6 = osx7Pl0E(bArr, iOsx7Pl0E5 + 1, i12);
        int iOsx7Pl0E7 = osx7Pl0E(bArr, iOsx7Pl0E6 + 1, i12);
        return i16 + eszJ2B0a(outputStream, (char) bArr[iOsx7Pl0E5], (char) bArr[iOsx7Pl0E6], (char) bArr[iOsx7Pl0E7], (char) bArr[osx7Pl0E(bArr, iOsx7Pl0E7 + 1, i12)]);
    }
}
