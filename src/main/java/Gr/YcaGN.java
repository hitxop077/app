package Gr;

import easypay.manager.Constants;
import java.lang.reflect.Array;
import kotlin.UByte;
import kotlin.io.encoding.Base64;
import kotlin.jvm.internal.ByteCompanionObject;
import net.one97.paytm.pluginupi.accountlinking.singlebank.viewmodel.uA.lkIInf;

/* JADX INFO: loaded from: classes5.dex */
public class YcaGN implements org.bouncycastle.crypto.N1vNRFSd {
    public long aXYSYCVY;
    public long dUI84;
    public int eLbhX59K;
    public int eszJ2B0a;
    public long[][] ivfTYNl;
    public long oZ7qYn;
    public long osx7Pl0E;
    public byte[] q1ORKN;
    public byte[] qLLw0g;
    public long rjljd6i;
    public int zDWsfFRp;
    public boolean zPJpxWz;
    public static final byte[] uTIfLNK0 = {0, 0, 25, 1, 50, 2, 26, -58, 75, -57, 27, 104, 51, -18, -33, 3, 100, 4, -32, 14, 52, -115, -127, -17, 76, 113, 8, -56, -8, 105, 28, -63, 125, -62, 29, -75, -7, -71, 39, 106, 77, -28, -90, 114, -102, -55, 9, 120, 101, 47, -118, 5, 33, 15, -31, 36, 18, -16, -126, 69, 53, -109, -38, -114, -106, -113, -37, -67, 54, -48, -50, -108, 19, 92, -46, -15, 64, 70, -125, 56, 102, -35, -3, 48, -65, 6, -117, 98, -77, 37, -30, -104, 34, -120, -111, 16, 126, 110, 72, -61, -93, -74, 30, 66, 58, 107, 40, 84, -6, -123, Base64.padSymbol, -70, 43, 121, 10, 21, -101, -97, 94, -54, 78, -44, -84, -27, -13, 115, -89, 87, -81, 88, -88, 80, -12, -22, -42, 116, 79, -82, -23, -43, -25, -26, -83, -24, 44, -41, 117, 122, -21, 22, 11, -11, 89, -53, 95, -80, -100, -87, 81, -96, ByteCompanionObject.MAX_VALUE, 12, -10, 111, 23, -60, 73, -20, -40, 67, 31, 45, -92, 118, 123, -73, -52, -69, 62, 90, -5, 96, -79, -122, 59, 82, -95, 108, -86, 85, 41, -99, -105, -78, -121, -112, 97, -66, -36, -4, -68, -107, -49, -51, 55, 63, 91, -47, 83, 57, -124, 60, 65, -94, 109, 71, 20, 42, -98, 93, 86, -14, -45, -85, 68, 17, -110, -39, 35, 32, 46, -119, -76, 124, -72, 38, 119, -103, -29, -91, 103, 74, -19, -34, -59, 49, -2, 24, 13, 99, -116, ByteCompanionObject.MIN_VALUE, -64, -9, 112, 7};
    public static final byte[] uYRSwDm = {0, 3, 5, 15, 17, 51, 85, -1, 26, 46, 114, -106, -95, -8, 19, 53, 95, -31, 56, 72, -40, 115, -107, -92, -9, 2, 6, 10, 30, 34, 102, -86, -27, 52, 92, -28, 55, 89, -21, 38, 106, -66, -39, 112, -112, -85, -26, 49, 83, -11, 4, 12, 20, 60, 68, -52, 79, -47, 104, -72, -45, 110, -78, -51, 76, -44, 103, -87, -32, 59, 77, -41, 98, -90, -15, 8, 24, 40, 120, -120, -125, -98, -71, -48, 107, -67, -36, ByteCompanionObject.MAX_VALUE, -127, -104, -77, -50, 73, -37, 118, -102, -75, -60, 87, -7, 16, 48, 80, -16, 11, 29, 39, 105, -69, -42, 97, -93, -2, 25, 43, 125, -121, -110, -83, -20, 47, 113, -109, -82, -23, 32, 96, -96, -5, 22, 58, 78, -46, 109, -73, -62, 93, -25, 50, 86, -6, 21, 63, 65, -61, 94, -30, Base64.padSymbol, 71, -55, 64, -64, 91, -19, 44, 116, -100, -65, -38, 117, -97, -70, -43, 100, -84, -17, 42, 126, -126, -99, -68, -33, 122, -114, -119, ByteCompanionObject.MIN_VALUE, -101, -74, -63, 88, -24, 35, 101, -81, -22, 37, 111, -79, -56, 67, -59, 84, -4, 31, 33, 99, -91, -12, 7, 9, 27, 45, 119, -103, -80, -53, 70, -54, 69, -49, 74, -34, 121, -117, -122, -111, -88, -29, 62, 66, -58, 81, -13, 14, 18, 54, 90, -18, 41, 123, -115, -116, -113, -118, -123, -108, -89, -14, 13, 23, 57, 75, -35, 124, -124, -105, -94, -3, 28, 36, 108, -76, -57, 82, -10, 1, 3, 5, 15, 17, 51, 85, -1, 26, 46, 114, -106, -95, -8, 19, 53, 95, -31, 56, 72, -40, 115, -107, -92, -9, 2, 6, 10, 30, 34, 102, -86, -27, 52, 92, -28, 55, 89, -21, 38, 106, -66, -39, 112, -112, -85, -26, 49, 83, -11, 4, 12, 20, 60, 68, -52, 79, -47, 104, -72, -45, 110, -78, -51, 76, -44, 103, -87, -32, 59, 77, -41, 98, -90, -15, 8, 24, 40, 120, -120, -125, -98, -71, -48, 107, -67, -36, ByteCompanionObject.MAX_VALUE, -127, -104, -77, -50, 73, -37, 118, -102, -75, -60, 87, -7, 16, 48, 80, -16, 11, 29, 39, 105, -69, -42, 97, -93, -2, 25, 43, 125, -121, -110, -83, -20, 47, 113, -109, -82, -23, 32, 96, -96, -5, 22, 58, 78, -46, 109, -73, -62, 93, -25, 50, 86, -6, 21, 63, 65, -61, 94, -30, Base64.padSymbol, 71, -55, 64, -64, 91, -19, 44, 116, -100, -65, -38, 117, -97, -70, -43, 100, -84, -17, 42, 126, -126, -99, -68, -33, 122, -114, -119, ByteCompanionObject.MIN_VALUE, -101, -74, -63, 88, -24, 35, 101, -81, -22, 37, 111, -79, -56, 67, -59, 84, -4, 31, 33, 99, -91, -12, 7, 9, 27, 45, 119, -103, -80, -53, 70, -54, 69, -49, 74, -34, 121, -117, -122, -111, -88, -29, 62, 66, -58, 81, -13, 14, 18, 54, 90, -18, 41, 123, -115, -116, -113, -118, -123, -108, -89, -14, 13, 23, 57, 75, -35, 124, -124, -105, -94, -3, 28, 36, 108, -76, -57, 82, -10, 1};
    public static final byte[] yxejkub = {99, 124, 119, 123, -14, 107, 111, -59, 48, 1, 103, 43, -2, -41, -85, 118, -54, -126, -55, 125, -6, 89, 71, -16, -83, -44, -94, -81, -100, -92, 114, -64, -73, -3, -109, 38, 54, 63, -9, -52, 52, -91, -27, -15, 113, -40, 49, 21, 4, -57, 35, -61, 24, -106, 5, -102, 7, 18, ByteCompanionObject.MIN_VALUE, -30, -21, 39, -78, 117, 9, -125, 44, 26, 27, 110, 90, -96, 82, 59, -42, -77, 41, -29, 47, -124, 83, -47, 0, -19, 32, -4, -79, 91, 106, -53, -66, 57, 74, 76, 88, -49, -48, -17, -86, -5, 67, 77, 51, -123, 69, -7, 2, ByteCompanionObject.MAX_VALUE, 80, 60, -97, -88, 81, -93, 64, -113, -110, -99, 56, -11, -68, -74, -38, 33, 16, -1, -13, -46, -51, 12, 19, -20, 95, -105, 68, 23, -60, -89, 126, Base64.padSymbol, 100, 93, 25, 115, 96, -127, 79, -36, 34, 42, -112, -120, 70, -18, -72, 20, -34, 94, 11, -37, -32, 50, 58, 10, 73, 6, 36, 92, -62, -45, -84, 98, -111, -107, -28, 121, -25, -56, 55, 109, -115, -43, 78, -87, 108, 86, -12, -22, 101, 122, -82, 8, -70, 120, 37, 46, 28, -90, -76, -58, -24, -35, 116, 31, 75, -67, -117, -118, 112, 62, -75, 102, 72, 3, -10, 14, 97, 53, 87, -71, -122, -63, 29, -98, -31, -8, -104, 17, 105, -39, -114, -108, -101, 30, -121, -23, -50, 85, 40, -33, -116, -95, -119, 13, -65, -26, 66, 104, 65, -103, 45, 15, -80, 84, -69, 22};
    public static final byte[] mTWLV = {82, 9, 106, -43, 48, 54, -91, 56, -65, 64, -93, -98, -127, -13, -41, -5, 124, -29, 57, -126, -101, 47, -1, -121, 52, -114, 67, 68, -60, -34, -23, -53, 84, 123, -108, 50, -90, -62, 35, Base64.padSymbol, -18, 76, -107, 11, 66, -6, -61, 78, 8, 46, -95, 102, 40, -39, 36, -78, 118, 91, -94, 73, 109, -117, -47, 37, 114, -8, -10, 100, -122, 104, -104, 22, -44, -92, 92, -52, 93, 101, -74, -110, 108, 112, 72, 80, -3, -19, -71, -38, 94, 21, 70, 87, -89, -115, -99, -124, -112, -40, -85, 0, -116, -68, -45, 10, -9, -28, 88, 5, -72, -77, 69, 6, -48, 44, 30, -113, -54, 63, 15, 2, -63, -81, -67, 3, 1, 19, -118, 107, 58, -111, 17, 65, 79, 103, -36, -22, -105, -14, -49, -50, -16, -76, -26, 115, -106, -84, 116, 34, -25, -83, 53, -123, -30, -7, 55, -24, 28, 117, -33, 110, 71, -15, 26, 113, 29, 41, -59, -119, 111, -73, 98, 14, -86, 24, -66, 27, -4, 86, 62, 75, -58, -46, 121, 32, -102, -37, -64, -2, 120, -51, 90, -12, 31, -35, -88, 51, -120, 7, -57, 49, -79, 18, 16, 89, 39, ByteCompanionObject.MIN_VALUE, -20, 95, 96, 81, ByteCompanionObject.MAX_VALUE, -87, 25, -75, 74, 13, 45, -27, 122, -97, -109, -55, -100, -17, -96, -32, 59, 77, -82, 42, -11, -80, -56, -21, -69, 60, -125, 83, -103, 97, 23, 43, 4, 126, -70, 119, -42, 38, -31, 105, 20, 99, 85, 33, 12, 125};
    public static final int[] rJCQt16 = {1, 2, 4, 8, 16, 32, 64, 128, 27, 54, 108, 216, 171, 77, Constants.ACTION_PASSWORD_FOUND, 47, 94, 188, 99, p497q7.SFMiYa.INTENT_PASSWORD_RESET, Constants.ACTION_PASSWORD_VIEWER, 53, 106, p497q7.SFMiYa.REQUEST_CODE_CAMERA_UPLOAD, 179, 125, 250, 239, 197, 145};
    public static byte[][] jAM6dcNA = {new byte[]{0, 8, 16, 24}, new byte[]{0, 8, 16, 24}, new byte[]{0, 8, 16, 24}, new byte[]{0, 8, 16, 32}, new byte[]{0, 8, 24, 32}};
    public static byte[][] rtsRj = {new byte[]{0, 24, 16, 8}, new byte[]{0, 32, 24, 16}, new byte[]{0, 40, 32, 24}, new byte[]{0, 48, 40, 24}, new byte[]{0, 56, 40, 32}};

    public YcaGN() {
        this(128);
    }

    public final void bsO5Vo(byte[] bArr, int i10) {
        this.osx7Pl0E = bArr[i10] & UByte.MAX_VALUE;
        this.dUI84 = bArr[i10 + 1] & UByte.MAX_VALUE;
        int i11 = i10 + 3;
        this.oZ7qYn = bArr[i10 + 2] & UByte.MAX_VALUE;
        int i12 = i10 + 4;
        this.rjljd6i = bArr[i11] & UByte.MAX_VALUE;
        for (int i13 = 8; i13 != this.eszJ2B0a; i13 += 8) {
            this.osx7Pl0E |= ((long) (bArr[i12] & UByte.MAX_VALUE)) << i13;
            this.dUI84 |= ((long) (bArr[i12 + 1] & UByte.MAX_VALUE)) << i13;
            int i14 = i12 + 3;
            this.oZ7qYn |= ((long) (bArr[i12 + 2] & UByte.MAX_VALUE)) << i13;
            i12 += 4;
            this.rjljd6i |= ((long) (bArr[i14] & UByte.MAX_VALUE)) << i13;
        }
    }

    public final void dUI84() {
        long jUYRSwDm = 0;
        long jUYRSwDm2 = 0;
        long jUYRSwDm3 = 0;
        long jUYRSwDm4 = 0;
        for (int i10 = 0; i10 < this.eszJ2B0a; i10 += 8) {
            int i11 = (int) ((this.osx7Pl0E >> i10) & 255);
            int i12 = (int) ((this.dUI84 >> i10) & 255);
            int i13 = (int) ((this.oZ7qYn >> i10) & 255);
            int i14 = (int) ((this.rjljd6i >> i10) & 255);
            jUYRSwDm |= ((long) ((((uYRSwDm(i11) ^ yxejkub(i12)) ^ i13) ^ i14) & 255)) << i10;
            jUYRSwDm4 |= ((long) ((((uYRSwDm(i12) ^ yxejkub(i13)) ^ i14) ^ i11) & 255)) << i10;
            jUYRSwDm2 |= ((long) ((((uYRSwDm(i13) ^ yxejkub(i14)) ^ i11) ^ i12) & 255)) << i10;
            jUYRSwDm3 = (((long) ((((uYRSwDm(i14) ^ yxejkub(i11)) ^ i12) ^ i13) & 255)) << i10) | jUYRSwDm3;
        }
        this.osx7Pl0E = jUYRSwDm;
        this.dUI84 = jUYRSwDm4;
        this.oZ7qYn = jUYRSwDm2;
        this.rjljd6i = jUYRSwDm3;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eszJ2B0a() {
        return this.eszJ2B0a / 2;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public String getAlgorithmName() {
        return "Rijndael";
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        if (!(jqavh instanceof Or.VX4rr)) {
            throw new IllegalArgumentException("invalid parameter passed to Rijndael init - " + jqavh.getClass().getName());
        }
        byte[] bArrAXYSYCVY = ((Or.VX4rr) jqavh).aXYSYCVY();
        this.ivfTYNl = uTIfLNK0(bArrAXYSYCVY);
        this.zPJpxWz = z10;
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(new Dr.AAnYcst(getAlgorithmName(), bArrAXYSYCVY.length * 8, jqavh, TPlO3.eszJ2B0a(z10)));
    }

    public final void ivfTYNl() {
        long jRtsRj = 0;
        long jRtsRj2 = 0;
        long jRtsRj3 = 0;
        long jRtsRj4 = 0;
        for (int i10 = 0; i10 < this.eszJ2B0a; i10 += 8) {
            int i11 = (int) ((this.osx7Pl0E >> i10) & 255);
            int i12 = (int) ((this.dUI84 >> i10) & 255);
            int i13 = (int) ((this.oZ7qYn >> i10) & 255);
            int i14 = (int) ((this.rjljd6i >> i10) & 255);
            int i15 = -1;
            int i16 = i11 != 0 ? uTIfLNK0[i11 & 255] & UByte.MAX_VALUE : -1;
            int i17 = i12 != 0 ? uTIfLNK0[i12 & 255] & UByte.MAX_VALUE : -1;
            int i18 = i13 != 0 ? uTIfLNK0[i13 & 255] & UByte.MAX_VALUE : -1;
            if (i14 != 0) {
                i15 = uTIfLNK0[i14 & 255] & UByte.MAX_VALUE;
            }
            jRtsRj |= ((long) ((((rtsRj(i16) ^ rJCQt16(i17)) ^ jAM6dcNA(i18)) ^ mTWLV(i15)) & 255)) << i10;
            jRtsRj4 |= ((long) ((((rtsRj(i17) ^ rJCQt16(i18)) ^ jAM6dcNA(i15)) ^ mTWLV(i16)) & 255)) << i10;
            jRtsRj2 |= ((long) ((((rtsRj(i18) ^ rJCQt16(i15)) ^ jAM6dcNA(i16)) ^ mTWLV(i17)) & 255)) << i10;
            jRtsRj3 = (((long) ((((rtsRj(i15) ^ rJCQt16(i16)) ^ jAM6dcNA(i17)) ^ mTWLV(i18)) & 255)) << i10) | jRtsRj3;
        }
        this.osx7Pl0E = jRtsRj;
        this.dUI84 = jRtsRj4;
        this.oZ7qYn = jRtsRj2;
        this.rjljd6i = jRtsRj3;
    }

    public final byte jAM6dcNA(int i10) {
        if (i10 >= 0) {
            return uYRSwDm[i10 + 238];
        }
        return (byte) 0;
    }

    public final byte mTWLV(int i10) {
        if (i10 >= 0) {
            return uYRSwDm[i10 + p497q7.SFMiYa.PP_SAVED_CARD_REQUEST_CODE];
        }
        return (byte) 0;
    }

    public final long n84TFkA9(long j10, int i10) {
        return ((j10 << (this.eszJ2B0a - i10)) | (j10 >>> i10)) & this.aXYSYCVY;
    }

    public final void oZ7qYn(byte[] bArr) {
        this.dUI84 = n84TFkA9(this.dUI84, bArr[1]);
        this.oZ7qYn = n84TFkA9(this.oZ7qYn, bArr[2]);
        this.rjljd6i = n84TFkA9(this.rjljd6i, bArr[3]);
    }

    public final void osx7Pl0E(long[] jArr) {
        this.osx7Pl0E ^= jArr[0];
        this.dUI84 ^= jArr[1];
        this.oZ7qYn ^= jArr[2];
        this.rjljd6i ^= jArr[3];
    }

    public final void oyaOvpOs(byte[] bArr, int i10) {
        for (int i11 = 0; i11 != this.eszJ2B0a; i11 += 8) {
            bArr[i10] = (byte) (this.osx7Pl0E >> i11);
            bArr[i10 + 1] = (byte) (this.dUI84 >> i11);
            int i12 = i10 + 3;
            bArr[i10 + 2] = (byte) (this.oZ7qYn >> i11);
            i10 += 4;
            bArr[i12] = (byte) (this.rjljd6i >> i11);
        }
    }

    public final void q1ORKN(long[][] jArr) {
        osx7Pl0E(jArr[0]);
        for (int i10 = 1; i10 < this.eLbhX59K; i10++) {
            rjljd6i(yxejkub);
            oZ7qYn(this.qLLw0g);
            dUI84();
            osx7Pl0E(jArr[i10]);
        }
        rjljd6i(yxejkub);
        oZ7qYn(this.qLLw0g);
        osx7Pl0E(jArr[this.eLbhX59K]);
    }

    public final void qLLw0g(long[][] jArr) {
        osx7Pl0E(jArr[this.eLbhX59K]);
        rjljd6i(mTWLV);
        oZ7qYn(this.q1ORKN);
        for (int i10 = this.eLbhX59K - 1; i10 > 0; i10--) {
            osx7Pl0E(jArr[i10]);
            ivfTYNl();
            rjljd6i(mTWLV);
            oZ7qYn(this.q1ORKN);
        }
        osx7Pl0E(jArr[0]);
    }

    public final byte rJCQt16(int i10) {
        if (i10 >= 0) {
            return uYRSwDm[i10 + 104];
        }
        return (byte) 0;
    }

    public final void rjljd6i(byte[] bArr) {
        this.osx7Pl0E = zPJpxWz(this.osx7Pl0E, bArr);
        this.dUI84 = zPJpxWz(this.dUI84, bArr);
        this.oZ7qYn = zPJpxWz(this.oZ7qYn, bArr);
        this.rjljd6i = zPJpxWz(this.rjljd6i, bArr);
    }

    public final byte rtsRj(int i10) {
        if (i10 >= 0) {
            return uYRSwDm[i10 + 223];
        }
        return (byte) 0;
    }

    public final long[][] uTIfLNK0(byte[] bArr) {
        int i10;
        int i11 = 8;
        int length = bArr.length * 8;
        int i12 = 1;
        int i13 = 0;
        int i14 = 4;
        byte[][] bArr2 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, 4, 64);
        long[][] jArr = (long[][]) Array.newInstance((Class<?>) Long.TYPE, 15, 4);
        if (length == 128) {
            i10 = 4;
        } else if (length == 160) {
            i10 = 5;
        } else if (length == 192) {
            i10 = 6;
        } else if (length == 224) {
            i10 = 7;
        } else {
            if (length != 256) {
                throw new IllegalArgumentException("Key length not 128/160/192/224/256 bits.");
            }
            i10 = 8;
        }
        this.eLbhX59K = length >= this.zDWsfFRp ? i10 + 6 : (this.eszJ2B0a / 8) + 6;
        int i15 = 0;
        int i16 = 0;
        while (i15 < bArr.length) {
            bArr2[i15 % 4][i15 / 4] = bArr[i16];
            i15++;
            i16++;
        }
        int i17 = 0;
        int i18 = 0;
        while (i17 < i10 && i18 < (this.eLbhX59K + i12) * (this.eszJ2B0a / i11)) {
            int i19 = i13;
            while (i19 < 4) {
                int i20 = this.eszJ2B0a;
                long[] jArr2 = jArr[i18 / (i20 / 8)];
                jArr2[i19] = (((long) (bArr2[i19][i17] & UByte.MAX_VALUE)) << ((i18 * 8) % i20)) | jArr2[i19];
                i19++;
                i12 = i12;
                i11 = i11;
                i13 = i13;
            }
            i17++;
            i18++;
        }
        int i21 = i12;
        int i22 = i13;
        int i23 = i22;
        while (i18 < (this.eLbhX59K + 1) * (this.eszJ2B0a / 8)) {
            int i24 = i22;
            while (i24 < i14) {
                byte[] bArr3 = bArr2[i24];
                i24++;
                bArr3[i22] = (byte) (bArr3[i22] ^ yxejkub[bArr2[i24 % 4][i10 - 1] & UByte.MAX_VALUE]);
            }
            byte[] bArr4 = bArr2[i22];
            int i25 = i23 + 1;
            bArr4[i22] = (byte) (rJCQt16[i23] ^ bArr4[i22]);
            int i26 = i21;
            if (i10 <= 6) {
                while (i26 < i10) {
                    for (int i27 = i22; i27 < i14; i27++) {
                        byte[] bArr5 = bArr2[i27];
                        bArr5[i26] = (byte) (bArr5[i26] ^ bArr5[i26 - 1]);
                    }
                    i26++;
                }
            } else {
                while (i26 < i14) {
                    for (int i28 = i22; i28 < i14; i28++) {
                        byte[] bArr6 = bArr2[i28];
                        bArr6[i26] = (byte) (bArr6[i26] ^ bArr6[i26 - 1]);
                    }
                    i26++;
                }
                for (int i29 = i22; i29 < i14; i29++) {
                    byte[] bArr7 = bArr2[i29];
                    bArr7[i14] = (byte) (bArr7[i14] ^ yxejkub[bArr7[3] & UByte.MAX_VALUE]);
                }
                for (int i30 = 5; i30 < i10; i30++) {
                    for (int i31 = i22; i31 < i14; i31++) {
                        byte[] bArr8 = bArr2[i31];
                        bArr8[i30] = (byte) (bArr8[i30] ^ bArr8[i30 - 1]);
                    }
                }
            }
            int i32 = i22;
            while (i32 < i10 && i18 < (this.eLbhX59K + 1) * (this.eszJ2B0a / 8)) {
                int i33 = i22;
                while (i33 < i14) {
                    int i34 = this.eszJ2B0a;
                    long[] jArr3 = jArr[i18 / (i34 / 8)];
                    jArr3[i33] = (((long) (bArr2[i33][i32] & UByte.MAX_VALUE)) << ((i18 * 8) % i34)) | jArr3[i33];
                    i33++;
                    i10 = i10;
                    i14 = 4;
                }
                i32++;
                i18++;
                i14 = 4;
            }
            i23 = i25;
            i10 = i10;
            i14 = 4;
        }
        return jArr;
    }

    public final byte uYRSwDm(int i10) {
        if (i10 != 0) {
            return uYRSwDm[(uTIfLNK0[i10] & UByte.MAX_VALUE) + 25];
        }
        return (byte) 0;
    }

    public final byte yxejkub(int i10) {
        if (i10 != 0) {
            return uYRSwDm[(uTIfLNK0[i10] & UByte.MAX_VALUE) + 1];
        }
        return (byte) 0;
    }

    public final long zPJpxWz(long j10, byte[] bArr) {
        long j11 = 0;
        for (int i10 = 0; i10 < this.eszJ2B0a; i10 += 8) {
            j11 |= ((long) (bArr[(int) ((j10 >> i10) & 255)] & UByte.MAX_VALUE)) << i10;
        }
        return j11;
    }

    public YcaGN(int i10) {
        if (i10 == 128) {
            this.eszJ2B0a = 32;
            this.aXYSYCVY = 4294967295L;
            this.qLLw0g = jAM6dcNA[0];
            this.q1ORKN = rtsRj[0];
        } else if (i10 == 160) {
            this.eszJ2B0a = 40;
            this.aXYSYCVY = 1099511627775L;
            this.qLLw0g = jAM6dcNA[1];
            this.q1ORKN = rtsRj[1];
        } else if (i10 == 192) {
            this.eszJ2B0a = 48;
            this.aXYSYCVY = 281474976710655L;
            this.qLLw0g = jAM6dcNA[2];
            this.q1ORKN = rtsRj[2];
        } else if (i10 == 224) {
            this.eszJ2B0a = 56;
            this.aXYSYCVY = 72057594037927935L;
            this.qLLw0g = jAM6dcNA[3];
            this.q1ORKN = rtsRj[3];
        } else {
            if (i10 != 256) {
                throw new IllegalArgumentException("unknown blocksize to Rijndael");
            }
            this.eszJ2B0a = 64;
            this.aXYSYCVY = -1L;
            this.qLLw0g = jAM6dcNA[4];
            this.q1ORKN = rtsRj[4];
        }
        this.zDWsfFRp = i10;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eLbhX59K(byte[] bArr, int i10, byte[] bArr2, int i11) {
        if (this.ivfTYNl == null) {
            throw new IllegalStateException("Rijndael engine not initialised");
        }
        int i12 = this.eszJ2B0a;
        if ((i12 / 2) + i10 > bArr.length) {
            throw new org.bouncycastle.crypto.AXWzg4r("input buffer too short");
        }
        if ((i12 / 2) + i11 > bArr2.length) {
            throw new org.bouncycastle.crypto.AfGFIA(lkIInf.AKKgMND);
        }
        boolean z10 = this.zPJpxWz;
        bsO5Vo(bArr, i10);
        long[][] jArr = this.ivfTYNl;
        if (z10) {
            q1ORKN(jArr);
        } else {
            qLLw0g(jArr);
        }
        oyaOvpOs(bArr2, i11);
        return this.eszJ2B0a / 2;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void reset() {
    }
}
