package As;

import Cs.SFMiYa;
import Er.ZKBAd;
import easypay.manager.Constants;
import java.security.SecureRandom;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.ByteCompanionObject;
import net.one97.storefront.utils.SFConstants;
import org.bouncycastle.crypto.Kuh1mAB7;

/* JADX INFO: loaded from: classes5.dex */
public abstract class RFQ3AA8 {
    public static final byte[] eszJ2B0a = {83, 105, 103, 69, 100, 52, 52, 56};
    public static final int[] aXYSYCVY = {-1, -1, -1, -1, -1, -1, -1, -2, -1, -1, -1, -1, -1, -1};
    public static final int[] eLbhX59K = {118276190, 40534716, 9670182, 135141552, 85017403, 259173222, 68333082, 171784774, 174973732, 15824510, 73756743, 57518561, 94773951, 248652241, 107736333, 82941708};
    public static final int[] zDWsfFRp = {36764180, 8885695, 130592152, 20104429, 163904957, 30304195, 121295871, 5901357, 125344798, 171541512, 175338348, 209069246, 3626697, 38307682, 24032956, 110359655};
    public static final int[] ivfTYNl = {110141154, 30892124, 160820362, 264558960, 217232225, 47722141, 19029845, 8326902, 183409749, 170134547, 90340180, 222600478, 61097333, 7431335, 198491505, 102372861};
    public static final int[] osx7Pl0E = {221945828, 50763449, 132637478, 109250759, 216053960, 61612587, 50649998, 138339097, 98949899, 248139835, 186410297, 126520782, 47339196, 78164062, 198835543, 169622712};
    public static final Object dUI84 = new Object();
    public static AAnYcst[] oZ7qYn = null;
    public static AAnYcst[] rjljd6i = null;
    public static int[] zPJpxWz = null;

    public static class AAnYcst {
        public int[] aXYSYCVY;
        public int[] eszJ2B0a;

        public AAnYcst() {
            this.eszJ2B0a = p784zs.LNd998w.rjljd6i();
            this.aXYSYCVY = p784zs.LNd998w.rjljd6i();
        }
    }

    public static class LNd998w {
        public int[] aXYSYCVY;
        public int[] dUI84;
        public int[] eLbhX59K;
        public int[] eszJ2B0a;
        public int[] ivfTYNl;
        public int[] oZ7qYn;
        public int[] osx7Pl0E;
        public int[] zDWsfFRp;

        public LNd998w() {
            this.eszJ2B0a = p784zs.LNd998w.rjljd6i();
            this.aXYSYCVY = p784zs.LNd998w.rjljd6i();
            this.eLbhX59K = p784zs.LNd998w.rjljd6i();
            this.zDWsfFRp = p784zs.LNd998w.rjljd6i();
            this.ivfTYNl = p784zs.LNd998w.rjljd6i();
            this.osx7Pl0E = p784zs.LNd998w.rjljd6i();
            this.dUI84 = p784zs.LNd998w.rjljd6i();
            this.oZ7qYn = p784zs.LNd998w.rjljd6i();
        }
    }

    public static final class N1vNRFSd {
        public final int[] eszJ2B0a;

        public N1vNRFSd(int[] iArr) {
            this.eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: renamed from: As.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    public static class C0008RFQ3AA8 {
        public int[] aXYSYCVY;
        public int[] eLbhX59K;
        public int[] eszJ2B0a;

        public C0008RFQ3AA8() {
            this.eszJ2B0a = p784zs.LNd998w.rjljd6i();
            this.aXYSYCVY = p784zs.LNd998w.rjljd6i();
            this.eLbhX59K = p784zs.LNd998w.rjljd6i();
        }
    }

    public static N1vNRFSd aNB31q(byte[] bArr, int i10) {
        byte[] bArrDUI84 = dUI84(bArr, i10, 57);
        if (!ivfTYNl(bArrDUI84)) {
            return null;
        }
        AAnYcst aAnYcst = new AAnYcst();
        if (rjljd6i(bArrDUI84, false, aAnYcst)) {
            return uYRSwDm(aAnYcst);
        }
        return null;
    }

    public static boolean aXYSYCVY(byte[] bArr) {
        return bArr != null && bArr.length < 256;
    }

    public static boolean bsO5Vo(C0008RFQ3AA8 c0008rfq3aa8) {
        p784zs.LNd998w.z3luKc(c0008rfq3aa8.eszJ2B0a);
        p784zs.LNd998w.z3luKc(c0008rfq3aa8.aXYSYCVY);
        p784zs.LNd998w.z3luKc(c0008rfq3aa8.eLbhX59K);
        return p784zs.LNd998w.wtGiK9b(c0008rfq3aa8.eszJ2B0a) && !p784zs.LNd998w.wtGiK9b(c0008rfq3aa8.aXYSYCVY) && p784zs.LNd998w.zDWsfFRp(c0008rfq3aa8.aXYSYCVY, c0008rfq3aa8.eLbhX59K);
    }

    public static void c1pvtY(C0008RFQ3AA8 c0008rfq3aa8, C0008RFQ3AA8 c0008rfq3aa9, LNd998w lNd998w) {
        int[] iArr = lNd998w.eszJ2B0a;
        int[] iArr2 = lNd998w.aXYSYCVY;
        int[] iArr3 = lNd998w.eLbhX59K;
        int[] iArr4 = lNd998w.zDWsfFRp;
        int[] iArr5 = lNd998w.ivfTYNl;
        int[] iArr6 = lNd998w.osx7Pl0E;
        int[] iArr7 = lNd998w.dUI84;
        int[] iArr8 = lNd998w.oZ7qYn;
        p784zs.LNd998w.gA0EO(c0008rfq3aa8.eLbhX59K, c0008rfq3aa9.eLbhX59K, iArr);
        p784zs.LNd998w.myMyVU(iArr, iArr2);
        p784zs.LNd998w.gA0EO(c0008rfq3aa8.eszJ2B0a, c0008rfq3aa9.eszJ2B0a, iArr3);
        p784zs.LNd998w.gA0EO(c0008rfq3aa8.aXYSYCVY, c0008rfq3aa9.aXYSYCVY, iArr4);
        p784zs.LNd998w.gA0EO(iArr3, iArr4, iArr5);
        p784zs.LNd998w.jdF33N(iArr5, 39081, iArr5);
        p784zs.LNd998w.eszJ2B0a(iArr2, iArr5, iArr6);
        p784zs.LNd998w.ydGaB1bU(iArr2, iArr5, iArr7);
        p784zs.LNd998w.eszJ2B0a(c0008rfq3aa8.aXYSYCVY, c0008rfq3aa8.eszJ2B0a, iArr8);
        p784zs.LNd998w.eszJ2B0a(c0008rfq3aa9.aXYSYCVY, c0008rfq3aa9.eszJ2B0a, iArr5);
        p784zs.LNd998w.gA0EO(iArr8, iArr5, iArr8);
        p784zs.LNd998w.eszJ2B0a(iArr4, iArr3, iArr2);
        p784zs.LNd998w.ydGaB1bU(iArr4, iArr3, iArr5);
        p784zs.LNd998w.ivfTYNl(iArr2);
        p784zs.LNd998w.ydGaB1bU(iArr8, iArr2, iArr8);
        p784zs.LNd998w.gA0EO(iArr8, iArr, iArr8);
        p784zs.LNd998w.gA0EO(iArr5, iArr, iArr5);
        p784zs.LNd998w.gA0EO(iArr6, iArr8, c0008rfq3aa9.eszJ2B0a);
        p784zs.LNd998w.gA0EO(iArr5, iArr7, c0008rfq3aa9.aXYSYCVY);
        p784zs.LNd998w.gA0EO(iArr6, iArr7, c0008rfq3aa9.eLbhX59K);
    }

    public static void ceTXybVl(byte[] bArr, C0008RFQ3AA8 c0008rfq3aa8) {
        z3luKc();
        int[] iArr = new int[15];
        As.N1vNRFSd.aXYSYCVY(bArr, iArr);
        As.N1vNRFSd.dUI84(SFConstants.REMINDER_ANIMATION_SMALL_TO_BIG_DURATION, iArr, iArr);
        AAnYcst aAnYcst = new AAnYcst();
        LNd998w lNd998w = new LNd998w();
        fk0tr(c0008rfq3aa8);
        int i10 = 17;
        while (true) {
            int i11 = i10;
            for (int i12 = 0; i12 < 5; i12++) {
                int i13 = 0;
                for (int i14 = 0; i14 < 5; i14++) {
                    i13 = (i13 & (~(1 << i14))) ^ ((iArr[i11 >>> 5] >>> (i11 & 31)) << i14);
                    i11 += 18;
                }
                int i15 = (i13 >>> 4) & 1;
                jdF33N(i12, ((-i15) ^ i13) & 15, aAnYcst);
                p784zs.LNd998w.dUI84(i15, aAnYcst.eszJ2B0a);
                sMxPLer(aAnYcst, c0008rfq3aa8, lNd998w);
            }
            i10--;
            if (i10 < 0) {
                return;
            } else {
                wtGiK9b(c0008rfq3aa8, lNd998w);
            }
        }
    }

    public static void d3penA(byte[] bArr, byte[] bArr2, int i10) {
        C0008RFQ3AA8 c0008rfq3aa8 = new C0008RFQ3AA8();
        ceTXybVl(bArr, c0008rfq3aa8);
        if (uTIfLNK0(c0008rfq3aa8, bArr2, i10) == 0) {
            throw new IllegalStateException();
        }
    }

    public static byte[] dUI84(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        return bArr2;
    }

    public static void eImdmIyv(boolean z10, AAnYcst aAnYcst, C0008RFQ3AA8 c0008rfq3aa8, LNd998w lNd998w) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        int[] iArr5 = lNd998w.aXYSYCVY;
        int[] iArr6 = lNd998w.eLbhX59K;
        int[] iArr7 = lNd998w.zDWsfFRp;
        int[] iArr8 = lNd998w.ivfTYNl;
        int[] iArr9 = lNd998w.osx7Pl0E;
        int[] iArr10 = lNd998w.dUI84;
        int[] iArr11 = lNd998w.oZ7qYn;
        if (z10) {
            p784zs.LNd998w.ydGaB1bU(aAnYcst.aXYSYCVY, aAnYcst.eszJ2B0a, iArr11);
            iArr2 = iArr5;
            iArr = iArr8;
            iArr4 = iArr9;
            iArr3 = iArr10;
        } else {
            p784zs.LNd998w.eszJ2B0a(aAnYcst.aXYSYCVY, aAnYcst.eszJ2B0a, iArr11);
            iArr = iArr5;
            iArr2 = iArr8;
            iArr3 = iArr9;
            iArr4 = iArr10;
        }
        p784zs.LNd998w.myMyVU(c0008rfq3aa8.eLbhX59K, iArr5);
        p784zs.LNd998w.gA0EO(aAnYcst.eszJ2B0a, c0008rfq3aa8.eszJ2B0a, iArr6);
        p784zs.LNd998w.gA0EO(aAnYcst.aXYSYCVY, c0008rfq3aa8.aXYSYCVY, iArr7);
        p784zs.LNd998w.gA0EO(iArr6, iArr7, iArr8);
        p784zs.LNd998w.jdF33N(iArr8, 39081, iArr8);
        p784zs.LNd998w.eszJ2B0a(iArr5, iArr8, iArr3);
        p784zs.LNd998w.ydGaB1bU(iArr5, iArr8, iArr4);
        p784zs.LNd998w.eszJ2B0a(c0008rfq3aa8.aXYSYCVY, c0008rfq3aa8.eszJ2B0a, iArr8);
        p784zs.LNd998w.gA0EO(iArr11, iArr8, iArr11);
        p784zs.LNd998w.eszJ2B0a(iArr7, iArr6, iArr);
        p784zs.LNd998w.ydGaB1bU(iArr7, iArr6, iArr2);
        p784zs.LNd998w.ivfTYNl(iArr);
        p784zs.LNd998w.ydGaB1bU(iArr11, iArr5, iArr11);
        p784zs.LNd998w.gA0EO(iArr11, c0008rfq3aa8.eLbhX59K, iArr11);
        p784zs.LNd998w.gA0EO(iArr8, c0008rfq3aa8.eLbhX59K, iArr8);
        p784zs.LNd998w.gA0EO(iArr9, iArr11, c0008rfq3aa8.eszJ2B0a);
        p784zs.LNd998w.gA0EO(iArr8, iArr10, c0008rfq3aa8.aXYSYCVY);
        p784zs.LNd998w.gA0EO(iArr9, iArr10, c0008rfq3aa8.eLbhX59K);
    }

    public static int eLbhX59K(AAnYcst aAnYcst) {
        int[] iArrRjljd6i = p784zs.LNd998w.rjljd6i();
        int[] iArrRjljd6i2 = p784zs.LNd998w.rjljd6i();
        int[] iArrRjljd6i3 = p784zs.LNd998w.rjljd6i();
        p784zs.LNd998w.myMyVU(aAnYcst.eszJ2B0a, iArrRjljd6i2);
        p784zs.LNd998w.myMyVU(aAnYcst.aXYSYCVY, iArrRjljd6i3);
        p784zs.LNd998w.gA0EO(iArrRjljd6i2, iArrRjljd6i3, iArrRjljd6i);
        p784zs.LNd998w.eszJ2B0a(iArrRjljd6i2, iArrRjljd6i3, iArrRjljd6i2);
        p784zs.LNd998w.jdF33N(iArrRjljd6i, 39081, iArrRjljd6i);
        p784zs.LNd998w.aNB31q(iArrRjljd6i);
        p784zs.LNd998w.eszJ2B0a(iArrRjljd6i, iArrRjljd6i2, iArrRjljd6i);
        p784zs.LNd998w.z3luKc(iArrRjljd6i);
        p784zs.LNd998w.z3luKc(iArrRjljd6i3);
        return p784zs.LNd998w.nyeBEo(iArrRjljd6i) & (~p784zs.LNd998w.nyeBEo(iArrRjljd6i3));
    }

    public static void eTQUrp(AAnYcst aAnYcst, C0008RFQ3AA8 c0008rfq3aa8) {
        p784zs.LNd998w.oZ7qYn(aAnYcst.eszJ2B0a, 0, c0008rfq3aa8.eszJ2B0a, 0);
        p784zs.LNd998w.oZ7qYn(aAnYcst.aXYSYCVY, 0, c0008rfq3aa8.aXYSYCVY, 0);
        p784zs.LNd998w.egsKh(c0008rfq3aa8.eLbhX59K);
    }

    public static void egsKh(byte[] bArr, int i10, byte[] bArr2) {
        System.arraycopy(bArr, i10, bArr2, 0, 56);
        bArr2[0] = (byte) (bArr2[0] & 252);
        bArr2[55] = (byte) (bArr2[55] | ByteCompanionObject.MIN_VALUE);
        bArr2[56] = 0;
    }

    public static byte[] eszJ2B0a(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        int[] iArr = new int[28];
        As.N1vNRFSd.aXYSYCVY(bArr, iArr);
        int[] iArr2 = new int[14];
        As.N1vNRFSd.aXYSYCVY(bArr2, iArr2);
        int[] iArr3 = new int[14];
        As.N1vNRFSd.aXYSYCVY(bArr3, iArr3);
        SFMiYa.gA0EO(14, iArr2, iArr3, iArr);
        byte[] bArr4 = new byte[114];
        As.MY3jR.dUI84(iArr, 0, 28, bArr4, 0);
        return As.N1vNRFSd.ivfTYNl(bArr4);
    }

    public static void f4bPf(zs.RFQ3AA8.MY3jR mY3jR, byte[] bArr, int i10, int[] iArr, int[] iArr2) {
        if (mY3jR == null) {
            throw new NullPointerException("This method is only for use by X448");
        }
        byte[] bArr2 = new byte[57];
        egsKh(bArr, i10, bArr2);
        C0008RFQ3AA8 c0008rfq3aa8 = new C0008RFQ3AA8();
        ceTXybVl(bArr2, c0008rfq3aa8);
        if (zDWsfFRp(c0008rfq3aa8) == 0) {
            throw new IllegalStateException();
        }
        p784zs.LNd998w.oZ7qYn(c0008rfq3aa8.eszJ2B0a, 0, iArr, 0);
        p784zs.LNd998w.oZ7qYn(c0008rfq3aa8.aXYSYCVY, 0, iArr2, 0);
    }

    public static boolean fIz14cTt(byte[] bArr, int i10, N1vNRFSd n1vNRFSd, byte[] bArr2, byte[] bArr3, int i11, int i12) {
        return rtsRj(bArr, i10, n1vNRFSd, bArr2, (byte) 0, bArr3, i11, i12);
    }

    public static void fk0tr(C0008RFQ3AA8 c0008rfq3aa8) {
        p784zs.LNd998w.fIz14cTt(c0008rfq3aa8.eszJ2B0a);
        p784zs.LNd998w.egsKh(c0008rfq3aa8.aXYSYCVY);
        p784zs.LNd998w.egsKh(c0008rfq3aa8.eLbhX59K);
    }

    public static void gA0EO(AAnYcst aAnYcst, C0008RFQ3AA8[] c0008rfq3aa8Arr, int i10, int i11, LNd998w lNd998w) {
        C0008RFQ3AA8 c0008rfq3aa8 = new C0008RFQ3AA8();
        eTQUrp(aAnYcst, c0008rfq3aa8);
        wtGiK9b(c0008rfq3aa8, lNd998w);
        C0008RFQ3AA8 c0008rfq3aa9 = new C0008RFQ3AA8();
        c0008rfq3aa8Arr[i10] = c0008rfq3aa9;
        eTQUrp(aAnYcst, c0008rfq3aa9);
        for (int i12 = 1; i12 < i11; i12++) {
            int i13 = i10 + i12;
            C0008RFQ3AA8 c0008rfq3aa10 = new C0008RFQ3AA8();
            c0008rfq3aa8Arr[i13] = c0008rfq3aa10;
            nyeBEo(c0008rfq3aa8Arr[i13 - 1], c0008rfq3aa10);
            c1pvtY(c0008rfq3aa8, c0008rfq3aa8Arr[i13], lNd998w);
        }
    }

    public static boolean ivfTYNl(byte[] bArr) {
        if ((bArr[56] & ByteCompanionObject.MAX_VALUE) != 0) {
            return false;
        }
        int iELbhX59K = As.MY3jR.eLbhX59K(bArr, 52);
        int i10 = aXYSYCVY[13] ^ iELbhX59K;
        for (int i11 = 12; i11 > 0; i11--) {
            int iELbhX59K2 = As.MY3jR.eLbhX59K(bArr, i11 * 4);
            if (i10 == 0 && iELbhX59K2 - Integer.MIN_VALUE > aXYSYCVY[i11] - Integer.MIN_VALUE) {
                return false;
            }
            iELbhX59K |= iELbhX59K2;
            i10 |= aXYSYCVY[i11] ^ iELbhX59K2;
        }
        int iELbhX59K3 = As.MY3jR.eLbhX59K(bArr, 0);
        if (iELbhX59K != 0 || iELbhX59K3 - Integer.MIN_VALUE > -2147483647) {
            return i10 != 0 || iELbhX59K3 + Integer.MIN_VALUE < aXYSYCVY[0] - (-2147483647);
        }
        return false;
    }

    public static void jAM6dcNA(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, byte b10, byte[] bArr4, int i12, int i13, byte[] bArr5, int i14) {
        if (!aXYSYCVY(bArr3)) {
            throw new IllegalArgumentException("ctx");
        }
        Kuh1mAB7 kuh1mAB7OZ7qYn = oZ7qYn();
        byte[] bArr6 = new byte[114];
        kuh1mAB7OZ7qYn.update(bArr, i10, 57);
        kuh1mAB7OZ7qYn.aXYSYCVY(bArr6, 0, 114);
        byte[] bArr7 = new byte[57];
        egsKh(bArr6, 0, bArr7);
        rJCQt16(kuh1mAB7OZ7qYn, bArr6, bArr7, bArr2, i11, bArr3, b10, bArr4, i12, i13, bArr5, i14);
    }

    public static void jdF33N(int i10, int i11, AAnYcst aAnYcst) {
        int i12 = i10 * ConstantsKt.MINIMUM_BLOCK_SIZE;
        for (int i13 = 0; i13 < 16; i13++) {
            int i14 = ((i13 ^ i11) - 1) >> 31;
            p784zs.LNd998w.osx7Pl0E(i14, zPJpxWz, i12, aAnYcst.eszJ2B0a, 0);
            p784zs.LNd998w.osx7Pl0E(i14, zPJpxWz, i12 + 16, aAnYcst.aXYSYCVY, 0);
            i12 += 32;
        }
    }

    public static void mK94T(boolean z10, C0008RFQ3AA8 c0008rfq3aa8, C0008RFQ3AA8 c0008rfq3aa9, LNd998w lNd998w) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        int[] iArr5 = lNd998w.eszJ2B0a;
        int[] iArr6 = lNd998w.aXYSYCVY;
        int[] iArr7 = lNd998w.eLbhX59K;
        int[] iArr8 = lNd998w.zDWsfFRp;
        int[] iArr9 = lNd998w.ivfTYNl;
        int[] iArr10 = lNd998w.osx7Pl0E;
        int[] iArr11 = lNd998w.dUI84;
        int[] iArr12 = lNd998w.oZ7qYn;
        if (z10) {
            p784zs.LNd998w.ydGaB1bU(c0008rfq3aa8.aXYSYCVY, c0008rfq3aa8.eszJ2B0a, iArr12);
            iArr2 = iArr6;
            iArr = iArr9;
            iArr4 = iArr10;
            iArr3 = iArr11;
        } else {
            p784zs.LNd998w.eszJ2B0a(c0008rfq3aa8.aXYSYCVY, c0008rfq3aa8.eszJ2B0a, iArr12);
            iArr = iArr6;
            iArr2 = iArr9;
            iArr3 = iArr10;
            iArr4 = iArr11;
        }
        p784zs.LNd998w.gA0EO(c0008rfq3aa8.eLbhX59K, c0008rfq3aa9.eLbhX59K, iArr5);
        p784zs.LNd998w.myMyVU(iArr5, iArr6);
        p784zs.LNd998w.gA0EO(c0008rfq3aa8.eszJ2B0a, c0008rfq3aa9.eszJ2B0a, iArr7);
        p784zs.LNd998w.gA0EO(c0008rfq3aa8.aXYSYCVY, c0008rfq3aa9.aXYSYCVY, iArr8);
        p784zs.LNd998w.gA0EO(iArr7, iArr8, iArr9);
        p784zs.LNd998w.jdF33N(iArr9, 39081, iArr9);
        p784zs.LNd998w.eszJ2B0a(iArr6, iArr9, iArr3);
        p784zs.LNd998w.ydGaB1bU(iArr6, iArr9, iArr4);
        p784zs.LNd998w.eszJ2B0a(c0008rfq3aa9.aXYSYCVY, c0008rfq3aa9.eszJ2B0a, iArr9);
        p784zs.LNd998w.gA0EO(iArr12, iArr9, iArr12);
        p784zs.LNd998w.eszJ2B0a(iArr8, iArr7, iArr);
        p784zs.LNd998w.ydGaB1bU(iArr8, iArr7, iArr2);
        p784zs.LNd998w.ivfTYNl(iArr);
        p784zs.LNd998w.ydGaB1bU(iArr12, iArr6, iArr12);
        p784zs.LNd998w.gA0EO(iArr12, iArr5, iArr12);
        p784zs.LNd998w.gA0EO(iArr9, iArr5, iArr9);
        p784zs.LNd998w.gA0EO(iArr10, iArr12, c0008rfq3aa9.eszJ2B0a);
        p784zs.LNd998w.gA0EO(iArr9, iArr11, c0008rfq3aa9.aXYSYCVY);
        p784zs.LNd998w.gA0EO(iArr10, iArr11, c0008rfq3aa9.eLbhX59K);
    }

    public static N1vNRFSd mTWLV(byte[] bArr, int i10) {
        Kuh1mAB7 kuh1mAB7OZ7qYn = oZ7qYn();
        byte[] bArr2 = new byte[114];
        kuh1mAB7OZ7qYn.update(bArr, i10, 57);
        kuh1mAB7OZ7qYn.aXYSYCVY(bArr2, 0, 114);
        byte[] bArr3 = new byte[57];
        egsKh(bArr2, 0, bArr3);
        C0008RFQ3AA8 c0008rfq3aa8 = new C0008RFQ3AA8();
        ceTXybVl(bArr3, c0008rfq3aa8);
        AAnYcst aAnYcst = new AAnYcst();
        n84TFkA9(c0008rfq3aa8, aAnYcst);
        if (eLbhX59K(aAnYcst) != 0) {
            return uYRSwDm(aAnYcst);
        }
        throw new IllegalStateException();
    }

    public static void myMyVU(int[] iArr, int[] iArr2, AAnYcst aAnYcst, int[] iArr3, AAnYcst aAnYcst2, C0008RFQ3AA8 c0008rfq3aa8) {
        int i10;
        z3luKc();
        byte[] bArr = new byte[SFConstants.REMINDER_ANIMATION_SMALL_TO_BIG_DURATION];
        int i11 = Constants.EASY_PAY_GENERIC_CALLBACK;
        byte[] bArr2 = new byte[Constants.EASY_PAY_GENERIC_CALLBACK];
        byte[] bArr3 = new byte[Constants.EASY_PAY_GENERIC_CALLBACK];
        W7Cnq5.eszJ2B0a(iArr, 7, bArr);
        W7Cnq5.eszJ2B0a(iArr2, 5, bArr2);
        W7Cnq5.eszJ2B0a(iArr3, 5, bArr3);
        C0008RFQ3AA8[] c0008rfq3aa8Arr = new C0008RFQ3AA8[8];
        C0008RFQ3AA8[] c0008rfq3aa8Arr2 = new C0008RFQ3AA8[8];
        LNd998w lNd998w = new LNd998w();
        gA0EO(aAnYcst, c0008rfq3aa8Arr, 0, 8, lNd998w);
        gA0EO(aAnYcst2, c0008rfq3aa8Arr2, 0, 8, lNd998w);
        fk0tr(c0008rfq3aa8);
        while (true) {
            i10 = i11 - 1;
            if (i10 < 0 || (bArr[i10] | bArr[i11 + 224] | bArr2[i10] | bArr3[i10]) != 0) {
                break;
            } else {
                i11 = i10;
            }
        }
        while (i10 >= 0) {
            byte b10 = bArr[i10];
            if (b10 != 0) {
                eImdmIyv(b10 < 0, oZ7qYn[(b10 >> 1) ^ (b10 >> 31)], c0008rfq3aa8, lNd998w);
            }
            byte b11 = bArr[i10 + Constants.EASY_PAY_GENERIC_CALLBACK];
            if (b11 != 0) {
                eImdmIyv(b11 < 0, rjljd6i[(b11 >> 1) ^ (b11 >> 31)], c0008rfq3aa8, lNd998w);
            }
            byte b12 = bArr2[i10];
            if (b12 != 0) {
                mK94T(b12 < 0, c0008rfq3aa8Arr[(b12 >> 1) ^ (b12 >> 31)], c0008rfq3aa8, lNd998w);
            }
            byte b13 = bArr3[i10];
            if (b13 != 0) {
                mK94T(b13 < 0, c0008rfq3aa8Arr2[(b13 >> 1) ^ (b13 >> 31)], c0008rfq3aa8, lNd998w);
            }
            wtGiK9b(c0008rfq3aa8, lNd998w);
            i10--;
        }
        wtGiK9b(c0008rfq3aa8, lNd998w);
    }

    public static void n84TFkA9(C0008RFQ3AA8 c0008rfq3aa8, AAnYcst aAnYcst) {
        p784zs.LNd998w.mK94T(c0008rfq3aa8.eLbhX59K, aAnYcst.aXYSYCVY);
        p784zs.LNd998w.gA0EO(aAnYcst.aXYSYCVY, c0008rfq3aa8.eszJ2B0a, aAnYcst.eszJ2B0a);
        int[] iArr = aAnYcst.aXYSYCVY;
        p784zs.LNd998w.gA0EO(iArr, c0008rfq3aa8.aXYSYCVY, iArr);
        p784zs.LNd998w.z3luKc(aAnYcst.eszJ2B0a);
        p784zs.LNd998w.z3luKc(aAnYcst.aXYSYCVY);
    }

    public static void nyeBEo(C0008RFQ3AA8 c0008rfq3aa8, C0008RFQ3AA8 c0008rfq3aa9) {
        p784zs.LNd998w.oZ7qYn(c0008rfq3aa8.eszJ2B0a, 0, c0008rfq3aa9.eszJ2B0a, 0);
        p784zs.LNd998w.oZ7qYn(c0008rfq3aa8.aXYSYCVY, 0, c0008rfq3aa9.aXYSYCVY, 0);
        p784zs.LNd998w.oZ7qYn(c0008rfq3aa8.eLbhX59K, 0, c0008rfq3aa9.eLbhX59K, 0);
    }

    public static Kuh1mAB7 oZ7qYn() {
        return new ZKBAd(256);
    }

    public static boolean osx7Pl0E(byte[] bArr) {
        if ((bArr[56] & ByteCompanionObject.MAX_VALUE) != 0) {
            return false;
        }
        int iELbhX59K = As.MY3jR.eLbhX59K(bArr, 52);
        int[] iArr = aXYSYCVY;
        if (iELbhX59K != iArr[13]) {
            return true;
        }
        int[] iArr2 = new int[14];
        As.MY3jR.zDWsfFRp(bArr, 0, iArr2, 0, 14);
        return !SFMiYa.n84TFkA9(14, iArr2, iArr);
    }

    public static void oyaOvpOs(C0008RFQ3AA8[] c0008rfq3aa8Arr) {
        int length = c0008rfq3aa8Arr.length;
        int[] iArrZPJpxWz = p784zs.LNd998w.zPJpxWz(length);
        int[] iArrRjljd6i = p784zs.LNd998w.rjljd6i();
        p784zs.LNd998w.oZ7qYn(c0008rfq3aa8Arr[0].eLbhX59K, 0, iArrRjljd6i, 0);
        p784zs.LNd998w.oZ7qYn(iArrRjljd6i, 0, iArrZPJpxWz, 0);
        int i10 = 0;
        while (true) {
            int i11 = i10 + 1;
            if (i11 >= length) {
                break;
            }
            p784zs.LNd998w.gA0EO(iArrRjljd6i, c0008rfq3aa8Arr[i11].eLbhX59K, iArrRjljd6i);
            p784zs.LNd998w.oZ7qYn(iArrRjljd6i, 0, iArrZPJpxWz, i11 * 16);
            i10 = i11;
        }
        p784zs.LNd998w.eTQUrp(iArrRjljd6i, iArrRjljd6i);
        int[] iArrRjljd6i2 = p784zs.LNd998w.rjljd6i();
        while (i10 > 0) {
            int i12 = i10 - 1;
            p784zs.LNd998w.oZ7qYn(iArrZPJpxWz, i12 * 16, iArrRjljd6i2, 0);
            p784zs.LNd998w.gA0EO(iArrRjljd6i2, iArrRjljd6i, iArrRjljd6i2);
            p784zs.LNd998w.gA0EO(iArrRjljd6i, c0008rfq3aa8Arr[i10].eLbhX59K, iArrRjljd6i);
            p784zs.LNd998w.oZ7qYn(iArrRjljd6i2, 0, c0008rfq3aa8Arr[i10].eLbhX59K, 0);
            i10 = i12;
        }
        p784zs.LNd998w.oZ7qYn(iArrRjljd6i, 0, c0008rfq3aa8Arr[0].eLbhX59K, 0);
    }

    public static void q1ORKN(N1vNRFSd n1vNRFSd, byte[] bArr, int i10) {
        p784zs.LNd998w.rtsRj(n1vNRFSd.eszJ2B0a, 16, bArr, i10);
        bArr[i10 + 56] = (byte) ((n1vNRFSd.eszJ2B0a[0] & 1) << 7);
    }

    public static void qLLw0g(AAnYcst aAnYcst, byte[] bArr, int i10) {
        p784zs.LNd998w.oyaOvpOs(aAnYcst.aXYSYCVY, bArr, i10);
        bArr[i10 + 56] = (byte) ((aAnYcst.eszJ2B0a[0] & 1) << 7);
    }

    public static void rJCQt16(Kuh1mAB7 kuh1mAB7, byte[] bArr, byte[] bArr2, byte[] bArr3, int i10, byte[] bArr4, byte b10, byte[] bArr5, int i11, int i12, byte[] bArr6, int i13) {
        zPJpxWz(kuh1mAB7, b10, bArr4);
        kuh1mAB7.update(bArr, 57, 57);
        kuh1mAB7.update(bArr5, i11, i12);
        kuh1mAB7.aXYSYCVY(bArr, 0, bArr.length);
        byte[] bArrIvfTYNl = As.N1vNRFSd.ivfTYNl(bArr);
        byte[] bArr7 = new byte[57];
        d3penA(bArrIvfTYNl, bArr7, 0);
        zPJpxWz(kuh1mAB7, b10, bArr4);
        kuh1mAB7.update(bArr7, 0, 57);
        kuh1mAB7.update(bArr3, i10, 57);
        kuh1mAB7.update(bArr5, i11, i12);
        kuh1mAB7.aXYSYCVY(bArr, 0, bArr.length);
        byte[] bArrEszJ2B0a = eszJ2B0a(bArrIvfTYNl, As.N1vNRFSd.ivfTYNl(bArr), bArr2);
        System.arraycopy(bArr7, 0, bArr6, i13, 57);
        System.arraycopy(bArrEszJ2B0a, 0, bArr6, i13 + 57, 57);
    }

    public static boolean rjljd6i(byte[] bArr, boolean z10, AAnYcst aAnYcst) {
        int i10 = (bArr[56] & ByteCompanionObject.MIN_VALUE) >>> 7;
        p784zs.LNd998w.uTIfLNK0(bArr, aAnYcst.aXYSYCVY);
        int[] iArrRjljd6i = p784zs.LNd998w.rjljd6i();
        int[] iArrRjljd6i2 = p784zs.LNd998w.rjljd6i();
        p784zs.LNd998w.myMyVU(aAnYcst.aXYSYCVY, iArrRjljd6i);
        p784zs.LNd998w.jdF33N(iArrRjljd6i, 39081, iArrRjljd6i2);
        p784zs.LNd998w.fk0tr(iArrRjljd6i, iArrRjljd6i);
        p784zs.LNd998w.aXYSYCVY(iArrRjljd6i);
        p784zs.LNd998w.aXYSYCVY(iArrRjljd6i2);
        if (!p784zs.LNd998w.sgXstV(iArrRjljd6i, iArrRjljd6i2, aAnYcst.eszJ2B0a)) {
            return false;
        }
        p784zs.LNd998w.z3luKc(aAnYcst.eszJ2B0a);
        if (i10 == 1 && p784zs.LNd998w.wtGiK9b(aAnYcst.eszJ2B0a)) {
            return false;
        }
        int[] iArr = aAnYcst.eszJ2B0a;
        if (z10 ^ (i10 != (iArr[0] & 1))) {
            p784zs.LNd998w.fk0tr(iArr, iArr);
            p784zs.LNd998w.z3luKc(aAnYcst.eszJ2B0a);
        }
        return true;
    }

    public static boolean rtsRj(byte[] bArr, int i10, N1vNRFSd n1vNRFSd, byte[] bArr2, byte b10, byte[] bArr3, int i11, int i12) {
        if (!aXYSYCVY(bArr2)) {
            throw new IllegalArgumentException("ctx");
        }
        byte[] bArrDUI84 = dUI84(bArr, i10, 57);
        byte[] bArrDUI85 = dUI84(bArr, i10 + 57, 57);
        if (!osx7Pl0E(bArrDUI84)) {
            return false;
        }
        int[] iArr = new int[14];
        if (!As.N1vNRFSd.eszJ2B0a(bArrDUI85, iArr)) {
            return false;
        }
        AAnYcst aAnYcst = new AAnYcst();
        if (!rjljd6i(bArrDUI84, true, aAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst2 = new AAnYcst();
        p784zs.LNd998w.fk0tr(n1vNRFSd.eszJ2B0a, aAnYcst2.eszJ2B0a);
        p784zs.LNd998w.oZ7qYn(n1vNRFSd.eszJ2B0a, 16, aAnYcst2.aXYSYCVY, 0);
        byte[] bArr4 = new byte[57];
        q1ORKN(n1vNRFSd, bArr4, 0);
        Kuh1mAB7 kuh1mAB7OZ7qYn = oZ7qYn();
        byte[] bArr5 = new byte[114];
        zPJpxWz(kuh1mAB7OZ7qYn, b10, bArr2);
        kuh1mAB7OZ7qYn.update(bArrDUI84, 0, 57);
        kuh1mAB7OZ7qYn.update(bArr4, 0, 57);
        kuh1mAB7OZ7qYn.update(bArr3, i11, i12);
        kuh1mAB7OZ7qYn.aXYSYCVY(bArr5, 0, 114);
        int[] iArr2 = new int[14];
        As.N1vNRFSd.aXYSYCVY(As.N1vNRFSd.ivfTYNl(bArr5), iArr2);
        int[] iArr3 = new int[8];
        int[] iArr4 = new int[8];
        if (!As.N1vNRFSd.osx7Pl0E(iArr2, iArr3, iArr4)) {
            throw new IllegalStateException();
        }
        As.N1vNRFSd.eLbhX59K(iArr, iArr4, iArr);
        C0008RFQ3AA8 c0008rfq3aa8 = new C0008RFQ3AA8();
        myMyVU(iArr, iArr3, aAnYcst2, iArr4, aAnYcst, c0008rfq3aa8);
        return bsO5Vo(c0008rfq3aa8);
    }

    public static void sMxPLer(AAnYcst aAnYcst, C0008RFQ3AA8 c0008rfq3aa8, LNd998w lNd998w) {
        int[] iArr = lNd998w.aXYSYCVY;
        int[] iArr2 = lNd998w.eLbhX59K;
        int[] iArr3 = lNd998w.zDWsfFRp;
        int[] iArr4 = lNd998w.ivfTYNl;
        int[] iArr5 = lNd998w.osx7Pl0E;
        int[] iArr6 = lNd998w.dUI84;
        int[] iArr7 = lNd998w.oZ7qYn;
        p784zs.LNd998w.myMyVU(c0008rfq3aa8.eLbhX59K, iArr);
        p784zs.LNd998w.gA0EO(aAnYcst.eszJ2B0a, c0008rfq3aa8.eszJ2B0a, iArr2);
        p784zs.LNd998w.gA0EO(aAnYcst.aXYSYCVY, c0008rfq3aa8.aXYSYCVY, iArr3);
        p784zs.LNd998w.gA0EO(iArr2, iArr3, iArr4);
        p784zs.LNd998w.jdF33N(iArr4, 39081, iArr4);
        p784zs.LNd998w.eszJ2B0a(iArr, iArr4, iArr5);
        p784zs.LNd998w.ydGaB1bU(iArr, iArr4, iArr6);
        p784zs.LNd998w.eszJ2B0a(aAnYcst.aXYSYCVY, aAnYcst.eszJ2B0a, iArr7);
        p784zs.LNd998w.eszJ2B0a(c0008rfq3aa8.aXYSYCVY, c0008rfq3aa8.eszJ2B0a, iArr4);
        p784zs.LNd998w.gA0EO(iArr7, iArr4, iArr7);
        p784zs.LNd998w.eszJ2B0a(iArr3, iArr2, iArr);
        p784zs.LNd998w.ydGaB1bU(iArr3, iArr2, iArr4);
        p784zs.LNd998w.ivfTYNl(iArr);
        p784zs.LNd998w.ydGaB1bU(iArr7, iArr, iArr7);
        p784zs.LNd998w.gA0EO(iArr7, c0008rfq3aa8.eLbhX59K, iArr7);
        p784zs.LNd998w.gA0EO(iArr4, c0008rfq3aa8.eLbhX59K, iArr4);
        p784zs.LNd998w.gA0EO(iArr5, iArr7, c0008rfq3aa8.eszJ2B0a);
        p784zs.LNd998w.gA0EO(iArr4, iArr6, c0008rfq3aa8.aXYSYCVY);
        p784zs.LNd998w.gA0EO(iArr5, iArr6, c0008rfq3aa8.eLbhX59K);
    }

    public static boolean sVizei(byte[] bArr, int i10, N1vNRFSd n1vNRFSd, byte[] bArr2, byte[] bArr3, int i11) {
        return rtsRj(bArr, i10, n1vNRFSd, bArr2, (byte) 1, bArr3, i11, 64);
    }

    public static void sgXstV(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, byte[] bArr4, int i12, int i13, byte[] bArr5, int i14) {
        jAM6dcNA(bArr, i10, bArr2, i11, bArr3, (byte) 0, bArr4, i12, i13, bArr5, i14);
    }

    public static int uTIfLNK0(C0008RFQ3AA8 c0008rfq3aa8, byte[] bArr, int i10) {
        AAnYcst aAnYcst = new AAnYcst();
        n84TFkA9(c0008rfq3aa8, aAnYcst);
        int iELbhX59K = eLbhX59K(aAnYcst);
        qLLw0g(aAnYcst, bArr, i10);
        return iELbhX59K;
    }

    public static N1vNRFSd uYRSwDm(AAnYcst aAnYcst) {
        int[] iArr = new int[32];
        p784zs.LNd998w.oZ7qYn(aAnYcst.eszJ2B0a, 0, iArr, 0);
        p784zs.LNd998w.oZ7qYn(aAnYcst.aXYSYCVY, 0, iArr, 16);
        return new N1vNRFSd(iArr);
    }

    public static void wtGiK9b(C0008RFQ3AA8 c0008rfq3aa8, LNd998w lNd998w) {
        int[] iArr = lNd998w.aXYSYCVY;
        int[] iArr2 = lNd998w.eLbhX59K;
        int[] iArr3 = lNd998w.zDWsfFRp;
        int[] iArr4 = lNd998w.ivfTYNl;
        int[] iArr5 = lNd998w.oZ7qYn;
        int[] iArr6 = lNd998w.eszJ2B0a;
        p784zs.LNd998w.eszJ2B0a(c0008rfq3aa8.eszJ2B0a, c0008rfq3aa8.aXYSYCVY, iArr);
        p784zs.LNd998w.myMyVU(iArr, iArr);
        p784zs.LNd998w.myMyVU(c0008rfq3aa8.eszJ2B0a, iArr2);
        p784zs.LNd998w.myMyVU(c0008rfq3aa8.aXYSYCVY, iArr3);
        p784zs.LNd998w.eszJ2B0a(iArr2, iArr3, iArr4);
        p784zs.LNd998w.ivfTYNl(iArr4);
        p784zs.LNd998w.myMyVU(c0008rfq3aa8.eLbhX59K, iArr5);
        p784zs.LNd998w.eszJ2B0a(iArr5, iArr5, iArr5);
        p784zs.LNd998w.ivfTYNl(iArr5);
        p784zs.LNd998w.ydGaB1bU(iArr4, iArr5, iArr6);
        p784zs.LNd998w.ydGaB1bU(iArr, iArr4, iArr);
        p784zs.LNd998w.ydGaB1bU(iArr2, iArr3, iArr2);
        p784zs.LNd998w.gA0EO(iArr, iArr6, c0008rfq3aa8.eszJ2B0a);
        p784zs.LNd998w.gA0EO(iArr4, iArr2, c0008rfq3aa8.aXYSYCVY);
        p784zs.LNd998w.gA0EO(iArr4, iArr6, c0008rfq3aa8.eLbhX59K);
    }

    public static void ydGaB1bU(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, byte[] bArr4, int i12, byte[] bArr5, int i13) {
        jAM6dcNA(bArr, i10, bArr2, i11, bArr3, (byte) 1, bArr4, i12, 64, bArr5, i13);
    }

    public static void yxejkub(SecureRandom secureRandom, byte[] bArr) {
        if (bArr.length != 57) {
            throw new IllegalArgumentException("k");
        }
        secureRandom.nextBytes(bArr);
    }

    public static void z3luKc() {
        int i10;
        synchronized (dUI84) {
            try {
                if (zPJpxWz == null) {
                    C0008RFQ3AA8[] c0008rfq3aa8Arr = new C0008RFQ3AA8[144];
                    LNd998w lNd998w = new LNd998w();
                    AAnYcst aAnYcst = new AAnYcst();
                    p784zs.LNd998w.oZ7qYn(eLbhX59K, 0, aAnYcst.eszJ2B0a, 0);
                    p784zs.LNd998w.oZ7qYn(zDWsfFRp, 0, aAnYcst.aXYSYCVY, 0);
                    gA0EO(aAnYcst, c0008rfq3aa8Arr, 0, 32, lNd998w);
                    AAnYcst aAnYcst2 = new AAnYcst();
                    p784zs.LNd998w.oZ7qYn(ivfTYNl, 0, aAnYcst2.eszJ2B0a, 0);
                    p784zs.LNd998w.oZ7qYn(osx7Pl0E, 0, aAnYcst2.aXYSYCVY, 0);
                    gA0EO(aAnYcst2, c0008rfq3aa8Arr, 32, 32, lNd998w);
                    C0008RFQ3AA8 c0008rfq3aa8 = new C0008RFQ3AA8();
                    eTQUrp(aAnYcst, c0008rfq3aa8);
                    int i11 = 5;
                    C0008RFQ3AA8[] c0008rfq3aa8Arr2 = new C0008RFQ3AA8[5];
                    for (int i12 = 0; i12 < 5; i12++) {
                        c0008rfq3aa8Arr2[i12] = new C0008RFQ3AA8();
                    }
                    int i13 = 0;
                    int i14 = 64;
                    while (i13 < i11) {
                        int i15 = i14 + 1;
                        C0008RFQ3AA8 c0008rfq3aa9 = new C0008RFQ3AA8();
                        c0008rfq3aa8Arr[i14] = c0008rfq3aa9;
                        int i16 = 0;
                        while (true) {
                            i10 = 1;
                            if (i16 >= i11) {
                                break;
                            }
                            if (i16 == 0) {
                                nyeBEo(c0008rfq3aa8, c0008rfq3aa9);
                            } else {
                                c1pvtY(c0008rfq3aa8, c0008rfq3aa9, lNd998w);
                            }
                            wtGiK9b(c0008rfq3aa8, lNd998w);
                            nyeBEo(c0008rfq3aa8, c0008rfq3aa8Arr2[i16]);
                            if (i13 + i16 != 8) {
                                while (i10 < 18) {
                                    wtGiK9b(c0008rfq3aa8, lNd998w);
                                    i10++;
                                }
                            }
                            i16++;
                            i11 = 5;
                        }
                        int[] iArr = c0008rfq3aa9.eszJ2B0a;
                        p784zs.LNd998w.fk0tr(iArr, iArr);
                        int i17 = 0;
                        i14 = i15;
                        while (i17 < 4) {
                            int i18 = i10 << i17;
                            int i19 = 0;
                            while (i19 < i18) {
                                C0008RFQ3AA8 c0008rfq3aa10 = new C0008RFQ3AA8();
                                c0008rfq3aa8Arr[i14] = c0008rfq3aa10;
                                nyeBEo(c0008rfq3aa8Arr[i14 - i18], c0008rfq3aa10);
                                c1pvtY(c0008rfq3aa8Arr2[i17], c0008rfq3aa8Arr[i14], lNd998w);
                                i19++;
                                i14++;
                            }
                            i17++;
                            i10 = 1;
                        }
                        i13++;
                        i11 = 5;
                    }
                    oyaOvpOs(c0008rfq3aa8Arr);
                    oZ7qYn = new AAnYcst[32];
                    for (int i20 = 0; i20 < 32; i20++) {
                        C0008RFQ3AA8 c0008rfq3aa11 = c0008rfq3aa8Arr[i20];
                        AAnYcst[] aAnYcstArr = oZ7qYn;
                        AAnYcst aAnYcst3 = new AAnYcst();
                        aAnYcstArr[i20] = aAnYcst3;
                        p784zs.LNd998w.gA0EO(c0008rfq3aa11.eszJ2B0a, c0008rfq3aa11.eLbhX59K, aAnYcst3.eszJ2B0a);
                        p784zs.LNd998w.z3luKc(aAnYcst3.eszJ2B0a);
                        p784zs.LNd998w.gA0EO(c0008rfq3aa11.aXYSYCVY, c0008rfq3aa11.eLbhX59K, aAnYcst3.aXYSYCVY);
                        p784zs.LNd998w.z3luKc(aAnYcst3.aXYSYCVY);
                    }
                    rjljd6i = new AAnYcst[32];
                    for (int i21 = 0; i21 < 32; i21++) {
                        C0008RFQ3AA8 c0008rfq3aa12 = c0008rfq3aa8Arr[32 + i21];
                        AAnYcst[] aAnYcstArr2 = rjljd6i;
                        AAnYcst aAnYcst4 = new AAnYcst();
                        aAnYcstArr2[i21] = aAnYcst4;
                        p784zs.LNd998w.gA0EO(c0008rfq3aa12.eszJ2B0a, c0008rfq3aa12.eLbhX59K, aAnYcst4.eszJ2B0a);
                        p784zs.LNd998w.z3luKc(aAnYcst4.eszJ2B0a);
                        p784zs.LNd998w.gA0EO(c0008rfq3aa12.aXYSYCVY, c0008rfq3aa12.eLbhX59K, aAnYcst4.aXYSYCVY);
                        p784zs.LNd998w.z3luKc(aAnYcst4.aXYSYCVY);
                    }
                    zPJpxWz = p784zs.LNd998w.zPJpxWz(Constants.ACTION_NB_PREVIOUS_BTN_CLICKED);
                    int i22 = 0;
                    for (int i23 = 64; i23 < 144; i23++) {
                        C0008RFQ3AA8 c0008rfq3aa13 = c0008rfq3aa8Arr[i23];
                        int[] iArr2 = c0008rfq3aa13.eszJ2B0a;
                        p784zs.LNd998w.gA0EO(iArr2, c0008rfq3aa13.eLbhX59K, iArr2);
                        p784zs.LNd998w.z3luKc(c0008rfq3aa13.eszJ2B0a);
                        int[] iArr3 = c0008rfq3aa13.aXYSYCVY;
                        p784zs.LNd998w.gA0EO(iArr3, c0008rfq3aa13.eLbhX59K, iArr3);
                        p784zs.LNd998w.z3luKc(c0008rfq3aa13.aXYSYCVY);
                        p784zs.LNd998w.oZ7qYn(c0008rfq3aa13.eszJ2B0a, 0, zPJpxWz, i22);
                        p784zs.LNd998w.oZ7qYn(c0008rfq3aa13.aXYSYCVY, 0, zPJpxWz, i22 + 16);
                        i22 += 32;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static int zDWsfFRp(C0008RFQ3AA8 c0008rfq3aa8) {
        int[] iArrRjljd6i = p784zs.LNd998w.rjljd6i();
        int[] iArrRjljd6i2 = p784zs.LNd998w.rjljd6i();
        int[] iArrRjljd6i3 = p784zs.LNd998w.rjljd6i();
        int[] iArrRjljd6i4 = p784zs.LNd998w.rjljd6i();
        p784zs.LNd998w.myMyVU(c0008rfq3aa8.eszJ2B0a, iArrRjljd6i2);
        p784zs.LNd998w.myMyVU(c0008rfq3aa8.aXYSYCVY, iArrRjljd6i3);
        p784zs.LNd998w.myMyVU(c0008rfq3aa8.eLbhX59K, iArrRjljd6i4);
        p784zs.LNd998w.gA0EO(iArrRjljd6i2, iArrRjljd6i3, iArrRjljd6i);
        p784zs.LNd998w.eszJ2B0a(iArrRjljd6i2, iArrRjljd6i3, iArrRjljd6i2);
        p784zs.LNd998w.gA0EO(iArrRjljd6i2, iArrRjljd6i4, iArrRjljd6i2);
        p784zs.LNd998w.myMyVU(iArrRjljd6i4, iArrRjljd6i4);
        p784zs.LNd998w.jdF33N(iArrRjljd6i, 39081, iArrRjljd6i);
        p784zs.LNd998w.ydGaB1bU(iArrRjljd6i, iArrRjljd6i4, iArrRjljd6i);
        p784zs.LNd998w.eszJ2B0a(iArrRjljd6i, iArrRjljd6i2, iArrRjljd6i);
        p784zs.LNd998w.z3luKc(iArrRjljd6i);
        p784zs.LNd998w.z3luKc(iArrRjljd6i3);
        p784zs.LNd998w.z3luKc(iArrRjljd6i4);
        return p784zs.LNd998w.nyeBEo(iArrRjljd6i) & (~p784zs.LNd998w.nyeBEo(iArrRjljd6i3)) & (~p784zs.LNd998w.nyeBEo(iArrRjljd6i4));
    }

    public static void zPJpxWz(Kuh1mAB7 kuh1mAB7, byte b10, byte[] bArr) {
        byte[] bArr2 = eszJ2B0a;
        int length = bArr2.length;
        int i10 = length + 2;
        int length2 = bArr.length + i10;
        byte[] bArr3 = new byte[length2];
        System.arraycopy(bArr2, 0, bArr3, 0, length);
        bArr3[length] = b10;
        bArr3[length + 1] = (byte) bArr.length;
        System.arraycopy(bArr, 0, bArr3, i10, bArr.length);
        kuh1mAB7.update(bArr3, 0, length2);
    }
}
