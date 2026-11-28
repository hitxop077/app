package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class HicDZW {
    public static volatile int osx7Pl0E = 100;
    public int aXYSYCVY;
    public int eLbhX59K;
    public int eszJ2B0a;
    public boolean ivfTYNl;
    public JQAVH zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends HicDZW {
        public final byte[] dUI84;
        public final boolean oZ7qYn;
        public int q1ORKN;
        public int qLLw0g;
        public int rjljd6i;
        public int uTIfLNK0;
        public boolean uYRSwDm;
        public int yxejkub;
        public int zPJpxWz;

        public long aNB31q() {
            long j10;
            long j11;
            long j12;
            int i10 = this.qLLw0g;
            int i11 = this.rjljd6i;
            if (i11 != i10) {
                byte[] bArr = this.dUI84;
                int i12 = i10 + 1;
                byte b10 = bArr[i10];
                if (b10 >= 0) {
                    this.qLLw0g = i12;
                    return b10;
                }
                if (i11 - i12 >= 9) {
                    int i13 = i10 + 2;
                    int i14 = (bArr[i12] << 7) ^ b10;
                    if (i14 < 0) {
                        j10 = i14 ^ (-128);
                    } else {
                        int i15 = i10 + 3;
                        int i16 = (bArr[i13] << 14) ^ i14;
                        if (i16 >= 0) {
                            j10 = i16 ^ 16256;
                            i13 = i15;
                        } else {
                            int i17 = i10 + 4;
                            int i18 = i16 ^ (bArr[i15] << 21);
                            if (i18 < 0) {
                                long j13 = (-2080896) ^ i18;
                                i13 = i17;
                                j10 = j13;
                            } else {
                                long j14 = i18;
                                i13 = i10 + 5;
                                long j15 = j14 ^ (((long) bArr[i17]) << 28);
                                if (j15 >= 0) {
                                    j12 = 266354560;
                                } else {
                                    int i19 = i10 + 6;
                                    long j16 = j15 ^ (((long) bArr[i13]) << 35);
                                    if (j16 < 0) {
                                        j11 = -34093383808L;
                                    } else {
                                        i13 = i10 + 7;
                                        j15 = j16 ^ (((long) bArr[i19]) << 42);
                                        if (j15 >= 0) {
                                            j12 = 4363953127296L;
                                        } else {
                                            i19 = i10 + 8;
                                            j16 = j15 ^ (((long) bArr[i13]) << 49);
                                            if (j16 < 0) {
                                                j11 = -558586000294016L;
                                            } else {
                                                i13 = i10 + 9;
                                                long j17 = (j16 ^ (((long) bArr[i19]) << 56)) ^ 71499008037633920L;
                                                if (j17 < 0) {
                                                    int i20 = i10 + 10;
                                                    if (bArr[i13] >= 0) {
                                                        i13 = i20;
                                                    }
                                                }
                                                j10 = j17;
                                            }
                                        }
                                    }
                                    j10 = j16 ^ j11;
                                    i13 = i19;
                                }
                                j10 = j15 ^ j12;
                            }
                        }
                    }
                    this.qLLw0g = i13;
                    return j10;
                }
            }
            return fIz14cTt();
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public float bsO5Vo() {
            return Float.intBitsToFloat(myMyVU());
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public long c1pvtY() {
            return aNB31q();
        }

        public byte d3penA() throws IMpOqqn {
            int i10 = this.qLLw0g;
            if (i10 == this.rjljd6i) {
                throw IMpOqqn.truncatedMessage();
            }
            byte[] bArr = this.dUI84;
            this.qLLw0g = i10 + 1;
            return bArr[i10];
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public int eImdmIyv() {
            return myMyVU();
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public int eTQUrp() {
            return HicDZW.eLbhX59K(ydGaB1bU());
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public boolean egsKh(int i10) throws IMpOqqn {
            int iAXYSYCVY = Ctz0A.aXYSYCVY(i10);
            if (iAXYSYCVY == 0) {
                rrOpSI();
                return true;
            }
            if (iAXYSYCVY == 1) {
                m7KrVcu(8);
                return true;
            }
            if (iAXYSYCVY == 2) {
                m7KrVcu(ydGaB1bU());
                return true;
            }
            if (iAXYSYCVY == 3) {
                ceTXybVl();
                eszJ2B0a(Ctz0A.eLbhX59K(Ctz0A.eszJ2B0a(i10), 4));
                return true;
            }
            if (iAXYSYCVY == 4) {
                return false;
            }
            if (iAXYSYCVY != 5) {
                throw IMpOqqn.invalidWireType();
            }
            m7KrVcu(4);
            return true;
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public void eszJ2B0a(int i10) throws IMpOqqn {
            if (this.uTIfLNK0 != i10) {
                throw IMpOqqn.invalidEndTag();
            }
        }

        public byte[] f4bPf(int i10) throws IMpOqqn {
            if (i10 > 0) {
                int i11 = this.rjljd6i;
                int i12 = this.qLLw0g;
                if (i10 <= i11 - i12) {
                    int i13 = i10 + i12;
                    this.qLLw0g = i13;
                    return Arrays.copyOfRange(this.dUI84, i12, i13);
                }
            }
            if (i10 > 0) {
                throw IMpOqqn.truncatedMessage();
            }
            if (i10 == 0) {
                return RkdvoZ.zDWsfFRp;
            }
            throw IMpOqqn.negativeSize();
        }

        public long fIz14cTt() throws IMpOqqn {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                byte bD3penA = d3penA();
                j10 |= ((long) (bD3penA & ByteCompanionObject.MAX_VALUE)) << i10;
                if ((bD3penA & ByteCompanionObject.MIN_VALUE) == 0) {
                    return j10;
                }
            }
            throw IMpOqqn.malformedVarint();
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public int fk0tr() {
            return ydGaB1bU();
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public int gA0EO() throws IMpOqqn {
            if (osx7Pl0E()) {
                this.uTIfLNK0 = 0;
                return 0;
            }
            int iYdGaB1bU = ydGaB1bU();
            this.uTIfLNK0 = iYdGaB1bU;
            if (Ctz0A.eszJ2B0a(iYdGaB1bU) != 0) {
                return this.uTIfLNK0;
            }
            throw IMpOqqn.invalidTag();
        }

        public final void hOK23P5() throws IMpOqqn {
            for (int i10 = 0; i10 < 10; i10++) {
                byte[] bArr = this.dUI84;
                int i11 = this.qLLw0g;
                this.qLLw0g = i11 + 1;
                if (bArr[i11] >= 0) {
                    return;
                }
            }
            throw IMpOqqn.malformedVarint();
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public int ivfTYNl() {
            return this.qLLw0g - this.q1ORKN;
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public double jAM6dcNA() {
            return Double.longBitsToDouble(sgXstV());
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public String jdF33N() throws IMpOqqn {
            int iYdGaB1bU = ydGaB1bU();
            if (iYdGaB1bU > 0) {
                int i10 = this.rjljd6i;
                int i11 = this.qLLw0g;
                if (iYdGaB1bU <= i10 - i11) {
                    String strOZ7qYn = FjjWA4N.oZ7qYn(this.dUI84, i11, iYdGaB1bU);
                    this.qLLw0g += iYdGaB1bU;
                    return strOZ7qYn;
                }
            }
            if (iYdGaB1bU == 0) {
                return "";
            }
            if (iYdGaB1bU <= 0) {
                throw IMpOqqn.negativeSize();
            }
            throw IMpOqqn.truncatedMessage();
        }

        public void m7KrVcu(int i10) throws IMpOqqn {
            if (i10 >= 0) {
                int i11 = this.rjljd6i;
                int i12 = this.qLLw0g;
                if (i10 <= i11 - i12) {
                    this.qLLw0g = i12 + i10;
                    return;
                }
            }
            if (i10 >= 0) {
                throw IMpOqqn.truncatedMessage();
            }
            throw IMpOqqn.negativeSize();
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public long mK94T() {
            return sgXstV();
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public boolean mTWLV() {
            return aNB31q() != 0;
        }

        public int myMyVU() throws IMpOqqn {
            int i10 = this.qLLw0g;
            if (this.rjljd6i - i10 < 4) {
                throw IMpOqqn.truncatedMessage();
            }
            byte[] bArr = this.dUI84;
            this.qLLw0g = i10 + 4;
            return ((bArr[i10 + 3] & UByte.MAX_VALUE) << 24) | (bArr[i10] & UByte.MAX_VALUE) | ((bArr[i10 + 1] & UByte.MAX_VALUE) << 8) | ((bArr[i10 + 2] & UByte.MAX_VALUE) << 16);
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public long n84TFkA9() {
            return sgXstV();
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public long nyeBEo() {
            return HicDZW.zDWsfFRp(aNB31q());
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public boolean osx7Pl0E() {
            return this.qLLw0g == this.rjljd6i;
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public int oyaOvpOs() {
            return myMyVU();
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public GU39Hcg rJCQt16() {
            int iYdGaB1bU = ydGaB1bU();
            if (iYdGaB1bU > 0) {
                int i10 = this.rjljd6i;
                int i11 = this.qLLw0g;
                if (iYdGaB1bU <= i10 - i11) {
                    GU39Hcg gU39HcgWrap = (this.oZ7qYn && this.uYRSwDm) ? GU39Hcg.wrap(this.dUI84, i11, iYdGaB1bU) : GU39Hcg.copyFrom(this.dUI84, i11, iYdGaB1bU);
                    this.qLLw0g += iYdGaB1bU;
                    return gU39HcgWrap;
                }
            }
            return iYdGaB1bU == 0 ? GU39Hcg.EMPTY : GU39Hcg.wrap(f4bPf(iYdGaB1bU));
        }

        public final void rrOpSI() throws IMpOqqn {
            if (this.rjljd6i - this.qLLw0g >= 10) {
                hOK23P5();
            } else {
                yiLiUsMh();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public int rtsRj() {
            return ydGaB1bU();
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public int sMxPLer() {
            return ydGaB1bU();
        }

        public final void sVizei() {
            int i10 = this.rjljd6i + this.zPJpxWz;
            this.rjljd6i = i10;
            int i11 = i10 - this.q1ORKN;
            int i12 = this.yxejkub;
            if (i11 <= i12) {
                this.zPJpxWz = 0;
                return;
            }
            int i13 = i11 - i12;
            this.zPJpxWz = i13;
            this.rjljd6i = i10 - i13;
        }

        public long sgXstV() throws IMpOqqn {
            int i10 = this.qLLw0g;
            if (this.rjljd6i - i10 < 8) {
                throw IMpOqqn.truncatedMessage();
            }
            byte[] bArr = this.dUI84;
            this.qLLw0g = i10 + 8;
            return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public void uYRSwDm(int i10) {
            this.yxejkub = i10;
            sVizei();
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public String wtGiK9b() throws IMpOqqn {
            int iYdGaB1bU = ydGaB1bU();
            if (iYdGaB1bU > 0) {
                int i10 = this.rjljd6i;
                int i11 = this.qLLw0g;
                if (iYdGaB1bU <= i10 - i11) {
                    String str = new String(this.dUI84, i11, iYdGaB1bU, RkdvoZ.aXYSYCVY);
                    this.qLLw0g += iYdGaB1bU;
                    return str;
                }
            }
            if (iYdGaB1bU == 0) {
                return "";
            }
            if (iYdGaB1bU < 0) {
                throw IMpOqqn.negativeSize();
            }
            throw IMpOqqn.truncatedMessage();
        }

        public int ydGaB1bU() {
            int i10;
            int i11 = this.qLLw0g;
            int i12 = this.rjljd6i;
            if (i12 != i11) {
                byte[] bArr = this.dUI84;
                int i13 = i11 + 1;
                byte b10 = bArr[i11];
                if (b10 >= 0) {
                    this.qLLw0g = i13;
                    return b10;
                }
                if (i12 - i13 >= 9) {
                    int i14 = i11 + 2;
                    int i15 = (bArr[i13] << 7) ^ b10;
                    if (i15 < 0) {
                        i10 = i15 ^ (-128);
                    } else {
                        int i16 = i11 + 3;
                        int i17 = (bArr[i14] << 14) ^ i15;
                        if (i17 >= 0) {
                            i10 = i17 ^ 16256;
                        } else {
                            int i18 = i11 + 4;
                            int i19 = i17 ^ (bArr[i16] << 21);
                            if (i19 < 0) {
                                i10 = (-2080896) ^ i19;
                            } else {
                                i16 = i11 + 5;
                                byte b11 = bArr[i18];
                                int i20 = (i19 ^ (b11 << 28)) ^ 266354560;
                                if (b11 < 0) {
                                    i18 = i11 + 6;
                                    if (bArr[i16] < 0) {
                                        i16 = i11 + 7;
                                        if (bArr[i18] < 0) {
                                            i18 = i11 + 8;
                                            if (bArr[i16] < 0) {
                                                i16 = i11 + 9;
                                                if (bArr[i18] < 0) {
                                                    int i21 = i11 + 10;
                                                    if (bArr[i16] >= 0) {
                                                        i14 = i21;
                                                        i10 = i20;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i10 = i20;
                                }
                                i10 = i20;
                            }
                            i14 = i18;
                        }
                        i14 = i16;
                    }
                    this.qLLw0g = i14;
                    return i10;
                }
            }
            return (int) fIz14cTt();
        }

        public final void yiLiUsMh() throws IMpOqqn {
            for (int i10 = 0; i10 < 10; i10++) {
                if (d3penA() >= 0) {
                    return;
                }
            }
            throw IMpOqqn.malformedVarint();
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public int yxejkub(int i10) throws IMpOqqn {
            if (i10 < 0) {
                throw IMpOqqn.negativeSize();
            }
            int iIvfTYNl = i10 + ivfTYNl();
            if (iIvfTYNl < 0) {
                throw IMpOqqn.parseFailure();
            }
            int i11 = this.yxejkub;
            if (iIvfTYNl > i11) {
                throw IMpOqqn.truncatedMessage();
            }
            this.yxejkub = iIvfTYNl;
            sVizei();
            return i11;
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public long z3luKc() {
            return aNB31q();
        }

        public AAnYcst(byte[] bArr, int i10, int i11, boolean z10) {
            super();
            this.yxejkub = IntCompanionObject.MAX_VALUE;
            this.dUI84 = bArr;
            this.rjljd6i = i11 + i10;
            this.qLLw0g = i10;
            this.q1ORKN = i10;
            this.oZ7qYn = z10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends HicDZW {
        public final InputStream dUI84;
        public final byte[] oZ7qYn;
        public int q1ORKN;
        public int qLLw0g;
        public int rjljd6i;
        public int uTIfLNK0;
        public int uYRSwDm;
        public int zPJpxWz;

        private void akPTh9t() throws IMpOqqn {
            if (this.rjljd6i - this.qLLw0g >= 10) {
                oqgjooY();
            } else {
                htsFy();
            }
        }

        public static int d3penA(InputStream inputStream) throws IMpOqqn {
            try {
                return inputStream.available();
            } catch (IMpOqqn e10) {
                e10.setThrownFromInputStream();
                throw e10;
            }
        }

        public static int f4bPf(InputStream inputStream, byte[] bArr, int i10, int i11) throws IMpOqqn {
            try {
                return inputStream.read(bArr, i10, i11);
            } catch (IMpOqqn e10) {
                e10.setThrownFromInputStream();
                throw e10;
            }
        }

        private void gOqrBax() {
            int i10 = this.rjljd6i + this.zPJpxWz;
            this.rjljd6i = i10;
            int i11 = this.uTIfLNK0 + i10;
            int i12 = this.uYRSwDm;
            if (i11 <= i12) {
                this.zPJpxWz = 0;
                return;
            }
            int i13 = i11 - i12;
            this.zPJpxWz = i13;
            this.rjljd6i = i10 - i13;
        }

        private void htsFy() throws IMpOqqn {
            for (int i10 = 0; i10 < 10; i10++) {
                if (sgXstV() >= 0) {
                    return;
                }
            }
            throw IMpOqqn.malformedVarint();
        }

        public static long jNLC3lHE(InputStream inputStream, long j10) throws IMpOqqn {
            try {
                return inputStream.skip(j10);
            } catch (IMpOqqn e10) {
                e10.setThrownFromInputStream();
                throw e10;
            }
        }

        private void oqgjooY() throws IMpOqqn {
            for (int i10 = 0; i10 < 10; i10++) {
                byte[] bArr = this.oZ7qYn;
                int i11 = this.qLLw0g;
                this.qLLw0g = i11 + 1;
                if (bArr[i11] >= 0) {
                    return;
                }
            }
            throw IMpOqqn.malformedVarint();
        }

        public final byte[] aNB31q(int i10) throws IMpOqqn {
            if (i10 == 0) {
                return RkdvoZ.zDWsfFRp;
            }
            if (i10 < 0) {
                throw IMpOqqn.negativeSize();
            }
            int i11 = this.uTIfLNK0;
            int i12 = this.qLLw0g;
            int i13 = i11 + i12 + i10;
            if (i13 - this.eLbhX59K > 0) {
                throw IMpOqqn.sizeLimitExceeded();
            }
            int i14 = this.uYRSwDm;
            if (i13 > i14) {
                kOOHmYh((i14 - i11) - i12);
                throw IMpOqqn.truncatedMessage();
            }
            int i15 = this.rjljd6i - i12;
            int i16 = i10 - i15;
            if (i16 >= 4096 && i16 > d3penA(this.dUI84)) {
                return null;
            }
            byte[] bArr = new byte[i10];
            System.arraycopy(this.oZ7qYn, this.qLLw0g, bArr, 0, i15);
            this.uTIfLNK0 += this.rjljd6i;
            this.qLLw0g = 0;
            this.rjljd6i = 0;
            while (i15 < i10) {
                int iF4bPf = f4bPf(this.dUI84, bArr, i15, i10 - i15);
                if (iF4bPf == -1) {
                    throw IMpOqqn.truncatedMessage();
                }
                this.uTIfLNK0 += iF4bPf;
                i15 += iF4bPf;
            }
            return bArr;
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public float bsO5Vo() {
            return Float.intBitsToFloat(sVizei());
        }

        public final void bzHsCEa(int i10) throws IMpOqqn {
            if (dhljW(i10)) {
                return;
            }
            if (i10 <= (this.eLbhX59K - this.uTIfLNK0) - this.qLLw0g) {
                throw IMpOqqn.truncatedMessage();
            }
            throw IMpOqqn.sizeLimitExceeded();
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public long c1pvtY() {
            return hOK23P5();
        }

        public final boolean dhljW(int i10) throws IMpOqqn {
            int i11 = this.qLLw0g;
            int i12 = i11 + i10;
            int i13 = this.rjljd6i;
            if (i12 <= i13) {
                throw new IllegalStateException("refillBuffer() called when " + i10 + " bytes were already available in buffer");
            }
            int i14 = this.eLbhX59K;
            int i15 = this.uTIfLNK0;
            if (i10 > (i14 - i15) - i11 || i15 + i11 + i10 > this.uYRSwDm) {
                return false;
            }
            if (i11 > 0) {
                if (i13 > i11) {
                    byte[] bArr = this.oZ7qYn;
                    System.arraycopy(bArr, i11, bArr, 0, i13 - i11);
                }
                this.uTIfLNK0 += i11;
                this.rjljd6i -= i11;
                this.qLLw0g = 0;
            }
            InputStream inputStream = this.dUI84;
            byte[] bArr2 = this.oZ7qYn;
            int i16 = this.rjljd6i;
            int iF4bPf = f4bPf(inputStream, bArr2, i16, Math.min(bArr2.length - i16, (this.eLbhX59K - this.uTIfLNK0) - i16));
            if (iF4bPf == 0 || iF4bPf < -1 || iF4bPf > this.oZ7qYn.length) {
                throw new IllegalStateException(this.dUI84.getClass() + "#read(byte[]) returned invalid result: " + iF4bPf + "\nThe InputStream implementation is buggy.");
            }
            if (iF4bPf <= 0) {
                return false;
            }
            this.rjljd6i += iF4bPf;
            gOqrBax();
            if (this.rjljd6i >= i10) {
                return true;
            }
            return dhljW(i10);
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public int eImdmIyv() {
            return sVizei();
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public int eTQUrp() {
            return HicDZW.eLbhX59K(rrOpSI());
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public boolean egsKh(int i10) throws IMpOqqn {
            int iAXYSYCVY = Ctz0A.aXYSYCVY(i10);
            if (iAXYSYCVY == 0) {
                akPTh9t();
                return true;
            }
            if (iAXYSYCVY == 1) {
                kOOHmYh(8);
                return true;
            }
            if (iAXYSYCVY == 2) {
                kOOHmYh(rrOpSI());
                return true;
            }
            if (iAXYSYCVY == 3) {
                ceTXybVl();
                eszJ2B0a(Ctz0A.eLbhX59K(Ctz0A.eszJ2B0a(i10), 4));
                return true;
            }
            if (iAXYSYCVY == 4) {
                return false;
            }
            if (iAXYSYCVY != 5) {
                throw IMpOqqn.invalidWireType();
            }
            kOOHmYh(4);
            return true;
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public void eszJ2B0a(int i10) throws IMpOqqn {
            if (this.q1ORKN != i10) {
                throw IMpOqqn.invalidEndTag();
            }
        }

        public final List fIz14cTt(int i10) throws IOException {
            ArrayList arrayList = new ArrayList();
            while (i10 > 0) {
                int iMin = Math.min(i10, 4096);
                byte[] bArr = new byte[iMin];
                int i11 = 0;
                while (i11 < iMin) {
                    int i12 = this.dUI84.read(bArr, i11, iMin - i11);
                    if (i12 == -1) {
                        throw IMpOqqn.truncatedMessage();
                    }
                    this.uTIfLNK0 += i12;
                    i11 += i12;
                }
                i10 -= iMin;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public int fk0tr() {
            return rrOpSI();
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public int gA0EO() throws IMpOqqn {
            if (osx7Pl0E()) {
                this.q1ORKN = 0;
                return 0;
            }
            int iRrOpSI = rrOpSI();
            this.q1ORKN = iRrOpSI;
            if (Ctz0A.eszJ2B0a(iRrOpSI) != 0) {
                return this.q1ORKN;
            }
            throw IMpOqqn.invalidTag();
        }

        public long hOK23P5() {
            long j10;
            long j11;
            long j12;
            int i10 = this.qLLw0g;
            int i11 = this.rjljd6i;
            if (i11 != i10) {
                byte[] bArr = this.oZ7qYn;
                int i12 = i10 + 1;
                byte b10 = bArr[i10];
                if (b10 >= 0) {
                    this.qLLw0g = i12;
                    return b10;
                }
                if (i11 - i12 >= 9) {
                    int i13 = i10 + 2;
                    int i14 = (bArr[i12] << 7) ^ b10;
                    if (i14 < 0) {
                        j10 = i14 ^ (-128);
                    } else {
                        int i15 = i10 + 3;
                        int i16 = (bArr[i13] << 14) ^ i14;
                        if (i16 >= 0) {
                            j10 = i16 ^ 16256;
                            i13 = i15;
                        } else {
                            int i17 = i10 + 4;
                            int i18 = i16 ^ (bArr[i15] << 21);
                            if (i18 < 0) {
                                long j13 = (-2080896) ^ i18;
                                i13 = i17;
                                j10 = j13;
                            } else {
                                long j14 = i18;
                                i13 = i10 + 5;
                                long j15 = j14 ^ (((long) bArr[i17]) << 28);
                                if (j15 >= 0) {
                                    j12 = 266354560;
                                } else {
                                    int i19 = i10 + 6;
                                    long j16 = j15 ^ (((long) bArr[i13]) << 35);
                                    if (j16 < 0) {
                                        j11 = -34093383808L;
                                    } else {
                                        i13 = i10 + 7;
                                        j15 = j16 ^ (((long) bArr[i19]) << 42);
                                        if (j15 >= 0) {
                                            j12 = 4363953127296L;
                                        } else {
                                            i19 = i10 + 8;
                                            j16 = j15 ^ (((long) bArr[i13]) << 49);
                                            if (j16 < 0) {
                                                j11 = -558586000294016L;
                                            } else {
                                                i13 = i10 + 9;
                                                long j17 = (j16 ^ (((long) bArr[i19]) << 56)) ^ 71499008037633920L;
                                                if (j17 < 0) {
                                                    int i20 = i10 + 10;
                                                    if (bArr[i13] >= 0) {
                                                        i13 = i20;
                                                    }
                                                }
                                                j10 = j17;
                                            }
                                        }
                                    }
                                    j10 = j16 ^ j11;
                                    i13 = i19;
                                }
                                j10 = j15 ^ j12;
                            }
                        }
                    }
                    this.qLLw0g = i13;
                    return j10;
                }
            }
            return yiLiUsMh();
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public int ivfTYNl() {
            return this.uTIfLNK0 + this.qLLw0g;
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public double jAM6dcNA() {
            return Double.longBitsToDouble(m7KrVcu());
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public String jdF33N() throws IOException {
            byte[] bArrYdGaB1bU;
            int iRrOpSI = rrOpSI();
            int i10 = this.qLLw0g;
            int i11 = this.rjljd6i;
            if (iRrOpSI <= i11 - i10 && iRrOpSI > 0) {
                bArrYdGaB1bU = this.oZ7qYn;
                this.qLLw0g = i10 + iRrOpSI;
            } else {
                if (iRrOpSI == 0) {
                    return "";
                }
                if (iRrOpSI < 0) {
                    throw IMpOqqn.negativeSize();
                }
                i10 = 0;
                if (iRrOpSI <= i11) {
                    bzHsCEa(iRrOpSI);
                    bArrYdGaB1bU = this.oZ7qYn;
                    this.qLLw0g = iRrOpSI;
                } else {
                    bArrYdGaB1bU = ydGaB1bU(iRrOpSI, false);
                }
            }
            return FjjWA4N.oZ7qYn(bArrYdGaB1bU, i10, iRrOpSI);
        }

        public void kOOHmYh(int i10) throws IMpOqqn {
            int i11 = this.rjljd6i;
            int i12 = this.qLLw0g;
            if (i10 > i11 - i12 || i10 < 0) {
                wZvYQ(i10);
            } else {
                this.qLLw0g = i12 + i10;
            }
        }

        public long m7KrVcu() throws IMpOqqn {
            int i10 = this.qLLw0g;
            if (this.rjljd6i - i10 < 8) {
                bzHsCEa(8);
                i10 = this.qLLw0g;
            }
            byte[] bArr = this.oZ7qYn;
            this.qLLw0g = i10 + 8;
            return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public long mK94T() {
            return m7KrVcu();
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public boolean mTWLV() {
            return hOK23P5() != 0;
        }

        public final GU39Hcg myMyVU(int i10) throws IOException {
            byte[] bArrANB31q = aNB31q(i10);
            if (bArrANB31q != null) {
                return GU39Hcg.copyFrom(bArrANB31q);
            }
            int i11 = this.qLLw0g;
            int i12 = this.rjljd6i;
            int length = i12 - i11;
            this.uTIfLNK0 += i12;
            this.qLLw0g = 0;
            this.rjljd6i = 0;
            List<byte[]> listFIz14cTt = fIz14cTt(i10 - length);
            byte[] bArr = new byte[i10];
            System.arraycopy(this.oZ7qYn, i11, bArr, 0, length);
            for (byte[] bArr2 : listFIz14cTt) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return GU39Hcg.wrap(bArr);
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public long n84TFkA9() {
            return m7KrVcu();
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public long nyeBEo() {
            return HicDZW.zDWsfFRp(hOK23P5());
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public boolean osx7Pl0E() {
            return this.qLLw0g == this.rjljd6i && !dhljW(1);
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public int oyaOvpOs() {
            return sVizei();
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public GU39Hcg rJCQt16() throws IMpOqqn {
            int iRrOpSI = rrOpSI();
            int i10 = this.rjljd6i;
            int i11 = this.qLLw0g;
            if (iRrOpSI <= i10 - i11 && iRrOpSI > 0) {
                GU39Hcg gU39HcgCopyFrom = GU39Hcg.copyFrom(this.oZ7qYn, i11, iRrOpSI);
                this.qLLw0g += iRrOpSI;
                return gU39HcgCopyFrom;
            }
            if (iRrOpSI == 0) {
                return GU39Hcg.EMPTY;
            }
            if (iRrOpSI >= 0) {
                return myMyVU(iRrOpSI);
            }
            throw IMpOqqn.negativeSize();
        }

        public int rrOpSI() {
            int i10;
            int i11 = this.qLLw0g;
            int i12 = this.rjljd6i;
            if (i12 != i11) {
                byte[] bArr = this.oZ7qYn;
                int i13 = i11 + 1;
                byte b10 = bArr[i11];
                if (b10 >= 0) {
                    this.qLLw0g = i13;
                    return b10;
                }
                if (i12 - i13 >= 9) {
                    int i14 = i11 + 2;
                    int i15 = (bArr[i13] << 7) ^ b10;
                    if (i15 < 0) {
                        i10 = i15 ^ (-128);
                    } else {
                        int i16 = i11 + 3;
                        int i17 = (bArr[i14] << 14) ^ i15;
                        if (i17 >= 0) {
                            i10 = i17 ^ 16256;
                        } else {
                            int i18 = i11 + 4;
                            int i19 = i17 ^ (bArr[i16] << 21);
                            if (i19 < 0) {
                                i10 = (-2080896) ^ i19;
                            } else {
                                i16 = i11 + 5;
                                byte b11 = bArr[i18];
                                int i20 = (i19 ^ (b11 << 28)) ^ 266354560;
                                if (b11 < 0) {
                                    i18 = i11 + 6;
                                    if (bArr[i16] < 0) {
                                        i16 = i11 + 7;
                                        if (bArr[i18] < 0) {
                                            i18 = i11 + 8;
                                            if (bArr[i16] < 0) {
                                                i16 = i11 + 9;
                                                if (bArr[i18] < 0) {
                                                    int i21 = i11 + 10;
                                                    if (bArr[i16] >= 0) {
                                                        i14 = i21;
                                                        i10 = i20;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i10 = i20;
                                }
                                i10 = i20;
                            }
                            i14 = i18;
                        }
                        i14 = i16;
                    }
                    this.qLLw0g = i14;
                    return i10;
                }
            }
            return (int) yiLiUsMh();
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public int rtsRj() {
            return rrOpSI();
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public int sMxPLer() {
            return rrOpSI();
        }

        public int sVizei() throws IMpOqqn {
            int i10 = this.qLLw0g;
            if (this.rjljd6i - i10 < 4) {
                bzHsCEa(4);
                i10 = this.qLLw0g;
            }
            byte[] bArr = this.oZ7qYn;
            this.qLLw0g = i10 + 4;
            return ((bArr[i10 + 3] & UByte.MAX_VALUE) << 24) | (bArr[i10] & UByte.MAX_VALUE) | ((bArr[i10 + 1] & UByte.MAX_VALUE) << 8) | ((bArr[i10 + 2] & UByte.MAX_VALUE) << 16);
        }

        public byte sgXstV() throws IMpOqqn {
            if (this.qLLw0g == this.rjljd6i) {
                bzHsCEa(1);
            }
            byte[] bArr = this.oZ7qYn;
            int i10 = this.qLLw0g;
            this.qLLw0g = i10 + 1;
            return bArr[i10];
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public void uYRSwDm(int i10) {
            this.uYRSwDm = i10;
            gOqrBax();
        }

        public final void wZvYQ(int i10) throws IMpOqqn {
            if (i10 < 0) {
                throw IMpOqqn.negativeSize();
            }
            int i11 = this.uTIfLNK0;
            int i12 = this.qLLw0g;
            int i13 = i11 + i12 + i10;
            int i14 = this.uYRSwDm;
            if (i13 > i14) {
                kOOHmYh((i14 - i11) - i12);
                throw IMpOqqn.truncatedMessage();
            }
            this.uTIfLNK0 = i11 + i12;
            int i15 = this.rjljd6i - i12;
            this.rjljd6i = 0;
            this.qLLw0g = 0;
            while (i15 < i10) {
                try {
                    long j10 = i10 - i15;
                    long jJNLC3lHE = jNLC3lHE(this.dUI84, j10);
                    if (jJNLC3lHE < 0 || jJNLC3lHE > j10) {
                        throw new IllegalStateException(this.dUI84.getClass() + "#skip returned invalid result: " + jJNLC3lHE + "\nThe InputStream implementation is buggy.");
                    }
                    if (jJNLC3lHE == 0) {
                        break;
                    } else {
                        i15 += (int) jJNLC3lHE;
                    }
                } catch (Throwable th2) {
                    this.uTIfLNK0 += i15;
                    gOqrBax();
                    throw th2;
                }
            }
            this.uTIfLNK0 += i15;
            gOqrBax();
            if (i15 >= i10) {
                return;
            }
            int i16 = this.rjljd6i;
            int i17 = i16 - this.qLLw0g;
            this.qLLw0g = i16;
            bzHsCEa(1);
            while (true) {
                int i18 = i10 - i17;
                int i19 = this.rjljd6i;
                if (i18 <= i19) {
                    this.qLLw0g = i18;
                    return;
                } else {
                    i17 += i19;
                    this.qLLw0g = i19;
                    bzHsCEa(1);
                }
            }
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public String wtGiK9b() throws IMpOqqn {
            int iRrOpSI = rrOpSI();
            if (iRrOpSI > 0) {
                int i10 = this.rjljd6i;
                int i11 = this.qLLw0g;
                if (iRrOpSI <= i10 - i11) {
                    String str = new String(this.oZ7qYn, i11, iRrOpSI, RkdvoZ.aXYSYCVY);
                    this.qLLw0g += iRrOpSI;
                    return str;
                }
            }
            if (iRrOpSI == 0) {
                return "";
            }
            if (iRrOpSI < 0) {
                throw IMpOqqn.negativeSize();
            }
            if (iRrOpSI > this.rjljd6i) {
                return new String(ydGaB1bU(iRrOpSI, false), RkdvoZ.aXYSYCVY);
            }
            bzHsCEa(iRrOpSI);
            String str2 = new String(this.oZ7qYn, this.qLLw0g, iRrOpSI, RkdvoZ.aXYSYCVY);
            this.qLLw0g += iRrOpSI;
            return str2;
        }

        public final byte[] ydGaB1bU(int i10, boolean z10) throws IOException {
            byte[] bArrANB31q = aNB31q(i10);
            if (bArrANB31q != null) {
                return z10 ? (byte[]) bArrANB31q.clone() : bArrANB31q;
            }
            int i11 = this.qLLw0g;
            int i12 = this.rjljd6i;
            int length = i12 - i11;
            this.uTIfLNK0 += i12;
            this.qLLw0g = 0;
            this.rjljd6i = 0;
            List<byte[]> listFIz14cTt = fIz14cTt(i10 - length);
            byte[] bArr = new byte[i10];
            System.arraycopy(this.oZ7qYn, i11, bArr, 0, length);
            for (byte[] bArr2 : listFIz14cTt) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return bArr;
        }

        public long yiLiUsMh() throws IMpOqqn {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                byte bSgXstV = sgXstV();
                j10 |= ((long) (bSgXstV & ByteCompanionObject.MAX_VALUE)) << i10;
                if ((bSgXstV & ByteCompanionObject.MIN_VALUE) == 0) {
                    return j10;
                }
            }
            throw IMpOqqn.malformedVarint();
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public int yxejkub(int i10) throws IMpOqqn {
            if (i10 < 0) {
                throw IMpOqqn.negativeSize();
            }
            int i11 = i10 + this.uTIfLNK0 + this.qLLw0g;
            if (i11 < 0) {
                throw IMpOqqn.parseFailure();
            }
            int i12 = this.uYRSwDm;
            if (i11 > i12) {
                throw IMpOqqn.truncatedMessage();
            }
            this.uYRSwDm = i11;
            gOqrBax();
            return i12;
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public long z3luKc() {
            return hOK23P5();
        }

        public LNd998w(InputStream inputStream, int i10) {
            super();
            this.uYRSwDm = IntCompanionObject.MAX_VALUE;
            RkdvoZ.aXYSYCVY(inputStream, "input");
            this.dUI84 = inputStream;
            this.oZ7qYn = new byte[i10];
            this.rjljd6i = 0;
            this.qLLw0g = 0;
            this.uTIfLNK0 = 0;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class N1vNRFSd extends HicDZW {
        public final ByteBuffer dUI84;
        public int mTWLV;
        public final boolean oZ7qYn;
        public long q1ORKN;
        public long qLLw0g;
        public final long rjljd6i;
        public int uTIfLNK0;
        public int uYRSwDm;
        public boolean yxejkub;
        public long zPJpxWz;

        private void bzHsCEa() throws IMpOqqn {
            for (int i10 = 0; i10 < 10; i10++) {
                if (myMyVU() >= 0) {
                    return;
                }
            }
            throw IMpOqqn.malformedVarint();
        }

        public static boolean f4bPf() {
            return ZIAa4n.d3penA();
        }

        private void gOqrBax() throws IMpOqqn {
            for (int i10 = 0; i10 < 10; i10++) {
                long j10 = this.qLLw0g;
                this.qLLw0g = 1 + j10;
                if (ZIAa4n.sMxPLer(j10) >= 0) {
                    return;
                }
            }
            throw IMpOqqn.malformedVarint();
        }

        private void m7KrVcu() {
            long j10 = this.zPJpxWz + ((long) this.uTIfLNK0);
            this.zPJpxWz = j10;
            int i10 = (int) (j10 - this.q1ORKN);
            int i11 = this.mTWLV;
            if (i10 <= i11) {
                this.uTIfLNK0 = 0;
                return;
            }
            int i12 = i10 - i11;
            this.uTIfLNK0 = i12;
            this.zPJpxWz = j10 - ((long) i12);
        }

        private int rrOpSI() {
            return (int) (this.zPJpxWz - this.qLLw0g);
        }

        private void yiLiUsMh() throws IMpOqqn {
            if (rrOpSI() >= 10) {
                gOqrBax();
            } else {
                bzHsCEa();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x008c, code lost:
        
            if (androidx.datastore.preferences.protobuf.ZIAa4n.sMxPLer(r3) < 0) goto L34;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public int aNB31q() {
            /*
                r9 = this;
                long r0 = r9.qLLw0g
                long r2 = r9.zPJpxWz
                int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r2 != 0) goto La
                goto L8e
            La:
                r2 = 1
                long r2 = r2 + r0
                byte r4 = androidx.datastore.preferences.protobuf.ZIAa4n.sMxPLer(r0)
                if (r4 < 0) goto L16
                r9.qLLw0g = r2
                return r4
            L16:
                long r5 = r9.zPJpxWz
                long r5 = r5 - r2
                r7 = 9
                int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                if (r5 >= 0) goto L21
                goto L8e
            L21:
                r5 = 2
                long r5 = r5 + r0
                byte r2 = androidx.datastore.preferences.protobuf.ZIAa4n.sMxPLer(r2)
                int r2 = r2 << 7
                r2 = r2 ^ r4
                if (r2 >= 0) goto L31
                r0 = r2 ^ (-128(0xffffffffffffff80, float:NaN))
                goto L98
            L31:
                r3 = 3
                long r3 = r3 + r0
                byte r5 = androidx.datastore.preferences.protobuf.ZIAa4n.sMxPLer(r5)
                int r5 = r5 << 14
                r2 = r2 ^ r5
                if (r2 < 0) goto L41
                r0 = r2 ^ 16256(0x3f80, float:2.278E-41)
            L3f:
                r5 = r3
                goto L98
            L41:
                r5 = 4
                long r5 = r5 + r0
                byte r3 = androidx.datastore.preferences.protobuf.ZIAa4n.sMxPLer(r3)
                int r3 = r3 << 21
                r2 = r2 ^ r3
                if (r2 >= 0) goto L52
                r0 = -2080896(0xffffffffffe03f80, float:NaN)
                r0 = r0 ^ r2
                goto L98
            L52:
                r3 = 5
                long r3 = r3 + r0
                byte r5 = androidx.datastore.preferences.protobuf.ZIAa4n.sMxPLer(r5)
                int r6 = r5 << 28
                r2 = r2 ^ r6
                r6 = 266354560(0xfe03f80, float:2.2112565E-29)
                r2 = r2 ^ r6
                if (r5 >= 0) goto L96
                r5 = 6
                long r5 = r5 + r0
                byte r3 = androidx.datastore.preferences.protobuf.ZIAa4n.sMxPLer(r3)
                if (r3 >= 0) goto L94
                r3 = 7
                long r3 = r3 + r0
                byte r5 = androidx.datastore.preferences.protobuf.ZIAa4n.sMxPLer(r5)
                if (r5 >= 0) goto L96
                r5 = 8
                long r5 = r5 + r0
                byte r3 = androidx.datastore.preferences.protobuf.ZIAa4n.sMxPLer(r3)
                if (r3 >= 0) goto L94
                long r3 = r0 + r7
                byte r5 = androidx.datastore.preferences.protobuf.ZIAa4n.sMxPLer(r5)
                if (r5 >= 0) goto L96
                r5 = 10
                long r5 = r5 + r0
                byte r0 = androidx.datastore.preferences.protobuf.ZIAa4n.sMxPLer(r3)
                if (r0 >= 0) goto L94
            L8e:
                long r0 = r9.sVizei()
                int r0 = (int) r0
                return r0
            L94:
                r0 = r2
                goto L98
            L96:
                r0 = r2
                goto L3f
            L98:
                r9.qLLw0g = r5
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.HicDZW.N1vNRFSd.aNB31q():int");
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public float bsO5Vo() {
            return Float.intBitsToFloat(sgXstV());
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public long c1pvtY() {
            return fIz14cTt();
        }

        public final int d3penA(long j10) {
            return (int) (j10 - this.rjljd6i);
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public int eImdmIyv() {
            return sgXstV();
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public int eTQUrp() {
            return HicDZW.eLbhX59K(aNB31q());
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public boolean egsKh(int i10) throws IMpOqqn {
            int iAXYSYCVY = Ctz0A.aXYSYCVY(i10);
            if (iAXYSYCVY == 0) {
                yiLiUsMh();
                return true;
            }
            if (iAXYSYCVY == 1) {
                hOK23P5(8);
                return true;
            }
            if (iAXYSYCVY == 2) {
                hOK23P5(aNB31q());
                return true;
            }
            if (iAXYSYCVY == 3) {
                ceTXybVl();
                eszJ2B0a(Ctz0A.eLbhX59K(Ctz0A.eszJ2B0a(i10), 4));
                return true;
            }
            if (iAXYSYCVY == 4) {
                return false;
            }
            if (iAXYSYCVY != 5) {
                throw IMpOqqn.invalidWireType();
            }
            hOK23P5(4);
            return true;
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public void eszJ2B0a(int i10) throws IMpOqqn {
            if (this.uYRSwDm != i10) {
                throw IMpOqqn.invalidEndTag();
            }
        }

        public long fIz14cTt() {
            long j10;
            long j11;
            long j12;
            int i10;
            long j13 = this.qLLw0g;
            if (this.zPJpxWz != j13) {
                long j14 = 1 + j13;
                byte bSMxPLer = ZIAa4n.sMxPLer(j13);
                if (bSMxPLer >= 0) {
                    this.qLLw0g = j14;
                    return bSMxPLer;
                }
                if (this.zPJpxWz - j14 >= 9) {
                    long j15 = 2 + j13;
                    int iSMxPLer = (ZIAa4n.sMxPLer(j14) << 7) ^ bSMxPLer;
                    if (iSMxPLer >= 0) {
                        long j16 = 3 + j13;
                        int iSMxPLer2 = iSMxPLer ^ (ZIAa4n.sMxPLer(j15) << 14);
                        if (iSMxPLer2 >= 0) {
                            j10 = iSMxPLer2 ^ 16256;
                            j15 = j16;
                        } else {
                            j15 = 4 + j13;
                            int iSMxPLer3 = iSMxPLer2 ^ (ZIAa4n.sMxPLer(j16) << 21);
                            if (iSMxPLer3 < 0) {
                                i10 = (-2080896) ^ iSMxPLer3;
                            } else {
                                long j17 = 5 + j13;
                                long jSMxPLer = ((long) iSMxPLer3) ^ (((long) ZIAa4n.sMxPLer(j15)) << 28);
                                if (jSMxPLer >= 0) {
                                    j12 = 266354560;
                                } else {
                                    long j18 = 6 + j13;
                                    long jSMxPLer2 = jSMxPLer ^ (((long) ZIAa4n.sMxPLer(j17)) << 35);
                                    if (jSMxPLer2 < 0) {
                                        j11 = -34093383808L;
                                    } else {
                                        j17 = 7 + j13;
                                        jSMxPLer = jSMxPLer2 ^ (((long) ZIAa4n.sMxPLer(j18)) << 42);
                                        if (jSMxPLer >= 0) {
                                            j12 = 4363953127296L;
                                        } else {
                                            j18 = 8 + j13;
                                            jSMxPLer2 = jSMxPLer ^ (((long) ZIAa4n.sMxPLer(j17)) << 49);
                                            if (jSMxPLer2 < 0) {
                                                j11 = -558586000294016L;
                                            } else {
                                                long j19 = j13 + 9;
                                                long jSMxPLer3 = (jSMxPLer2 ^ (((long) ZIAa4n.sMxPLer(j18)) << 56)) ^ 71499008037633920L;
                                                if (jSMxPLer3 < 0) {
                                                    long j20 = j13 + 10;
                                                    if (ZIAa4n.sMxPLer(j19) >= 0) {
                                                        j15 = j20;
                                                        j10 = jSMxPLer3;
                                                    }
                                                } else {
                                                    j10 = jSMxPLer3;
                                                    j15 = j19;
                                                }
                                            }
                                        }
                                    }
                                    j10 = j11 ^ jSMxPLer2;
                                    j15 = j18;
                                }
                                j10 = j12 ^ jSMxPLer;
                                j15 = j17;
                            }
                        }
                        this.qLLw0g = j15;
                        return j10;
                    }
                    i10 = iSMxPLer ^ (-128);
                    j10 = i10;
                    this.qLLw0g = j15;
                    return j10;
                }
            }
            return sVizei();
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public int fk0tr() {
            return aNB31q();
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public int gA0EO() throws IMpOqqn {
            if (osx7Pl0E()) {
                this.uYRSwDm = 0;
                return 0;
            }
            int iANB31q = aNB31q();
            this.uYRSwDm = iANB31q;
            if (Ctz0A.eszJ2B0a(iANB31q) != 0) {
                return this.uYRSwDm;
            }
            throw IMpOqqn.invalidTag();
        }

        public void hOK23P5(int i10) throws IMpOqqn {
            if (i10 >= 0 && i10 <= rrOpSI()) {
                this.qLLw0g += (long) i10;
            } else {
                if (i10 >= 0) {
                    throw IMpOqqn.truncatedMessage();
                }
                throw IMpOqqn.negativeSize();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public int ivfTYNl() {
            return (int) (this.qLLw0g - this.q1ORKN);
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public double jAM6dcNA() {
            return Double.longBitsToDouble(ydGaB1bU());
        }

        public final ByteBuffer jNLC3lHE(long j10, long j11) {
            int iPosition = this.dUI84.position();
            int iLimit = this.dUI84.limit();
            ByteBuffer byteBuffer = this.dUI84;
            try {
                try {
                    byteBuffer.position(d3penA(j10));
                    byteBuffer.limit(d3penA(j11));
                    ByteBuffer byteBufferSlice = this.dUI84.slice();
                    byteBuffer.position(iPosition);
                    byteBuffer.limit(iLimit);
                    return byteBufferSlice;
                } catch (IllegalArgumentException e10) {
                    IMpOqqn iMpOqqnTruncatedMessage = IMpOqqn.truncatedMessage();
                    iMpOqqnTruncatedMessage.initCause(e10);
                    throw iMpOqqnTruncatedMessage;
                }
            } catch (Throwable th2) {
                byteBuffer.position(iPosition);
                byteBuffer.limit(iLimit);
                throw th2;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public String jdF33N() throws IMpOqqn {
            int iANB31q = aNB31q();
            if (iANB31q > 0 && iANB31q <= rrOpSI()) {
                String strDUI84 = FjjWA4N.dUI84(this.dUI84, d3penA(this.qLLw0g), iANB31q);
                this.qLLw0g += (long) iANB31q;
                return strDUI84;
            }
            if (iANB31q == 0) {
                return "";
            }
            if (iANB31q <= 0) {
                throw IMpOqqn.negativeSize();
            }
            throw IMpOqqn.truncatedMessage();
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public long mK94T() {
            return ydGaB1bU();
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public boolean mTWLV() {
            return fIz14cTt() != 0;
        }

        public byte myMyVU() throws IMpOqqn {
            long j10 = this.qLLw0g;
            if (j10 == this.zPJpxWz) {
                throw IMpOqqn.truncatedMessage();
            }
            this.qLLw0g = 1 + j10;
            return ZIAa4n.sMxPLer(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public long n84TFkA9() {
            return ydGaB1bU();
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public long nyeBEo() {
            return HicDZW.zDWsfFRp(fIz14cTt());
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public boolean osx7Pl0E() {
            return this.qLLw0g == this.zPJpxWz;
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public int oyaOvpOs() {
            return sgXstV();
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public GU39Hcg rJCQt16() throws IMpOqqn {
            int iANB31q = aNB31q();
            if (iANB31q <= 0 || iANB31q > rrOpSI()) {
                if (iANB31q == 0) {
                    return GU39Hcg.EMPTY;
                }
                if (iANB31q < 0) {
                    throw IMpOqqn.negativeSize();
                }
                throw IMpOqqn.truncatedMessage();
            }
            if (this.oZ7qYn && this.yxejkub) {
                long j10 = this.qLLw0g;
                long j11 = iANB31q;
                ByteBuffer byteBufferJNLC3lHE = jNLC3lHE(j10, j10 + j11);
                this.qLLw0g += j11;
                return GU39Hcg.wrap(byteBufferJNLC3lHE);
            }
            byte[] bArr = new byte[iANB31q];
            long j12 = iANB31q;
            ZIAa4n.mTWLV(this.qLLw0g, bArr, 0L, j12);
            this.qLLw0g += j12;
            return GU39Hcg.wrap(bArr);
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public int rtsRj() {
            return aNB31q();
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public int sMxPLer() {
            return aNB31q();
        }

        public long sVizei() throws IMpOqqn {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                byte bMyMyVU = myMyVU();
                j10 |= ((long) (bMyMyVU & ByteCompanionObject.MAX_VALUE)) << i10;
                if ((bMyMyVU & ByteCompanionObject.MIN_VALUE) == 0) {
                    return j10;
                }
            }
            throw IMpOqqn.malformedVarint();
        }

        public int sgXstV() throws IMpOqqn {
            long j10 = this.qLLw0g;
            if (this.zPJpxWz - j10 < 4) {
                throw IMpOqqn.truncatedMessage();
            }
            this.qLLw0g = 4 + j10;
            return ((ZIAa4n.sMxPLer(j10 + 3) & UByte.MAX_VALUE) << 24) | (ZIAa4n.sMxPLer(j10) & UByte.MAX_VALUE) | ((ZIAa4n.sMxPLer(1 + j10) & UByte.MAX_VALUE) << 8) | ((ZIAa4n.sMxPLer(2 + j10) & UByte.MAX_VALUE) << 16);
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public void uYRSwDm(int i10) {
            this.mTWLV = i10;
            m7KrVcu();
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public String wtGiK9b() throws IMpOqqn {
            int iANB31q = aNB31q();
            if (iANB31q <= 0 || iANB31q > rrOpSI()) {
                if (iANB31q == 0) {
                    return "";
                }
                if (iANB31q < 0) {
                    throw IMpOqqn.negativeSize();
                }
                throw IMpOqqn.truncatedMessage();
            }
            byte[] bArr = new byte[iANB31q];
            long j10 = iANB31q;
            ZIAa4n.mTWLV(this.qLLw0g, bArr, 0L, j10);
            String str = new String(bArr, RkdvoZ.aXYSYCVY);
            this.qLLw0g += j10;
            return str;
        }

        public long ydGaB1bU() throws IMpOqqn {
            long j10 = this.qLLw0g;
            if (this.zPJpxWz - j10 < 8) {
                throw IMpOqqn.truncatedMessage();
            }
            this.qLLw0g = 8 + j10;
            return ((((long) ZIAa4n.sMxPLer(j10 + 7)) & 255) << 56) | (((long) ZIAa4n.sMxPLer(j10)) & 255) | ((((long) ZIAa4n.sMxPLer(1 + j10)) & 255) << 8) | ((((long) ZIAa4n.sMxPLer(2 + j10)) & 255) << 16) | ((((long) ZIAa4n.sMxPLer(3 + j10)) & 255) << 24) | ((((long) ZIAa4n.sMxPLer(4 + j10)) & 255) << 32) | ((((long) ZIAa4n.sMxPLer(5 + j10)) & 255) << 40) | ((((long) ZIAa4n.sMxPLer(6 + j10)) & 255) << 48);
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public int yxejkub(int i10) throws IMpOqqn {
            if (i10 < 0) {
                throw IMpOqqn.negativeSize();
            }
            int iIvfTYNl = i10 + ivfTYNl();
            int i11 = this.mTWLV;
            if (iIvfTYNl > i11) {
                throw IMpOqqn.truncatedMessage();
            }
            this.mTWLV = iIvfTYNl;
            m7KrVcu();
            return i11;
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public long z3luKc() {
            return fIz14cTt();
        }

        public N1vNRFSd(ByteBuffer byteBuffer, boolean z10) {
            super();
            this.mTWLV = IntCompanionObject.MAX_VALUE;
            this.dUI84 = byteBuffer;
            long jQLLw0g = ZIAa4n.qLLw0g(byteBuffer);
            this.rjljd6i = jQLLw0g;
            this.zPJpxWz = ((long) byteBuffer.limit()) + jQLLw0g;
            long jPosition = jQLLw0g + ((long) byteBuffer.position());
            this.qLLw0g = jPosition;
            this.q1ORKN = jPosition;
            this.oZ7qYn = z10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class RFQ3AA8 extends HicDZW {
        public final Iterable dUI84;
        public long jAM6dcNA;
        public int mTWLV;
        public long n84TFkA9;
        public final Iterator oZ7qYn;
        public long oyaOvpOs;
        public int q1ORKN;
        public boolean qLLw0g;
        public int rJCQt16;
        public ByteBuffer rjljd6i;
        public long rtsRj;
        public int uTIfLNK0;
        public int uYRSwDm;
        public int yxejkub;
        public final boolean zPJpxWz;

        private void gOqrBax() throws IMpOqqn {
            for (int i10 = 0; i10 < 10; i10++) {
                if (myMyVU() >= 0) {
                    return;
                }
            }
            throw IMpOqqn.malformedVarint();
        }

        private void rrOpSI() {
            int i10 = this.q1ORKN + this.uTIfLNK0;
            this.q1ORKN = i10;
            int i11 = i10 - this.rJCQt16;
            int i12 = this.uYRSwDm;
            if (i11 <= i12) {
                this.uTIfLNK0 = 0;
                return;
            }
            int i13 = i11 - i12;
            this.uTIfLNK0 = i13;
            this.q1ORKN = i10 - i13;
        }

        public long aNB31q() throws IMpOqqn {
            char c10;
            long jMyMyVU;
            byte bMyMyVU;
            if (d3penA() >= 8) {
                long j10 = this.jAM6dcNA;
                this.jAM6dcNA = 8 + j10;
                c10 = '8';
                jMyMyVU = (((long) ZIAa4n.sMxPLer(j10)) & 255) | ((((long) ZIAa4n.sMxPLer(1 + j10)) & 255) << 8) | ((((long) ZIAa4n.sMxPLer(2 + j10)) & 255) << 16) | ((((long) ZIAa4n.sMxPLer(3 + j10)) & 255) << 24) | ((((long) ZIAa4n.sMxPLer(4 + j10)) & 255) << 32) | ((((long) ZIAa4n.sMxPLer(5 + j10)) & 255) << 40) | ((((long) ZIAa4n.sMxPLer(6 + j10)) & 255) << 48);
                bMyMyVU = ZIAa4n.sMxPLer(j10 + 7);
            } else {
                c10 = '8';
                jMyMyVU = (((long) myMyVU()) & 255) | ((((long) myMyVU()) & 255) << 8) | ((((long) myMyVU()) & 255) << 16) | ((((long) myMyVU()) & 255) << 24) | ((((long) myMyVU()) & 255) << 32) | ((((long) myMyVU()) & 255) << 40) | ((((long) myMyVU()) & 255) << 48);
                bMyMyVU = myMyVU();
            }
            return jMyMyVU | ((((long) bMyMyVU) & 255) << c10);
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public float bsO5Vo() {
            return Float.intBitsToFloat(ydGaB1bU());
        }

        public final ByteBuffer bzHsCEa(int i10, int i11) {
            int iPosition = this.rjljd6i.position();
            int iLimit = this.rjljd6i.limit();
            ByteBuffer byteBuffer = this.rjljd6i;
            try {
                try {
                    byteBuffer.position(i10);
                    byteBuffer.limit(i11);
                    ByteBuffer byteBufferSlice = this.rjljd6i.slice();
                    byteBuffer.position(iPosition);
                    byteBuffer.limit(iLimit);
                    return byteBufferSlice;
                } catch (IllegalArgumentException unused) {
                    throw IMpOqqn.truncatedMessage();
                }
            } catch (Throwable th2) {
                byteBuffer.position(iPosition);
                byteBuffer.limit(iLimit);
                throw th2;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public long c1pvtY() {
            return sVizei();
        }

        public final long d3penA() {
            return this.n84TFkA9 - this.jAM6dcNA;
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public int eImdmIyv() {
            return ydGaB1bU();
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public int eTQUrp() {
            return HicDZW.eLbhX59K(fIz14cTt());
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public boolean egsKh(int i10) throws IMpOqqn {
            int iAXYSYCVY = Ctz0A.aXYSYCVY(i10);
            if (iAXYSYCVY == 0) {
                gOqrBax();
                return true;
            }
            if (iAXYSYCVY == 1) {
                yiLiUsMh(8);
                return true;
            }
            if (iAXYSYCVY == 2) {
                yiLiUsMh(fIz14cTt());
                return true;
            }
            if (iAXYSYCVY == 3) {
                ceTXybVl();
                eszJ2B0a(Ctz0A.eLbhX59K(Ctz0A.eszJ2B0a(i10), 4));
                return true;
            }
            if (iAXYSYCVY == 4) {
                return false;
            }
            if (iAXYSYCVY != 5) {
                throw IMpOqqn.invalidWireType();
            }
            yiLiUsMh(4);
            return true;
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public void eszJ2B0a(int i10) throws IMpOqqn {
            if (this.yxejkub != i10) {
                throw IMpOqqn.invalidEndTag();
            }
        }

        public final void f4bPf() throws IMpOqqn {
            if (!this.oZ7qYn.hasNext()) {
                throw IMpOqqn.truncatedMessage();
            }
            jNLC3lHE();
        }

        public int fIz14cTt() {
            int i10;
            long j10 = this.jAM6dcNA;
            if (this.n84TFkA9 != j10) {
                long j11 = j10 + 1;
                byte bSMxPLer = ZIAa4n.sMxPLer(j10);
                if (bSMxPLer >= 0) {
                    this.jAM6dcNA++;
                    return bSMxPLer;
                }
                if (this.n84TFkA9 - this.jAM6dcNA >= 10) {
                    long j12 = 2 + j10;
                    int iSMxPLer = (ZIAa4n.sMxPLer(j11) << 7) ^ bSMxPLer;
                    if (iSMxPLer < 0) {
                        i10 = iSMxPLer ^ (-128);
                    } else {
                        long j13 = 3 + j10;
                        int iSMxPLer2 = (ZIAa4n.sMxPLer(j12) << 14) ^ iSMxPLer;
                        if (iSMxPLer2 >= 0) {
                            i10 = iSMxPLer2 ^ 16256;
                        } else {
                            long j14 = 4 + j10;
                            int iSMxPLer3 = iSMxPLer2 ^ (ZIAa4n.sMxPLer(j13) << 21);
                            if (iSMxPLer3 < 0) {
                                i10 = (-2080896) ^ iSMxPLer3;
                            } else {
                                j13 = 5 + j10;
                                byte bSMxPLer2 = ZIAa4n.sMxPLer(j14);
                                int i11 = (iSMxPLer3 ^ (bSMxPLer2 << 28)) ^ 266354560;
                                if (bSMxPLer2 < 0) {
                                    j14 = 6 + j10;
                                    if (ZIAa4n.sMxPLer(j13) < 0) {
                                        j13 = 7 + j10;
                                        if (ZIAa4n.sMxPLer(j14) < 0) {
                                            j14 = 8 + j10;
                                            if (ZIAa4n.sMxPLer(j13) < 0) {
                                                j13 = 9 + j10;
                                                if (ZIAa4n.sMxPLer(j14) < 0) {
                                                    long j15 = j10 + 10;
                                                    if (ZIAa4n.sMxPLer(j13) >= 0) {
                                                        i10 = i11;
                                                        j12 = j15;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i10 = i11;
                                }
                                i10 = i11;
                            }
                            j12 = j14;
                        }
                        j12 = j13;
                    }
                    this.jAM6dcNA = j12;
                    return i10;
                }
            }
            return (int) m7KrVcu();
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public int fk0tr() {
            return fIz14cTt();
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public int gA0EO() throws IMpOqqn {
            if (osx7Pl0E()) {
                this.yxejkub = 0;
                return 0;
            }
            int iFIz14cTt = fIz14cTt();
            this.yxejkub = iFIz14cTt;
            if (Ctz0A.eszJ2B0a(iFIz14cTt) != 0) {
                return this.yxejkub;
            }
            throw IMpOqqn.invalidTag();
        }

        public final int hOK23P5() {
            return (int) ((((long) (this.q1ORKN - this.mTWLV)) - this.jAM6dcNA) + this.rtsRj);
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public int ivfTYNl() {
            return (int) ((((long) (this.mTWLV - this.rJCQt16)) + this.jAM6dcNA) - this.rtsRj);
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public double jAM6dcNA() {
            return Double.longBitsToDouble(aNB31q());
        }

        public final void jNLC3lHE() {
            ByteBuffer byteBuffer = (ByteBuffer) this.oZ7qYn.next();
            this.rjljd6i = byteBuffer;
            this.mTWLV += (int) (this.jAM6dcNA - this.rtsRj);
            long jPosition = byteBuffer.position();
            this.jAM6dcNA = jPosition;
            this.rtsRj = jPosition;
            this.n84TFkA9 = this.rjljd6i.limit();
            long jQLLw0g = ZIAa4n.qLLw0g(this.rjljd6i);
            this.oyaOvpOs = jQLLw0g;
            this.jAM6dcNA += jQLLw0g;
            this.rtsRj += jQLLw0g;
            this.n84TFkA9 += jQLLw0g;
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public String jdF33N() throws IMpOqqn {
            int iFIz14cTt = fIz14cTt();
            if (iFIz14cTt > 0) {
                long j10 = iFIz14cTt;
                long j11 = this.n84TFkA9;
                long j12 = this.jAM6dcNA;
                if (j10 <= j11 - j12) {
                    String strDUI84 = FjjWA4N.dUI84(this.rjljd6i, (int) (j12 - this.rtsRj), iFIz14cTt);
                    this.jAM6dcNA += j10;
                    return strDUI84;
                }
            }
            if (iFIz14cTt >= 0 && iFIz14cTt <= hOK23P5()) {
                byte[] bArr = new byte[iFIz14cTt];
                sgXstV(bArr, 0, iFIz14cTt);
                return FjjWA4N.oZ7qYn(bArr, 0, iFIz14cTt);
            }
            if (iFIz14cTt == 0) {
                return "";
            }
            if (iFIz14cTt <= 0) {
                throw IMpOqqn.negativeSize();
            }
            throw IMpOqqn.truncatedMessage();
        }

        public long m7KrVcu() throws IMpOqqn {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                byte bMyMyVU = myMyVU();
                j10 |= ((long) (bMyMyVU & ByteCompanionObject.MAX_VALUE)) << i10;
                if ((bMyMyVU & ByteCompanionObject.MIN_VALUE) == 0) {
                    return j10;
                }
            }
            throw IMpOqqn.malformedVarint();
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public long mK94T() {
            return aNB31q();
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public boolean mTWLV() {
            return sVizei() != 0;
        }

        public byte myMyVU() throws IMpOqqn {
            if (d3penA() == 0) {
                f4bPf();
            }
            long j10 = this.jAM6dcNA;
            this.jAM6dcNA = 1 + j10;
            return ZIAa4n.sMxPLer(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public long n84TFkA9() {
            return aNB31q();
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public long nyeBEo() {
            return HicDZW.zDWsfFRp(sVizei());
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public boolean osx7Pl0E() {
            return (((long) this.mTWLV) + this.jAM6dcNA) - this.rtsRj == ((long) this.q1ORKN);
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public int oyaOvpOs() {
            return ydGaB1bU();
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public GU39Hcg rJCQt16() throws IMpOqqn {
            int iFIz14cTt = fIz14cTt();
            if (iFIz14cTt > 0) {
                long j10 = iFIz14cTt;
                long j11 = this.n84TFkA9;
                long j12 = this.jAM6dcNA;
                if (j10 <= j11 - j12) {
                    if (this.zPJpxWz && this.qLLw0g) {
                        int i10 = (int) (j12 - this.oyaOvpOs);
                        GU39Hcg gU39HcgWrap = GU39Hcg.wrap(bzHsCEa(i10, iFIz14cTt + i10));
                        this.jAM6dcNA += j10;
                        return gU39HcgWrap;
                    }
                    byte[] bArr = new byte[iFIz14cTt];
                    ZIAa4n.mTWLV(j12, bArr, 0L, j10);
                    this.jAM6dcNA += j10;
                    return GU39Hcg.wrap(bArr);
                }
            }
            if (iFIz14cTt <= 0 || iFIz14cTt > hOK23P5()) {
                if (iFIz14cTt == 0) {
                    return GU39Hcg.EMPTY;
                }
                if (iFIz14cTt < 0) {
                    throw IMpOqqn.negativeSize();
                }
                throw IMpOqqn.truncatedMessage();
            }
            if (!this.zPJpxWz || !this.qLLw0g) {
                byte[] bArr2 = new byte[iFIz14cTt];
                sgXstV(bArr2, 0, iFIz14cTt);
                return GU39Hcg.wrap(bArr2);
            }
            ArrayList arrayList = new ArrayList();
            while (iFIz14cTt > 0) {
                if (d3penA() == 0) {
                    f4bPf();
                }
                int iMin = Math.min(iFIz14cTt, (int) d3penA());
                int i11 = (int) (this.jAM6dcNA - this.oyaOvpOs);
                arrayList.add(GU39Hcg.wrap(bzHsCEa(i11, i11 + iMin)));
                iFIz14cTt -= iMin;
                this.jAM6dcNA += (long) iMin;
            }
            return GU39Hcg.copyFrom(arrayList);
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public int rtsRj() {
            return fIz14cTt();
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public int sMxPLer() {
            return fIz14cTt();
        }

        public long sVizei() {
            long j10;
            long j11;
            long j12;
            long j13 = this.jAM6dcNA;
            if (this.n84TFkA9 != j13) {
                long j14 = j13 + 1;
                byte bSMxPLer = ZIAa4n.sMxPLer(j13);
                if (bSMxPLer >= 0) {
                    this.jAM6dcNA++;
                    return bSMxPLer;
                }
                if (this.n84TFkA9 - this.jAM6dcNA >= 10) {
                    long j15 = 2 + j13;
                    int iSMxPLer = (ZIAa4n.sMxPLer(j14) << 7) ^ bSMxPLer;
                    if (iSMxPLer < 0) {
                        j10 = iSMxPLer ^ (-128);
                    } else {
                        long j16 = 3 + j13;
                        int iSMxPLer2 = (ZIAa4n.sMxPLer(j15) << 14) ^ iSMxPLer;
                        if (iSMxPLer2 >= 0) {
                            j10 = iSMxPLer2 ^ 16256;
                            j15 = j16;
                        } else {
                            long j17 = 4 + j13;
                            int iSMxPLer3 = iSMxPLer2 ^ (ZIAa4n.sMxPLer(j16) << 21);
                            if (iSMxPLer3 < 0) {
                                j10 = (-2080896) ^ iSMxPLer3;
                                j15 = j17;
                            } else {
                                long j18 = 5 + j13;
                                long jSMxPLer = (((long) ZIAa4n.sMxPLer(j17)) << 28) ^ ((long) iSMxPLer3);
                                if (jSMxPLer >= 0) {
                                    j12 = 266354560;
                                } else {
                                    long j19 = 6 + j13;
                                    long jSMxPLer2 = jSMxPLer ^ (((long) ZIAa4n.sMxPLer(j18)) << 35);
                                    if (jSMxPLer2 < 0) {
                                        j11 = -34093383808L;
                                    } else {
                                        j18 = 7 + j13;
                                        jSMxPLer = jSMxPLer2 ^ (((long) ZIAa4n.sMxPLer(j19)) << 42);
                                        if (jSMxPLer >= 0) {
                                            j12 = 4363953127296L;
                                        } else {
                                            j19 = 8 + j13;
                                            jSMxPLer2 = jSMxPLer ^ (((long) ZIAa4n.sMxPLer(j18)) << 49);
                                            if (jSMxPLer2 < 0) {
                                                j11 = -558586000294016L;
                                            } else {
                                                j18 = 9 + j13;
                                                long jSMxPLer3 = (jSMxPLer2 ^ (((long) ZIAa4n.sMxPLer(j19)) << 56)) ^ 71499008037633920L;
                                                if (jSMxPLer3 < 0) {
                                                    long j20 = j13 + 10;
                                                    if (ZIAa4n.sMxPLer(j18) >= 0) {
                                                        j15 = j20;
                                                        j10 = jSMxPLer3;
                                                    }
                                                } else {
                                                    j10 = jSMxPLer3;
                                                    j15 = j18;
                                                }
                                            }
                                        }
                                    }
                                    j10 = j11 ^ jSMxPLer2;
                                    j15 = j19;
                                }
                                j10 = j12 ^ jSMxPLer;
                                j15 = j18;
                            }
                        }
                    }
                    this.jAM6dcNA = j15;
                    return j10;
                }
            }
            return m7KrVcu();
        }

        public final void sgXstV(byte[] bArr, int i10, int i11) throws IMpOqqn {
            if (i11 < 0 || i11 > hOK23P5()) {
                if (i11 > 0) {
                    throw IMpOqqn.truncatedMessage();
                }
                if (i11 != 0) {
                    throw IMpOqqn.negativeSize();
                }
                return;
            }
            int i12 = i11;
            while (i12 > 0) {
                if (d3penA() == 0) {
                    f4bPf();
                }
                int iMin = Math.min(i12, (int) d3penA());
                long j10 = iMin;
                ZIAa4n.mTWLV(this.jAM6dcNA, bArr, (i11 - i12) + i10, j10);
                i12 -= iMin;
                this.jAM6dcNA += j10;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public void uYRSwDm(int i10) {
            this.uYRSwDm = i10;
            rrOpSI();
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public String wtGiK9b() throws IMpOqqn {
            int iFIz14cTt = fIz14cTt();
            if (iFIz14cTt > 0) {
                long j10 = iFIz14cTt;
                long j11 = this.n84TFkA9;
                long j12 = this.jAM6dcNA;
                if (j10 <= j11 - j12) {
                    byte[] bArr = new byte[iFIz14cTt];
                    ZIAa4n.mTWLV(j12, bArr, 0L, j10);
                    String str = new String(bArr, RkdvoZ.aXYSYCVY);
                    this.jAM6dcNA += j10;
                    return str;
                }
            }
            if (iFIz14cTt > 0 && iFIz14cTt <= hOK23P5()) {
                byte[] bArr2 = new byte[iFIz14cTt];
                sgXstV(bArr2, 0, iFIz14cTt);
                return new String(bArr2, RkdvoZ.aXYSYCVY);
            }
            if (iFIz14cTt == 0) {
                return "";
            }
            if (iFIz14cTt < 0) {
                throw IMpOqqn.negativeSize();
            }
            throw IMpOqqn.truncatedMessage();
        }

        public int ydGaB1bU() {
            if (d3penA() < 4) {
                return (myMyVU() & UByte.MAX_VALUE) | ((myMyVU() & UByte.MAX_VALUE) << 8) | ((myMyVU() & UByte.MAX_VALUE) << 16) | ((myMyVU() & UByte.MAX_VALUE) << 24);
            }
            long j10 = this.jAM6dcNA;
            this.jAM6dcNA = 4 + j10;
            return ((ZIAa4n.sMxPLer(j10 + 3) & UByte.MAX_VALUE) << 24) | (ZIAa4n.sMxPLer(j10) & UByte.MAX_VALUE) | ((ZIAa4n.sMxPLer(1 + j10) & UByte.MAX_VALUE) << 8) | ((ZIAa4n.sMxPLer(2 + j10) & UByte.MAX_VALUE) << 16);
        }

        public void yiLiUsMh(int i10) throws IMpOqqn {
            if (i10 < 0 || i10 > (((long) (this.q1ORKN - this.mTWLV)) - this.jAM6dcNA) + this.rtsRj) {
                if (i10 >= 0) {
                    throw IMpOqqn.truncatedMessage();
                }
                throw IMpOqqn.negativeSize();
            }
            while (i10 > 0) {
                if (d3penA() == 0) {
                    f4bPf();
                }
                int iMin = Math.min(i10, (int) d3penA());
                i10 -= iMin;
                this.jAM6dcNA += (long) iMin;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public int yxejkub(int i10) throws IMpOqqn {
            if (i10 < 0) {
                throw IMpOqqn.negativeSize();
            }
            int iIvfTYNl = i10 + ivfTYNl();
            int i11 = this.uYRSwDm;
            if (iIvfTYNl > i11) {
                throw IMpOqqn.truncatedMessage();
            }
            this.uYRSwDm = iIvfTYNl;
            rrOpSI();
            return i11;
        }

        @Override // androidx.datastore.preferences.protobuf.HicDZW
        public long z3luKc() {
            return sVizei();
        }

        public RFQ3AA8(Iterable iterable, int i10, boolean z10) {
            super();
            this.uYRSwDm = IntCompanionObject.MAX_VALUE;
            this.q1ORKN = i10;
            this.dUI84 = iterable;
            this.oZ7qYn = iterable.iterator();
            this.zPJpxWz = z10;
            this.mTWLV = 0;
            this.rJCQt16 = 0;
            if (i10 != 0) {
                jNLC3lHE();
                return;
            }
            this.rjljd6i = RkdvoZ.ivfTYNl;
            this.jAM6dcNA = 0L;
            this.rtsRj = 0L;
            this.n84TFkA9 = 0L;
            this.oyaOvpOs = 0L;
        }
    }

    public static HicDZW dUI84(InputStream inputStream) {
        return oZ7qYn(inputStream, 4096);
    }

    public static int eLbhX59K(int i10) {
        return (-(i10 & 1)) ^ (i10 >>> 1);
    }

    public static HicDZW oZ7qYn(InputStream inputStream, int i10) {
        if (i10 > 0) {
            return inputStream == null ? qLLw0g(RkdvoZ.zDWsfFRp) : new LNd998w(inputStream, i10);
        }
        throw new IllegalArgumentException("bufferSize must be > 0");
    }

    public static HicDZW q1ORKN(byte[] bArr, int i10, int i11) {
        return uTIfLNK0(bArr, i10, i11, false);
    }

    public static HicDZW qLLw0g(byte[] bArr) {
        return q1ORKN(bArr, 0, bArr.length);
    }

    public static HicDZW rjljd6i(Iterable iterable, boolean z10) {
        Iterator it2 = iterable.iterator();
        int i10 = 0;
        int iRemaining = 0;
        while (it2.hasNext()) {
            ByteBuffer byteBuffer = (ByteBuffer) it2.next();
            iRemaining += byteBuffer.remaining();
            if (byteBuffer.hasArray()) {
                i10 |= 1;
            } else {
                i10 = byteBuffer.isDirect() ? i10 | 2 : i10 | 4;
            }
        }
        return i10 == 2 ? new RFQ3AA8(iterable, iRemaining, z10) : dUI84(new PGzD6265(iterable));
    }

    public static HicDZW uTIfLNK0(byte[] bArr, int i10, int i11, boolean z10) {
        AAnYcst aAnYcst = new AAnYcst(bArr, i10, i11, z10);
        try {
            aAnYcst.yxejkub(i11);
            return aAnYcst;
        } catch (IMpOqqn e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public static long zDWsfFRp(long j10) {
        return (-(j10 & 1)) ^ (j10 >>> 1);
    }

    public static HicDZW zPJpxWz(ByteBuffer byteBuffer, boolean z10) {
        if (byteBuffer.hasArray()) {
            return uTIfLNK0(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining(), z10);
        }
        if (byteBuffer.isDirect() && N1vNRFSd.f4bPf()) {
            return new N1vNRFSd(byteBuffer, z10);
        }
        int iRemaining = byteBuffer.remaining();
        byte[] bArr = new byte[iRemaining];
        byteBuffer.duplicate().get(bArr);
        return uTIfLNK0(bArr, 0, iRemaining, true);
    }

    public void aXYSYCVY() throws IMpOqqn {
        if (this.eszJ2B0a >= this.aXYSYCVY) {
            throw IMpOqqn.recursionLimitExceeded();
        }
    }

    public abstract float bsO5Vo();

    public abstract long c1pvtY();

    public void ceTXybVl() throws IMpOqqn {
        boolean zEgsKh;
        do {
            int iGA0EO = gA0EO();
            if (iGA0EO == 0) {
                return;
            }
            aXYSYCVY();
            this.eszJ2B0a++;
            zEgsKh = egsKh(iGA0EO);
            this.eszJ2B0a--;
        } while (zEgsKh);
    }

    public abstract int eImdmIyv();

    public abstract int eTQUrp();

    public abstract boolean egsKh(int i10);

    public abstract void eszJ2B0a(int i10);

    public abstract int fk0tr();

    public abstract int gA0EO();

    public abstract int ivfTYNl();

    public abstract double jAM6dcNA();

    public abstract String jdF33N();

    public abstract long mK94T();

    public abstract boolean mTWLV();

    public abstract long n84TFkA9();

    public abstract long nyeBEo();

    public abstract boolean osx7Pl0E();

    public abstract int oyaOvpOs();

    public abstract GU39Hcg rJCQt16();

    public abstract int rtsRj();

    public abstract int sMxPLer();

    public abstract void uYRSwDm(int i10);

    public abstract String wtGiK9b();

    public abstract int yxejkub(int i10);

    public abstract long z3luKc();

    public HicDZW() {
        this.aXYSYCVY = osx7Pl0E;
        this.eLbhX59K = IntCompanionObject.MAX_VALUE;
        this.ivfTYNl = false;
    }
}
