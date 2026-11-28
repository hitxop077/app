package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class JQAVH {
    public int aXYSYCVY;
    public int eLbhX59K;
    public int eszJ2B0a;
    public boolean ivfTYNl;
    public Lx1jI zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends JQAVH {
        public final boolean dUI84;
        public int oZ7qYn;
        public final byte[] osx7Pl0E;
        public int q1ORKN;
        public int qLLw0g;
        public int rjljd6i;
        public boolean uTIfLNK0;
        public int uYRSwDm;
        public int zPJpxWz;

        public void aNB31q() throws PGzD6265 {
            int iWtGiK9b;
            do {
                iWtGiK9b = wtGiK9b();
                if (iWtGiK9b == 0) {
                    return;
                }
            } while (fk0tr(iWtGiK9b));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public long bsO5Vo() {
            return myMyVU();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public long c1pvtY() {
            return d3penA();
        }

        public int ceTXybVl() throws PGzD6265 {
            int i10 = this.zPJpxWz;
            if (this.oZ7qYn - i10 < 4) {
                throw PGzD6265.truncatedMessage();
            }
            byte[] bArr = this.osx7Pl0E;
            this.zPJpxWz = i10 + 4;
            return ((bArr[i10 + 3] & UByte.MAX_VALUE) << 24) | (bArr[i10] & UByte.MAX_VALUE) | ((bArr[i10 + 1] & UByte.MAX_VALUE) << 8) | ((bArr[i10 + 2] & UByte.MAX_VALUE) << 16);
        }

        public long d3penA() throws PGzD6265 {
            int i10 = this.zPJpxWz;
            if (this.oZ7qYn - i10 < 8) {
                throw PGzD6265.truncatedMessage();
            }
            byte[] bArr = this.osx7Pl0E;
            this.zPJpxWz = i10 + 8;
            return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public int eImdmIyv() {
            return JQAVH.aXYSYCVY(f4bPf());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public String eTQUrp() throws PGzD6265 {
            int iF4bPf = f4bPf();
            if (iF4bPf > 0) {
                int i10 = this.oZ7qYn;
                int i11 = this.zPJpxWz;
                if (iF4bPf <= i10 - i11) {
                    String str = new String(this.osx7Pl0E, i11, iF4bPf, IMpOqqn.eszJ2B0a);
                    this.zPJpxWz += iF4bPf;
                    return str;
                }
            }
            if (iF4bPf == 0) {
                return "";
            }
            if (iF4bPf < 0) {
                throw PGzD6265.negativeSize();
            }
            throw PGzD6265.truncatedMessage();
        }

        public byte[] egsKh(int i10) throws PGzD6265 {
            if (i10 > 0) {
                int i11 = this.oZ7qYn;
                int i12 = this.zPJpxWz;
                if (i10 <= i11 - i12) {
                    int i13 = i10 + i12;
                    this.zPJpxWz = i13;
                    return Arrays.copyOfRange(this.osx7Pl0E, i12, i13);
                }
            }
            if (i10 > 0) {
                throw PGzD6265.truncatedMessage();
            }
            if (i10 == 0) {
                return IMpOqqn.eLbhX59K;
            }
            throw PGzD6265.negativeSize();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public void eszJ2B0a(int i10) throws PGzD6265 {
            if (this.q1ORKN != i10) {
                throw PGzD6265.invalidEndTag();
            }
        }

        public int f4bPf() {
            int i10;
            int i11 = this.zPJpxWz;
            int i12 = this.oZ7qYn;
            if (i12 != i11) {
                byte[] bArr = this.osx7Pl0E;
                int i13 = i11 + 1;
                byte b10 = bArr[i11];
                if (b10 >= 0) {
                    this.zPJpxWz = i13;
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
                    this.zPJpxWz = i14;
                    return i10;
                }
            }
            return (int) sgXstV();
        }

        public void fIz14cTt(int i10) throws PGzD6265 {
            if (i10 >= 0) {
                int i11 = this.oZ7qYn;
                int i12 = this.zPJpxWz;
                if (i10 <= i11 - i12) {
                    this.zPJpxWz = i12 + i10;
                    return;
                }
            }
            if (i10 >= 0) {
                throw PGzD6265.truncatedMessage();
            }
            throw PGzD6265.negativeSize();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public boolean fk0tr(int i10) throws PGzD6265 {
            int iAXYSYCVY = ZIAa4n.aXYSYCVY(i10);
            if (iAXYSYCVY == 0) {
                sVizei();
                return true;
            }
            if (iAXYSYCVY == 1) {
                fIz14cTt(8);
                return true;
            }
            if (iAXYSYCVY == 2) {
                fIz14cTt(f4bPf());
                return true;
            }
            if (iAXYSYCVY == 3) {
                aNB31q();
                eszJ2B0a(ZIAa4n.eLbhX59K(ZIAa4n.eszJ2B0a(i10), 4));
                return true;
            }
            if (iAXYSYCVY == 4) {
                return false;
            }
            if (iAXYSYCVY != 5) {
                throw PGzD6265.invalidWireType();
            }
            fIz14cTt(4);
            return true;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public long gA0EO() {
            return myMyVU();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public boolean ivfTYNl() {
            return this.zPJpxWz == this.oZ7qYn;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public int jAM6dcNA() {
            return ceTXybVl();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public int jdF33N() {
            return f4bPf();
        }

        public final void m7KrVcu() throws PGzD6265 {
            for (int i10 = 0; i10 < 10; i10++) {
                byte[] bArr = this.osx7Pl0E;
                int i11 = this.zPJpxWz;
                this.zPJpxWz = i11 + 1;
                if (bArr[i11] >= 0) {
                    return;
                }
            }
            throw PGzD6265.malformedVarint();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public long mK94T() {
            return JQAVH.eLbhX59K(myMyVU());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public double mTWLV() {
            return Double.longBitsToDouble(d3penA());
        }

        public long myMyVU() {
            long j10;
            long j11;
            long j12;
            int i10 = this.zPJpxWz;
            int i11 = this.oZ7qYn;
            if (i11 != i10) {
                byte[] bArr = this.osx7Pl0E;
                int i12 = i10 + 1;
                byte b10 = bArr[i10];
                if (b10 >= 0) {
                    this.zPJpxWz = i12;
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
                    this.zPJpxWz = i13;
                    return j10;
                }
            }
            return sgXstV();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public int n84TFkA9() {
            return f4bPf();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public String nyeBEo() throws PGzD6265 {
            int iF4bPf = f4bPf();
            if (iF4bPf > 0) {
                int i10 = this.oZ7qYn;
                int i11 = this.zPJpxWz;
                if (iF4bPf <= i10 - i11) {
                    String strOZ7qYn = Wg91SLQ.oZ7qYn(this.osx7Pl0E, i11, iF4bPf);
                    this.zPJpxWz += iF4bPf;
                    return strOZ7qYn;
                }
            }
            if (iF4bPf == 0) {
                return "";
            }
            if (iF4bPf <= 0) {
                throw PGzD6265.negativeSize();
            }
            throw PGzD6265.truncatedMessage();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public float oyaOvpOs() {
            return Float.intBitsToFloat(ceTXybVl());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public void q1ORKN(int i10) {
            this.uYRSwDm = i10;
            ydGaB1bU();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public int rJCQt16() {
            return f4bPf();
        }

        public final void rrOpSI() throws PGzD6265 {
            for (int i10 = 0; i10 < 10; i10++) {
                if (z3luKc() >= 0) {
                    return;
                }
            }
            throw PGzD6265.malformedVarint();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public long rtsRj() {
            return d3penA();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public int sMxPLer() {
            return ceTXybVl();
        }

        public final void sVizei() throws PGzD6265 {
            if (this.oZ7qYn - this.zPJpxWz >= 10) {
                m7KrVcu();
            } else {
                rrOpSI();
            }
        }

        public long sgXstV() throws PGzD6265 {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                byte bZ3luKc = z3luKc();
                j10 |= ((long) (bZ3luKc & ByteCompanionObject.MAX_VALUE)) << i10;
                if ((bZ3luKc & ByteCompanionObject.MIN_VALUE) == 0) {
                    return j10;
                }
            }
            throw PGzD6265.malformedVarint();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public int uTIfLNK0(int i10) throws PGzD6265 {
            if (i10 < 0) {
                throw PGzD6265.negativeSize();
            }
            int iZDWsfFRp = i10 + zDWsfFRp();
            int i11 = this.uYRSwDm;
            if (iZDWsfFRp > i11) {
                throw PGzD6265.truncatedMessage();
            }
            this.uYRSwDm = iZDWsfFRp;
            ydGaB1bU();
            return i11;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public boolean uYRSwDm() {
            return myMyVU() != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public int wtGiK9b() throws PGzD6265 {
            if (ivfTYNl()) {
                this.q1ORKN = 0;
                return 0;
            }
            int iF4bPf = f4bPf();
            this.q1ORKN = iF4bPf;
            if (ZIAa4n.eszJ2B0a(iF4bPf) != 0) {
                return this.q1ORKN;
            }
            throw PGzD6265.invalidTag();
        }

        public final void ydGaB1bU() {
            int i10 = this.oZ7qYn + this.rjljd6i;
            this.oZ7qYn = i10;
            int i11 = i10 - this.qLLw0g;
            int i12 = this.uYRSwDm;
            if (i11 <= i12) {
                this.rjljd6i = 0;
                return;
            }
            int i13 = i11 - i12;
            this.rjljd6i = i13;
            this.oZ7qYn = i10 - i13;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public HicDZW yxejkub() {
            int iF4bPf = f4bPf();
            if (iF4bPf > 0) {
                int i10 = this.oZ7qYn;
                int i11 = this.zPJpxWz;
                if (iF4bPf <= i10 - i11) {
                    HicDZW hicDZWWrap = (this.dUI84 && this.uTIfLNK0) ? HicDZW.wrap(this.osx7Pl0E, i11, iF4bPf) : HicDZW.copyFrom(this.osx7Pl0E, i11, iF4bPf);
                    this.zPJpxWz += iF4bPf;
                    return hicDZWWrap;
                }
            }
            return iF4bPf == 0 ? HicDZW.EMPTY : HicDZW.wrap(egsKh(iF4bPf));
        }

        public byte z3luKc() throws PGzD6265 {
            int i10 = this.zPJpxWz;
            if (i10 == this.oZ7qYn) {
                throw PGzD6265.truncatedMessage();
            }
            byte[] bArr = this.osx7Pl0E;
            this.zPJpxWz = i10 + 1;
            return bArr[i10];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public int zDWsfFRp() {
            return this.zPJpxWz - this.qLLw0g;
        }

        public AAnYcst(byte[] bArr, int i10, int i11, boolean z10) {
            super();
            this.uYRSwDm = IntCompanionObject.MAX_VALUE;
            this.osx7Pl0E = bArr;
            this.oZ7qYn = i11 + i10;
            this.zPJpxWz = i10;
            this.qLLw0g = i10;
            this.dUI84 = z10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends JQAVH {
        public final boolean dUI84;
        public final long oZ7qYn;
        public final ByteBuffer osx7Pl0E;
        public int q1ORKN;
        public long qLLw0g;
        public long rjljd6i;
        public int uTIfLNK0;
        public boolean uYRSwDm;
        public int yxejkub;
        public long zPJpxWz;

        private void aNB31q() {
            long j10 = this.rjljd6i + ((long) this.q1ORKN);
            this.rjljd6i = j10;
            int i10 = (int) (j10 - this.qLLw0g);
            int i11 = this.yxejkub;
            if (i10 <= i11) {
                this.q1ORKN = 0;
                return;
            }
            int i12 = i10 - i11;
            this.q1ORKN = i12;
            this.rjljd6i = j10 - ((long) i12);
        }

        public static boolean egsKh() {
            return AjKBk.egsKh();
        }

        private void hOK23P5() throws PGzD6265 {
            for (int i10 = 0; i10 < 10; i10++) {
                long j10 = this.zPJpxWz;
                this.zPJpxWz = 1 + j10;
                if (AjKBk.n84TFkA9(j10) >= 0) {
                    return;
                }
            }
            throw PGzD6265.malformedVarint();
        }

        private void rrOpSI() throws PGzD6265 {
            if (fIz14cTt() >= 10) {
                hOK23P5();
            } else {
                yiLiUsMh();
            }
        }

        private void yiLiUsMh() throws PGzD6265 {
            for (int i10 = 0; i10 < 10; i10++) {
                if (ceTXybVl() >= 0) {
                    return;
                }
            }
            throw PGzD6265.malformedVarint();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public long bsO5Vo() {
            return sgXstV();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public long c1pvtY() {
            return f4bPf();
        }

        public byte ceTXybVl() throws PGzD6265 {
            long j10 = this.zPJpxWz;
            if (j10 == this.rjljd6i) {
                throw PGzD6265.truncatedMessage();
            }
            this.zPJpxWz = 1 + j10;
            return AjKBk.n84TFkA9(j10);
        }

        public int d3penA() throws PGzD6265 {
            long j10 = this.zPJpxWz;
            if (this.rjljd6i - j10 < 4) {
                throw PGzD6265.truncatedMessage();
            }
            this.zPJpxWz = 4 + j10;
            return ((AjKBk.n84TFkA9(j10 + 3) & UByte.MAX_VALUE) << 24) | (AjKBk.n84TFkA9(j10) & UByte.MAX_VALUE) | ((AjKBk.n84TFkA9(1 + j10) & UByte.MAX_VALUE) << 8) | ((AjKBk.n84TFkA9(2 + j10) & UByte.MAX_VALUE) << 16);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public int eImdmIyv() {
            return JQAVH.aXYSYCVY(myMyVU());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public String eTQUrp() throws PGzD6265 {
            int iMyMyVU = myMyVU();
            if (iMyMyVU <= 0 || iMyMyVU > fIz14cTt()) {
                if (iMyMyVU == 0) {
                    return "";
                }
                if (iMyMyVU < 0) {
                    throw PGzD6265.negativeSize();
                }
                throw PGzD6265.truncatedMessage();
            }
            byte[] bArr = new byte[iMyMyVU];
            long j10 = iMyMyVU;
            AjKBk.uYRSwDm(this.zPJpxWz, bArr, 0L, j10);
            String str = new String(bArr, IMpOqqn.eszJ2B0a);
            this.zPJpxWz += j10;
            return str;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public void eszJ2B0a(int i10) throws PGzD6265 {
            if (this.uTIfLNK0 != i10) {
                throw PGzD6265.invalidEndTag();
            }
        }

        public long f4bPf() throws PGzD6265 {
            long j10 = this.zPJpxWz;
            if (this.rjljd6i - j10 < 8) {
                throw PGzD6265.truncatedMessage();
            }
            this.zPJpxWz = 8 + j10;
            return ((((long) AjKBk.n84TFkA9(j10 + 7)) & 255) << 56) | (((long) AjKBk.n84TFkA9(j10)) & 255) | ((((long) AjKBk.n84TFkA9(1 + j10)) & 255) << 8) | ((((long) AjKBk.n84TFkA9(2 + j10)) & 255) << 16) | ((((long) AjKBk.n84TFkA9(3 + j10)) & 255) << 24) | ((((long) AjKBk.n84TFkA9(4 + j10)) & 255) << 32) | ((((long) AjKBk.n84TFkA9(5 + j10)) & 255) << 40) | ((((long) AjKBk.n84TFkA9(6 + j10)) & 255) << 48);
        }

        public final int fIz14cTt() {
            return (int) (this.rjljd6i - this.zPJpxWz);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public boolean fk0tr(int i10) throws PGzD6265 {
            int iAXYSYCVY = ZIAa4n.aXYSYCVY(i10);
            if (iAXYSYCVY == 0) {
                rrOpSI();
                return true;
            }
            if (iAXYSYCVY == 1) {
                m7KrVcu(8);
                return true;
            }
            if (iAXYSYCVY == 2) {
                m7KrVcu(myMyVU());
                return true;
            }
            if (iAXYSYCVY == 3) {
                sVizei();
                eszJ2B0a(ZIAa4n.eLbhX59K(ZIAa4n.eszJ2B0a(i10), 4));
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

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public long gA0EO() {
            return sgXstV();
        }

        public final ByteBuffer gOqrBax(long j10, long j11) {
            int iPosition = this.osx7Pl0E.position();
            int iLimit = this.osx7Pl0E.limit();
            try {
                try {
                    this.osx7Pl0E.position(z3luKc(j10));
                    this.osx7Pl0E.limit(z3luKc(j11));
                    ByteBuffer byteBufferSlice = this.osx7Pl0E.slice();
                    this.osx7Pl0E.position(iPosition);
                    this.osx7Pl0E.limit(iLimit);
                    return byteBufferSlice;
                } catch (IllegalArgumentException unused) {
                    throw PGzD6265.truncatedMessage();
                }
            } catch (Throwable th2) {
                this.osx7Pl0E.position(iPosition);
                this.osx7Pl0E.limit(iLimit);
                throw th2;
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public boolean ivfTYNl() {
            return this.zPJpxWz == this.rjljd6i;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public int jAM6dcNA() {
            return d3penA();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public int jdF33N() {
            return myMyVU();
        }

        public void m7KrVcu(int i10) throws PGzD6265 {
            if (i10 >= 0 && i10 <= fIz14cTt()) {
                this.zPJpxWz += (long) i10;
            } else {
                if (i10 >= 0) {
                    throw PGzD6265.truncatedMessage();
                }
                throw PGzD6265.negativeSize();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public long mK94T() {
            return JQAVH.eLbhX59K(sgXstV());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public double mTWLV() {
            return Double.longBitsToDouble(f4bPf());
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x008c, code lost:
        
            if (com.google.crypto.tink.shaded.protobuf.AjKBk.n84TFkA9(r3) < 0) goto L34;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public int myMyVU() {
            /*
                r9 = this;
                long r0 = r9.zPJpxWz
                long r2 = r9.rjljd6i
                int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r2 != 0) goto La
                goto L8e
            La:
                r2 = 1
                long r2 = r2 + r0
                byte r4 = com.google.crypto.tink.shaded.protobuf.AjKBk.n84TFkA9(r0)
                if (r4 < 0) goto L16
                r9.zPJpxWz = r2
                return r4
            L16:
                long r5 = r9.rjljd6i
                long r5 = r5 - r2
                r7 = 9
                int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                if (r5 >= 0) goto L21
                goto L8e
            L21:
                r5 = 2
                long r5 = r5 + r0
                byte r2 = com.google.crypto.tink.shaded.protobuf.AjKBk.n84TFkA9(r2)
                int r2 = r2 << 7
                r2 = r2 ^ r4
                if (r2 >= 0) goto L31
                r0 = r2 ^ (-128(0xffffffffffffff80, float:NaN))
                goto L98
            L31:
                r3 = 3
                long r3 = r3 + r0
                byte r5 = com.google.crypto.tink.shaded.protobuf.AjKBk.n84TFkA9(r5)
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
                byte r3 = com.google.crypto.tink.shaded.protobuf.AjKBk.n84TFkA9(r3)
                int r3 = r3 << 21
                r2 = r2 ^ r3
                if (r2 >= 0) goto L52
                r0 = -2080896(0xffffffffffe03f80, float:NaN)
                r0 = r0 ^ r2
                goto L98
            L52:
                r3 = 5
                long r3 = r3 + r0
                byte r5 = com.google.crypto.tink.shaded.protobuf.AjKBk.n84TFkA9(r5)
                int r6 = r5 << 28
                r2 = r2 ^ r6
                r6 = 266354560(0xfe03f80, float:2.2112565E-29)
                r2 = r2 ^ r6
                if (r5 >= 0) goto L96
                r5 = 6
                long r5 = r5 + r0
                byte r3 = com.google.crypto.tink.shaded.protobuf.AjKBk.n84TFkA9(r3)
                if (r3 >= 0) goto L94
                r3 = 7
                long r3 = r3 + r0
                byte r5 = com.google.crypto.tink.shaded.protobuf.AjKBk.n84TFkA9(r5)
                if (r5 >= 0) goto L96
                r5 = 8
                long r5 = r5 + r0
                byte r3 = com.google.crypto.tink.shaded.protobuf.AjKBk.n84TFkA9(r3)
                if (r3 >= 0) goto L94
                long r3 = r0 + r7
                byte r5 = com.google.crypto.tink.shaded.protobuf.AjKBk.n84TFkA9(r5)
                if (r5 >= 0) goto L96
                r5 = 10
                long r5 = r5 + r0
                byte r0 = com.google.crypto.tink.shaded.protobuf.AjKBk.n84TFkA9(r3)
                if (r0 >= 0) goto L94
            L8e:
                long r0 = r9.ydGaB1bU()
                int r0 = (int) r0
                return r0
            L94:
                r0 = r2
                goto L98
            L96:
                r0 = r2
                goto L3f
            L98:
                r9.zPJpxWz = r5
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.JQAVH.LNd998w.myMyVU():int");
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public int n84TFkA9() {
            return myMyVU();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public String nyeBEo() throws PGzD6265 {
            int iMyMyVU = myMyVU();
            if (iMyMyVU > 0 && iMyMyVU <= fIz14cTt()) {
                String strDUI84 = Wg91SLQ.dUI84(this.osx7Pl0E, z3luKc(this.zPJpxWz), iMyMyVU);
                this.zPJpxWz += (long) iMyMyVU;
                return strDUI84;
            }
            if (iMyMyVU == 0) {
                return "";
            }
            if (iMyMyVU <= 0) {
                throw PGzD6265.negativeSize();
            }
            throw PGzD6265.truncatedMessage();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public float oyaOvpOs() {
            return Float.intBitsToFloat(d3penA());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public void q1ORKN(int i10) {
            this.yxejkub = i10;
            aNB31q();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public int rJCQt16() {
            return myMyVU();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public long rtsRj() {
            return f4bPf();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public int sMxPLer() {
            return d3penA();
        }

        public void sVizei() throws PGzD6265 {
            int iWtGiK9b;
            do {
                iWtGiK9b = wtGiK9b();
                if (iWtGiK9b == 0) {
                    return;
                }
            } while (fk0tr(iWtGiK9b));
        }

        public long sgXstV() {
            long j10;
            long j11;
            long j12;
            int i10;
            long j13 = this.zPJpxWz;
            if (this.rjljd6i != j13) {
                long j14 = 1 + j13;
                byte bN84TFkA9 = AjKBk.n84TFkA9(j13);
                if (bN84TFkA9 >= 0) {
                    this.zPJpxWz = j14;
                    return bN84TFkA9;
                }
                if (this.rjljd6i - j14 >= 9) {
                    long j15 = 2 + j13;
                    int iN84TFkA9 = (AjKBk.n84TFkA9(j14) << 7) ^ bN84TFkA9;
                    if (iN84TFkA9 >= 0) {
                        long j16 = 3 + j13;
                        int iN84TFkA10 = iN84TFkA9 ^ (AjKBk.n84TFkA9(j15) << 14);
                        if (iN84TFkA10 >= 0) {
                            j10 = iN84TFkA10 ^ 16256;
                            j15 = j16;
                        } else {
                            j15 = 4 + j13;
                            int iN84TFkA11 = iN84TFkA10 ^ (AjKBk.n84TFkA9(j16) << 21);
                            if (iN84TFkA11 < 0) {
                                i10 = (-2080896) ^ iN84TFkA11;
                            } else {
                                long j17 = 5 + j13;
                                long jN84TFkA9 = ((long) iN84TFkA11) ^ (((long) AjKBk.n84TFkA9(j15)) << 28);
                                if (jN84TFkA9 >= 0) {
                                    j12 = 266354560;
                                } else {
                                    long j18 = 6 + j13;
                                    long jN84TFkA10 = jN84TFkA9 ^ (((long) AjKBk.n84TFkA9(j17)) << 35);
                                    if (jN84TFkA10 < 0) {
                                        j11 = -34093383808L;
                                    } else {
                                        j17 = 7 + j13;
                                        jN84TFkA9 = jN84TFkA10 ^ (((long) AjKBk.n84TFkA9(j18)) << 42);
                                        if (jN84TFkA9 >= 0) {
                                            j12 = 4363953127296L;
                                        } else {
                                            j18 = 8 + j13;
                                            jN84TFkA10 = jN84TFkA9 ^ (((long) AjKBk.n84TFkA9(j17)) << 49);
                                            if (jN84TFkA10 < 0) {
                                                j11 = -558586000294016L;
                                            } else {
                                                long j19 = j13 + 9;
                                                long jN84TFkA11 = (jN84TFkA10 ^ (((long) AjKBk.n84TFkA9(j18)) << 56)) ^ 71499008037633920L;
                                                if (jN84TFkA11 < 0) {
                                                    long j20 = j13 + 10;
                                                    if (AjKBk.n84TFkA9(j19) >= 0) {
                                                        j15 = j20;
                                                        j10 = jN84TFkA11;
                                                    }
                                                } else {
                                                    j10 = jN84TFkA11;
                                                    j15 = j19;
                                                }
                                            }
                                        }
                                    }
                                    j10 = j11 ^ jN84TFkA10;
                                    j15 = j18;
                                }
                                j10 = j12 ^ jN84TFkA9;
                                j15 = j17;
                            }
                        }
                        this.zPJpxWz = j15;
                        return j10;
                    }
                    i10 = iN84TFkA9 ^ (-128);
                    j10 = i10;
                    this.zPJpxWz = j15;
                    return j10;
                }
            }
            return ydGaB1bU();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public int uTIfLNK0(int i10) throws PGzD6265 {
            if (i10 < 0) {
                throw PGzD6265.negativeSize();
            }
            int iZDWsfFRp = i10 + zDWsfFRp();
            int i11 = this.yxejkub;
            if (iZDWsfFRp > i11) {
                throw PGzD6265.truncatedMessage();
            }
            this.yxejkub = iZDWsfFRp;
            aNB31q();
            return i11;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public boolean uYRSwDm() {
            return sgXstV() != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public int wtGiK9b() throws PGzD6265 {
            if (ivfTYNl()) {
                this.uTIfLNK0 = 0;
                return 0;
            }
            int iMyMyVU = myMyVU();
            this.uTIfLNK0 = iMyMyVU;
            if (ZIAa4n.eszJ2B0a(iMyMyVU) != 0) {
                return this.uTIfLNK0;
            }
            throw PGzD6265.invalidTag();
        }

        public long ydGaB1bU() throws PGzD6265 {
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

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public HicDZW yxejkub() throws PGzD6265 {
            int iMyMyVU = myMyVU();
            if (iMyMyVU <= 0 || iMyMyVU > fIz14cTt()) {
                if (iMyMyVU == 0) {
                    return HicDZW.EMPTY;
                }
                if (iMyMyVU < 0) {
                    throw PGzD6265.negativeSize();
                }
                throw PGzD6265.truncatedMessage();
            }
            if (this.dUI84 && this.uYRSwDm) {
                long j10 = this.zPJpxWz;
                long j11 = iMyMyVU;
                ByteBuffer byteBufferGOqrBax = gOqrBax(j10, j10 + j11);
                this.zPJpxWz += j11;
                return HicDZW.wrap(byteBufferGOqrBax);
            }
            byte[] bArr = new byte[iMyMyVU];
            long j12 = iMyMyVU;
            AjKBk.uYRSwDm(this.zPJpxWz, bArr, 0L, j12);
            this.zPJpxWz += j12;
            return HicDZW.wrap(bArr);
        }

        public final int z3luKc(long j10) {
            return (int) (j10 - this.oZ7qYn);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public int zDWsfFRp() {
            return (int) (this.zPJpxWz - this.qLLw0g);
        }

        public LNd998w(ByteBuffer byteBuffer, boolean z10) {
            super();
            this.yxejkub = IntCompanionObject.MAX_VALUE;
            this.osx7Pl0E = byteBuffer;
            long jRjljd6i = AjKBk.rjljd6i(byteBuffer);
            this.oZ7qYn = jRjljd6i;
            this.rjljd6i = ((long) byteBuffer.limit()) + jRjljd6i;
            long jPosition = jRjljd6i + ((long) byteBuffer.position());
            this.zPJpxWz = jPosition;
            this.qLLw0g = jPosition;
            this.dUI84 = z10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends JQAVH {
        public final byte[] dUI84;
        public int oZ7qYn;
        public final InputStream osx7Pl0E;
        public int q1ORKN;
        public int qLLw0g;
        public int rjljd6i;
        public int uTIfLNK0;
        public int zPJpxWz;

        private void bzHsCEa() throws PGzD6265 {
            for (int i10 = 0; i10 < 10; i10++) {
                byte[] bArr = this.dUI84;
                int i11 = this.zPJpxWz;
                this.zPJpxWz = i11 + 1;
                if (bArr[i11] >= 0) {
                    return;
                }
            }
            throw PGzD6265.malformedVarint();
        }

        private void gOqrBax() throws PGzD6265 {
            if (this.oZ7qYn - this.zPJpxWz >= 10) {
                bzHsCEa();
            } else {
                jNLC3lHE();
            }
        }

        private void jNLC3lHE() throws PGzD6265 {
            for (int i10 = 0; i10 < 10; i10++) {
                if (egsKh() >= 0) {
                    return;
                }
            }
            throw PGzD6265.malformedVarint();
        }

        private void sVizei() {
            int i10 = this.oZ7qYn + this.rjljd6i;
            this.oZ7qYn = i10;
            int i11 = this.q1ORKN + i10;
            int i12 = this.uTIfLNK0;
            if (i11 <= i12) {
                this.rjljd6i = 0;
                return;
            }
            int i13 = i11 - i12;
            this.rjljd6i = i13;
            this.oZ7qYn = i10 - i13;
        }

        public long aNB31q() {
            long j10;
            long j11;
            long j12;
            int i10 = this.zPJpxWz;
            int i11 = this.oZ7qYn;
            if (i11 != i10) {
                byte[] bArr = this.dUI84;
                int i12 = i10 + 1;
                byte b10 = bArr[i10];
                if (b10 >= 0) {
                    this.zPJpxWz = i12;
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
                    this.zPJpxWz = i13;
                    return j10;
                }
            }
            return fIz14cTt();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public long bsO5Vo() {
            return aNB31q();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public long c1pvtY() {
            return sgXstV();
        }

        public final byte[] ceTXybVl(int i10, boolean z10) throws IOException {
            byte[] bArrD3penA = d3penA(i10);
            if (bArrD3penA != null) {
                return z10 ? (byte[]) bArrD3penA.clone() : bArrD3penA;
            }
            int i11 = this.zPJpxWz;
            int i12 = this.oZ7qYn;
            int length = i12 - i11;
            this.q1ORKN += i12;
            this.zPJpxWz = 0;
            this.oZ7qYn = 0;
            List<byte[]> listF4bPf = f4bPf(i10 - length);
            byte[] bArr = new byte[i10];
            System.arraycopy(this.dUI84, i11, bArr, 0, length);
            for (byte[] bArr2 : listF4bPf) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return bArr;
        }

        public final byte[] d3penA(int i10) throws IOException {
            if (i10 == 0) {
                return IMpOqqn.eLbhX59K;
            }
            if (i10 < 0) {
                throw PGzD6265.negativeSize();
            }
            int i11 = this.q1ORKN;
            int i12 = this.zPJpxWz;
            int i13 = i11 + i12 + i10;
            if (i13 - this.eLbhX59K > 0) {
                throw PGzD6265.sizeLimitExceeded();
            }
            int i14 = this.uTIfLNK0;
            if (i13 > i14) {
                hOK23P5((i14 - i11) - i12);
                throw PGzD6265.truncatedMessage();
            }
            int i15 = this.oZ7qYn - i12;
            int i16 = i10 - i15;
            if (i16 >= 4096 && i16 > this.osx7Pl0E.available()) {
                return null;
            }
            byte[] bArr = new byte[i10];
            System.arraycopy(this.dUI84, this.zPJpxWz, bArr, 0, i15);
            this.q1ORKN += this.oZ7qYn;
            this.zPJpxWz = 0;
            this.oZ7qYn = 0;
            while (i15 < i10) {
                int i17 = this.osx7Pl0E.read(bArr, i15, i10 - i15);
                if (i17 == -1) {
                    throw PGzD6265.truncatedMessage();
                }
                this.q1ORKN += i17;
                i15 += i17;
            }
            return bArr;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public int eImdmIyv() {
            return JQAVH.aXYSYCVY(ydGaB1bU());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public String eTQUrp() throws PGzD6265 {
            int iYdGaB1bU = ydGaB1bU();
            if (iYdGaB1bU > 0) {
                int i10 = this.oZ7qYn;
                int i11 = this.zPJpxWz;
                if (iYdGaB1bU <= i10 - i11) {
                    String str = new String(this.dUI84, i11, iYdGaB1bU, IMpOqqn.eszJ2B0a);
                    this.zPJpxWz += iYdGaB1bU;
                    return str;
                }
            }
            if (iYdGaB1bU == 0) {
                return "";
            }
            if (iYdGaB1bU > this.oZ7qYn) {
                return new String(ceTXybVl(iYdGaB1bU, false), IMpOqqn.eszJ2B0a);
            }
            m7KrVcu(iYdGaB1bU);
            String str2 = new String(this.dUI84, this.zPJpxWz, iYdGaB1bU, IMpOqqn.eszJ2B0a);
            this.zPJpxWz += iYdGaB1bU;
            return str2;
        }

        public byte egsKh() throws PGzD6265 {
            if (this.zPJpxWz == this.oZ7qYn) {
                m7KrVcu(1);
            }
            byte[] bArr = this.dUI84;
            int i10 = this.zPJpxWz;
            this.zPJpxWz = i10 + 1;
            return bArr[i10];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public void eszJ2B0a(int i10) throws PGzD6265 {
            if (this.qLLw0g != i10) {
                throw PGzD6265.invalidEndTag();
            }
        }

        public final List f4bPf(int i10) throws IOException {
            ArrayList arrayList = new ArrayList();
            while (i10 > 0) {
                int iMin = Math.min(i10, 4096);
                byte[] bArr = new byte[iMin];
                int i11 = 0;
                while (i11 < iMin) {
                    int i12 = this.osx7Pl0E.read(bArr, i11, iMin - i11);
                    if (i12 == -1) {
                        throw PGzD6265.truncatedMessage();
                    }
                    this.q1ORKN += i12;
                    i11 += i12;
                }
                i10 -= iMin;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        public long fIz14cTt() throws PGzD6265 {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                byte bEgsKh = egsKh();
                j10 |= ((long) (bEgsKh & ByteCompanionObject.MAX_VALUE)) << i10;
                if ((bEgsKh & ByteCompanionObject.MIN_VALUE) == 0) {
                    return j10;
                }
            }
            throw PGzD6265.malformedVarint();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public boolean fk0tr(int i10) throws PGzD6265 {
            int iAXYSYCVY = ZIAa4n.aXYSYCVY(i10);
            if (iAXYSYCVY == 0) {
                gOqrBax();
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
                eszJ2B0a(ZIAa4n.eLbhX59K(ZIAa4n.eszJ2B0a(i10), 4));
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

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public long gA0EO() {
            return aNB31q();
        }

        public void hOK23P5(int i10) throws PGzD6265 {
            int i11 = this.oZ7qYn;
            int i12 = this.zPJpxWz;
            if (i10 > i11 - i12 || i10 < 0) {
                yiLiUsMh(i10);
            } else {
                this.zPJpxWz = i12 + i10;
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public boolean ivfTYNl() {
            return this.zPJpxWz == this.oZ7qYn && !kOOHmYh(1);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public int jAM6dcNA() {
            return myMyVU();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public int jdF33N() {
            return ydGaB1bU();
        }

        public final boolean kOOHmYh(int i10) throws IOException {
            int i11 = this.zPJpxWz;
            int i12 = i11 + i10;
            int i13 = this.oZ7qYn;
            if (i12 <= i13) {
                throw new IllegalStateException("refillBuffer() called when " + i10 + " bytes were already available in buffer");
            }
            int i14 = this.eLbhX59K;
            int i15 = this.q1ORKN;
            if (i10 > (i14 - i15) - i11 || i15 + i11 + i10 > this.uTIfLNK0) {
                return false;
            }
            if (i11 > 0) {
                if (i13 > i11) {
                    byte[] bArr = this.dUI84;
                    System.arraycopy(bArr, i11, bArr, 0, i13 - i11);
                }
                this.q1ORKN += i11;
                this.oZ7qYn -= i11;
                this.zPJpxWz = 0;
            }
            InputStream inputStream = this.osx7Pl0E;
            byte[] bArr2 = this.dUI84;
            int i16 = this.oZ7qYn;
            int i17 = inputStream.read(bArr2, i16, Math.min(bArr2.length - i16, (this.eLbhX59K - this.q1ORKN) - i16));
            if (i17 == 0 || i17 < -1 || i17 > this.dUI84.length) {
                throw new IllegalStateException(this.osx7Pl0E.getClass() + "#read(byte[]) returned invalid result: " + i17 + "\nThe InputStream implementation is buggy.");
            }
            if (i17 <= 0) {
                return false;
            }
            this.oZ7qYn += i17;
            sVizei();
            if (this.oZ7qYn >= i10) {
                return true;
            }
            return kOOHmYh(i10);
        }

        public final void m7KrVcu(int i10) throws PGzD6265 {
            if (kOOHmYh(i10)) {
                return;
            }
            if (i10 <= (this.eLbhX59K - this.q1ORKN) - this.zPJpxWz) {
                throw PGzD6265.truncatedMessage();
            }
            throw PGzD6265.sizeLimitExceeded();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public long mK94T() {
            return JQAVH.eLbhX59K(aNB31q());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public double mTWLV() {
            return Double.longBitsToDouble(sgXstV());
        }

        public int myMyVU() throws PGzD6265 {
            int i10 = this.zPJpxWz;
            if (this.oZ7qYn - i10 < 4) {
                m7KrVcu(4);
                i10 = this.zPJpxWz;
            }
            byte[] bArr = this.dUI84;
            this.zPJpxWz = i10 + 4;
            return ((bArr[i10 + 3] & UByte.MAX_VALUE) << 24) | (bArr[i10] & UByte.MAX_VALUE) | ((bArr[i10 + 1] & UByte.MAX_VALUE) << 8) | ((bArr[i10 + 2] & UByte.MAX_VALUE) << 16);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public int n84TFkA9() {
            return ydGaB1bU();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public String nyeBEo() throws IOException {
            byte[] bArrCeTXybVl;
            int iYdGaB1bU = ydGaB1bU();
            int i10 = this.zPJpxWz;
            int i11 = this.oZ7qYn;
            if (iYdGaB1bU <= i11 - i10 && iYdGaB1bU > 0) {
                bArrCeTXybVl = this.dUI84;
                this.zPJpxWz = i10 + iYdGaB1bU;
            } else {
                if (iYdGaB1bU == 0) {
                    return "";
                }
                i10 = 0;
                if (iYdGaB1bU <= i11) {
                    m7KrVcu(iYdGaB1bU);
                    bArrCeTXybVl = this.dUI84;
                    this.zPJpxWz = iYdGaB1bU;
                } else {
                    bArrCeTXybVl = ceTXybVl(iYdGaB1bU, false);
                }
            }
            return Wg91SLQ.oZ7qYn(bArrCeTXybVl, i10, iYdGaB1bU);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public float oyaOvpOs() {
            return Float.intBitsToFloat(myMyVU());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public void q1ORKN(int i10) {
            this.uTIfLNK0 = i10;
            sVizei();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public int rJCQt16() {
            return ydGaB1bU();
        }

        public void rrOpSI() throws PGzD6265 {
            int iWtGiK9b;
            do {
                iWtGiK9b = wtGiK9b();
                if (iWtGiK9b == 0) {
                    return;
                }
            } while (fk0tr(iWtGiK9b));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public long rtsRj() {
            return sgXstV();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public int sMxPLer() {
            return myMyVU();
        }

        public long sgXstV() throws PGzD6265 {
            int i10 = this.zPJpxWz;
            if (this.oZ7qYn - i10 < 8) {
                m7KrVcu(8);
                i10 = this.zPJpxWz;
            }
            byte[] bArr = this.dUI84;
            this.zPJpxWz = i10 + 8;
            return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public int uTIfLNK0(int i10) throws PGzD6265 {
            if (i10 < 0) {
                throw PGzD6265.negativeSize();
            }
            int i11 = i10 + this.q1ORKN + this.zPJpxWz;
            int i12 = this.uTIfLNK0;
            if (i11 > i12) {
                throw PGzD6265.truncatedMessage();
            }
            this.uTIfLNK0 = i11;
            sVizei();
            return i12;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public boolean uYRSwDm() {
            return aNB31q() != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public int wtGiK9b() throws PGzD6265 {
            if (ivfTYNl()) {
                this.qLLw0g = 0;
                return 0;
            }
            int iYdGaB1bU = ydGaB1bU();
            this.qLLw0g = iYdGaB1bU;
            if (ZIAa4n.eszJ2B0a(iYdGaB1bU) != 0) {
                return this.qLLw0g;
            }
            throw PGzD6265.invalidTag();
        }

        public int ydGaB1bU() {
            int i10;
            int i11 = this.zPJpxWz;
            int i12 = this.oZ7qYn;
            if (i12 != i11) {
                byte[] bArr = this.dUI84;
                int i13 = i11 + 1;
                byte b10 = bArr[i11];
                if (b10 >= 0) {
                    this.zPJpxWz = i13;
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
                    this.zPJpxWz = i14;
                    return i10;
                }
            }
            return (int) fIz14cTt();
        }

        public final void yiLiUsMh(int i10) throws PGzD6265 {
            if (i10 < 0) {
                throw PGzD6265.negativeSize();
            }
            int i11 = this.q1ORKN;
            int i12 = this.zPJpxWz;
            int i13 = i11 + i12 + i10;
            int i14 = this.uTIfLNK0;
            if (i13 > i14) {
                hOK23P5((i14 - i11) - i12);
                throw PGzD6265.truncatedMessage();
            }
            this.q1ORKN = i11 + i12;
            int i15 = this.oZ7qYn - i12;
            this.oZ7qYn = 0;
            this.zPJpxWz = 0;
            while (i15 < i10) {
                try {
                    long j10 = i10 - i15;
                    long jSkip = this.osx7Pl0E.skip(j10);
                    if (jSkip < 0 || jSkip > j10) {
                        throw new IllegalStateException(this.osx7Pl0E.getClass() + "#skip returned invalid result: " + jSkip + "\nThe InputStream implementation is buggy.");
                    }
                    if (jSkip == 0) {
                        break;
                    } else {
                        i15 += (int) jSkip;
                    }
                } catch (Throwable th2) {
                    this.q1ORKN += i15;
                    sVizei();
                    throw th2;
                }
            }
            this.q1ORKN += i15;
            sVizei();
            if (i15 >= i10) {
                return;
            }
            int i16 = this.oZ7qYn;
            int i17 = i16 - this.zPJpxWz;
            this.zPJpxWz = i16;
            m7KrVcu(1);
            while (true) {
                int i18 = i10 - i17;
                int i19 = this.oZ7qYn;
                if (i18 <= i19) {
                    this.zPJpxWz = i18;
                    return;
                } else {
                    i17 += i19;
                    this.zPJpxWz = i19;
                    m7KrVcu(1);
                }
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public HicDZW yxejkub() {
            int iYdGaB1bU = ydGaB1bU();
            int i10 = this.oZ7qYn;
            int i11 = this.zPJpxWz;
            if (iYdGaB1bU > i10 - i11 || iYdGaB1bU <= 0) {
                return iYdGaB1bU == 0 ? HicDZW.EMPTY : z3luKc(iYdGaB1bU);
            }
            HicDZW hicDZWCopyFrom = HicDZW.copyFrom(this.dUI84, i11, iYdGaB1bU);
            this.zPJpxWz += iYdGaB1bU;
            return hicDZWCopyFrom;
        }

        public final HicDZW z3luKc(int i10) throws IOException {
            byte[] bArrD3penA = d3penA(i10);
            if (bArrD3penA != null) {
                return HicDZW.copyFrom(bArrD3penA);
            }
            int i11 = this.zPJpxWz;
            int i12 = this.oZ7qYn;
            int length = i12 - i11;
            this.q1ORKN += i12;
            this.zPJpxWz = 0;
            this.oZ7qYn = 0;
            List<byte[]> listF4bPf = f4bPf(i10 - length);
            byte[] bArr = new byte[i10];
            System.arraycopy(this.dUI84, i11, bArr, 0, length);
            for (byte[] bArr2 : listF4bPf) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return HicDZW.wrap(bArr);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.JQAVH
        public int zDWsfFRp() {
            return this.q1ORKN + this.zPJpxWz;
        }

        public RFQ3AA8(InputStream inputStream, int i10) {
            super();
            this.uTIfLNK0 = IntCompanionObject.MAX_VALUE;
            IMpOqqn.aXYSYCVY(inputStream, "input");
            this.osx7Pl0E = inputStream;
            this.dUI84 = new byte[i10];
            this.oZ7qYn = 0;
            this.zPJpxWz = 0;
            this.q1ORKN = 0;
        }
    }

    public static int aXYSYCVY(int i10) {
        return (-(i10 & 1)) ^ (i10 >>> 1);
    }

    public static JQAVH dUI84(InputStream inputStream, int i10) {
        if (i10 > 0) {
            return inputStream == null ? rjljd6i(IMpOqqn.eLbhX59K) : new RFQ3AA8(inputStream, i10);
        }
        throw new IllegalArgumentException("bufferSize must be > 0");
    }

    public static long eLbhX59K(long j10) {
        return (-(j10 & 1)) ^ (j10 >>> 1);
    }

    public static JQAVH oZ7qYn(ByteBuffer byteBuffer, boolean z10) {
        if (byteBuffer.hasArray()) {
            return qLLw0g(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining(), z10);
        }
        if (byteBuffer.isDirect() && LNd998w.egsKh()) {
            return new LNd998w(byteBuffer, z10);
        }
        int iRemaining = byteBuffer.remaining();
        byte[] bArr = new byte[iRemaining];
        byteBuffer.duplicate().get(bArr);
        return qLLw0g(bArr, 0, iRemaining, true);
    }

    public static JQAVH osx7Pl0E(InputStream inputStream) {
        return dUI84(inputStream, 4096);
    }

    public static JQAVH qLLw0g(byte[] bArr, int i10, int i11, boolean z10) {
        AAnYcst aAnYcst = new AAnYcst(bArr, i10, i11, z10);
        try {
            aAnYcst.uTIfLNK0(i11);
            return aAnYcst;
        } catch (PGzD6265 e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public static JQAVH rjljd6i(byte[] bArr) {
        return zPJpxWz(bArr, 0, bArr.length);
    }

    public static JQAVH zPJpxWz(byte[] bArr, int i10, int i11) {
        return qLLw0g(bArr, i10, i11, false);
    }

    public abstract long bsO5Vo();

    public abstract long c1pvtY();

    public abstract int eImdmIyv();

    public abstract String eTQUrp();

    public abstract void eszJ2B0a(int i10);

    public abstract boolean fk0tr(int i10);

    public abstract long gA0EO();

    public abstract boolean ivfTYNl();

    public abstract int jAM6dcNA();

    public abstract int jdF33N();

    public abstract long mK94T();

    public abstract double mTWLV();

    public abstract int n84TFkA9();

    public abstract String nyeBEo();

    public abstract float oyaOvpOs();

    public abstract void q1ORKN(int i10);

    public abstract int rJCQt16();

    public abstract long rtsRj();

    public abstract int sMxPLer();

    public abstract int uTIfLNK0(int i10);

    public abstract boolean uYRSwDm();

    public abstract int wtGiK9b();

    public abstract HicDZW yxejkub();

    public abstract int zDWsfFRp();

    public JQAVH() {
        this.aXYSYCVY = 100;
        this.eLbhX59K = IntCompanionObject.MAX_VALUE;
        this.ivfTYNl = false;
    }
}
