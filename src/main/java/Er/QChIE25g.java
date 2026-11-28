package Er;

import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import easypay.manager.Constants;
import kotlin.jvm.internal.ByteCompanionObject;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.instruments.upicollect.view.UpiCollectViewNew;
import net.one97.paytm.scannpay.BR;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: loaded from: classes5.dex */
public final class QChIE25g implements org.bouncycastle.crypto.IMpOqqn, wt.Lx1jI {
    public static final short[] oyaOvpOs;
    public final org.bouncycastle.crypto.SFMiYa aXYSYCVY;
    public long[] dUI84;
    public byte[] eLbhX59K;
    public final long[] eszJ2B0a;
    public short[] ivfTYNl;
    public long[] oZ7qYn;
    public long[] osx7Pl0E;
    public long[] rjljd6i;
    public int zDWsfFRp;
    public long[] zPJpxWz;
    public static final int[] qLLw0g = {24, 35, p497q7.SFMiYa.INTENT_PASSWORD_RESET, 232, 135, 184, 1, 79, 54, 166, 210, 245, 121, 111, 145, 82, 96, 188, Constants.ACTION_START_NB_OTP, 142, SFConstants.STATIC_COMBO_48_RATIO_WIDTH, 12, 123, 53, 29, 224, p497q7.SFMiYa.REQUEST_CODE_PROMO_ADD_MONEY, 194, 46, 75, 254, 87, 21, 119, 55, 229, Constants.ACTION_NB_NEXT_BTN_CLICKED, 240, 74, 218, 88, 201, 41, 10, 177, Constants.ACTION_NB_PREVIOUS_BTN_CLICKED, 107, 133, p497q7.SFMiYa.PP_GOLD_PAYMENT_REQUEST_CODE, 93, 16, 244, 203, 62, 5, 103, 228, 39, 65, 139, 167, 125, Constants.ACTION_CAPTCHA_VIEWER, 216, 251, 238, 124, 102, Constants.EASY_PAY_MINIMIZE_ASSIST, 23, 71, Constants.ACTION_INCORRECT_OTP, 202, 45, 191, 7, 173, 90, 131, 51, 99, 2, 170, 113, 200, 25, 73, 217, 242, 227, 91, 136, Constants.ACTION_PASSWORD_FOUND, 38, 50, SFConstants.STATIC_COMBO_52_RATIO_WIDTH, 233, 15, p497q7.SFMiYa.REQUEST_CODE_PIC_UPLOAD, 128, 190, 205, 52, 72, 255, 122, 144, 95, 32, 104, 26, 174, 180, 84, 147, 34, 100, 241, 115, 18, 64, 8, 195, 236, 219, Constants.ACTION_NB_WV_LOGIN_CLICKED, 141, 61, Constants.ACTION_PASSWORD_VIEWER, 0, 207, 43, 118, 130, p497q7.SFMiYa.REQUEST_CODE_IMAGE_CROP, 27, 181, 175, 106, 80, 69, 243, 48, 239, 63, 85, 162, SDKConstants.REQUEST_CODE_UPI_SET_PIN, 101, 186, 47, 192, 222, 28, 253, 77, 146, 117, 6, BR.view, 178, 230, 14, 31, 98, p497q7.SFMiYa.REQUEST_CODE_CAMERA_UPLOAD, 168, Constants.ACTION_PASSWORD_VIEWER_WITHOUT_SUBMIT_BTN, 249, 197, 37, 89, 132, 114, 57, 76, 94, 120, 56, BR.viewModel, 209, 165, 226, 97, 179, 33, Constants.ACTION_DELAY_PASSWORD_FOUND, 30, 67, p497q7.SFMiYa.PP_SAVED_CARD_REQUEST_CODE, 252, 4, 81, Constants.ACTION_REMOVE_NB_LAYOUT, 109, 13, 250, 223, 126, 36, 59, 171, 206, 17, 143, 78, 183, CJRWalletConstants.BALANCE_INSUFFICIENT, 60, 129, 148, 247, 185, 19, 44, 211, 231, 110, 196, 3, 86, 68, 127, 169, 42, UpiCollectViewNew.REQUEST_CODE_UPI_APP, 193, 83, p497q7.SFMiYa.REQUEST_CHECK_SETTINGS, 11, Constants.ACTION_SAVE_CUST_ID, 108, 49, 116, 246, 70, 172, 137, 20, Constants.EASY_PAY_GENERIC_CALLBACK, 22, 58, 105, 9, 112, 182, 208, 237, 204, 66, Constants.ACTION_UID_VIEWER, HomeRevampV3.BANNER_2XN_CELL_HEIGHT_DP, 40, 92, 248, 134};
    public static final long[] q1ORKN = new long[256];
    public static final long[] uTIfLNK0 = new long[256];
    public static final long[] uYRSwDm = new long[256];
    public static final long[] yxejkub = new long[256];
    public static final long[] mTWLV = new long[256];
    public static final long[] rJCQt16 = new long[256];
    public static final long[] jAM6dcNA = new long[256];
    public static final long[] rtsRj = new long[256];

    static {
        short[] sArr = new short[32];
        oyaOvpOs = sArr;
        sArr[31] = 8;
        for (int i10 = 0; i10 < 256; i10++) {
            int i11 = qLLw0g[i10];
            int iOsx7Pl0E = osx7Pl0E(i11);
            int iOsx7Pl0E2 = osx7Pl0E(iOsx7Pl0E);
            int i12 = iOsx7Pl0E2 ^ i11;
            int iOsx7Pl0E3 = osx7Pl0E(iOsx7Pl0E2);
            int i13 = iOsx7Pl0E3 ^ i11;
            q1ORKN[i10] = dUI84(i11, i11, iOsx7Pl0E2, i11, iOsx7Pl0E3, i12, iOsx7Pl0E, i13);
            uTIfLNK0[i10] = dUI84(i13, i11, i11, iOsx7Pl0E2, i11, iOsx7Pl0E3, i12, iOsx7Pl0E);
            uYRSwDm[i10] = dUI84(iOsx7Pl0E, i13, i11, i11, iOsx7Pl0E2, i11, iOsx7Pl0E3, i12);
            yxejkub[i10] = dUI84(i12, iOsx7Pl0E, i13, i11, i11, iOsx7Pl0E2, i11, iOsx7Pl0E3);
            mTWLV[i10] = dUI84(iOsx7Pl0E3, i12, iOsx7Pl0E, i13, i11, i11, iOsx7Pl0E2, i11);
            rJCQt16[i10] = dUI84(i11, iOsx7Pl0E3, i12, iOsx7Pl0E, i13, i11, i11, iOsx7Pl0E2);
            jAM6dcNA[i10] = dUI84(iOsx7Pl0E2, i11, iOsx7Pl0E3, i12, iOsx7Pl0E, i13, i11, i11);
            rtsRj[i10] = dUI84(i11, iOsx7Pl0E2, i11, iOsx7Pl0E3, i12, iOsx7Pl0E, i13, i11);
        }
    }

    public QChIE25g() {
        this(org.bouncycastle.crypto.SFMiYa.ANY);
    }

    public static long dUI84(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        return (((((((((long) i11) << 48) ^ (((long) i10) << 56)) ^ (((long) i12) << 40)) ^ (((long) i13) << 32)) ^ (((long) i14) << 24)) ^ (((long) i15) << 16)) ^ (((long) i16) << 8)) ^ ((long) i17);
    }

    public static int osx7Pl0E(int i10) {
        return ((-(i10 >>> 7)) & 285) ^ (i10 << 1);
    }

    private void zDWsfFRp() {
        byte[] bArrELbhX59K = eLbhX59K();
        byte[] bArr = this.eLbhX59K;
        int i10 = this.zDWsfFRp;
        bArr[i10] = (byte) (bArr[i10] | ByteCompanionObject.MIN_VALUE);
        int i11 = i10 + 1;
        this.zDWsfFRp = i11;
        if (i11 == bArr.length) {
            rjljd6i(bArr, 0);
        }
        if (this.zDWsfFRp > 32) {
            while (this.zDWsfFRp != 0) {
                update((byte) 0);
            }
        }
        while (this.zDWsfFRp <= 32) {
            update((byte) 0);
        }
        System.arraycopy(bArrELbhX59K, 0, this.eLbhX59K, 32, bArrELbhX59K.length);
        rjljd6i(this.eLbhX59K, 0);
    }

    @Override // wt.Lx1jI
    public wt.Lx1jI copy() {
        return new QChIE25g(this);
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public int doFinal(byte[] bArr, int i10) {
        zDWsfFRp();
        wt.SFMiYa.bsO5Vo(this.osx7Pl0E, bArr, i10);
        reset();
        return getDigestSize();
    }

    public final byte[] eLbhX59K() {
        byte[] bArr = new byte[32];
        for (int i10 = 0; i10 < 32; i10++) {
            bArr[i10] = (byte) (this.ivfTYNl[i10] & 255);
        }
        return bArr;
    }

    @Override // wt.Lx1jI
    public void eszJ2B0a(wt.Lx1jI lx1jI) {
        QChIE25g qChIE25g = (QChIE25g) lx1jI;
        long[] jArr = qChIE25g.eszJ2B0a;
        long[] jArr2 = this.eszJ2B0a;
        System.arraycopy(jArr, 0, jArr2, 0, jArr2.length);
        byte[] bArr = qChIE25g.eLbhX59K;
        byte[] bArr2 = this.eLbhX59K;
        System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
        this.zDWsfFRp = qChIE25g.zDWsfFRp;
        short[] sArr = qChIE25g.ivfTYNl;
        short[] sArr2 = this.ivfTYNl;
        System.arraycopy(sArr, 0, sArr2, 0, sArr2.length);
        long[] jArr3 = qChIE25g.osx7Pl0E;
        long[] jArr4 = this.osx7Pl0E;
        System.arraycopy(jArr3, 0, jArr4, 0, jArr4.length);
        long[] jArr5 = qChIE25g.dUI84;
        long[] jArr6 = this.dUI84;
        System.arraycopy(jArr5, 0, jArr6, 0, jArr6.length);
        long[] jArr7 = qChIE25g.oZ7qYn;
        long[] jArr8 = this.oZ7qYn;
        System.arraycopy(jArr7, 0, jArr8, 0, jArr8.length);
        long[] jArr9 = qChIE25g.rjljd6i;
        long[] jArr10 = this.rjljd6i;
        System.arraycopy(jArr9, 0, jArr10, 0, jArr10.length);
        long[] jArr11 = qChIE25g.zPJpxWz;
        long[] jArr12 = this.zPJpxWz;
        System.arraycopy(jArr11, 0, jArr12, 0, jArr12.length);
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public String getAlgorithmName() {
        return "Whirlpool";
    }

    @Override // org.bouncycastle.crypto.IMpOqqn
    public int getByteLength() {
        return 64;
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public int getDigestSize() {
        return 64;
    }

    public final void ivfTYNl() {
        int i10 = 0;
        for (int length = this.ivfTYNl.length - 1; length >= 0; length--) {
            short[] sArr = this.ivfTYNl;
            int i11 = (sArr[length] & 255) + oyaOvpOs[length] + i10;
            i10 = i11 >>> 8;
            sArr[length] = (short) (i11 & 255);
        }
    }

    public void oZ7qYn() {
        char c10;
        char c11;
        for (int i10 = 0; i10 < 8; i10++) {
            long[] jArr = this.zPJpxWz;
            long j10 = this.rjljd6i[i10];
            long[] jArr2 = this.dUI84;
            long j11 = this.osx7Pl0E[i10];
            jArr2[i10] = j11;
            jArr[i10] = j10 ^ j11;
        }
        for (int i11 = 1; i11 <= 10; i11++) {
            int i12 = 0;
            while (true) {
                c10 = ' ';
                c11 = '(';
                if (i12 >= 8) {
                    break;
                }
                long[] jArr3 = this.oZ7qYn;
                jArr3[i12] = 0;
                long[] jArr4 = q1ORKN;
                long[] jArr5 = this.dUI84;
                long j12 = jArr4[((int) (jArr5[i12 & 7] >>> 56)) & 255];
                jArr3[i12] = j12;
                long j13 = uTIfLNK0[((int) (jArr5[(i12 - 1) & 7] >>> 48)) & 255] ^ j12;
                jArr3[i12] = j13;
                long j14 = j13 ^ uYRSwDm[((int) (jArr5[(i12 - 2) & 7] >>> 40)) & 255];
                jArr3[i12] = j14;
                long j15 = j14 ^ yxejkub[((int) (jArr5[(i12 - 3) & 7] >>> 32)) & 255];
                jArr3[i12] = j15;
                long j16 = j15 ^ mTWLV[((int) (jArr5[(i12 - 4) & 7] >>> 24)) & 255];
                jArr3[i12] = j16;
                long j17 = j16 ^ rJCQt16[((int) (jArr5[(i12 - 5) & 7] >>> 16)) & 255];
                jArr3[i12] = j17;
                long j18 = j17 ^ jAM6dcNA[((int) (jArr5[(i12 - 6) & 7] >>> 8)) & 255];
                jArr3[i12] = j18;
                jArr3[i12] = j18 ^ rtsRj[((int) jArr5[(i12 - 7) & 7]) & 255];
                i12++;
            }
            long[] jArr6 = this.oZ7qYn;
            long[] jArr7 = this.dUI84;
            System.arraycopy(jArr6, 0, jArr7, 0, jArr7.length);
            long[] jArr8 = this.dUI84;
            jArr8[0] = jArr8[0] ^ this.eszJ2B0a[i11];
            int i13 = 0;
            while (i13 < 8) {
                long[] jArr9 = this.oZ7qYn;
                long j19 = this.dUI84[i13];
                jArr9[i13] = j19;
                long[] jArr10 = q1ORKN;
                long[] jArr11 = this.zPJpxWz;
                char c12 = c10;
                char c13 = c11;
                long j20 = j19 ^ jArr10[((int) (jArr11[i13 & 7] >>> 56)) & 255];
                jArr9[i13] = j20;
                long j21 = j20 ^ uTIfLNK0[((int) (jArr11[(i13 - 1) & 7] >>> 48)) & 255];
                jArr9[i13] = j21;
                long j22 = j21 ^ uYRSwDm[((int) (jArr11[(i13 - 2) & 7] >>> c13)) & 255];
                jArr9[i13] = j22;
                long j23 = j22 ^ yxejkub[((int) (jArr11[(i13 - 3) & 7] >>> c12)) & 255];
                jArr9[i13] = j23;
                long j24 = j23 ^ mTWLV[((int) (jArr11[(i13 - 4) & 7] >>> 24)) & 255];
                jArr9[i13] = j24;
                long j25 = j24 ^ rJCQt16[((int) (jArr11[(i13 - 5) & 7] >>> 16)) & 255];
                jArr9[i13] = j25;
                long j26 = j25 ^ jAM6dcNA[((int) (jArr11[(i13 - 6) & 7] >>> 8)) & 255];
                jArr9[i13] = j26;
                jArr9[i13] = j26 ^ rtsRj[((int) jArr11[(i13 - 7) & 7]) & 255];
                i13++;
                c11 = c13;
                c10 = c12;
            }
            long[] jArr12 = this.oZ7qYn;
            long[] jArr13 = this.zPJpxWz;
            System.arraycopy(jArr12, 0, jArr13, 0, jArr13.length);
        }
        for (int i14 = 0; i14 < 8; i14++) {
            long[] jArr14 = this.osx7Pl0E;
            jArr14[i14] = jArr14[i14] ^ (this.zPJpxWz[i14] ^ this.rjljd6i[i14]);
        }
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public void reset() {
        this.zDWsfFRp = 0;
        wt.MY3jR.gA0EO(this.ivfTYNl, (short) 0);
        wt.MY3jR.mK94T(this.eLbhX59K, (byte) 0);
        wt.MY3jR.jdF33N(this.osx7Pl0E, 0L);
        wt.MY3jR.jdF33N(this.dUI84, 0L);
        wt.MY3jR.jdF33N(this.oZ7qYn, 0L);
        wt.MY3jR.jdF33N(this.rjljd6i, 0L);
        wt.MY3jR.jdF33N(this.zPJpxWz, 0L);
    }

    public final void rjljd6i(byte[] bArr, int i10) {
        wt.SFMiYa.zDWsfFRp(this.eLbhX59K, 0, this.rjljd6i);
        oZ7qYn();
        this.zDWsfFRp = 0;
        wt.MY3jR.mK94T(this.eLbhX59K, (byte) 0);
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public void update(byte b10) {
        byte[] bArr = this.eLbhX59K;
        int i10 = this.zDWsfFRp;
        bArr[i10] = b10;
        int i11 = i10 + 1;
        this.zDWsfFRp = i11;
        if (i11 == bArr.length) {
            rjljd6i(bArr, 0);
        }
        ivfTYNl();
    }

    public QChIE25g(QChIE25g qChIE25g) {
        this.eszJ2B0a = new long[11];
        this.eLbhX59K = new byte[64];
        this.zDWsfFRp = 0;
        this.ivfTYNl = new short[32];
        this.osx7Pl0E = new long[8];
        this.dUI84 = new long[8];
        this.oZ7qYn = new long[8];
        this.rjljd6i = new long[8];
        this.zPJpxWz = new long[8];
        org.bouncycastle.crypto.SFMiYa sFMiYa = qChIE25g.aXYSYCVY;
        this.aXYSYCVY = sFMiYa;
        eszJ2B0a(qChIE25g);
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(UjGBKKw.eszJ2B0a(this, getDigestSize(), sFMiYa));
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public void update(byte[] bArr, int i10, int i11) {
        while (i11 > 0) {
            update(bArr[i10]);
            i10++;
            i11--;
        }
    }

    public QChIE25g(org.bouncycastle.crypto.SFMiYa sFMiYa) {
        long[] jArr = new long[11];
        this.eszJ2B0a = jArr;
        this.eLbhX59K = new byte[64];
        this.zDWsfFRp = 0;
        this.ivfTYNl = new short[32];
        this.osx7Pl0E = new long[8];
        this.dUI84 = new long[8];
        this.oZ7qYn = new long[8];
        this.rjljd6i = new long[8];
        this.zPJpxWz = new long[8];
        jArr[0] = 0;
        for (int i10 = 1; i10 <= 10; i10++) {
            int i11 = (i10 - 1) * 8;
            this.eszJ2B0a[i10] = (((((((q1ORKN[i11] & (-72057594037927936L)) ^ (uTIfLNK0[i11 + 1] & 71776119061217280L)) ^ (uYRSwDm[i11 + 2] & 280375465082880L)) ^ (yxejkub[i11 + 3] & 1095216660480L)) ^ (mTWLV[i11 + 4] & 4278190080L)) ^ (rJCQt16[i11 + 5] & 16711680)) ^ (jAM6dcNA[i11 + 6] & 65280)) ^ (rtsRj[i11 + 7] & 255);
        }
        this.aXYSYCVY = sFMiYa;
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(UjGBKKw.eszJ2B0a(this, getDigestSize(), sFMiYa));
    }
}
