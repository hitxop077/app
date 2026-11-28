package p153f;

import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import kotlin.UByte;
import kotlin.io.encoding.Base64;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class XbU7b {
    public static final Charset eszJ2B0a = Charset.forName("UTF-8");

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst extends MY3jR {
        public int eLbhX59K;
        public final int[] ivfTYNl;
        public int zDWsfFRp;
        public static final int[] osx7Pl0E = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
        public static final int[] dUI84 = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

        public AAnYcst(int i10, byte[] bArr) {
            this.eszJ2B0a = bArr;
            this.ivfTYNl = (i10 & 8) == 0 ? osx7Pl0E : dUI84;
            this.eLbhX59K = 0;
            this.zDWsfFRp = 0;
        }

        /* JADX WARN: Code duplicated, block: B:42:0x00c0  */
        public boolean eszJ2B0a(byte[] bArr, int i10, int i11, boolean z10) {
            int i12 = this.eLbhX59K;
            if (i12 == 6) {
                return false;
            }
            int i13 = i11 + i10;
            int i14 = this.zDWsfFRp;
            byte[] bArr2 = this.eszJ2B0a;
            int[] iArr = this.ivfTYNl;
            int i15 = 0;
            int i16 = i14;
            int i17 = i12;
            int i18 = i10;
            while (i18 < i13) {
                if (i17 == 0) {
                    while (true) {
                        int i19 = i18 + 4;
                        if (i19 > i13 || (i16 = (iArr[bArr[i18] & UByte.MAX_VALUE] << 18) | (iArr[bArr[i18 + 1] & UByte.MAX_VALUE] << 12) | (iArr[bArr[i18 + 2] & UByte.MAX_VALUE] << 6) | iArr[bArr[i18 + 3] & UByte.MAX_VALUE]) < 0) {
                            break;
                        }
                        bArr2[i15 + 2] = (byte) i16;
                        bArr2[i15 + 1] = (byte) (i16 >> 8);
                        bArr2[i15] = (byte) (i16 >> 16);
                        i15 += 3;
                        i18 = i19;
                    }
                    if (i18 >= i13) {
                        break;
                    }
                }
                int i20 = i18 + 1;
                int i21 = iArr[bArr[i18] & UByte.MAX_VALUE];
                if (i17 != 0) {
                    if (i17 != 1) {
                        if (i17 != 2) {
                            if (i17 != 3) {
                                if (i17 != 4) {
                                    if (i17 == 5 && i21 != -1) {
                                        this.eLbhX59K = 6;
                                        return false;
                                    }
                                } else if (i21 == -2) {
                                    i17++;
                                } else if (i21 != -1) {
                                    this.eLbhX59K = 6;
                                    return false;
                                }
                            } else if (i21 >= 0) {
                                int i22 = i21 | (i16 << 6);
                                bArr2[i15 + 2] = (byte) i22;
                                bArr2[i15 + 1] = (byte) (i22 >> 8);
                                bArr2[i15] = (byte) (i22 >> 16);
                                i15 += 3;
                                i16 = i22;
                                i17 = 0;
                            } else if (i21 == -2) {
                                bArr2[i15 + 1] = (byte) (i16 >> 2);
                                bArr2[i15] = (byte) (i16 >> 10);
                                i15 += 2;
                                i17 = 5;
                            } else if (i21 != -1) {
                                this.eLbhX59K = 6;
                                return false;
                            }
                        } else if (i21 >= 0) {
                            i21 |= i16 << 6;
                            i17++;
                            i16 = i21;
                        } else if (i21 == -2) {
                            bArr2[i15] = (byte) (i16 >> 4);
                            i15++;
                            i17 = 4;
                        } else if (i21 != -1) {
                            this.eLbhX59K = 6;
                            return false;
                        }
                    } else if (i21 >= 0) {
                        i21 |= i16 << 6;
                        i17++;
                        i16 = i21;
                    } else if (i21 != -1) {
                        this.eLbhX59K = 6;
                        return false;
                    }
                } else if (i21 >= 0) {
                    i17++;
                    i16 = i21;
                } else if (i21 != -1) {
                    this.eLbhX59K = 6;
                    return false;
                }
                i18 = i20;
            }
            if (!z10) {
                this.eLbhX59K = i17;
                this.zDWsfFRp = i16;
                this.aXYSYCVY = i15;
                return true;
            }
            if (i17 == 1) {
                this.eLbhX59K = 6;
                return false;
            }
            if (i17 == 2) {
                bArr2[i15] = (byte) (i16 >> 4);
                i15++;
            } else if (i17 == 3) {
                int i23 = i15 + 1;
                bArr2[i15] = (byte) (i16 >> 10);
                i15 += 2;
                bArr2[i23] = (byte) (i16 >> 2);
            } else if (i17 == 4) {
                this.eLbhX59K = 6;
                return false;
            }
            this.eLbhX59K = i17;
            this.aXYSYCVY = i15;
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR {
        public int aXYSYCVY;
        public byte[] eszJ2B0a;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 extends MY3jR {
        public final boolean dUI84;
        public final byte[] eLbhX59K;
        public int ivfTYNl;
        public final boolean oZ7qYn;
        public final boolean osx7Pl0E;
        public final byte[] rjljd6i;
        public int zDWsfFRp;
        public static final byte[] zPJpxWz = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
        public static final byte[] qLLw0g = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

        public RFQ3AA8(int i10, byte[] bArr) {
            this.eszJ2B0a = bArr;
            this.osx7Pl0E = (i10 & 1) == 0;
            boolean z10 = (i10 & 2) == 0;
            this.dUI84 = z10;
            this.oZ7qYn = (i10 & 4) != 0;
            this.rjljd6i = (i10 & 8) == 0 ? zPJpxWz : qLLw0g;
            this.eLbhX59K = new byte[2];
            this.zDWsfFRp = 0;
            this.ivfTYNl = z10 ? 19 : -1;
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0050  */
        public boolean eszJ2B0a(byte[] bArr, int i10, int i11, boolean z10) {
            int i12;
            int i13;
            int i14;
            int i15;
            byte b10;
            byte b11;
            byte b12;
            int i16;
            int i17;
            byte[] bArr2 = this.rjljd6i;
            byte[] bArr3 = this.eszJ2B0a;
            int i18 = this.ivfTYNl;
            int i19 = i11 + i10;
            int i20 = this.zDWsfFRp;
            char c10 = 2;
            int i21 = 0;
            if (i20 != 1) {
                if (i20 == 2 && (i17 = i10 + 1) <= i19) {
                    byte[] bArr4 = this.eLbhX59K;
                    i13 = ((bArr4[1] & UByte.MAX_VALUE) << 8) | ((bArr4[0] & UByte.MAX_VALUE) << 16) | (bArr[i10] & UByte.MAX_VALUE);
                    this.zDWsfFRp = 0;
                    i12 = i17;
                } else {
                    i12 = i10;
                    i13 = -1;
                }
            } else if (i10 + 2 <= i19) {
                i12 = i10 + 2;
                i13 = (bArr[i10 + 1] & UByte.MAX_VALUE) | ((this.eLbhX59K[0] & UByte.MAX_VALUE) << 16) | ((bArr[i10] & UByte.MAX_VALUE) << 8);
                this.zDWsfFRp = 0;
            } else {
                i12 = i10;
                i13 = -1;
            }
            if (i13 != -1) {
                bArr3[0] = bArr2[(i13 >> 18) & 63];
                bArr3[1] = bArr2[(i13 >> 12) & 63];
                bArr3[2] = bArr2[(i13 >> 6) & 63];
                bArr3[3] = bArr2[i13 & 63];
                i18--;
                if (i18 == 0) {
                    if (this.oZ7qYn) {
                        bArr3[4] = 13;
                        i16 = 5;
                    } else {
                        i16 = 4;
                    }
                    i14 = i16 + 1;
                    bArr3[i16] = 10;
                    i18 = 19;
                } else {
                    i14 = 4;
                }
            } else {
                i14 = 0;
            }
            while (true) {
                i12 += 3;
                if (i12 > i19) {
                    break;
                }
                c10 = c10;
                int i22 = ((bArr[i12 + 1] & UByte.MAX_VALUE) << 8) | ((bArr[i12] & UByte.MAX_VALUE) << 16) | (bArr[i12 + 2] & UByte.MAX_VALUE);
                bArr3[i14] = bArr2[(i22 >> 18) & 63];
                bArr3[i14 + 1] = bArr2[(i22 >> 12) & 63];
                bArr3[i14 + 2] = bArr2[(i22 >> 6) & 63];
                bArr3[i14 + 3] = bArr2[i22 & 63];
                int i23 = i14 + 4;
                i18--;
                if (i18 == 0) {
                    if (this.oZ7qYn) {
                        bArr3[i23] = 13;
                        i23 = i14 + 5;
                    }
                    i14 = i23 + 1;
                    bArr3[i23] = 10;
                    i18 = 19;
                } else {
                    i14 = i23;
                }
            }
            if (z10) {
                int i24 = this.zDWsfFRp;
                if (i12 - i24 == i19 - 1) {
                    if (i24 > 0) {
                        b12 = this.eLbhX59K[0];
                        i21 = 1;
                    } else {
                        b12 = bArr[i12];
                    }
                    int i25 = (b12 & UByte.MAX_VALUE) << 4;
                    this.zDWsfFRp = i24 - i21;
                    bArr3[i14] = bArr2[(i25 >> 6) & 63];
                    int i26 = i14 + 2;
                    bArr3[i14 + 1] = bArr2[i25 & 63];
                    if (this.osx7Pl0E) {
                        bArr3[i26] = Base64.padSymbol;
                        i26 = i14 + 4;
                        bArr3[i14 + 3] = Base64.padSymbol;
                    }
                    if (this.dUI84) {
                        if (this.oZ7qYn) {
                            bArr3[i26] = 13;
                            i26++;
                        }
                        i15 = i26 + 1;
                        bArr3[i26] = 10;
                        i14 = i15;
                    } else {
                        i14 = i26;
                    }
                } else if (i12 - i24 == i19 - 2) {
                    if (i24 > 1) {
                        b10 = this.eLbhX59K[0];
                        i21 = 1;
                    } else {
                        byte b13 = bArr[i12];
                        i12++;
                        b10 = b13;
                    }
                    int i27 = (b10 & UByte.MAX_VALUE) << 10;
                    if (i24 > 0) {
                        b11 = this.eLbhX59K[i21];
                        i21++;
                    } else {
                        b11 = bArr[i12];
                    }
                    int i28 = i27 | ((b11 & UByte.MAX_VALUE) << 2);
                    this.zDWsfFRp = i24 - i21;
                    bArr3[i14] = bArr2[(i28 >> 12) & 63];
                    bArr3[i14 + 1] = bArr2[(i28 >> 6) & 63];
                    int i29 = i14 + 3;
                    bArr3[i14 + 2] = bArr2[i28 & 63];
                    if (this.osx7Pl0E) {
                        bArr3[i29] = Base64.padSymbol;
                        i29 = i14 + 4;
                    }
                    if (this.dUI84) {
                        if (this.oZ7qYn) {
                            bArr3[i29] = 13;
                            i29++;
                        }
                        i15 = i29 + 1;
                        bArr3[i29] = 10;
                        i14 = i15;
                    } else {
                        i14 = i29;
                    }
                } else if (this.dUI84 && i14 > 0 && i18 != 19) {
                    if (this.oZ7qYn) {
                        bArr3[i14] = 13;
                        i14++;
                    }
                    i15 = i14 + 1;
                    bArr3[i14] = 10;
                    i14 = i15;
                }
            } else if (i12 == i19 - 1) {
                byte[] bArr5 = this.eLbhX59K;
                int i30 = this.zDWsfFRp;
                this.zDWsfFRp = i30 + 1;
                bArr5[i30] = bArr[i12];
            } else if (i12 == i19 - 2) {
                byte[] bArr6 = this.eLbhX59K;
                int i31 = this.zDWsfFRp;
                int i32 = i31 + 1;
                this.zDWsfFRp = i32;
                bArr6[i31] = bArr[i12];
                this.zDWsfFRp = i31 + 2;
                bArr6[i32] = bArr[i12 + 1];
            }
            this.aXYSYCVY = i14;
            this.ivfTYNl = i18;
            return true;
        }
    }

    public static byte[] aXYSYCVY(byte[] bArr, int i10) {
        return eLbhX59K(bArr, 0, bArr.length, i10);
    }

    public static String dUI84(byte[] bArr, int i10) {
        try {
            return new String(ivfTYNl(bArr, i10), "US-ASCII");
        } catch (UnsupportedEncodingException e10) {
            throw new AssertionError(e10);
        }
    }

    public static byte[] eLbhX59K(byte[] bArr, int i10, int i11, int i12) {
        AAnYcst aAnYcst = new AAnYcst(i12, new byte[(i11 * 3) / 4]);
        if (!aAnYcst.eszJ2B0a(bArr, i10, i11, true)) {
            throw new IllegalArgumentException("bad base-64");
        }
        int i13 = aAnYcst.aXYSYCVY;
        byte[] bArr2 = aAnYcst.eszJ2B0a;
        if (i13 == bArr2.length) {
            return bArr2;
        }
        byte[] bArr3 = new byte[i13];
        System.arraycopy(bArr2, 0, bArr3, 0, i13);
        return bArr3;
    }

    public static byte[] eszJ2B0a(String str, int i10) {
        return aXYSYCVY(str.getBytes(eszJ2B0a), i10);
    }

    public static byte[] ivfTYNl(byte[] bArr, int i10) {
        return osx7Pl0E(bArr, 0, bArr.length, i10);
    }

    public static byte[] osx7Pl0E(byte[] bArr, int i10, int i11, int i12) {
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(i12, null);
        int i13 = (i11 / 3) * 4;
        if (!rfq3aa8.osx7Pl0E) {
            int i14 = i11 % 3;
            if (i14 == 1) {
                i13 += 2;
            } else if (i14 == 2) {
                i13 += 3;
            }
        } else if (i11 % 3 > 0) {
            i13 += 4;
        }
        if (rfq3aa8.dUI84 && i11 > 0) {
            i13 += (((i11 - 1) / 57) + 1) * (rfq3aa8.oZ7qYn ? 2 : 1);
        }
        rfq3aa8.eszJ2B0a = new byte[i13];
        rfq3aa8.eszJ2B0a(bArr, i10, i11, true);
        return rfq3aa8.eszJ2B0a;
    }

    public static String zDWsfFRp(byte[] bArr) {
        return dUI84(bArr, 2);
    }
}
