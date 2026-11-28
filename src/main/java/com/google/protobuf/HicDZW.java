package com.google.protobuf;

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

        public long aNB31q() throws PGzD6265 {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                byte bCeTXybVl = ceTXybVl();
                j10 |= ((long) (bCeTXybVl & ByteCompanionObject.MAX_VALUE)) << i10;
                if ((bCeTXybVl & ByteCompanionObject.MIN_VALUE) == 0) {
                    return j10;
                }
            }
            throw PGzD6265.malformedVarint();
        }

        @Override // com.google.protobuf.HicDZW
        public int bsO5Vo() {
            return sgXstV();
        }

        public byte ceTXybVl() throws PGzD6265 {
            int i10 = this.qLLw0g;
            if (i10 == this.rjljd6i) {
                throw PGzD6265.truncatedMessage();
            }
            byte[] bArr = this.dUI84;
            this.qLLw0g = i10 + 1;
            return bArr[i10];
        }

        public byte[] d3penA(int i10) throws PGzD6265 {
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
                throw PGzD6265.truncatedMessage();
            }
            if (i10 == 0) {
                return RkdvoZ.zDWsfFRp;
            }
            throw PGzD6265.negativeSize();
        }

        @Override // com.google.protobuf.HicDZW
        public int eImdmIyv() {
            return f4bPf();
        }

        @Override // com.google.protobuf.HicDZW
        public int eTQUrp() {
            return HicDZW.aXYSYCVY(sgXstV());
        }

        @Override // com.google.protobuf.HicDZW
        public boolean egsKh(int i10) throws PGzD6265 {
            int iAXYSYCVY = MCUSO.aXYSYCVY(i10);
            if (iAXYSYCVY == 0) {
                rrOpSI();
                return true;
            }
            if (iAXYSYCVY == 1) {
                m7KrVcu(8);
                return true;
            }
            if (iAXYSYCVY == 2) {
                m7KrVcu(sgXstV());
                return true;
            }
            if (iAXYSYCVY == 3) {
                sVizei();
                eszJ2B0a(MCUSO.eLbhX59K(MCUSO.eszJ2B0a(i10), 4));
                return true;
            }
            if (iAXYSYCVY == 4) {
                return false;
            }
            if (iAXYSYCVY != 5) {
                throw PGzD6265.invalidWireType();
            }
            m7KrVcu(4);
            return true;
        }

        @Override // com.google.protobuf.HicDZW
        public void eszJ2B0a(int i10) throws PGzD6265 {
            if (this.uTIfLNK0 != i10) {
                throw PGzD6265.invalidEndTag();
            }
        }

        public int f4bPf() throws PGzD6265 {
            int i10 = this.qLLw0g;
            if (this.rjljd6i - i10 < 4) {
                throw PGzD6265.truncatedMessage();
            }
            byte[] bArr = this.dUI84;
            this.qLLw0g = i10 + 4;
            return ((bArr[i10 + 3] & UByte.MAX_VALUE) << 24) | (bArr[i10] & UByte.MAX_VALUE) | ((bArr[i10 + 1] & UByte.MAX_VALUE) << 8) | ((bArr[i10 + 2] & UByte.MAX_VALUE) << 16);
        }

        public final void fIz14cTt() {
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

        @Override // com.google.protobuf.HicDZW
        public int fk0tr() {
            return sgXstV();
        }

        @Override // com.google.protobuf.HicDZW
        public int gA0EO() throws PGzD6265 {
            if (ivfTYNl()) {
                this.uTIfLNK0 = 0;
                return 0;
            }
            int iSgXstV = sgXstV();
            this.uTIfLNK0 = iSgXstV;
            if (MCUSO.eszJ2B0a(iSgXstV) != 0) {
                return this.uTIfLNK0;
            }
            throw PGzD6265.invalidTag();
        }

        public final void hOK23P5() throws PGzD6265 {
            for (int i10 = 0; i10 < 10; i10++) {
                byte[] bArr = this.dUI84;
                int i11 = this.qLLw0g;
                this.qLLw0g = i11 + 1;
                if (bArr[i11] >= 0) {
                    return;
                }
            }
            throw PGzD6265.malformedVarint();
        }

        @Override // com.google.protobuf.HicDZW
        public boolean ivfTYNl() {
            return this.qLLw0g == this.rjljd6i;
        }

        @Override // com.google.protobuf.HicDZW
        public int jAM6dcNA() {
            return sgXstV();
        }

        @Override // com.google.protobuf.HicDZW
        public String jdF33N() throws PGzD6265 {
            int iSgXstV = sgXstV();
            if (iSgXstV > 0) {
                int i10 = this.rjljd6i;
                int i11 = this.qLLw0g;
                if (iSgXstV <= i10 - i11) {
                    String strOZ7qYn = OhhnIqrf.oZ7qYn(this.dUI84, i11, iSgXstV);
                    this.qLLw0g += iSgXstV;
                    return strOZ7qYn;
                }
            }
            if (iSgXstV == 0) {
                return "";
            }
            if (iSgXstV <= 0) {
                throw PGzD6265.negativeSize();
            }
            throw PGzD6265.truncatedMessage();
        }

        public void m7KrVcu(int i10) throws PGzD6265 {
            if (i10 >= 0) {
                int i11 = this.rjljd6i;
                int i12 = this.qLLw0g;
                if (i10 <= i11 - i12) {
                    this.qLLw0g = i12 + i10;
                    return;
                }
            }
            if (i10 >= 0) {
                throw PGzD6265.truncatedMessage();
            }
            throw PGzD6265.negativeSize();
        }

        @Override // com.google.protobuf.HicDZW
        public long mK94T() {
            return myMyVU();
        }

        @Override // com.google.protobuf.HicDZW
        public GU39Hcg mTWLV() {
            int iSgXstV = sgXstV();
            if (iSgXstV > 0) {
                int i10 = this.rjljd6i;
                int i11 = this.qLLw0g;
                if (iSgXstV <= i10 - i11) {
                    GU39Hcg gU39HcgWrap = (this.oZ7qYn && this.uYRSwDm) ? GU39Hcg.wrap(this.dUI84, i11, iSgXstV) : GU39Hcg.copyFrom(this.dUI84, i11, iSgXstV);
                    this.qLLw0g += iSgXstV;
                    return gU39HcgWrap;
                }
            }
            return iSgXstV == 0 ? GU39Hcg.EMPTY : GU39Hcg.wrap(d3penA(iSgXstV));
        }

        public long myMyVU() throws PGzD6265 {
            int i10 = this.qLLw0g;
            if (this.rjljd6i - i10 < 8) {
                throw PGzD6265.truncatedMessage();
            }
            byte[] bArr = this.dUI84;
            this.qLLw0g = i10 + 8;
            return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
        }

        @Override // com.google.protobuf.HicDZW
        public float n84TFkA9() {
            return Float.intBitsToFloat(f4bPf());
        }

        @Override // com.google.protobuf.HicDZW
        public long nyeBEo() {
            return HicDZW.eLbhX59K(ydGaB1bU());
        }

        @Override // com.google.protobuf.HicDZW
        public long oyaOvpOs() {
            return myMyVU();
        }

        @Override // com.google.protobuf.HicDZW
        public double rJCQt16() {
            return Double.longBitsToDouble(myMyVU());
        }

        public final void rrOpSI() throws PGzD6265 {
            if (this.rjljd6i - this.qLLw0g >= 10) {
                hOK23P5();
            } else {
                yiLiUsMh();
            }
        }

        @Override // com.google.protobuf.HicDZW
        public int rtsRj() {
            return f4bPf();
        }

        @Override // com.google.protobuf.HicDZW
        public long sMxPLer() {
            return ydGaB1bU();
        }

        public void sVizei() throws PGzD6265 {
            int iGA0EO;
            do {
                iGA0EO = gA0EO();
                if (iGA0EO == 0) {
                    return;
                }
            } while (egsKh(iGA0EO));
        }

        public int sgXstV() {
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
            return (int) aNB31q();
        }

        @Override // com.google.protobuf.HicDZW
        public void uTIfLNK0(int i10) {
            this.yxejkub = i10;
            fIz14cTt();
        }

        @Override // com.google.protobuf.HicDZW
        public int uYRSwDm(int i10) throws PGzD6265 {
            if (i10 < 0) {
                throw PGzD6265.negativeSize();
            }
            int iZDWsfFRp = i10 + zDWsfFRp();
            if (iZDWsfFRp < 0) {
                throw PGzD6265.parseFailure();
            }
            int i11 = this.yxejkub;
            if (iZDWsfFRp > i11) {
                throw PGzD6265.truncatedMessage();
            }
            this.yxejkub = iZDWsfFRp;
            fIz14cTt();
            return i11;
        }

        @Override // com.google.protobuf.HicDZW
        public String wtGiK9b() throws PGzD6265 {
            int iSgXstV = sgXstV();
            if (iSgXstV > 0) {
                int i10 = this.rjljd6i;
                int i11 = this.qLLw0g;
                if (iSgXstV <= i10 - i11) {
                    String str = new String(this.dUI84, i11, iSgXstV, RkdvoZ.aXYSYCVY);
                    this.qLLw0g += iSgXstV;
                    return str;
                }
            }
            if (iSgXstV == 0) {
                return "";
            }
            if (iSgXstV < 0) {
                throw PGzD6265.negativeSize();
            }
            throw PGzD6265.truncatedMessage();
        }

        public long ydGaB1bU() {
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
            return aNB31q();
        }

        public final void yiLiUsMh() throws PGzD6265 {
            for (int i10 = 0; i10 < 10; i10++) {
                if (ceTXybVl() >= 0) {
                    return;
                }
            }
            throw PGzD6265.malformedVarint();
        }

        @Override // com.google.protobuf.HicDZW
        public boolean yxejkub() {
            return ydGaB1bU() != 0;
        }

        @Override // com.google.protobuf.HicDZW
        public long z3luKc() {
            return ydGaB1bU();
        }

        @Override // com.google.protobuf.HicDZW
        public int zDWsfFRp() {
            return this.qLLw0g - this.q1ORKN;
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

        private void akPTh9t() throws PGzD6265 {
            if (this.rjljd6i - this.qLLw0g >= 10) {
                oqgjooY();
            } else {
                htsFy();
            }
        }

        public static long bzHsCEa(InputStream inputStream, long j10) throws PGzD6265 {
            try {
                return inputStream.skip(j10);
            } catch (PGzD6265 e10) {
                e10.setThrownFromInputStream();
                throw e10;
            }
        }

        public static int ceTXybVl(InputStream inputStream) throws PGzD6265 {
            try {
                return inputStream.available();
            } catch (PGzD6265 e10) {
                e10.setThrownFromInputStream();
                throw e10;
            }
        }

        public static int d3penA(InputStream inputStream, byte[] bArr, int i10, int i11) throws PGzD6265 {
            try {
                return inputStream.read(bArr, i10, i11);
            } catch (PGzD6265 e10) {
                e10.setThrownFromInputStream();
                throw e10;
            }
        }

        private void htsFy() throws PGzD6265 {
            for (int i10 = 0; i10 < 10; i10++) {
                if (myMyVU() >= 0) {
                    return;
                }
            }
            throw PGzD6265.malformedVarint();
        }

        private void oqgjooY() throws PGzD6265 {
            for (int i10 = 0; i10 < 10; i10++) {
                byte[] bArr = this.oZ7qYn;
                int i11 = this.qLLw0g;
                this.qLLw0g = i11 + 1;
                if (bArr[i11] >= 0) {
                    return;
                }
            }
            throw PGzD6265.malformedVarint();
        }

        private void yiLiUsMh() {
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

        public final List aNB31q(int i10) throws IOException {
            ArrayList arrayList = new ArrayList();
            while (i10 > 0) {
                int iMin = Math.min(i10, 4096);
                byte[] bArr = new byte[iMin];
                int i11 = 0;
                while (i11 < iMin) {
                    int i12 = this.dUI84.read(bArr, i11, iMin - i11);
                    if (i12 == -1) {
                        throw PGzD6265.truncatedMessage();
                    }
                    this.uTIfLNK0 += i12;
                    i11 += i12;
                }
                i10 -= iMin;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        @Override // com.google.protobuf.HicDZW
        public int bsO5Vo() {
            return m7KrVcu();
        }

        public final boolean dhljW(int i10) throws PGzD6265 {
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
            int iD3penA = d3penA(inputStream, bArr2, i16, Math.min(bArr2.length - i16, (this.eLbhX59K - this.uTIfLNK0) - i16));
            if (iD3penA == 0 || iD3penA < -1 || iD3penA > this.oZ7qYn.length) {
                throw new IllegalStateException(this.dUI84.getClass() + "#read(byte[]) returned invalid result: " + iD3penA + "\nThe InputStream implementation is buggy.");
            }
            if (iD3penA <= 0) {
                return false;
            }
            this.rjljd6i += iD3penA;
            yiLiUsMh();
            if (this.rjljd6i >= i10) {
                return true;
            }
            return dhljW(i10);
        }

        @Override // com.google.protobuf.HicDZW
        public int eImdmIyv() {
            return fIz14cTt();
        }

        @Override // com.google.protobuf.HicDZW
        public int eTQUrp() {
            return HicDZW.aXYSYCVY(m7KrVcu());
        }

        @Override // com.google.protobuf.HicDZW
        public boolean egsKh(int i10) throws PGzD6265 {
            int iAXYSYCVY = MCUSO.aXYSYCVY(i10);
            if (iAXYSYCVY == 0) {
                akPTh9t();
                return true;
            }
            if (iAXYSYCVY == 1) {
                kOOHmYh(8);
                return true;
            }
            if (iAXYSYCVY == 2) {
                kOOHmYh(m7KrVcu());
                return true;
            }
            if (iAXYSYCVY == 3) {
                jNLC3lHE();
                eszJ2B0a(MCUSO.eLbhX59K(MCUSO.eszJ2B0a(i10), 4));
                return true;
            }
            if (iAXYSYCVY == 4) {
                return false;
            }
            if (iAXYSYCVY != 5) {
                throw PGzD6265.invalidWireType();
            }
            kOOHmYh(4);
            return true;
        }

        @Override // com.google.protobuf.HicDZW
        public void eszJ2B0a(int i10) throws PGzD6265 {
            if (this.q1ORKN != i10) {
                throw PGzD6265.invalidEndTag();
            }
        }

        public final GU39Hcg f4bPf(int i10) throws IOException {
            byte[] bArrYdGaB1bU = ydGaB1bU(i10);
            if (bArrYdGaB1bU != null) {
                return GU39Hcg.copyFrom(bArrYdGaB1bU);
            }
            int i11 = this.qLLw0g;
            int i12 = this.rjljd6i;
            int length = i12 - i11;
            this.uTIfLNK0 += i12;
            this.qLLw0g = 0;
            this.rjljd6i = 0;
            List<byte[]> listANB31q = aNB31q(i10 - length);
            byte[] bArr = new byte[i10];
            System.arraycopy(this.oZ7qYn, i11, bArr, 0, length);
            for (byte[] bArr2 : listANB31q) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return GU39Hcg.wrap(bArr);
        }

        public int fIz14cTt() throws PGzD6265 {
            int i10 = this.qLLw0g;
            if (this.rjljd6i - i10 < 4) {
                gOqrBax(4);
                i10 = this.qLLw0g;
            }
            byte[] bArr = this.oZ7qYn;
            this.qLLw0g = i10 + 4;
            return ((bArr[i10 + 3] & UByte.MAX_VALUE) << 24) | (bArr[i10] & UByte.MAX_VALUE) | ((bArr[i10 + 1] & UByte.MAX_VALUE) << 8) | ((bArr[i10 + 2] & UByte.MAX_VALUE) << 16);
        }

        @Override // com.google.protobuf.HicDZW
        public int fk0tr() {
            return m7KrVcu();
        }

        @Override // com.google.protobuf.HicDZW
        public int gA0EO() throws PGzD6265 {
            if (ivfTYNl()) {
                this.q1ORKN = 0;
                return 0;
            }
            int iM7KrVcu = m7KrVcu();
            this.q1ORKN = iM7KrVcu;
            if (MCUSO.eszJ2B0a(iM7KrVcu) != 0) {
                return this.q1ORKN;
            }
            throw PGzD6265.invalidTag();
        }

        public final void gOqrBax(int i10) throws PGzD6265 {
            if (dhljW(i10)) {
                return;
            }
            if (i10 <= (this.eLbhX59K - this.uTIfLNK0) - this.qLLw0g) {
                throw PGzD6265.truncatedMessage();
            }
            throw PGzD6265.sizeLimitExceeded();
        }

        public long hOK23P5() throws PGzD6265 {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                byte bMyMyVU = myMyVU();
                j10 |= ((long) (bMyMyVU & ByteCompanionObject.MAX_VALUE)) << i10;
                if ((bMyMyVU & ByteCompanionObject.MIN_VALUE) == 0) {
                    return j10;
                }
            }
            throw PGzD6265.malformedVarint();
        }

        @Override // com.google.protobuf.HicDZW
        public boolean ivfTYNl() {
            return this.qLLw0g == this.rjljd6i && !dhljW(1);
        }

        @Override // com.google.protobuf.HicDZW
        public int jAM6dcNA() {
            return m7KrVcu();
        }

        public void jNLC3lHE() throws PGzD6265 {
            int iGA0EO;
            do {
                iGA0EO = gA0EO();
                if (iGA0EO == 0) {
                    return;
                }
            } while (egsKh(iGA0EO));
        }

        @Override // com.google.protobuf.HicDZW
        public String jdF33N() throws IOException {
            byte[] bArrSgXstV;
            int iM7KrVcu = m7KrVcu();
            int i10 = this.qLLw0g;
            int i11 = this.rjljd6i;
            if (iM7KrVcu <= i11 - i10 && iM7KrVcu > 0) {
                bArrSgXstV = this.oZ7qYn;
                this.qLLw0g = i10 + iM7KrVcu;
            } else {
                if (iM7KrVcu == 0) {
                    return "";
                }
                i10 = 0;
                if (iM7KrVcu <= i11) {
                    gOqrBax(iM7KrVcu);
                    bArrSgXstV = this.oZ7qYn;
                    this.qLLw0g = iM7KrVcu;
                } else {
                    bArrSgXstV = sgXstV(iM7KrVcu, false);
                }
            }
            return OhhnIqrf.oZ7qYn(bArrSgXstV, i10, iM7KrVcu);
        }

        public void kOOHmYh(int i10) throws PGzD6265 {
            int i11 = this.rjljd6i;
            int i12 = this.qLLw0g;
            if (i10 > i11 - i12 || i10 < 0) {
                wZvYQ(i10);
            } else {
                this.qLLw0g = i12 + i10;
            }
        }

        public int m7KrVcu() {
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
            return (int) hOK23P5();
        }

        @Override // com.google.protobuf.HicDZW
        public long mK94T() {
            return sVizei();
        }

        @Override // com.google.protobuf.HicDZW
        public GU39Hcg mTWLV() {
            int iM7KrVcu = m7KrVcu();
            int i10 = this.rjljd6i;
            int i11 = this.qLLw0g;
            if (iM7KrVcu > i10 - i11 || iM7KrVcu <= 0) {
                return iM7KrVcu == 0 ? GU39Hcg.EMPTY : f4bPf(iM7KrVcu);
            }
            GU39Hcg gU39HcgCopyFrom = GU39Hcg.copyFrom(this.oZ7qYn, i11, iM7KrVcu);
            this.qLLw0g += iM7KrVcu;
            return gU39HcgCopyFrom;
        }

        public byte myMyVU() throws PGzD6265 {
            if (this.qLLw0g == this.rjljd6i) {
                gOqrBax(1);
            }
            byte[] bArr = this.oZ7qYn;
            int i10 = this.qLLw0g;
            this.qLLw0g = i10 + 1;
            return bArr[i10];
        }

        @Override // com.google.protobuf.HicDZW
        public float n84TFkA9() {
            return Float.intBitsToFloat(fIz14cTt());
        }

        @Override // com.google.protobuf.HicDZW
        public long nyeBEo() {
            return HicDZW.eLbhX59K(rrOpSI());
        }

        @Override // com.google.protobuf.HicDZW
        public long oyaOvpOs() {
            return sVizei();
        }

        @Override // com.google.protobuf.HicDZW
        public double rJCQt16() {
            return Double.longBitsToDouble(sVizei());
        }

        public long rrOpSI() {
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
            return hOK23P5();
        }

        @Override // com.google.protobuf.HicDZW
        public int rtsRj() {
            return fIz14cTt();
        }

        @Override // com.google.protobuf.HicDZW
        public long sMxPLer() {
            return rrOpSI();
        }

        public long sVizei() throws PGzD6265 {
            int i10 = this.qLLw0g;
            if (this.rjljd6i - i10 < 8) {
                gOqrBax(8);
                i10 = this.qLLw0g;
            }
            byte[] bArr = this.oZ7qYn;
            this.qLLw0g = i10 + 8;
            return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
        }

        public final byte[] sgXstV(int i10, boolean z10) throws IOException {
            byte[] bArrYdGaB1bU = ydGaB1bU(i10);
            if (bArrYdGaB1bU != null) {
                return z10 ? (byte[]) bArrYdGaB1bU.clone() : bArrYdGaB1bU;
            }
            int i11 = this.qLLw0g;
            int i12 = this.rjljd6i;
            int length = i12 - i11;
            this.uTIfLNK0 += i12;
            this.qLLw0g = 0;
            this.rjljd6i = 0;
            List<byte[]> listANB31q = aNB31q(i10 - length);
            byte[] bArr = new byte[i10];
            System.arraycopy(this.oZ7qYn, i11, bArr, 0, length);
            for (byte[] bArr2 : listANB31q) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return bArr;
        }

        @Override // com.google.protobuf.HicDZW
        public void uTIfLNK0(int i10) {
            this.uYRSwDm = i10;
            yiLiUsMh();
        }

        @Override // com.google.protobuf.HicDZW
        public int uYRSwDm(int i10) throws PGzD6265 {
            if (i10 < 0) {
                throw PGzD6265.negativeSize();
            }
            int i11 = i10 + this.uTIfLNK0 + this.qLLw0g;
            int i12 = this.uYRSwDm;
            if (i11 > i12) {
                throw PGzD6265.truncatedMessage();
            }
            this.uYRSwDm = i11;
            yiLiUsMh();
            return i12;
        }

        public final void wZvYQ(int i10) throws PGzD6265 {
            if (i10 < 0) {
                throw PGzD6265.negativeSize();
            }
            int i11 = this.uTIfLNK0;
            int i12 = this.qLLw0g;
            int i13 = i11 + i12 + i10;
            int i14 = this.uYRSwDm;
            if (i13 > i14) {
                kOOHmYh((i14 - i11) - i12);
                throw PGzD6265.truncatedMessage();
            }
            this.uTIfLNK0 = i11 + i12;
            int i15 = this.rjljd6i - i12;
            this.rjljd6i = 0;
            this.qLLw0g = 0;
            while (i15 < i10) {
                try {
                    long j10 = i10 - i15;
                    long jBzHsCEa = bzHsCEa(this.dUI84, j10);
                    if (jBzHsCEa < 0 || jBzHsCEa > j10) {
                        throw new IllegalStateException(this.dUI84.getClass() + "#skip returned invalid result: " + jBzHsCEa + "\nThe InputStream implementation is buggy.");
                    }
                    if (jBzHsCEa == 0) {
                        break;
                    } else {
                        i15 += (int) jBzHsCEa;
                    }
                } catch (Throwable th2) {
                    this.uTIfLNK0 += i15;
                    yiLiUsMh();
                    throw th2;
                }
            }
            this.uTIfLNK0 += i15;
            yiLiUsMh();
            if (i15 >= i10) {
                return;
            }
            int i16 = this.rjljd6i;
            int i17 = i16 - this.qLLw0g;
            this.qLLw0g = i16;
            gOqrBax(1);
            while (true) {
                int i18 = i10 - i17;
                int i19 = this.rjljd6i;
                if (i18 <= i19) {
                    this.qLLw0g = i18;
                    return;
                } else {
                    i17 += i19;
                    this.qLLw0g = i19;
                    gOqrBax(1);
                }
            }
        }

        @Override // com.google.protobuf.HicDZW
        public String wtGiK9b() throws PGzD6265 {
            int iM7KrVcu = m7KrVcu();
            if (iM7KrVcu > 0) {
                int i10 = this.rjljd6i;
                int i11 = this.qLLw0g;
                if (iM7KrVcu <= i10 - i11) {
                    String str = new String(this.oZ7qYn, i11, iM7KrVcu, RkdvoZ.aXYSYCVY);
                    this.qLLw0g += iM7KrVcu;
                    return str;
                }
            }
            if (iM7KrVcu == 0) {
                return "";
            }
            if (iM7KrVcu > this.rjljd6i) {
                return new String(sgXstV(iM7KrVcu, false), RkdvoZ.aXYSYCVY);
            }
            gOqrBax(iM7KrVcu);
            String str2 = new String(this.oZ7qYn, this.qLLw0g, iM7KrVcu, RkdvoZ.aXYSYCVY);
            this.qLLw0g += iM7KrVcu;
            return str2;
        }

        public final byte[] ydGaB1bU(int i10) throws PGzD6265 {
            if (i10 == 0) {
                return RkdvoZ.zDWsfFRp;
            }
            if (i10 < 0) {
                throw PGzD6265.negativeSize();
            }
            int i11 = this.uTIfLNK0;
            int i12 = this.qLLw0g;
            int i13 = i11 + i12 + i10;
            if (i13 - this.eLbhX59K > 0) {
                throw PGzD6265.sizeLimitExceeded();
            }
            int i14 = this.uYRSwDm;
            if (i13 > i14) {
                kOOHmYh((i14 - i11) - i12);
                throw PGzD6265.truncatedMessage();
            }
            int i15 = this.rjljd6i - i12;
            int i16 = i10 - i15;
            if (i16 >= 4096 && i16 > ceTXybVl(this.dUI84)) {
                return null;
            }
            byte[] bArr = new byte[i10];
            System.arraycopy(this.oZ7qYn, this.qLLw0g, bArr, 0, i15);
            this.uTIfLNK0 += this.rjljd6i;
            this.qLLw0g = 0;
            this.rjljd6i = 0;
            while (i15 < i10) {
                int iD3penA = d3penA(this.dUI84, bArr, i15, i10 - i15);
                if (iD3penA == -1) {
                    throw PGzD6265.truncatedMessage();
                }
                this.uTIfLNK0 += iD3penA;
                i15 += iD3penA;
            }
            return bArr;
        }

        @Override // com.google.protobuf.HicDZW
        public boolean yxejkub() {
            return rrOpSI() != 0;
        }

        @Override // com.google.protobuf.HicDZW
        public long z3luKc() {
            return rrOpSI();
        }

        @Override // com.google.protobuf.HicDZW
        public int zDWsfFRp() {
            return this.uTIfLNK0 + this.qLLw0g;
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
    /* JADX INFO: loaded from: classes8.dex */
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

        private void bzHsCEa() throws PGzD6265 {
            for (int i10 = 0; i10 < 10; i10++) {
                if (f4bPf() >= 0) {
                    return;
                }
            }
            throw PGzD6265.malformedVarint();
        }

        public static boolean d3penA() {
            return Ctz0A.d3penA();
        }

        private void gOqrBax() throws PGzD6265 {
            for (int i10 = 0; i10 < 10; i10++) {
                long j10 = this.qLLw0g;
                this.qLLw0g = 1 + j10;
                if (Ctz0A.sMxPLer(j10) >= 0) {
                    return;
                }
            }
            throw PGzD6265.malformedVarint();
        }

        private int m7KrVcu() {
            return (int) (this.zPJpxWz - this.qLLw0g);
        }

        private void sVizei() {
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

        private void yiLiUsMh() throws PGzD6265 {
            if (m7KrVcu() >= 10) {
                gOqrBax();
            } else {
                bzHsCEa();
            }
        }

        public long aNB31q() {
            long j10;
            long j11;
            long j12;
            int i10;
            long j13 = this.qLLw0g;
            if (this.zPJpxWz != j13) {
                long j14 = 1 + j13;
                byte bSMxPLer = Ctz0A.sMxPLer(j13);
                if (bSMxPLer >= 0) {
                    this.qLLw0g = j14;
                    return bSMxPLer;
                }
                if (this.zPJpxWz - j14 >= 9) {
                    long j15 = 2 + j13;
                    int iSMxPLer = (Ctz0A.sMxPLer(j14) << 7) ^ bSMxPLer;
                    if (iSMxPLer >= 0) {
                        long j16 = 3 + j13;
                        int iSMxPLer2 = iSMxPLer ^ (Ctz0A.sMxPLer(j15) << 14);
                        if (iSMxPLer2 >= 0) {
                            j10 = iSMxPLer2 ^ 16256;
                            j15 = j16;
                        } else {
                            j15 = 4 + j13;
                            int iSMxPLer3 = iSMxPLer2 ^ (Ctz0A.sMxPLer(j16) << 21);
                            if (iSMxPLer3 < 0) {
                                i10 = (-2080896) ^ iSMxPLer3;
                            } else {
                                long j17 = 5 + j13;
                                long jSMxPLer = ((long) iSMxPLer3) ^ (((long) Ctz0A.sMxPLer(j15)) << 28);
                                if (jSMxPLer >= 0) {
                                    j12 = 266354560;
                                } else {
                                    long j18 = 6 + j13;
                                    long jSMxPLer2 = jSMxPLer ^ (((long) Ctz0A.sMxPLer(j17)) << 35);
                                    if (jSMxPLer2 < 0) {
                                        j11 = -34093383808L;
                                    } else {
                                        j17 = 7 + j13;
                                        jSMxPLer = jSMxPLer2 ^ (((long) Ctz0A.sMxPLer(j18)) << 42);
                                        if (jSMxPLer >= 0) {
                                            j12 = 4363953127296L;
                                        } else {
                                            j18 = 8 + j13;
                                            jSMxPLer2 = jSMxPLer ^ (((long) Ctz0A.sMxPLer(j17)) << 49);
                                            if (jSMxPLer2 < 0) {
                                                j11 = -558586000294016L;
                                            } else {
                                                long j19 = j13 + 9;
                                                long jSMxPLer3 = (jSMxPLer2 ^ (((long) Ctz0A.sMxPLer(j18)) << 56)) ^ 71499008037633920L;
                                                if (jSMxPLer3 < 0) {
                                                    long j20 = j13 + 10;
                                                    if (Ctz0A.sMxPLer(j19) >= 0) {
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
            return fIz14cTt();
        }

        @Override // com.google.protobuf.HicDZW
        public int bsO5Vo() {
            return ydGaB1bU();
        }

        public final int ceTXybVl(long j10) {
            return (int) (j10 - this.rjljd6i);
        }

        @Override // com.google.protobuf.HicDZW
        public int eImdmIyv() {
            return myMyVU();
        }

        @Override // com.google.protobuf.HicDZW
        public int eTQUrp() {
            return HicDZW.aXYSYCVY(ydGaB1bU());
        }

        @Override // com.google.protobuf.HicDZW
        public boolean egsKh(int i10) throws PGzD6265 {
            int iAXYSYCVY = MCUSO.aXYSYCVY(i10);
            if (iAXYSYCVY == 0) {
                yiLiUsMh();
                return true;
            }
            if (iAXYSYCVY == 1) {
                hOK23P5(8);
                return true;
            }
            if (iAXYSYCVY == 2) {
                hOK23P5(ydGaB1bU());
                return true;
            }
            if (iAXYSYCVY == 3) {
                rrOpSI();
                eszJ2B0a(MCUSO.eLbhX59K(MCUSO.eszJ2B0a(i10), 4));
                return true;
            }
            if (iAXYSYCVY == 4) {
                return false;
            }
            if (iAXYSYCVY != 5) {
                throw PGzD6265.invalidWireType();
            }
            hOK23P5(4);
            return true;
        }

        @Override // com.google.protobuf.HicDZW
        public void eszJ2B0a(int i10) throws PGzD6265 {
            if (this.uYRSwDm != i10) {
                throw PGzD6265.invalidEndTag();
            }
        }

        public byte f4bPf() throws PGzD6265 {
            long j10 = this.qLLw0g;
            if (j10 == this.zPJpxWz) {
                throw PGzD6265.truncatedMessage();
            }
            this.qLLw0g = 1 + j10;
            return Ctz0A.sMxPLer(j10);
        }

        public long fIz14cTt() throws PGzD6265 {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                byte bF4bPf = f4bPf();
                j10 |= ((long) (bF4bPf & ByteCompanionObject.MAX_VALUE)) << i10;
                if ((bF4bPf & ByteCompanionObject.MIN_VALUE) == 0) {
                    return j10;
                }
            }
            throw PGzD6265.malformedVarint();
        }

        @Override // com.google.protobuf.HicDZW
        public int fk0tr() {
            return ydGaB1bU();
        }

        @Override // com.google.protobuf.HicDZW
        public int gA0EO() throws PGzD6265 {
            if (ivfTYNl()) {
                this.uYRSwDm = 0;
                return 0;
            }
            int iYdGaB1bU = ydGaB1bU();
            this.uYRSwDm = iYdGaB1bU;
            if (MCUSO.eszJ2B0a(iYdGaB1bU) != 0) {
                return this.uYRSwDm;
            }
            throw PGzD6265.invalidTag();
        }

        public void hOK23P5(int i10) throws PGzD6265 {
            if (i10 >= 0 && i10 <= m7KrVcu()) {
                this.qLLw0g += (long) i10;
            } else {
                if (i10 >= 0) {
                    throw PGzD6265.truncatedMessage();
                }
                throw PGzD6265.negativeSize();
            }
        }

        @Override // com.google.protobuf.HicDZW
        public boolean ivfTYNl() {
            return this.qLLw0g == this.zPJpxWz;
        }

        @Override // com.google.protobuf.HicDZW
        public int jAM6dcNA() {
            return ydGaB1bU();
        }

        public final ByteBuffer jNLC3lHE(long j10, long j11) {
            int iPosition = this.dUI84.position();
            int iLimit = this.dUI84.limit();
            ByteBuffer byteBuffer = this.dUI84;
            try {
                try {
                    byteBuffer.position(ceTXybVl(j10));
                    byteBuffer.limit(ceTXybVl(j11));
                    ByteBuffer byteBufferSlice = this.dUI84.slice();
                    byteBuffer.position(iPosition);
                    byteBuffer.limit(iLimit);
                    return byteBufferSlice;
                } catch (IllegalArgumentException e10) {
                    PGzD6265 pGzD6265TruncatedMessage = PGzD6265.truncatedMessage();
                    pGzD6265TruncatedMessage.initCause(e10);
                    throw pGzD6265TruncatedMessage;
                }
            } catch (Throwable th2) {
                byteBuffer.position(iPosition);
                byteBuffer.limit(iLimit);
                throw th2;
            }
        }

        @Override // com.google.protobuf.HicDZW
        public String jdF33N() throws PGzD6265 {
            int iYdGaB1bU = ydGaB1bU();
            if (iYdGaB1bU > 0 && iYdGaB1bU <= m7KrVcu()) {
                String strDUI84 = OhhnIqrf.dUI84(this.dUI84, ceTXybVl(this.qLLw0g), iYdGaB1bU);
                this.qLLw0g += (long) iYdGaB1bU;
                return strDUI84;
            }
            if (iYdGaB1bU == 0) {
                return "";
            }
            if (iYdGaB1bU <= 0) {
                throw PGzD6265.negativeSize();
            }
            throw PGzD6265.truncatedMessage();
        }

        @Override // com.google.protobuf.HicDZW
        public long mK94T() {
            return sgXstV();
        }

        @Override // com.google.protobuf.HicDZW
        public GU39Hcg mTWLV() throws PGzD6265 {
            int iYdGaB1bU = ydGaB1bU();
            if (iYdGaB1bU <= 0 || iYdGaB1bU > m7KrVcu()) {
                if (iYdGaB1bU == 0) {
                    return GU39Hcg.EMPTY;
                }
                if (iYdGaB1bU < 0) {
                    throw PGzD6265.negativeSize();
                }
                throw PGzD6265.truncatedMessage();
            }
            if (this.oZ7qYn && this.yxejkub) {
                long j10 = this.qLLw0g;
                long j11 = iYdGaB1bU;
                ByteBuffer byteBufferJNLC3lHE = jNLC3lHE(j10, j10 + j11);
                this.qLLw0g += j11;
                return GU39Hcg.wrap(byteBufferJNLC3lHE);
            }
            byte[] bArr = new byte[iYdGaB1bU];
            long j12 = iYdGaB1bU;
            Ctz0A.mTWLV(this.qLLw0g, bArr, 0L, j12);
            this.qLLw0g += j12;
            return GU39Hcg.wrap(bArr);
        }

        public int myMyVU() throws PGzD6265 {
            long j10 = this.qLLw0g;
            if (this.zPJpxWz - j10 < 4) {
                throw PGzD6265.truncatedMessage();
            }
            this.qLLw0g = 4 + j10;
            return ((Ctz0A.sMxPLer(j10 + 3) & UByte.MAX_VALUE) << 24) | (Ctz0A.sMxPLer(j10) & UByte.MAX_VALUE) | ((Ctz0A.sMxPLer(1 + j10) & UByte.MAX_VALUE) << 8) | ((Ctz0A.sMxPLer(2 + j10) & UByte.MAX_VALUE) << 16);
        }

        @Override // com.google.protobuf.HicDZW
        public float n84TFkA9() {
            return Float.intBitsToFloat(myMyVU());
        }

        @Override // com.google.protobuf.HicDZW
        public long nyeBEo() {
            return HicDZW.eLbhX59K(aNB31q());
        }

        @Override // com.google.protobuf.HicDZW
        public long oyaOvpOs() {
            return sgXstV();
        }

        @Override // com.google.protobuf.HicDZW
        public double rJCQt16() {
            return Double.longBitsToDouble(sgXstV());
        }

        public void rrOpSI() throws PGzD6265 {
            int iGA0EO;
            do {
                iGA0EO = gA0EO();
                if (iGA0EO == 0) {
                    return;
                }
            } while (egsKh(iGA0EO));
        }

        @Override // com.google.protobuf.HicDZW
        public int rtsRj() {
            return myMyVU();
        }

        @Override // com.google.protobuf.HicDZW
        public long sMxPLer() {
            return aNB31q();
        }

        public long sgXstV() throws PGzD6265 {
            long j10 = this.qLLw0g;
            if (this.zPJpxWz - j10 < 8) {
                throw PGzD6265.truncatedMessage();
            }
            this.qLLw0g = 8 + j10;
            return ((((long) Ctz0A.sMxPLer(j10 + 7)) & 255) << 56) | (((long) Ctz0A.sMxPLer(j10)) & 255) | ((((long) Ctz0A.sMxPLer(1 + j10)) & 255) << 8) | ((((long) Ctz0A.sMxPLer(2 + j10)) & 255) << 16) | ((((long) Ctz0A.sMxPLer(3 + j10)) & 255) << 24) | ((((long) Ctz0A.sMxPLer(4 + j10)) & 255) << 32) | ((((long) Ctz0A.sMxPLer(5 + j10)) & 255) << 40) | ((((long) Ctz0A.sMxPLer(6 + j10)) & 255) << 48);
        }

        @Override // com.google.protobuf.HicDZW
        public void uTIfLNK0(int i10) {
            this.mTWLV = i10;
            sVizei();
        }

        @Override // com.google.protobuf.HicDZW
        public int uYRSwDm(int i10) throws PGzD6265 {
            if (i10 < 0) {
                throw PGzD6265.negativeSize();
            }
            int iZDWsfFRp = i10 + zDWsfFRp();
            int i11 = this.mTWLV;
            if (iZDWsfFRp > i11) {
                throw PGzD6265.truncatedMessage();
            }
            this.mTWLV = iZDWsfFRp;
            sVizei();
            return i11;
        }

        @Override // com.google.protobuf.HicDZW
        public String wtGiK9b() throws PGzD6265 {
            int iYdGaB1bU = ydGaB1bU();
            if (iYdGaB1bU <= 0 || iYdGaB1bU > m7KrVcu()) {
                if (iYdGaB1bU == 0) {
                    return "";
                }
                if (iYdGaB1bU < 0) {
                    throw PGzD6265.negativeSize();
                }
                throw PGzD6265.truncatedMessage();
            }
            byte[] bArr = new byte[iYdGaB1bU];
            long j10 = iYdGaB1bU;
            Ctz0A.mTWLV(this.qLLw0g, bArr, 0L, j10);
            String str = new String(bArr, RkdvoZ.aXYSYCVY);
            this.qLLw0g += j10;
            return str;
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x008c, code lost:
        
            if (com.google.protobuf.Ctz0A.sMxPLer(r3) < 0) goto L34;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public int ydGaB1bU() {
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
                byte r4 = com.google.protobuf.Ctz0A.sMxPLer(r0)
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
                byte r2 = com.google.protobuf.Ctz0A.sMxPLer(r2)
                int r2 = r2 << 7
                r2 = r2 ^ r4
                if (r2 >= 0) goto L31
                r0 = r2 ^ (-128(0xffffffffffffff80, float:NaN))
                goto L98
            L31:
                r3 = 3
                long r3 = r3 + r0
                byte r5 = com.google.protobuf.Ctz0A.sMxPLer(r5)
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
                byte r3 = com.google.protobuf.Ctz0A.sMxPLer(r3)
                int r3 = r3 << 21
                r2 = r2 ^ r3
                if (r2 >= 0) goto L52
                r0 = -2080896(0xffffffffffe03f80, float:NaN)
                r0 = r0 ^ r2
                goto L98
            L52:
                r3 = 5
                long r3 = r3 + r0
                byte r5 = com.google.protobuf.Ctz0A.sMxPLer(r5)
                int r6 = r5 << 28
                r2 = r2 ^ r6
                r6 = 266354560(0xfe03f80, float:2.2112565E-29)
                r2 = r2 ^ r6
                if (r5 >= 0) goto L96
                r5 = 6
                long r5 = r5 + r0
                byte r3 = com.google.protobuf.Ctz0A.sMxPLer(r3)
                if (r3 >= 0) goto L94
                r3 = 7
                long r3 = r3 + r0
                byte r5 = com.google.protobuf.Ctz0A.sMxPLer(r5)
                if (r5 >= 0) goto L96
                r5 = 8
                long r5 = r5 + r0
                byte r3 = com.google.protobuf.Ctz0A.sMxPLer(r3)
                if (r3 >= 0) goto L94
                long r3 = r0 + r7
                byte r5 = com.google.protobuf.Ctz0A.sMxPLer(r5)
                if (r5 >= 0) goto L96
                r5 = 10
                long r5 = r5 + r0
                byte r0 = com.google.protobuf.Ctz0A.sMxPLer(r3)
                if (r0 >= 0) goto L94
            L8e:
                long r0 = r9.fIz14cTt()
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
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.HicDZW.N1vNRFSd.ydGaB1bU():int");
        }

        @Override // com.google.protobuf.HicDZW
        public boolean yxejkub() {
            return aNB31q() != 0;
        }

        @Override // com.google.protobuf.HicDZW
        public long z3luKc() {
            return aNB31q();
        }

        @Override // com.google.protobuf.HicDZW
        public int zDWsfFRp() {
            return (int) (this.qLLw0g - this.q1ORKN);
        }

        public N1vNRFSd(ByteBuffer byteBuffer, boolean z10) {
            super();
            this.mTWLV = IntCompanionObject.MAX_VALUE;
            this.dUI84 = byteBuffer;
            long jQLLw0g = Ctz0A.qLLw0g(byteBuffer);
            this.rjljd6i = jQLLw0g;
            this.zPJpxWz = ((long) byteBuffer.limit()) + jQLLw0g;
            long jPosition = jQLLw0g + ((long) byteBuffer.position());
            this.qLLw0g = jPosition;
            this.q1ORKN = jPosition;
            this.oZ7qYn = z10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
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

        private void gOqrBax() throws PGzD6265 {
            for (int i10 = 0; i10 < 10; i10++) {
                if (f4bPf() >= 0) {
                    return;
                }
            }
            throw PGzD6265.malformedVarint();
        }

        private void m7KrVcu() {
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

        public int aNB31q() {
            int i10;
            long j10 = this.jAM6dcNA;
            if (this.n84TFkA9 != j10) {
                long j11 = j10 + 1;
                byte bSMxPLer = Ctz0A.sMxPLer(j10);
                if (bSMxPLer >= 0) {
                    this.jAM6dcNA++;
                    return bSMxPLer;
                }
                if (this.n84TFkA9 - this.jAM6dcNA >= 10) {
                    long j12 = 2 + j10;
                    int iSMxPLer = (Ctz0A.sMxPLer(j11) << 7) ^ bSMxPLer;
                    if (iSMxPLer < 0) {
                        i10 = iSMxPLer ^ (-128);
                    } else {
                        long j13 = 3 + j10;
                        int iSMxPLer2 = (Ctz0A.sMxPLer(j12) << 14) ^ iSMxPLer;
                        if (iSMxPLer2 >= 0) {
                            i10 = iSMxPLer2 ^ 16256;
                        } else {
                            long j14 = 4 + j10;
                            int iSMxPLer3 = iSMxPLer2 ^ (Ctz0A.sMxPLer(j13) << 21);
                            if (iSMxPLer3 < 0) {
                                i10 = (-2080896) ^ iSMxPLer3;
                            } else {
                                j13 = 5 + j10;
                                byte bSMxPLer2 = Ctz0A.sMxPLer(j14);
                                int i11 = (iSMxPLer3 ^ (bSMxPLer2 << 28)) ^ 266354560;
                                if (bSMxPLer2 < 0) {
                                    j14 = 6 + j10;
                                    if (Ctz0A.sMxPLer(j13) < 0) {
                                        j13 = 7 + j10;
                                        if (Ctz0A.sMxPLer(j14) < 0) {
                                            j14 = 8 + j10;
                                            if (Ctz0A.sMxPLer(j13) < 0) {
                                                j13 = 9 + j10;
                                                if (Ctz0A.sMxPLer(j14) < 0) {
                                                    long j15 = j10 + 10;
                                                    if (Ctz0A.sMxPLer(j13) >= 0) {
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
            return (int) sVizei();
        }

        @Override // com.google.protobuf.HicDZW
        public int bsO5Vo() {
            return aNB31q();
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
                    throw PGzD6265.truncatedMessage();
                }
            } catch (Throwable th2) {
                byteBuffer.position(iPosition);
                byteBuffer.limit(iLimit);
                throw th2;
            }
        }

        public final long ceTXybVl() {
            return this.n84TFkA9 - this.jAM6dcNA;
        }

        public final void d3penA() throws PGzD6265 {
            if (!this.oZ7qYn.hasNext()) {
                throw PGzD6265.truncatedMessage();
            }
            jNLC3lHE();
        }

        @Override // com.google.protobuf.HicDZW
        public int eImdmIyv() {
            return sgXstV();
        }

        @Override // com.google.protobuf.HicDZW
        public int eTQUrp() {
            return HicDZW.aXYSYCVY(aNB31q());
        }

        @Override // com.google.protobuf.HicDZW
        public boolean egsKh(int i10) throws PGzD6265 {
            int iAXYSYCVY = MCUSO.aXYSYCVY(i10);
            if (iAXYSYCVY == 0) {
                gOqrBax();
                return true;
            }
            if (iAXYSYCVY == 1) {
                yiLiUsMh(8);
                return true;
            }
            if (iAXYSYCVY == 2) {
                yiLiUsMh(aNB31q());
                return true;
            }
            if (iAXYSYCVY == 3) {
                hOK23P5();
                eszJ2B0a(MCUSO.eLbhX59K(MCUSO.eszJ2B0a(i10), 4));
                return true;
            }
            if (iAXYSYCVY == 4) {
                return false;
            }
            if (iAXYSYCVY != 5) {
                throw PGzD6265.invalidWireType();
            }
            yiLiUsMh(4);
            return true;
        }

        @Override // com.google.protobuf.HicDZW
        public void eszJ2B0a(int i10) throws PGzD6265 {
            if (this.yxejkub != i10) {
                throw PGzD6265.invalidEndTag();
            }
        }

        public byte f4bPf() throws PGzD6265 {
            if (ceTXybVl() == 0) {
                d3penA();
            }
            long j10 = this.jAM6dcNA;
            this.jAM6dcNA = 1 + j10;
            return Ctz0A.sMxPLer(j10);
        }

        public long fIz14cTt() {
            long j10;
            long j11;
            long j12;
            long j13 = this.jAM6dcNA;
            if (this.n84TFkA9 != j13) {
                long j14 = j13 + 1;
                byte bSMxPLer = Ctz0A.sMxPLer(j13);
                if (bSMxPLer >= 0) {
                    this.jAM6dcNA++;
                    return bSMxPLer;
                }
                if (this.n84TFkA9 - this.jAM6dcNA >= 10) {
                    long j15 = 2 + j13;
                    int iSMxPLer = (Ctz0A.sMxPLer(j14) << 7) ^ bSMxPLer;
                    if (iSMxPLer < 0) {
                        j10 = iSMxPLer ^ (-128);
                    } else {
                        long j16 = 3 + j13;
                        int iSMxPLer2 = (Ctz0A.sMxPLer(j15) << 14) ^ iSMxPLer;
                        if (iSMxPLer2 >= 0) {
                            j10 = iSMxPLer2 ^ 16256;
                            j15 = j16;
                        } else {
                            long j17 = 4 + j13;
                            int iSMxPLer3 = iSMxPLer2 ^ (Ctz0A.sMxPLer(j16) << 21);
                            if (iSMxPLer3 < 0) {
                                j10 = (-2080896) ^ iSMxPLer3;
                                j15 = j17;
                            } else {
                                long j18 = 5 + j13;
                                long jSMxPLer = (((long) Ctz0A.sMxPLer(j17)) << 28) ^ ((long) iSMxPLer3);
                                if (jSMxPLer >= 0) {
                                    j12 = 266354560;
                                } else {
                                    long j19 = 6 + j13;
                                    long jSMxPLer2 = jSMxPLer ^ (((long) Ctz0A.sMxPLer(j18)) << 35);
                                    if (jSMxPLer2 < 0) {
                                        j11 = -34093383808L;
                                    } else {
                                        j18 = 7 + j13;
                                        jSMxPLer = jSMxPLer2 ^ (((long) Ctz0A.sMxPLer(j19)) << 42);
                                        if (jSMxPLer >= 0) {
                                            j12 = 4363953127296L;
                                        } else {
                                            j19 = 8 + j13;
                                            jSMxPLer2 = jSMxPLer ^ (((long) Ctz0A.sMxPLer(j18)) << 49);
                                            if (jSMxPLer2 < 0) {
                                                j11 = -558586000294016L;
                                            } else {
                                                j18 = 9 + j13;
                                                long jSMxPLer3 = (jSMxPLer2 ^ (((long) Ctz0A.sMxPLer(j19)) << 56)) ^ 71499008037633920L;
                                                if (jSMxPLer3 < 0) {
                                                    long j20 = j13 + 10;
                                                    if (Ctz0A.sMxPLer(j18) >= 0) {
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
            return sVizei();
        }

        @Override // com.google.protobuf.HicDZW
        public int fk0tr() {
            return aNB31q();
        }

        @Override // com.google.protobuf.HicDZW
        public int gA0EO() throws PGzD6265 {
            if (ivfTYNl()) {
                this.yxejkub = 0;
                return 0;
            }
            int iANB31q = aNB31q();
            this.yxejkub = iANB31q;
            if (MCUSO.eszJ2B0a(iANB31q) != 0) {
                return this.yxejkub;
            }
            throw PGzD6265.invalidTag();
        }

        public void hOK23P5() throws PGzD6265 {
            int iGA0EO;
            do {
                iGA0EO = gA0EO();
                if (iGA0EO == 0) {
                    return;
                }
            } while (egsKh(iGA0EO));
        }

        @Override // com.google.protobuf.HicDZW
        public boolean ivfTYNl() {
            return (((long) this.mTWLV) + this.jAM6dcNA) - this.rtsRj == ((long) this.q1ORKN);
        }

        @Override // com.google.protobuf.HicDZW
        public int jAM6dcNA() {
            return aNB31q();
        }

        public final void jNLC3lHE() {
            ByteBuffer byteBuffer = (ByteBuffer) this.oZ7qYn.next();
            this.rjljd6i = byteBuffer;
            this.mTWLV += (int) (this.jAM6dcNA - this.rtsRj);
            long jPosition = byteBuffer.position();
            this.jAM6dcNA = jPosition;
            this.rtsRj = jPosition;
            this.n84TFkA9 = this.rjljd6i.limit();
            long jQLLw0g = Ctz0A.qLLw0g(this.rjljd6i);
            this.oyaOvpOs = jQLLw0g;
            this.jAM6dcNA += jQLLw0g;
            this.rtsRj += jQLLw0g;
            this.n84TFkA9 += jQLLw0g;
        }

        @Override // com.google.protobuf.HicDZW
        public String jdF33N() throws PGzD6265 {
            int iANB31q = aNB31q();
            if (iANB31q > 0) {
                long j10 = iANB31q;
                long j11 = this.n84TFkA9;
                long j12 = this.jAM6dcNA;
                if (j10 <= j11 - j12) {
                    String strDUI84 = OhhnIqrf.dUI84(this.rjljd6i, (int) (j12 - this.rtsRj), iANB31q);
                    this.jAM6dcNA += j10;
                    return strDUI84;
                }
            }
            if (iANB31q >= 0 && iANB31q <= rrOpSI()) {
                byte[] bArr = new byte[iANB31q];
                myMyVU(bArr, 0, iANB31q);
                return OhhnIqrf.oZ7qYn(bArr, 0, iANB31q);
            }
            if (iANB31q == 0) {
                return "";
            }
            if (iANB31q <= 0) {
                throw PGzD6265.negativeSize();
            }
            throw PGzD6265.truncatedMessage();
        }

        @Override // com.google.protobuf.HicDZW
        public long mK94T() {
            return ydGaB1bU();
        }

        @Override // com.google.protobuf.HicDZW
        public GU39Hcg mTWLV() throws PGzD6265 {
            int iANB31q = aNB31q();
            if (iANB31q > 0) {
                long j10 = iANB31q;
                long j11 = this.n84TFkA9;
                long j12 = this.jAM6dcNA;
                if (j10 <= j11 - j12) {
                    if (this.zPJpxWz && this.qLLw0g) {
                        int i10 = (int) (j12 - this.oyaOvpOs);
                        GU39Hcg gU39HcgWrap = GU39Hcg.wrap(bzHsCEa(i10, iANB31q + i10));
                        this.jAM6dcNA += j10;
                        return gU39HcgWrap;
                    }
                    byte[] bArr = new byte[iANB31q];
                    Ctz0A.mTWLV(j12, bArr, 0L, j10);
                    this.jAM6dcNA += j10;
                    return GU39Hcg.wrap(bArr);
                }
            }
            if (iANB31q <= 0 || iANB31q > rrOpSI()) {
                if (iANB31q == 0) {
                    return GU39Hcg.EMPTY;
                }
                if (iANB31q < 0) {
                    throw PGzD6265.negativeSize();
                }
                throw PGzD6265.truncatedMessage();
            }
            if (!this.zPJpxWz || !this.qLLw0g) {
                byte[] bArr2 = new byte[iANB31q];
                myMyVU(bArr2, 0, iANB31q);
                return GU39Hcg.wrap(bArr2);
            }
            ArrayList arrayList = new ArrayList();
            while (iANB31q > 0) {
                if (ceTXybVl() == 0) {
                    d3penA();
                }
                int iMin = Math.min(iANB31q, (int) ceTXybVl());
                int i11 = (int) (this.jAM6dcNA - this.oyaOvpOs);
                arrayList.add(GU39Hcg.wrap(bzHsCEa(i11, i11 + iMin)));
                iANB31q -= iMin;
                this.jAM6dcNA += (long) iMin;
            }
            return GU39Hcg.copyFrom(arrayList);
        }

        public final void myMyVU(byte[] bArr, int i10, int i11) throws PGzD6265 {
            if (i11 < 0 || i11 > rrOpSI()) {
                if (i11 > 0) {
                    throw PGzD6265.truncatedMessage();
                }
                if (i11 != 0) {
                    throw PGzD6265.negativeSize();
                }
                return;
            }
            int i12 = i11;
            while (i12 > 0) {
                if (ceTXybVl() == 0) {
                    d3penA();
                }
                int iMin = Math.min(i12, (int) ceTXybVl());
                long j10 = iMin;
                Ctz0A.mTWLV(this.jAM6dcNA, bArr, (i11 - i12) + i10, j10);
                i12 -= iMin;
                this.jAM6dcNA += j10;
            }
        }

        @Override // com.google.protobuf.HicDZW
        public float n84TFkA9() {
            return Float.intBitsToFloat(sgXstV());
        }

        @Override // com.google.protobuf.HicDZW
        public long nyeBEo() {
            return HicDZW.eLbhX59K(fIz14cTt());
        }

        @Override // com.google.protobuf.HicDZW
        public long oyaOvpOs() {
            return ydGaB1bU();
        }

        @Override // com.google.protobuf.HicDZW
        public double rJCQt16() {
            return Double.longBitsToDouble(ydGaB1bU());
        }

        public final int rrOpSI() {
            return (int) ((((long) (this.q1ORKN - this.mTWLV)) - this.jAM6dcNA) + this.rtsRj);
        }

        @Override // com.google.protobuf.HicDZW
        public int rtsRj() {
            return sgXstV();
        }

        @Override // com.google.protobuf.HicDZW
        public long sMxPLer() {
            return fIz14cTt();
        }

        public long sVizei() throws PGzD6265 {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                byte bF4bPf = f4bPf();
                j10 |= ((long) (bF4bPf & ByteCompanionObject.MAX_VALUE)) << i10;
                if ((bF4bPf & ByteCompanionObject.MIN_VALUE) == 0) {
                    return j10;
                }
            }
            throw PGzD6265.malformedVarint();
        }

        public int sgXstV() {
            if (ceTXybVl() < 4) {
                return (f4bPf() & UByte.MAX_VALUE) | ((f4bPf() & UByte.MAX_VALUE) << 8) | ((f4bPf() & UByte.MAX_VALUE) << 16) | ((f4bPf() & UByte.MAX_VALUE) << 24);
            }
            long j10 = this.jAM6dcNA;
            this.jAM6dcNA = 4 + j10;
            return ((Ctz0A.sMxPLer(j10 + 3) & UByte.MAX_VALUE) << 24) | (Ctz0A.sMxPLer(j10) & UByte.MAX_VALUE) | ((Ctz0A.sMxPLer(1 + j10) & UByte.MAX_VALUE) << 8) | ((Ctz0A.sMxPLer(2 + j10) & UByte.MAX_VALUE) << 16);
        }

        @Override // com.google.protobuf.HicDZW
        public void uTIfLNK0(int i10) {
            this.uYRSwDm = i10;
            m7KrVcu();
        }

        @Override // com.google.protobuf.HicDZW
        public int uYRSwDm(int i10) throws PGzD6265 {
            if (i10 < 0) {
                throw PGzD6265.negativeSize();
            }
            int iZDWsfFRp = i10 + zDWsfFRp();
            int i11 = this.uYRSwDm;
            if (iZDWsfFRp > i11) {
                throw PGzD6265.truncatedMessage();
            }
            this.uYRSwDm = iZDWsfFRp;
            m7KrVcu();
            return i11;
        }

        @Override // com.google.protobuf.HicDZW
        public String wtGiK9b() throws PGzD6265 {
            int iANB31q = aNB31q();
            if (iANB31q > 0) {
                long j10 = iANB31q;
                long j11 = this.n84TFkA9;
                long j12 = this.jAM6dcNA;
                if (j10 <= j11 - j12) {
                    byte[] bArr = new byte[iANB31q];
                    Ctz0A.mTWLV(j12, bArr, 0L, j10);
                    String str = new String(bArr, RkdvoZ.aXYSYCVY);
                    this.jAM6dcNA += j10;
                    return str;
                }
            }
            if (iANB31q > 0 && iANB31q <= rrOpSI()) {
                byte[] bArr2 = new byte[iANB31q];
                myMyVU(bArr2, 0, iANB31q);
                return new String(bArr2, RkdvoZ.aXYSYCVY);
            }
            if (iANB31q == 0) {
                return "";
            }
            if (iANB31q < 0) {
                throw PGzD6265.negativeSize();
            }
            throw PGzD6265.truncatedMessage();
        }

        public long ydGaB1bU() throws PGzD6265 {
            char c10;
            long jF4bPf;
            byte bF4bPf;
            if (ceTXybVl() >= 8) {
                long j10 = this.jAM6dcNA;
                this.jAM6dcNA = 8 + j10;
                c10 = '8';
                jF4bPf = (((long) Ctz0A.sMxPLer(j10)) & 255) | ((((long) Ctz0A.sMxPLer(1 + j10)) & 255) << 8) | ((((long) Ctz0A.sMxPLer(2 + j10)) & 255) << 16) | ((((long) Ctz0A.sMxPLer(3 + j10)) & 255) << 24) | ((((long) Ctz0A.sMxPLer(4 + j10)) & 255) << 32) | ((((long) Ctz0A.sMxPLer(5 + j10)) & 255) << 40) | ((((long) Ctz0A.sMxPLer(6 + j10)) & 255) << 48);
                bF4bPf = Ctz0A.sMxPLer(j10 + 7);
            } else {
                c10 = '8';
                jF4bPf = (((long) f4bPf()) & 255) | ((((long) f4bPf()) & 255) << 8) | ((((long) f4bPf()) & 255) << 16) | ((((long) f4bPf()) & 255) << 24) | ((((long) f4bPf()) & 255) << 32) | ((((long) f4bPf()) & 255) << 40) | ((((long) f4bPf()) & 255) << 48);
                bF4bPf = f4bPf();
            }
            return jF4bPf | ((((long) bF4bPf) & 255) << c10);
        }

        public void yiLiUsMh(int i10) throws PGzD6265 {
            if (i10 < 0 || i10 > (((long) (this.q1ORKN - this.mTWLV)) - this.jAM6dcNA) + this.rtsRj) {
                if (i10 >= 0) {
                    throw PGzD6265.truncatedMessage();
                }
                throw PGzD6265.negativeSize();
            }
            while (i10 > 0) {
                if (ceTXybVl() == 0) {
                    d3penA();
                }
                int iMin = Math.min(i10, (int) ceTXybVl());
                i10 -= iMin;
                this.jAM6dcNA += (long) iMin;
            }
        }

        @Override // com.google.protobuf.HicDZW
        public boolean yxejkub() {
            return fIz14cTt() != 0;
        }

        @Override // com.google.protobuf.HicDZW
        public long z3luKc() {
            return fIz14cTt();
        }

        @Override // com.google.protobuf.HicDZW
        public int zDWsfFRp() {
            return (int) ((((long) (this.mTWLV - this.rJCQt16)) + this.jAM6dcNA) - this.rtsRj);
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

    public static int aXYSYCVY(int i10) {
        return (-(i10 & 1)) ^ (i10 >>> 1);
    }

    public static int c1pvtY(int i10, InputStream inputStream) throws IOException {
        if ((i10 & 128) == 0) {
            return i10;
        }
        int i11 = i10 & 127;
        int i12 = 7;
        while (i12 < 32) {
            int i13 = inputStream.read();
            if (i13 == -1) {
                throw PGzD6265.truncatedMessage();
            }
            i11 |= (i13 & 127) << i12;
            if ((i13 & 128) == 0) {
                return i11;
            }
            i12 += 7;
        }
        while (i12 < 64) {
            int i14 = inputStream.read();
            if (i14 == -1) {
                throw PGzD6265.truncatedMessage();
            }
            if ((i14 & 128) == 0) {
                return i11;
            }
            i12 += 7;
        }
        throw PGzD6265.malformedVarint();
    }

    public static HicDZW dUI84(InputStream inputStream, int i10) {
        if (i10 > 0) {
            return inputStream == null ? zPJpxWz(RkdvoZ.zDWsfFRp) : new LNd998w(inputStream, i10);
        }
        throw new IllegalArgumentException("bufferSize must be > 0");
    }

    public static long eLbhX59K(long j10) {
        return (-(j10 & 1)) ^ (j10 >>> 1);
    }

    public static HicDZW oZ7qYn(Iterable iterable, boolean z10) {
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
        return i10 == 2 ? new RFQ3AA8(iterable, iRemaining, z10) : osx7Pl0E(new AliKj1I(iterable));
    }

    public static HicDZW osx7Pl0E(InputStream inputStream) {
        return dUI84(inputStream, 4096);
    }

    public static HicDZW q1ORKN(byte[] bArr, int i10, int i11, boolean z10) {
        AAnYcst aAnYcst = new AAnYcst(bArr, i10, i11, z10);
        try {
            aAnYcst.uYRSwDm(i11);
            return aAnYcst;
        } catch (PGzD6265 e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public static HicDZW qLLw0g(byte[] bArr, int i10, int i11) {
        return q1ORKN(bArr, i10, i11, false);
    }

    public static HicDZW rjljd6i(ByteBuffer byteBuffer, boolean z10) {
        if (byteBuffer.hasArray()) {
            return q1ORKN(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining(), z10);
        }
        if (byteBuffer.isDirect() && N1vNRFSd.d3penA()) {
            return new N1vNRFSd(byteBuffer, z10);
        }
        int iRemaining = byteBuffer.remaining();
        byte[] bArr = new byte[iRemaining];
        byteBuffer.duplicate().get(bArr);
        return q1ORKN(bArr, 0, iRemaining, true);
    }

    public static HicDZW zPJpxWz(byte[] bArr) {
        return qLLw0g(bArr, 0, bArr.length);
    }

    public abstract int bsO5Vo();

    public abstract int eImdmIyv();

    public abstract int eTQUrp();

    public abstract boolean egsKh(int i10);

    public abstract void eszJ2B0a(int i10);

    public abstract int fk0tr();

    public abstract int gA0EO();

    public abstract boolean ivfTYNl();

    public abstract int jAM6dcNA();

    public abstract String jdF33N();

    public abstract long mK94T();

    public abstract GU39Hcg mTWLV();

    public abstract float n84TFkA9();

    public abstract long nyeBEo();

    public abstract long oyaOvpOs();

    public abstract double rJCQt16();

    public abstract int rtsRj();

    public abstract long sMxPLer();

    public abstract void uTIfLNK0(int i10);

    public abstract int uYRSwDm(int i10);

    public abstract String wtGiK9b();

    public abstract boolean yxejkub();

    public abstract long z3luKc();

    public abstract int zDWsfFRp();

    public HicDZW() {
        this.aXYSYCVY = osx7Pl0E;
        this.eLbhX59K = IntCompanionObject.MAX_VALUE;
        this.ivfTYNl = false;
    }
}
