package Ks;

import Er.ZKBAd;
import java.lang.reflect.Array;
import kotlin.UByte;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: classes5.dex */
public class LNd998w {
    public int aXYSYCVY;
    public int dUI84;
    public int eLbhX59K;
    public int eszJ2B0a;
    public int ivfTYNl;
    public boolean mTWLV;
    public int oZ7qYn;
    public int osx7Pl0E;
    public final int q1ORKN;
    public int[] qLLw0g;
    public boolean rJCQt16;
    public int rjljd6i;
    public Lx1jI uTIfLNK0;
    public RFQ3AA8 uYRSwDm;
    public boolean yxejkub;
    public int zDWsfFRp;
    public int zPJpxWz;

    public LNd998w(int i10, int i11, int i12, int[] iArr, boolean z10, int i13) {
        RFQ3AA8 aAnYcst;
        this.rJCQt16 = z10;
        this.eszJ2B0a = i11;
        this.aXYSYCVY = i12;
        this.eLbhX59K = i10;
        this.qLLw0g = iArr;
        this.q1ORKN = i13;
        this.zDWsfFRp = i12 * 2;
        this.ivfTYNl = (1 << (i10 - 4)) * ((i10 * 2) - 1);
        int i14 = i12 * i10;
        this.osx7Pl0E = i14;
        int i15 = i11 - i14;
        this.dUI84 = i15;
        this.oZ7qYn = (i15 + 7) / 8;
        this.rjljd6i = (i14 + 7) / 8;
        this.zPJpxWz = (1 << i10) - 1;
        if (i10 == 12) {
            this.uTIfLNK0 = new HicDZW();
            aAnYcst = new MY3jR(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
        } else {
            this.uTIfLNK0 = new JQAVH();
            aAnYcst = new AAnYcst(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
        }
        this.uYRSwDm = aAnYcst;
        this.yxejkub = this.aXYSYCVY % 8 != 0;
        this.mTWLV = (1 << this.eLbhX59K) > this.eszJ2B0a;
    }

    public static int eszJ2B0a(long j10) {
        long j11 = ~j10;
        long j12 = 72340172838076673L;
        long j13 = 0;
        for (int i10 = 0; i10 < 8; i10++) {
            j12 &= j11 >>> i10;
            j13 += j12;
        }
        long j14 = 578721382704613384L & j13;
        long j15 = j14 | (j14 >>> 1);
        long j16 = j15 | (j15 >>> 2);
        long j17 = j13 >>> 8;
        long j18 = j13 + (j17 & j16);
        for (int i11 = 2; i11 < 8; i11++) {
            j16 &= j16 >>> 8;
            j17 >>>= 8;
            j18 += j17 & j16;
        }
        return ((int) j18) & 255;
    }

    public static long oZ7qYn(short s10, short s11) {
        return -((((long) (s10 ^ s11)) - 1) >>> 63);
    }

    public static void rjljd6i(long[] jArr, int i10, int i11) {
        int i12 = i11 - i10;
        if (i12 < 2) {
            return;
        }
        int i13 = 1;
        while (i13 < i12 - i13) {
            i13 += i13;
        }
        for (int i14 = i13; i14 > 0; i14 >>>= 1) {
            int i15 = 0;
            for (int i16 = 0; i16 < i12 - i14; i16++) {
                if ((i16 & i14) == 0) {
                    int i17 = i10 + i16;
                    int i18 = i17 + i14;
                    long j10 = jArr[i18];
                    long j11 = jArr[i17];
                    long j12 = (j10 ^ j11) & (-((j10 - j11) >>> 63));
                    jArr[i17] = j11 ^ j12;
                    jArr[i18] = jArr[i18] ^ j12;
                }
            }
            for (int i19 = i13; i19 > i14; i19 >>>= 1) {
                while (i15 < i12 - i19) {
                    if ((i15 & i14) == 0) {
                        int i20 = i10 + i15;
                        int i21 = i20 + i14;
                        long j13 = jArr[i21];
                        for (int i22 = i19; i22 > i14; i22 >>>= 1) {
                            int i23 = i20 + i22;
                            long j14 = jArr[i23];
                            long j15 = (-((j14 - j13) >>> 63)) & (j13 ^ j14);
                            j13 ^= j15;
                            jArr[i23] = j14 ^ j15;
                        }
                        jArr[i21] = j13;
                    }
                    i15++;
                }
            }
        }
    }

    public final short aXYSYCVY(short[] sArr, short s10) {
        int i10 = this.aXYSYCVY;
        short sAXYSYCVY = sArr[i10];
        for (int i11 = i10 - 1; i11 >= 0; i11--) {
            sAXYSYCVY = (short) (this.uTIfLNK0.aXYSYCVY(sAXYSYCVY, s10) ^ sArr[i11]);
        }
        return sAXYSYCVY;
    }

    public final void dUI84(short[] sArr, short[] sArr2, short[] sArr3) {
        for (int i10 = 0; i10 < this.eszJ2B0a; i10++) {
            sArr[i10] = aXYSYCVY(sArr2, sArr3[i10]);
        }
    }

    public byte[] eLbhX59K(byte[] bArr) {
        byte[] bArr2 = new byte[zDWsfFRp()];
        int i10 = this.eLbhX59K;
        short[] sArr = new short[1 << i10];
        long[] jArr = {0};
        int[] iArr = new int[1 << i10];
        int i11 = (this.eszJ2B0a / 8) + ((1 << i10) * 4);
        byte[] bArr3 = new byte[i11];
        int i12 = ((i11 - 32) - this.zDWsfFRp) - ((1 << i10) * 4);
        ZKBAd zKBAd = new ZKBAd(256);
        zKBAd.update((byte) 64);
        zKBAd.update(bArr, 0, 32);
        zKBAd.aXYSYCVY(bArr3, 0, i11);
        for (int i13 = 0; i13 < (1 << this.eLbhX59K); i13++) {
            iArr[i13] = Bv3FS.aXYSYCVY(bArr3, (i13 * 4) + i12);
        }
        osx7Pl0E(bArr2, bArr, iArr, sArr, jArr);
        return bArr2;
    }

    public final int ivfTYNl(byte[][] bArr, short[] sArr, long[] jArr) {
        long jELbhX59K;
        int i10 = 64;
        long[] jArr2 = new long[64];
        int i11 = 32;
        long[] jArr3 = new long[32];
        byte[] bArr2 = new byte[9];
        int i12 = this.osx7Pl0E - 32;
        int i13 = i12 / 8;
        int i14 = i12 % 8;
        char c10 = 0;
        if (this.yxejkub) {
            for (int i15 = 0; i15 < 32; i15++) {
                for (int i16 = 0; i16 < 9; i16++) {
                    bArr2[i16] = bArr[i12 + i15][i13 + i16];
                }
                int i17 = 0;
                while (i17 < 8) {
                    int i18 = i17 + 1;
                    bArr2[i17] = (byte) (((bArr2[i17] & UByte.MAX_VALUE) >> i14) | (bArr2[i18] << (8 - i14)));
                    i17 = i18;
                }
                jArr2[i15] = Bv3FS.eLbhX59K(bArr2, 0);
            }
        } else {
            for (int i19 = 0; i19 < 32; i19++) {
                jArr2[i19] = Bv3FS.eLbhX59K(bArr[i12 + i19], i13);
            }
        }
        long j10 = 0;
        jArr[0] = 0;
        int i20 = 0;
        while (true) {
            long j11 = 1;
            if (i20 >= 32) {
                int i21 = 0;
                while (i21 < i11) {
                    int i22 = i21 + 1;
                    int i23 = i22;
                    while (i23 < i10) {
                        int i24 = i12 + i21;
                        int i25 = i12 + i23;
                        long[] jArr4 = jArr3;
                        long jOZ7qYn = ((long) (sArr[i24] ^ sArr[i25])) & oZ7qYn((short) i23, (short) jArr4[i21]);
                        sArr[i24] = (short) (((long) sArr[i24]) ^ jOZ7qYn);
                        sArr[i25] = (short) (jOZ7qYn ^ ((long) sArr[i25]));
                        i23++;
                        i22 = i22;
                        jArr3 = jArr4;
                        i10 = 64;
                        i11 = 32;
                    }
                    i21 = i22;
                }
                long[] jArr5 = jArr3;
                for (int i26 = 0; i26 < this.osx7Pl0E; i26++) {
                    if (this.yxejkub) {
                        for (int i27 = 0; i27 < 9; i27++) {
                            bArr2[i27] = bArr[i26][i13 + i27];
                        }
                        int i28 = 0;
                        while (i28 < 8) {
                            int i29 = i28 + 1;
                            bArr2[i28] = (byte) (((bArr2[i28] & UByte.MAX_VALUE) >> i14) | (bArr2[i29] << (8 - i14)));
                            i28 = i29;
                        }
                        jELbhX59K = Bv3FS.eLbhX59K(bArr2, 0);
                    } else {
                        jELbhX59K = Bv3FS.eLbhX59K(bArr[i26], i13);
                    }
                    for (int i30 = 0; i30 < 32; i30++) {
                        long j12 = jArr5[i30];
                        long j13 = ((jELbhX59K >> i30) ^ (jELbhX59K >> ((int) j12))) & 1;
                        jELbhX59K = (jELbhX59K ^ (j13 << ((int) j12))) ^ (j13 << i30);
                    }
                    if (this.yxejkub) {
                        Bv3FS.ivfTYNl(bArr2, 0, jELbhX59K);
                        byte[] bArr3 = bArr[i26];
                        int i31 = i13 + 8;
                        int i32 = 8 - i14;
                        bArr3[i31] = (byte) ((((bArr3[i31] & UByte.MAX_VALUE) >>> i14) << i14) | ((bArr2[7] & UByte.MAX_VALUE) >>> i32));
                        bArr3[i13] = (byte) (((bArr2[0] & UByte.MAX_VALUE) << i14) | (((bArr3[i13] & UByte.MAX_VALUE) << i32) >>> i32));
                        for (int i33 = 7; i33 >= 1; i33--) {
                            bArr[i26][i13 + i33] = (byte) (((bArr2[i33] & UByte.MAX_VALUE) << i14) | ((bArr2[i33 - 1] & UByte.MAX_VALUE) >>> i32));
                        }
                    } else {
                        Bv3FS.ivfTYNl(bArr[i26], i13, jELbhX59K);
                    }
                }
                return 0;
            }
            long j14 = jArr2[i20];
            int i34 = i20 + 1;
            long j15 = j10;
            for (int i35 = i34; i35 < 32; i35++) {
                j14 |= jArr2[i35];
            }
            if (j14 == j15) {
                return -1;
            }
            int iEszJ2B0a = eszJ2B0a(j14);
            char c11 = c10;
            long j16 = iEszJ2B0a;
            jArr3[i20] = j16;
            jArr[c11] = jArr[c11] | (1 << ((int) j16));
            for (int i36 = i34; i36 < 32; i36++) {
                long j17 = jArr2[i20];
                jArr2[i20] = j17 ^ (jArr2[i36] & (((j17 >> iEszJ2B0a) & 1) - 1));
            }
            int i37 = i34;
            while (i37 < 32) {
                long j18 = jArr2[i37];
                long j19 = j11;
                jArr2[i37] = j18 ^ (jArr2[i20] & (-((j18 >> iEszJ2B0a) & j19)));
                i37++;
                j11 = j19;
                c11 = 0;
            }
            c10 = c11;
            i20 = i34;
            j10 = j15;
        }
    }

    public final int osx7Pl0E(byte[] bArr, byte[] bArr2, int[] iArr, short[] sArr, long[] jArr) {
        int i10;
        int i11;
        int i12 = this.aXYSYCVY;
        short[] sArr2 = new short[i12 + 1];
        byte b10 = 1;
        sArr2[i12] = 1;
        for (int i13 = 0; i13 < this.aXYSYCVY; i13++) {
            sArr2[i13] = Bv3FS.zDWsfFRp(bArr2, (i13 * 2) + 40, this.zPJpxWz);
        }
        int i14 = 1 << this.eLbhX59K;
        long[] jArr2 = new long[i14];
        for (int i15 = 0; i15 < (1 << this.eLbhX59K); i15++) {
            long j10 = iArr[i15];
            jArr2[i15] = j10;
            long j11 = j10 << 31;
            jArr2[i15] = j11;
            long j12 = j11 | ((long) i15);
            jArr2[i15] = j12;
            jArr2[i15] = j12 & LongCompanionObject.MAX_VALUE;
        }
        rjljd6i(jArr2, 0, i14);
        for (int i16 = 1; i16 < (1 << this.eLbhX59K); i16++) {
            if ((jArr2[i16 - 1] >> 31) == (jArr2[i16] >> 31)) {
                return -1;
            }
        }
        short[] sArr3 = new short[this.eszJ2B0a];
        for (int i17 = 0; i17 < (1 << this.eLbhX59K); i17++) {
            sArr[i17] = (short) (jArr2[i17] & ((long) this.zPJpxWz));
        }
        int i18 = 0;
        while (true) {
            i10 = this.eszJ2B0a;
            if (i18 >= i10) {
                break;
            }
            sArr3[i18] = Bv3FS.eszJ2B0a(sArr[i18], this.eLbhX59K);
            i18++;
        }
        short[] sArr4 = new short[i10];
        dUI84(sArr4, sArr2, sArr3);
        int i19 = 0;
        while (true) {
            i11 = this.eszJ2B0a;
            if (i19 >= i11) {
                break;
            }
            sArr4[i19] = this.uTIfLNK0.eszJ2B0a(sArr4[i19]);
            i19++;
        }
        byte[][] bArr3 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, this.osx7Pl0E, i11 / 8);
        for (int i20 = 0; i20 < this.osx7Pl0E; i20++) {
            for (int i21 = 0; i21 < this.eszJ2B0a / 8; i21++) {
                bArr3[i20][i21] = 0;
            }
        }
        int i22 = 0;
        while (i22 < this.aXYSYCVY) {
            for (int i23 = 0; i23 < this.eszJ2B0a; i23 += 8) {
                int i24 = 0;
                while (true) {
                    int i25 = this.eLbhX59K;
                    if (i24 < i25) {
                        bArr3[(i25 * i22) + i24][i23 / 8] = (byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) ((sArr4[i23 + 7] >>> i24) & 1)) << 1)) | ((sArr4[i23 + 6] >>> i24) & 1))) << 1)) | ((sArr4[i23 + 5] >>> i24) & 1))) << 1)) | ((sArr4[i23 + 4] >>> i24) & 1))) << 1)) | ((sArr4[i23 + 3] >>> i24) & 1))) << 1)) | ((sArr4[i23 + 2] >>> i24) & 1))) << 1)) | ((sArr4[i23 + 1] >>> i24) & 1))) << 1)) | ((sArr4[i23] >>> i24) & 1));
                        i24++;
                    }
                }
            }
            for (int i26 = 0; i26 < this.eszJ2B0a; i26++) {
                sArr4[i26] = this.uTIfLNK0.aXYSYCVY(sArr4[i26], sArr3[i26]);
            }
            i22++;
        }
        int i27 = 0;
        while (true) {
            int i28 = this.osx7Pl0E;
            if (i27 >= i28) {
                if (bArr != null) {
                    if (!this.yxejkub) {
                        int i29 = ((this.eszJ2B0a - i28) + 7) / 8;
                        int i30 = 0;
                        while (true) {
                            int i31 = this.osx7Pl0E;
                            if (i30 >= i31) {
                                break;
                            }
                            System.arraycopy(bArr3[i30], i31 / 8, bArr, i29 * i30, i29);
                            i30++;
                        }
                    } else {
                        int i32 = i28 % 8;
                        if (i32 != 0) {
                            int i33 = 0;
                            int i34 = 0;
                            while (true) {
                                int i35 = this.osx7Pl0E;
                                if (i33 >= i35) {
                                    break;
                                }
                                int i36 = (i35 - 1) / 8;
                                while (i36 < (this.eszJ2B0a / 8) - 1) {
                                    byte[] bArr4 = bArr3[i33];
                                    int i37 = (bArr4[i36] & UByte.MAX_VALUE) >>> i32;
                                    i36++;
                                    bArr[i34] = (byte) ((bArr4[i36] << (8 - i32)) | i37);
                                    i34++;
                                }
                                bArr[i34] = (byte) ((bArr3[i33][i36] & UByte.MAX_VALUE) >>> i32);
                                i33++;
                                i34++;
                            }
                        } else {
                            System.arraycopy(bArr3[i22], (i28 - 1) / 8, bArr, 0, this.eszJ2B0a / 8);
                        }
                    }
                }
                return 0;
            }
            i22 = i27 >>> 3;
            int i38 = i27 & 7;
            if (this.rJCQt16 && i27 == i28 - 32) {
                if (ivfTYNl(bArr3, sArr, jArr) != 0) {
                    return -1;
                }
            }
            int i39 = i27 + 1;
            for (int i40 = i39; i40 < this.osx7Pl0E; i40++) {
                byte b11 = (byte) (-((byte) (((byte) (((byte) (bArr3[i27][i22] ^ bArr3[i40][i22])) >> i38)) & b10)));
                int i41 = 0;
                while (i41 < this.eszJ2B0a / 8) {
                    byte[] bArr5 = bArr3[i27];
                    bArr5[i41] = (byte) (bArr5[i41] ^ (bArr3[i40][i41] & b11));
                    i41++;
                    b10 = b10;
                }
            }
            byte b12 = b10;
            if (((bArr3[i27][i22] >> i38) & 1) == 0) {
                return -1;
            }
            for (int i42 = 0; i42 < this.osx7Pl0E; i42++) {
                if (i42 != i27) {
                    byte b13 = (byte) (-((byte) (((byte) (bArr3[i42][i22] >> i38)) & 1)));
                    for (int i43 = 0; i43 < this.eszJ2B0a / 8; i43++) {
                        byte[] bArr6 = bArr3[i42];
                        bArr6[i43] = (byte) (bArr6[i43] ^ (bArr3[i27][i43] & b13));
                    }
                }
            }
            i27 = i39;
            b10 = b12;
        }
    }

    public int zDWsfFRp() {
        if (!this.yxejkub) {
            return (this.osx7Pl0E * this.dUI84) / 8;
        }
        int i10 = this.osx7Pl0E;
        return i10 * ((this.eszJ2B0a / 8) - ((i10 - 1) / 8));
    }
}
