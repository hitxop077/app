package org.bouncycastle.crypto.generators;

import Or.CWlPQz9u;
import Or.Kuh1mAB7;
import com.paytm.network.utils.RedirectTrail;
import java.math.BigInteger;
import java.security.SecureRandom;
import kotlin.io.ConstantsKt;

/* JADX INFO: loaded from: classes5.dex */
public class VVpVRy {
    public int aXYSYCVY;
    public SecureRandom eLbhX59K;
    public int eszJ2B0a;
    public static final BigInteger zDWsfFRp = BigInteger.valueOf(1);
    public static final BigInteger ivfTYNl = BigInteger.valueOf(2);

    public void aXYSYCVY(int i10, int i11, SecureRandom secureRandom) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
        this.eLbhX59K = secureRandom;
    }

    public final BigInteger dUI84(BigInteger bigInteger, BigInteger bigInteger2) {
        BigInteger bigIntegerSubtract = bigInteger.subtract(zDWsfFRp);
        BigInteger bigIntegerDivide = bigIntegerSubtract.divide(bigInteger2);
        int iBitLength = bigInteger.bitLength();
        while (true) {
            BigInteger bigIntegerIvfTYNl = wt.AAnYcst.ivfTYNl(iBitLength, this.eLbhX59K);
            BigInteger bigInteger3 = zDWsfFRp;
            if (bigIntegerIvfTYNl.compareTo(bigInteger3) > 0 && bigIntegerIvfTYNl.compareTo(bigIntegerSubtract) < 0) {
                BigInteger bigIntegerModPow = bigIntegerIvfTYNl.modPow(bigIntegerDivide, bigInteger);
                if (bigIntegerModPow.compareTo(bigInteger3) != 0) {
                    return bigIntegerModPow;
                }
            }
        }
    }

    public final int eLbhX59K(int i10, int i11, BigInteger[] bigIntegerArr, int i12) {
        int i13;
        BigInteger bigInteger;
        BigInteger[] bigIntegerArr2;
        int i14;
        BigInteger bigInteger2;
        BigInteger bigInteger3;
        int iNextInt = i10;
        while (true) {
            if (iNextInt >= 0 && iNextInt <= 65536) {
                break;
            }
            iNextInt = this.eLbhX59K.nextInt() / p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE;
        }
        int iNextInt2 = i11;
        while (true) {
            i13 = 1;
            if (iNextInt2 >= 0 && iNextInt2 <= 65536 && iNextInt2 / 2 != 0) {
                break;
            }
            iNextInt2 = (this.eLbhX59K.nextInt() / p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) + 1;
        }
        BigInteger bigInteger4 = new BigInteger(Integer.toString(iNextInt2));
        BigInteger bigInteger5 = new BigInteger("19381");
        BigInteger bigInteger6 = new BigInteger(Integer.toString(iNextInt));
        int i15 = 0;
        BigInteger[] bigIntegerArr3 = {bigInteger6};
        int[] iArr = {i12};
        int i16 = 0;
        int i17 = 0;
        while (iArr[i16] >= 17) {
            int length = iArr.length + 1;
            int[] iArr2 = new int[length];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            iArr = new int[length];
            System.arraycopy(iArr2, 0, iArr, 0, length);
            i17 = i16 + 1;
            iArr[i17] = iArr[i16] / 2;
            i16 = i17;
        }
        BigInteger[] bigIntegerArr4 = new BigInteger[i17 + 1];
        int i18 = 16;
        bigIntegerArr4[i17] = new BigInteger("8003", 16);
        int i19 = i17 - 1;
        int i20 = 0;
        while (i20 < i17) {
            int i21 = iArr[i19] / i18;
            while (true) {
                int length2 = bigIntegerArr3.length;
                BigInteger[] bigIntegerArr5 = new BigInteger[length2];
                System.arraycopy(bigIntegerArr3, i15, bigIntegerArr5, i15, bigIntegerArr3.length);
                bigIntegerArr2 = new BigInteger[i21 + 1];
                System.arraycopy(bigIntegerArr5, i15, bigIntegerArr2, i15, length2);
                int i22 = i15;
                while (i22 < i21) {
                    int i23 = i22 + 1;
                    bigIntegerArr2[i23] = bigIntegerArr2[i22].multiply(bigInteger5).add(bigInteger4).mod(ivfTYNl.pow(i18));
                    i22 = i23;
                }
                BigInteger bigInteger7 = new BigInteger("0");
                int i24 = i15;
                while (i24 < i21) {
                    bigInteger7 = bigInteger7.add(bigIntegerArr2[i24].multiply(ivfTYNl.pow(i24 * 16)));
                    i24++;
                    i15 = i15;
                }
                i14 = i15;
                bigIntegerArr2[i14] = bigIntegerArr2[i21];
                BigInteger bigInteger8 = ivfTYNl;
                int i25 = i19 + 1;
                BigInteger bigIntegerAdd = bigInteger8.pow(iArr[i19] - i13).divide(bigIntegerArr4[i25]).add(bigInteger8.pow(iArr[i19] - i13).multiply(bigInteger7).divide(bigIntegerArr4[i25].multiply(bigInteger8.pow(i21 * 16))));
                BigInteger bigIntegerMod = bigIntegerAdd.mod(bigInteger8);
                BigInteger bigInteger9 = zDWsfFRp;
                if (bigIntegerMod.compareTo(bigInteger9) == 0) {
                    bigIntegerAdd = bigIntegerAdd.add(bigInteger9);
                }
                BigInteger bigInteger10 = bigIntegerAdd;
                int i26 = i14;
                while (true) {
                    bigInteger2 = bigInteger4;
                    bigInteger3 = bigInteger5;
                    long j10 = i26;
                    BigInteger bigIntegerMultiply = bigIntegerArr4[i25].multiply(bigInteger10.add(BigInteger.valueOf(j10)));
                    BigInteger bigInteger11 = zDWsfFRp;
                    BigInteger bigIntegerAdd2 = bigIntegerMultiply.add(bigInteger11);
                    bigIntegerArr4[i19] = bigIntegerAdd2;
                    BigInteger bigInteger12 = ivfTYNl;
                    int i27 = i26;
                    if (bigIntegerAdd2.compareTo(bigInteger12.pow(iArr[i19])) != 1) {
                        if (bigInteger12.modPow(bigIntegerArr4[i25].multiply(bigInteger10.add(BigInteger.valueOf(j10))), bigIntegerArr4[i19]).compareTo(bigInteger11) == 0 && bigInteger12.modPow(bigInteger10.add(BigInteger.valueOf(j10)), bigIntegerArr4[i19]).compareTo(bigInteger11) != 0) {
                            break;
                        }
                        i26 = i27 + 2;
                        bigInteger4 = bigInteger2;
                        bigInteger5 = bigInteger3;
                    } else {
                        i15 = i14;
                        i13 = 1;
                        bigInteger4 = bigInteger2;
                        bigInteger5 = bigInteger3;
                        bigIntegerArr3 = bigIntegerArr2;
                        i18 = 16;
                    }
                }
            }
            i19--;
            if (i19 < 0) {
                bigIntegerArr[i14] = bigIntegerArr4[i14];
                bigIntegerArr[1] = bigIntegerArr4[1];
                bigInteger = bigIntegerArr2[i14];
                return bigInteger.intValue();
            }
            i20++;
            i15 = i14;
            bigInteger4 = bigInteger2;
            bigInteger5 = bigInteger3;
            bigIntegerArr3 = bigIntegerArr2;
            i13 = 1;
            i18 = 16;
        }
        bigInteger = bigIntegerArr3[i15];
        return bigInteger.intValue();
    }

    public CWlPQz9u eszJ2B0a() {
        long j10;
        long j11;
        BigInteger[] bigIntegerArr = new BigInteger[2];
        if (this.aXYSYCVY == 1) {
            int iNextInt = this.eLbhX59K.nextInt();
            int iNextInt2 = this.eLbhX59K.nextInt();
            int i10 = this.eszJ2B0a;
            if (i10 == 512) {
                eLbhX59K(iNextInt, iNextInt2, bigIntegerArr, ConstantsKt.MINIMUM_BLOCK_SIZE);
            } else {
                if (i10 != 1024) {
                    throw new IllegalArgumentException("Ooops! key size 512 or 1024 bit.");
                }
                ivfTYNl(iNextInt, iNextInt2, bigIntegerArr);
            }
            BigInteger bigInteger = bigIntegerArr[0];
            BigInteger bigInteger2 = bigIntegerArr[1];
            return new CWlPQz9u(bigInteger, bigInteger2, dUI84(bigInteger, bigInteger2), new Kuh1mAB7(iNextInt, iNextInt2));
        }
        long jNextLong = this.eLbhX59K.nextLong();
        long jNextLong2 = this.eLbhX59K.nextLong();
        int i11 = this.eszJ2B0a;
        if (i11 == 512) {
            j10 = jNextLong;
            j11 = jNextLong2;
            zDWsfFRp(j10, j11, bigIntegerArr, ConstantsKt.MINIMUM_BLOCK_SIZE);
        } else {
            if (i11 != 1024) {
                throw new IllegalStateException("Ooops! key size 512 or 1024 bit.");
            }
            j10 = jNextLong;
            j11 = jNextLong2;
            osx7Pl0E(j10, j11, bigIntegerArr);
        }
        BigInteger bigInteger3 = bigIntegerArr[0];
        BigInteger bigInteger4 = bigIntegerArr[1];
        return new CWlPQz9u(bigInteger3, bigInteger4, dUI84(bigInteger3, bigInteger4), new Kuh1mAB7(j10, j11));
    }

    public final void ivfTYNl(int i10, int i11, BigInteger[] bigIntegerArr) {
        int i12;
        int i13;
        int iNextInt = i10;
        while (true) {
            if (iNextInt >= 0 && iNextInt <= 65536) {
                break;
            } else {
                iNextInt = this.eLbhX59K.nextInt() / p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE;
            }
        }
        int iNextInt2 = i11;
        while (true) {
            i12 = 1;
            if (iNextInt2 >= 0 && iNextInt2 <= 65536 && iNextInt2 / 2 != 0) {
                break;
            } else {
                iNextInt2 = (this.eLbhX59K.nextInt() / p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) + 1;
            }
        }
        BigInteger[] bigIntegerArr2 = new BigInteger[2];
        BigInteger bigInteger = new BigInteger(Integer.toString(iNextInt2));
        BigInteger bigInteger2 = new BigInteger("19381");
        int iELbhX59K = eLbhX59K(iNextInt, iNextInt2, bigIntegerArr2, 256);
        int i14 = 0;
        BigInteger bigInteger3 = bigIntegerArr2[0];
        int iELbhX59K2 = eLbhX59K(iELbhX59K, iNextInt2, bigIntegerArr2, ConstantsKt.MINIMUM_BLOCK_SIZE);
        BigInteger bigInteger4 = bigIntegerArr2[0];
        BigInteger[] bigIntegerArr3 = new BigInteger[65];
        bigIntegerArr3[0] = new BigInteger(Integer.toString(iELbhX59K2));
        while (true) {
            int i15 = i14;
            while (i15 < 64) {
                int i16 = i15 + 1;
                bigIntegerArr3[i16] = bigIntegerArr3[i15].multiply(bigInteger2).add(bigInteger).mod(ivfTYNl.pow(16));
                i15 = i16;
            }
            BigInteger bigInteger5 = new BigInteger("0");
            for (int i17 = i14; i17 < 64; i17++) {
                bigInteger5 = bigInteger5.add(bigIntegerArr3[i17].multiply(ivfTYNl.pow(i17 * 16)));
            }
            bigIntegerArr3[i14] = bigIntegerArr3[64];
            BigInteger bigInteger6 = ivfTYNl;
            BigInteger bigIntegerAdd = bigInteger6.pow(1023).divide(bigInteger3.multiply(bigInteger4)).add(bigInteger6.pow(1023).multiply(bigInteger5).divide(bigInteger3.multiply(bigInteger4).multiply(bigInteger6.pow(RedirectTrail.MAX_SERIALIZED_LEN))));
            BigInteger bigIntegerMod = bigIntegerAdd.mod(bigInteger6);
            BigInteger bigInteger7 = zDWsfFRp;
            if (bigIntegerMod.compareTo(bigInteger7) == 0) {
                bigIntegerAdd = bigIntegerAdd.add(bigInteger7);
            }
            BigInteger bigInteger8 = bigIntegerAdd;
            int i18 = i14;
            while (true) {
                long j10 = i18;
                BigInteger bigIntegerMultiply = bigInteger3.multiply(bigInteger4).multiply(bigInteger8.add(BigInteger.valueOf(j10)));
                BigInteger bigInteger9 = zDWsfFRp;
                BigInteger bigIntegerAdd2 = bigIntegerMultiply.add(bigInteger9);
                BigInteger bigInteger10 = ivfTYNl;
                i13 = i14;
                if (bigIntegerAdd2.compareTo(bigInteger10.pow(RedirectTrail.MAX_SERIALIZED_LEN)) == i12) {
                    break;
                }
                int i19 = i12;
                if (bigInteger10.modPow(bigInteger3.multiply(bigInteger4).multiply(bigInteger8.add(BigInteger.valueOf(j10))), bigIntegerAdd2).compareTo(bigInteger9) == 0 && bigInteger10.modPow(bigInteger3.multiply(bigInteger8.add(BigInteger.valueOf(j10))), bigIntegerAdd2).compareTo(bigInteger9) != 0) {
                    bigIntegerArr[i13] = bigIntegerAdd2;
                    bigIntegerArr[i19] = bigInteger3;
                    return;
                } else {
                    i18 += 2;
                    i14 = i13;
                    i12 = i19;
                }
            }
            i14 = i13;
        }
    }

    public final void osx7Pl0E(long j10, long j11, BigInteger[] bigIntegerArr) {
        int i10;
        int i11;
        long jNextInt = j10;
        while (true) {
            if (jNextInt >= 0 && jNextInt <= 4294967296L) {
                break;
            } else {
                jNextInt = this.eLbhX59K.nextInt() * 2;
            }
        }
        long jNextInt2 = j11;
        while (true) {
            i10 = 1;
            if (jNextInt2 >= 0 && jNextInt2 <= 4294967296L && jNextInt2 / 2 != 0) {
                break;
            }
            long j12 = jNextInt;
            jNextInt2 = (this.eLbhX59K.nextInt() * 2) + 1;
            jNextInt = j12;
        }
        BigInteger[] bigIntegerArr2 = new BigInteger[2];
        BigInteger bigInteger = new BigInteger(Long.toString(jNextInt2));
        BigInteger bigInteger2 = new BigInteger("97781173");
        long jZDWsfFRp = zDWsfFRp(jNextInt, jNextInt2, bigIntegerArr2, 256);
        int i12 = 0;
        BigInteger bigInteger3 = bigIntegerArr2[0];
        long jZDWsfFRp2 = zDWsfFRp(jZDWsfFRp, jNextInt2, bigIntegerArr2, ConstantsKt.MINIMUM_BLOCK_SIZE);
        BigInteger bigInteger4 = bigIntegerArr2[0];
        BigInteger[] bigIntegerArr3 = new BigInteger[33];
        bigIntegerArr3[0] = new BigInteger(Long.toString(jZDWsfFRp2));
        while (true) {
            int i13 = i12;
            while (i13 < 32) {
                int i14 = i13 + 1;
                bigIntegerArr3[i14] = bigIntegerArr3[i13].multiply(bigInteger2).add(bigInteger).mod(ivfTYNl.pow(32));
                i13 = i14;
            }
            BigInteger bigInteger5 = new BigInteger("0");
            for (int i15 = i12; i15 < 32; i15++) {
                bigInteger5 = bigInteger5.add(bigIntegerArr3[i15].multiply(ivfTYNl.pow(i15 * 32)));
            }
            bigIntegerArr3[i12] = bigIntegerArr3[32];
            BigInteger bigInteger6 = ivfTYNl;
            BigInteger bigIntegerAdd = bigInteger6.pow(1023).divide(bigInteger3.multiply(bigInteger4)).add(bigInteger6.pow(1023).multiply(bigInteger5).divide(bigInteger3.multiply(bigInteger4).multiply(bigInteger6.pow(RedirectTrail.MAX_SERIALIZED_LEN))));
            BigInteger bigIntegerMod = bigIntegerAdd.mod(bigInteger6);
            BigInteger bigInteger7 = zDWsfFRp;
            if (bigIntegerMod.compareTo(bigInteger7) == 0) {
                bigIntegerAdd = bigIntegerAdd.add(bigInteger7);
            }
            int i16 = i12;
            while (true) {
                long j13 = i16;
                BigInteger bigIntegerMultiply = bigInteger3.multiply(bigInteger4).multiply(bigIntegerAdd.add(BigInteger.valueOf(j13)));
                BigInteger bigInteger8 = zDWsfFRp;
                BigInteger bigIntegerAdd2 = bigIntegerMultiply.add(bigInteger8);
                BigInteger bigInteger9 = ivfTYNl;
                i11 = i12;
                if (bigIntegerAdd2.compareTo(bigInteger9.pow(RedirectTrail.MAX_SERIALIZED_LEN)) == i10) {
                    break;
                }
                int i17 = i10;
                if (bigInteger9.modPow(bigInteger3.multiply(bigInteger4).multiply(bigIntegerAdd.add(BigInteger.valueOf(j13))), bigIntegerAdd2).compareTo(bigInteger8) == 0 && bigInteger9.modPow(bigInteger3.multiply(bigIntegerAdd.add(BigInteger.valueOf(j13))), bigIntegerAdd2).compareTo(bigInteger8) != 0) {
                    bigIntegerArr[i11] = bigIntegerAdd2;
                    bigIntegerArr[i17] = bigInteger3;
                    return;
                } else {
                    i16 += 2;
                    i12 = i11;
                    i10 = i17;
                }
            }
            i12 = i11;
        }
    }

    public final long zDWsfFRp(long j10, long j11, BigInteger[] bigIntegerArr, int i10) {
        int i11;
        BigInteger bigInteger;
        BigInteger[] bigIntegerArr2;
        int i12;
        int[] iArr;
        BigInteger bigInteger2;
        long jNextInt = j10;
        while (true) {
            if (jNextInt >= 0 && jNextInt <= 4294967296L) {
                break;
            }
            jNextInt = this.eLbhX59K.nextInt() * 2;
        }
        long jNextInt2 = j11;
        while (true) {
            i11 = 1;
            if (jNextInt2 >= 0 && jNextInt2 <= 4294967296L && jNextInt2 / 2 != 0) {
                break;
            }
            jNextInt2 = (this.eLbhX59K.nextInt() * 2) + 1;
        }
        BigInteger bigInteger3 = new BigInteger(Long.toString(jNextInt2));
        BigInteger bigInteger4 = new BigInteger("97781173");
        BigInteger bigInteger5 = new BigInteger(Long.toString(jNextInt));
        int i13 = 0;
        BigInteger[] bigIntegerArr3 = {bigInteger5};
        int[] iArr2 = {i10};
        int i14 = 0;
        int i15 = 0;
        while (iArr2[i14] >= 33) {
            int length = iArr2.length + 1;
            int[] iArr3 = new int[length];
            System.arraycopy(iArr2, 0, iArr3, 0, iArr2.length);
            iArr2 = new int[length];
            System.arraycopy(iArr3, 0, iArr2, 0, length);
            i15 = i14 + 1;
            iArr2[i15] = iArr2[i14] / 2;
            i14 = i15;
        }
        BigInteger[] bigIntegerArr4 = new BigInteger[i15 + 1];
        bigIntegerArr4[i15] = new BigInteger("8000000B", 16);
        int i16 = i15 - 1;
        int i17 = 0;
        while (i17 < i15) {
            int i18 = 32;
            int i19 = iArr2[i16] / 32;
            while (true) {
                int length2 = bigIntegerArr3.length;
                BigInteger[] bigIntegerArr5 = new BigInteger[length2];
                System.arraycopy(bigIntegerArr3, i13, bigIntegerArr5, i13, bigIntegerArr3.length);
                bigIntegerArr2 = new BigInteger[i19 + 1];
                System.arraycopy(bigIntegerArr5, i13, bigIntegerArr2, i13, length2);
                int i20 = i13;
                while (i20 < i19) {
                    int i21 = i20 + 1;
                    bigIntegerArr2[i21] = bigIntegerArr2[i20].multiply(bigInteger4).add(bigInteger3).mod(ivfTYNl.pow(i18));
                    i20 = i21;
                }
                BigInteger bigInteger6 = new BigInteger("0");
                int i22 = i13;
                while (i22 < i19) {
                    bigInteger6 = bigInteger6.add(bigIntegerArr2[i22].multiply(ivfTYNl.pow(i22 * 32)));
                    i22++;
                    i13 = i13;
                }
                i12 = i13;
                bigIntegerArr2[i12] = bigIntegerArr2[i19];
                BigInteger bigInteger7 = ivfTYNl;
                int i23 = i16 + 1;
                BigInteger bigIntegerAdd = bigInteger7.pow(iArr2[i16] - i11).divide(bigIntegerArr4[i23]).add(bigInteger7.pow(iArr2[i16] - i11).multiply(bigInteger6).divide(bigIntegerArr4[i23].multiply(bigInteger7.pow(i19 * 32))));
                BigInteger bigIntegerMod = bigIntegerAdd.mod(bigInteger7);
                BigInteger bigInteger8 = zDWsfFRp;
                if (bigIntegerMod.compareTo(bigInteger8) == 0) {
                    bigIntegerAdd = bigIntegerAdd.add(bigInteger8);
                }
                BigInteger bigInteger9 = bigIntegerAdd;
                int i24 = i12;
                while (true) {
                    iArr = iArr2;
                    bigInteger2 = bigInteger3;
                    long j12 = i24;
                    BigInteger bigIntegerMultiply = bigIntegerArr4[i23].multiply(bigInteger9.add(BigInteger.valueOf(j12)));
                    BigInteger bigInteger10 = zDWsfFRp;
                    BigInteger bigIntegerAdd2 = bigIntegerMultiply.add(bigInteger10);
                    bigIntegerArr4[i16] = bigIntegerAdd2;
                    BigInteger bigInteger11 = ivfTYNl;
                    if (bigIntegerAdd2.compareTo(bigInteger11.pow(iArr[i16])) != 1) {
                        if (bigInteger11.modPow(bigIntegerArr4[i23].multiply(bigInteger9.add(BigInteger.valueOf(j12))), bigIntegerArr4[i16]).compareTo(bigInteger10) == 0 && bigInteger11.modPow(bigInteger9.add(BigInteger.valueOf(j12)), bigIntegerArr4[i16]).compareTo(bigInteger10) != 0) {
                            break;
                        }
                        i24 += 2;
                        bigInteger3 = bigInteger2;
                        iArr2 = iArr;
                    } else {
                        i13 = i12;
                        iArr2 = iArr;
                        i11 = 1;
                        bigIntegerArr3 = bigIntegerArr2;
                        i18 = 32;
                        bigInteger3 = bigInteger2;
                    }
                }
            }
            i16--;
            if (i16 < 0) {
                bigIntegerArr[i12] = bigIntegerArr4[i12];
                bigIntegerArr[1] = bigIntegerArr4[1];
                bigInteger = bigIntegerArr2[i12];
                return bigInteger.longValue();
            }
            i17++;
            i13 = i12;
            bigInteger3 = bigInteger2;
            iArr2 = iArr;
            bigIntegerArr3 = bigIntegerArr2;
            i11 = 1;
        }
        bigInteger = bigIntegerArr3[i13];
        return bigInteger.longValue();
    }
}
