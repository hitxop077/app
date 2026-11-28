package Gr;

import android.R;
import com.paytm.network.utils.RedirectTrail;
import kotlin.UByte;
import kotlin.io.ConstantsKt;
import kotlin.io.encoding.Base64;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: classes5.dex */
public final class Db8eU7XV implements org.bouncycastle.crypto.N1vNRFSd {
    public static final byte[][] zPJpxWz = {new byte[]{-87, 103, -77, -24, 4, -3, -93, 118, -102, -110, ByteCompanionObject.MIN_VALUE, 120, -28, -35, -47, 56, 13, -58, 53, -104, 24, -9, -20, 108, 67, 117, 55, 38, -6, 19, -108, 72, -14, -48, -117, 48, -124, 84, -33, 35, 25, 91, Base64.padSymbol, 89, -13, -82, -94, -126, 99, 1, -125, 46, -39, 81, -101, 124, -90, -21, -91, -66, 22, 12, -29, 97, -64, -116, 58, -11, 115, 44, 37, 11, -69, 78, -119, 107, 83, 106, -76, -15, -31, -26, -67, 69, -30, -12, -74, 102, -52, -107, 3, 86, -44, 28, 30, -41, -5, -61, -114, -75, -23, -49, -65, -70, -22, 119, 57, -81, 51, -55, 98, 113, -127, 121, 9, -83, 36, -51, -7, -40, -27, -59, -71, 77, 68, 8, -122, -25, -95, 29, -86, -19, 6, 112, -78, -46, 65, 123, -96, 17, 49, -62, 39, -112, 32, -10, 96, -1, -106, 92, -79, -85, -98, -100, 82, 27, 95, -109, 10, -17, -111, -123, 73, -18, 45, 79, -113, 59, 71, -121, 109, 70, -42, 62, 105, 100, 42, -50, -53, 47, -4, -105, 5, 122, -84, ByteCompanionObject.MAX_VALUE, -43, 26, 75, 14, -89, 90, 40, 20, 63, 41, -120, 60, 76, 2, -72, -38, -80, 23, 85, 31, -118, 125, 87, -57, -115, 116, -73, -60, -97, 114, 126, 21, 34, 18, 88, 7, -103, 52, 110, 80, -34, 104, 101, -68, -37, -8, -56, -88, 43, 64, -36, -2, 50, -92, -54, 16, 33, -16, -45, 93, 15, 0, 111, -99, 54, 66, 74, 94, -63, -32}, new byte[]{117, -13, -58, -12, -37, 123, -5, -56, 74, -45, -26, 107, 69, 125, -24, 75, -42, 50, -40, -3, 55, 113, -15, -31, 48, 15, -8, 27, -121, -6, 6, 63, 94, -70, -82, 91, -118, 0, -68, -99, 109, -63, -79, 14, ByteCompanionObject.MIN_VALUE, 93, -46, -43, -96, -124, 7, 20, -75, -112, 44, -93, -78, 115, 76, 84, -110, 116, 54, 81, 56, -80, -67, 90, -4, 96, 98, -106, 108, 66, -9, 16, 124, 40, 39, -116, 19, -107, -100, -57, 36, 70, 59, 112, -54, -29, -123, -53, 17, -48, -109, -72, -90, -125, 32, -1, -97, 119, -61, -52, 3, 111, 8, -65, 64, -25, 43, -30, 121, 12, -86, -126, 65, 58, -22, -71, -28, -102, -92, -105, 126, -38, 122, 23, 102, -108, -95, 29, Base64.padSymbol, -16, -34, -77, 11, 114, -89, 28, -17, -47, 83, 62, -113, 51, 38, 95, -20, 118, 42, 73, -127, -120, -18, 33, -60, 26, -21, -39, -59, 57, -103, -51, -83, 49, -117, 1, 24, 35, -35, 31, 78, 45, -7, 72, 79, -14, 101, -114, 120, 92, 88, 25, -115, -27, -104, 87, 103, ByteCompanionObject.MAX_VALUE, 5, 100, -81, 99, -74, -2, -11, -73, 60, -91, -50, -23, 104, 68, -32, 77, 67, 105, 41, 46, -84, 21, 89, -88, 10, -98, 110, 71, -33, 52, 53, 106, -49, -36, 34, -55, -64, -101, -119, -44, -19, -85, 18, -94, 13, 82, -69, 2, 47, -87, -41, 97, 30, -76, 80, 4, -10, -62, 22, 37, -122, 86, 85, 9, -66, -111}};
    public int[] dUI84;
    public int[] osx7Pl0E;
    public boolean eszJ2B0a = false;
    public int[] aXYSYCVY = new int[256];
    public int[] eLbhX59K = new int[256];
    public int[] zDWsfFRp = new int[256];
    public int[] ivfTYNl = new int[256];
    public int oZ7qYn = 0;
    public byte[] rjljd6i = null;

    public Db8eU7XV() {
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(new Dr.AAnYcst(getAlgorithmName(), 256));
        for (int i10 = 0; i10 < 256; i10++) {
            byte[][] bArr = zPJpxWz;
            int i11 = bArr[0][i10] & UByte.MAX_VALUE;
            int iZPJpxWz = zPJpxWz(i11) & 255;
            int iQLLw0g = qLLw0g(i11) & 255;
            int i12 = bArr[1][i10] & 255;
            int[] iArr = {i11, i12};
            int[] iArr2 = {iZPJpxWz, zPJpxWz(i12) & 255};
            int[] iArr3 = {iQLLw0g, qLLw0g(i12) & 255};
            int[] iArr4 = this.aXYSYCVY;
            int i13 = iArr[1] | (iArr2[1] << 8);
            int i14 = iArr3[1];
            iArr4[i10] = i13 | (i14 << 16) | (i14 << 24);
            int[] iArr5 = this.eLbhX59K;
            int i15 = iArr3[0];
            iArr5[i10] = i15 | (i15 << 8) | (iArr2[0] << 16) | (iArr[0] << 24);
            int[] iArr6 = this.zDWsfFRp;
            int i16 = iArr2[1];
            int i17 = iArr3[1];
            iArr6[i10] = (iArr[1] << 16) | i16 | (i17 << 8) | (i17 << 24);
            int[] iArr7 = this.ivfTYNl;
            int i18 = iArr2[0];
            iArr7[i10] = (iArr3[0] << 16) | (iArr[0] << 8) | i18 | (i18 << 24);
        }
    }

    private void jAM6dcNA(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int iUTIfLNK0 = wt.SFMiYa.uTIfLNK0(bArr, i10) ^ this.osx7Pl0E[4];
        int iUTIfLNK1 = wt.SFMiYa.uTIfLNK0(bArr, i10 + 4) ^ this.osx7Pl0E[5];
        int iUTIfLNK2 = wt.SFMiYa.uTIfLNK0(bArr, i10 + 8) ^ this.osx7Pl0E[6];
        int iUTIfLNK3 = wt.SFMiYa.uTIfLNK0(bArr, i10 + 12) ^ this.osx7Pl0E[7];
        int i12 = 39;
        for (int i13 = 0; i13 < 16; i13 += 2) {
            int iOsx7Pl0E = osx7Pl0E(iUTIfLNK0);
            int iDUI84 = dUI84(iUTIfLNK1);
            int i14 = iUTIfLNK3 ^ (((iDUI84 * 2) + iOsx7Pl0E) + this.osx7Pl0E[i12]);
            iUTIfLNK2 = wt.HicDZW.eLbhX59K(iUTIfLNK2, 1) ^ ((iOsx7Pl0E + iDUI84) + this.osx7Pl0E[i12 - 1]);
            iUTIfLNK3 = wt.HicDZW.zDWsfFRp(i14, 1);
            int iOsx7Pl0E2 = osx7Pl0E(iUTIfLNK2);
            int iDUI85 = dUI84(iUTIfLNK3);
            int i15 = i12 - 3;
            int i16 = iUTIfLNK1 ^ (((iDUI85 * 2) + iOsx7Pl0E2) + this.osx7Pl0E[i12 - 2]);
            i12 -= 4;
            iUTIfLNK0 = wt.HicDZW.eLbhX59K(iUTIfLNK0, 1) ^ ((iOsx7Pl0E2 + iDUI85) + this.osx7Pl0E[i15]);
            iUTIfLNK1 = wt.HicDZW.zDWsfFRp(i16, 1);
        }
        wt.SFMiYa.zPJpxWz(iUTIfLNK2 ^ this.osx7Pl0E[0], bArr2, i11);
        wt.SFMiYa.zPJpxWz(iUTIfLNK3 ^ this.osx7Pl0E[1], bArr2, i11 + 4);
        wt.SFMiYa.zPJpxWz(this.osx7Pl0E[2] ^ iUTIfLNK0, bArr2, i11 + 8);
        wt.SFMiYa.zPJpxWz(this.osx7Pl0E[3] ^ iUTIfLNK1, bArr2, i11 + 12);
    }

    private void oyaOvpOs(byte[] bArr) {
        int iUYRSwDm;
        int iYxejkub;
        int iMTWLV;
        int iRJCQt16;
        int iMTWLV2;
        int iYxejkub2;
        int iUYRSwDm2;
        int iRJCQt17;
        int[] iArr = new int[4];
        int[] iArr2 = new int[4];
        int[] iArr3 = new int[4];
        this.osx7Pl0E = new int[40];
        for (int i10 = 0; i10 < this.oZ7qYn; i10++) {
            int i11 = i10 * 8;
            iArr[i10] = wt.SFMiYa.uTIfLNK0(bArr, i11);
            int iUTIfLNK0 = wt.SFMiYa.uTIfLNK0(bArr, i11 + 4);
            iArr2[i10] = iUTIfLNK0;
            iArr3[(this.oZ7qYn - 1) - i10] = q1ORKN(iArr[i10], iUTIfLNK0);
        }
        for (int i12 = 0; i12 < 20; i12++) {
            int i13 = 33686018 * i12;
            int iIvfTYNl = ivfTYNl(i13, iArr);
            int iELbhX59K = wt.HicDZW.eLbhX59K(ivfTYNl(i13 + R.attr.cacheColorHint, iArr2), 8);
            int i14 = iIvfTYNl + iELbhX59K;
            int[] iArr4 = this.osx7Pl0E;
            int i15 = i12 * 2;
            iArr4[i15] = i14;
            int i16 = i14 + iELbhX59K;
            iArr4[i15 + 1] = (i16 << 9) | (i16 >>> 23);
        }
        int i17 = iArr3[0];
        int i18 = iArr3[1];
        int i19 = 2;
        int i20 = iArr3[2];
        int i21 = iArr3[3];
        this.dUI84 = new int[RedirectTrail.MAX_SERIALIZED_LEN];
        int i22 = 0;
        while (i22 < 256) {
            int i23 = this.oZ7qYn & 3;
            if (i23 != 0) {
                if (i23 == 1) {
                    int[] iArr5 = this.dUI84;
                    int i24 = i22 * 2;
                    int[] iArr6 = this.aXYSYCVY;
                    byte[][] bArr2 = zPJpxWz;
                    iArr5[i24] = iArr6[(bArr2[0][i22] & UByte.MAX_VALUE) ^ uYRSwDm(i17)];
                    this.dUI84[i24 + 1] = this.eLbhX59K[(bArr2[0][i22] & UByte.MAX_VALUE) ^ yxejkub(i17)];
                    this.dUI84[i24 + ConstantsKt.MINIMUM_BLOCK_SIZE] = this.zDWsfFRp[(bArr2[1][i22] & UByte.MAX_VALUE) ^ mTWLV(i17)];
                    this.dUI84[i24 + p497q7.SFMiYa.SIGN_IN_SIGN_UP_EMI] = this.ivfTYNl[(bArr2[1][i22] & UByte.MAX_VALUE) ^ rJCQt16(i17)];
                } else if (i23 == i19) {
                    iRJCQt17 = i22;
                    iUYRSwDm2 = iRJCQt17;
                    iYxejkub2 = iUYRSwDm2;
                    iMTWLV2 = iYxejkub2;
                    int[] iArr7 = this.dUI84;
                    int i25 = i22 * 2;
                    int[] iArr8 = this.aXYSYCVY;
                    byte[][] bArr3 = zPJpxWz;
                    byte[] bArr4 = bArr3[0];
                    iArr7[i25] = iArr8[(bArr4[(bArr4[iUYRSwDm2] & UByte.MAX_VALUE) ^ uYRSwDm(i18)] & UByte.MAX_VALUE) ^ uYRSwDm(i17)];
                    this.dUI84[i25 + 1] = this.eLbhX59K[(bArr3[0][(bArr3[1][iYxejkub2] & UByte.MAX_VALUE) ^ yxejkub(i18)] & UByte.MAX_VALUE) ^ yxejkub(i17)];
                    this.dUI84[i25 + ConstantsKt.MINIMUM_BLOCK_SIZE] = this.zDWsfFRp[(bArr3[1][(bArr3[0][iMTWLV2] & UByte.MAX_VALUE) ^ mTWLV(i18)] & UByte.MAX_VALUE) ^ mTWLV(i17)];
                    int[] iArr9 = this.dUI84;
                    int i26 = i25 + p497q7.SFMiYa.SIGN_IN_SIGN_UP_EMI;
                    int[] iArr10 = this.ivfTYNl;
                    byte[] bArr5 = bArr3[1];
                    iArr9[i26] = iArr10[(bArr5[(bArr5[iRJCQt17] & UByte.MAX_VALUE) ^ rJCQt16(i18)] & UByte.MAX_VALUE) ^ rJCQt16(i17)];
                } else if (i23 == 3) {
                    iRJCQt16 = i22;
                    iUYRSwDm = iRJCQt16;
                    iYxejkub = iUYRSwDm;
                    iMTWLV = iYxejkub;
                }
                i22++;
                i19 = 2;
            } else {
                byte[][] bArr6 = zPJpxWz;
                iUYRSwDm = (bArr6[1][i22] & UByte.MAX_VALUE) ^ uYRSwDm(i21);
                iYxejkub = (bArr6[0][i22] & UByte.MAX_VALUE) ^ yxejkub(i21);
                iMTWLV = (bArr6[0][i22] & UByte.MAX_VALUE) ^ mTWLV(i21);
                iRJCQt16 = (bArr6[1][i22] & UByte.MAX_VALUE) ^ rJCQt16(i21);
            }
            byte[][] bArr7 = zPJpxWz;
            iUYRSwDm2 = (bArr7[1][iUYRSwDm] & UByte.MAX_VALUE) ^ uYRSwDm(i20);
            iYxejkub2 = (bArr7[1][iYxejkub] & UByte.MAX_VALUE) ^ yxejkub(i20);
            iMTWLV2 = (bArr7[0][iMTWLV] & UByte.MAX_VALUE) ^ mTWLV(i20);
            iRJCQt17 = (bArr7[0][iRJCQt16] & UByte.MAX_VALUE) ^ rJCQt16(i20);
            int[] iArr11 = this.dUI84;
            int i27 = i22 * 2;
            int[] iArr12 = this.aXYSYCVY;
            byte[][] bArr8 = zPJpxWz;
            byte[] bArr9 = bArr8[0];
            iArr11[i27] = iArr12[(bArr9[(bArr9[iUYRSwDm2] & UByte.MAX_VALUE) ^ uYRSwDm(i18)] & UByte.MAX_VALUE) ^ uYRSwDm(i17)];
            this.dUI84[i27 + 1] = this.eLbhX59K[(bArr8[0][(bArr8[1][iYxejkub2] & UByte.MAX_VALUE) ^ yxejkub(i18)] & UByte.MAX_VALUE) ^ yxejkub(i17)];
            this.dUI84[i27 + ConstantsKt.MINIMUM_BLOCK_SIZE] = this.zDWsfFRp[(bArr8[1][(bArr8[0][iMTWLV2] & UByte.MAX_VALUE) ^ mTWLV(i18)] & UByte.MAX_VALUE) ^ mTWLV(i17)];
            int[] iArr13 = this.dUI84;
            int i28 = i27 + p497q7.SFMiYa.SIGN_IN_SIGN_UP_EMI;
            int[] iArr14 = this.ivfTYNl;
            byte[] bArr10 = bArr8[1];
            iArr13[i28] = iArr14[(bArr10[(bArr10[iRJCQt17] & UByte.MAX_VALUE) ^ rJCQt16(i18)] & UByte.MAX_VALUE) ^ rJCQt16(i17)];
            i22++;
            i19 = 2;
        }
    }

    private void rtsRj(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int i12 = 0;
        int iUTIfLNK0 = wt.SFMiYa.uTIfLNK0(bArr, i10) ^ this.osx7Pl0E[0];
        int iUTIfLNK1 = wt.SFMiYa.uTIfLNK0(bArr, i10 + 4) ^ this.osx7Pl0E[1];
        int i13 = 2;
        int iUTIfLNK2 = wt.SFMiYa.uTIfLNK0(bArr, i10 + 8) ^ this.osx7Pl0E[2];
        int iUTIfLNK3 = wt.SFMiYa.uTIfLNK0(bArr, i10 + 12) ^ this.osx7Pl0E[3];
        int i14 = 8;
        while (i12 < 16) {
            int iOsx7Pl0E = osx7Pl0E(iUTIfLNK0);
            int iDUI84 = dUI84(iUTIfLNK1);
            iUTIfLNK2 = wt.HicDZW.zDWsfFRp(iUTIfLNK2 ^ ((iOsx7Pl0E + iDUI84) + this.osx7Pl0E[i14]), 1);
            iUTIfLNK3 = wt.HicDZW.eLbhX59K(iUTIfLNK3, 1) ^ ((iOsx7Pl0E + (iDUI84 * i13)) + this.osx7Pl0E[i14 + 1]);
            int iOsx7Pl0E2 = osx7Pl0E(iUTIfLNK2);
            int iDUI85 = dUI84(iUTIfLNK3);
            int i15 = i13;
            int i16 = i14 + 3;
            iUTIfLNK0 = wt.HicDZW.zDWsfFRp(iUTIfLNK0 ^ ((iOsx7Pl0E2 + iDUI85) + this.osx7Pl0E[i14 + 2]), 1);
            i14 += 4;
            iUTIfLNK1 = wt.HicDZW.eLbhX59K(iUTIfLNK1, 1) ^ ((iOsx7Pl0E2 + (iDUI85 * 2)) + this.osx7Pl0E[i16]);
            i12 += 2;
            i13 = i15;
        }
        wt.SFMiYa.zPJpxWz(this.osx7Pl0E[4] ^ iUTIfLNK2, bArr2, i11);
        wt.SFMiYa.zPJpxWz(iUTIfLNK3 ^ this.osx7Pl0E[5], bArr2, i11 + 4);
        wt.SFMiYa.zPJpxWz(this.osx7Pl0E[6] ^ iUTIfLNK0, bArr2, i11 + 8);
        wt.SFMiYa.zPJpxWz(this.osx7Pl0E[7] ^ iUTIfLNK1, bArr2, i11 + 12);
    }

    public final int dUI84(int i10) {
        int[] iArr = this.dUI84;
        return iArr[(((i10 >>> 16) & 255) * 2) + p497q7.SFMiYa.SIGN_IN_SIGN_UP_EMI] ^ ((iArr[((i10 >>> 24) & 255) * 2] ^ iArr[((i10 & 255) * 2) + 1]) ^ iArr[(((i10 >>> 8) & 255) * 2) + ConstantsKt.MINIMUM_BLOCK_SIZE]);
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eLbhX59K(byte[] bArr, int i10, byte[] bArr2, int i11) {
        if (this.rjljd6i == null) {
            throw new IllegalStateException("Twofish not initialised");
        }
        if (i10 + 16 > bArr.length) {
            throw new org.bouncycastle.crypto.AXWzg4r("input buffer too short");
        }
        if (i11 + 16 > bArr2.length) {
            throw new org.bouncycastle.crypto.AfGFIA("output buffer too short");
        }
        if (this.eszJ2B0a) {
            rtsRj(bArr, i10, bArr2, i11);
            return 16;
        }
        jAM6dcNA(bArr, i10, bArr2, i11);
        return 16;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eszJ2B0a() {
        return 16;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public String getAlgorithmName() {
        return "Twofish";
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        if (!(jqavh instanceof Or.VX4rr)) {
            throw new IllegalArgumentException("invalid parameter passed to Twofish init - " + jqavh.getClass().getName());
        }
        this.eszJ2B0a = z10;
        byte[] bArrAXYSYCVY = ((Or.VX4rr) jqavh).aXYSYCVY();
        this.rjljd6i = bArrAXYSYCVY;
        int length = bArrAXYSYCVY.length * 8;
        if (length != 128 && length != 192 && length != 256) {
            throw new IllegalArgumentException("Key length not 128/192/256 bits.");
        }
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(new Dr.AAnYcst(getAlgorithmName(), length, jqavh, TPlO3.eszJ2B0a(z10)));
        byte[] bArr = this.rjljd6i;
        this.oZ7qYn = bArr.length / 8;
        oyaOvpOs(bArr);
    }

    public final int ivfTYNl(int i10, int[] iArr) {
        int i11;
        int i12;
        int iUYRSwDm = uYRSwDm(i10);
        int iYxejkub = yxejkub(i10);
        int iMTWLV = mTWLV(i10);
        int iRJCQt16 = rJCQt16(i10);
        int i13 = iArr[0];
        int i14 = iArr[1];
        int i15 = iArr[2];
        int i16 = iArr[3];
        int i17 = this.oZ7qYn & 3;
        if (i17 != 0) {
            if (i17 != 1) {
                if (i17 != 2) {
                    if (i17 != 3) {
                        return 0;
                    }
                }
                int[] iArr2 = this.aXYSYCVY;
                byte[][] bArr = zPJpxWz;
                byte[] bArr2 = bArr[0];
                i11 = (iArr2[(bArr2[(bArr2[iUYRSwDm] & UByte.MAX_VALUE) ^ uYRSwDm(i14)] & UByte.MAX_VALUE) ^ uYRSwDm(i13)] ^ this.eLbhX59K[(bArr[0][(bArr[1][iYxejkub] & UByte.MAX_VALUE) ^ yxejkub(i14)] & UByte.MAX_VALUE) ^ yxejkub(i13)]) ^ this.zDWsfFRp[(bArr[1][(bArr[0][iMTWLV] & UByte.MAX_VALUE) ^ mTWLV(i14)] & UByte.MAX_VALUE) ^ mTWLV(i13)];
                int[] iArr3 = this.ivfTYNl;
                byte[] bArr3 = bArr[1];
                i12 = iArr3[(bArr3[(bArr3[iRJCQt16] & UByte.MAX_VALUE) ^ rJCQt16(i14)] & UByte.MAX_VALUE) ^ rJCQt16(i13)];
            } else {
                int[] iArr4 = this.aXYSYCVY;
                byte[][] bArr4 = zPJpxWz;
                i11 = (iArr4[(bArr4[0][iUYRSwDm] & UByte.MAX_VALUE) ^ uYRSwDm(i13)] ^ this.eLbhX59K[(bArr4[0][iYxejkub] & UByte.MAX_VALUE) ^ yxejkub(i13)]) ^ this.zDWsfFRp[(bArr4[1][iMTWLV] & UByte.MAX_VALUE) ^ mTWLV(i13)];
                i12 = this.ivfTYNl[(bArr4[1][iRJCQt16] & UByte.MAX_VALUE) ^ rJCQt16(i13)];
            }
            return i12 ^ i11;
        }
        byte[][] bArr5 = zPJpxWz;
        iUYRSwDm = (bArr5[1][iUYRSwDm] & UByte.MAX_VALUE) ^ uYRSwDm(i16);
        iYxejkub = (bArr5[0][iYxejkub] & UByte.MAX_VALUE) ^ yxejkub(i16);
        iMTWLV = (bArr5[0][iMTWLV] & UByte.MAX_VALUE) ^ mTWLV(i16);
        iRJCQt16 = (bArr5[1][iRJCQt16] & UByte.MAX_VALUE) ^ rJCQt16(i16);
        byte[][] bArr6 = zPJpxWz;
        iUYRSwDm = (bArr6[1][iUYRSwDm] & UByte.MAX_VALUE) ^ uYRSwDm(i15);
        iYxejkub = (bArr6[1][iYxejkub] & UByte.MAX_VALUE) ^ yxejkub(i15);
        iMTWLV = (bArr6[0][iMTWLV] & UByte.MAX_VALUE) ^ mTWLV(i15);
        iRJCQt16 = (bArr6[0][iRJCQt16] & UByte.MAX_VALUE) ^ rJCQt16(i15);
        int[] iArr5 = this.aXYSYCVY;
        byte[][] bArr7 = zPJpxWz;
        byte[] bArr8 = bArr7[0];
        i11 = (iArr5[(bArr8[(bArr8[iUYRSwDm] & UByte.MAX_VALUE) ^ uYRSwDm(i14)] & UByte.MAX_VALUE) ^ uYRSwDm(i13)] ^ this.eLbhX59K[(bArr7[0][(bArr7[1][iYxejkub] & UByte.MAX_VALUE) ^ yxejkub(i14)] & UByte.MAX_VALUE) ^ yxejkub(i13)]) ^ this.zDWsfFRp[(bArr7[1][(bArr7[0][iMTWLV] & UByte.MAX_VALUE) ^ mTWLV(i14)] & UByte.MAX_VALUE) ^ mTWLV(i13)];
        int[] iArr6 = this.ivfTYNl;
        byte[] bArr9 = bArr7[1];
        i12 = iArr6[(bArr9[(bArr9[iRJCQt16] & UByte.MAX_VALUE) ^ rJCQt16(i14)] & UByte.MAX_VALUE) ^ rJCQt16(i13)];
        return i12 ^ i11;
    }

    public final int mTWLV(int i10) {
        return (i10 >>> 16) & 255;
    }

    public final int oZ7qYn(int i10) {
        return ((i10 & 1) != 0 ? 180 : 0) ^ (i10 >> 1);
    }

    public final int osx7Pl0E(int i10) {
        int[] iArr = this.dUI84;
        return iArr[(((i10 >>> 24) & 255) * 2) + p497q7.SFMiYa.SIGN_IN_SIGN_UP_EMI] ^ ((iArr[(i10 & 255) * 2] ^ iArr[(((i10 >>> 8) & 255) * 2) + 1]) ^ iArr[(((i10 >>> 16) & 255) * 2) + ConstantsKt.MINIMUM_BLOCK_SIZE]);
    }

    public final int q1ORKN(int i10, int i11) {
        for (int i12 = 0; i12 < 4; i12++) {
            i11 = uTIfLNK0(i11);
        }
        int iUTIfLNK0 = i10 ^ i11;
        for (int i13 = 0; i13 < 4; i13++) {
            iUTIfLNK0 = uTIfLNK0(iUTIfLNK0);
        }
        return iUTIfLNK0;
    }

    public final int qLLw0g(int i10) {
        return rjljd6i(i10) ^ (oZ7qYn(i10) ^ i10);
    }

    public final int rJCQt16(int i10) {
        return (i10 >>> 24) & 255;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void reset() {
        byte[] bArr = this.rjljd6i;
        if (bArr != null) {
            oyaOvpOs(bArr);
        }
    }

    public final int rjljd6i(int i10) {
        return ((i10 >> 2) ^ ((i10 & 2) != 0 ? 180 : 0)) ^ ((i10 & 1) != 0 ? 90 : 0);
    }

    public final int uTIfLNK0(int i10) {
        int i11 = i10 >>> 24;
        int i12 = i11 & 255;
        int i13 = ((i12 << 1) ^ ((i11 & 128) != 0 ? 333 : 0)) & 255;
        int i14 = ((i12 >>> 1) ^ ((i11 & 1) != 0 ? 166 : 0)) ^ i13;
        return ((((i10 << 8) ^ (i14 << 24)) ^ (i13 << 16)) ^ (i14 << 8)) ^ i12;
    }

    public final int uYRSwDm(int i10) {
        return i10 & 255;
    }

    public final int yxejkub(int i10) {
        return (i10 >>> 8) & 255;
    }

    public final int zPJpxWz(int i10) {
        return i10 ^ rjljd6i(i10);
    }
}
