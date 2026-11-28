package p180fr;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes5.dex */
public class AAnYcst extends InputStream implements MY3jR {
    public int aunfN;
    public int c7YX1WU9;
    public char[] cOkM2;
    public int dNE3s;
    public int egwiL;
    public int fdmP9GD;
    public int gWHlGdCk;
    public int gmzPK;
    public boolean gzG2nSGx;
    public int hPPIn;
    public int iAc5tE;
    public int jac3rpKK;
    public int jjhZYMmG;
    public int[] kEFka3;
    public int[][] lw3QOa;
    public int lxTJQA;
    public int mmRtg;
    public InputStream nhkrxQ;
    public int njNibPNp;
    public int[][] qLTwSRg;
    public int rNBr2J6;
    public int tEbMphw;
    public int tsE7SX;
    public int unpHX;
    public int vo5p9AUA;
    public int vzUOf;
    public char xDFeab8G;
    public int xINpNt2d;
    public int[] xnFvJEz;
    public int[][] ytgMq;
    public boolean zYD7SXW6;
    public LNd998w vskcqLTQ = new LNd998w();
    public boolean[] pz7TsV = new boolean[256];
    public char[] i2VlO = new char[256];
    public char[] zigsCJW = new char[256];
    public char[] ca3iT = new char[18002];
    public char[] bBHqyf = new char[18002];
    public int[] sRtu3PUY = new int[256];

    public AAnYcst(InputStream inputStream) throws IOException {
        Class cls = Integer.TYPE;
        this.ytgMq = (int[][]) Array.newInstance((Class<?>) cls, 6, 258);
        this.lw3QOa = (int[][]) Array.newInstance((Class<?>) cls, 6, 258);
        this.qLTwSRg = (int[][]) Array.newInstance((Class<?>) cls, 6, 258);
        this.kEFka3 = new int[6];
        this.gzG2nSGx = false;
        this.aunfN = -1;
        this.lxTJQA = 1;
        this.mmRtg = 0;
        this.iAc5tE = 0;
        this.cOkM2 = null;
        this.xnFvJEz = null;
        q1ORKN(inputStream);
        bsO5Vo();
        n84TFkA9();
        gA0EO();
    }

    public static void eszJ2B0a() {
        uTIfLNK0();
    }

    public static void ivfTYNl() {
        uTIfLNK0();
    }

    public static void rJCQt16() {
        uTIfLNK0();
    }

    public static void uTIfLNK0() {
        System.out.getClass();
    }

    public static void yxejkub() {
        uTIfLNK0();
    }

    public final void bsO5Vo() throws IOException {
        char cRjljd6i = rjljd6i();
        char cRjljd6i2 = rjljd6i();
        if (cRjljd6i != 'B' && cRjljd6i2 != 'Z') {
            throw new IOException("Not a BZIP2 marked stream");
        }
        char cRjljd6i3 = rjljd6i();
        char cRjljd6i4 = rjljd6i();
        if (cRjljd6i3 != 'h' || cRjljd6i4 < '1' || cRjljd6i4 > '9') {
            osx7Pl0E();
            this.gzG2nSGx = true;
        } else {
            jdF33N(cRjljd6i4 - '0');
            this.egwiL = 0;
        }
    }

    public final int dUI84() {
        return zPJpxWz();
    }

    public final void eTQUrp() {
        char[][] cArr = (char[][]) Array.newInstance((Class<?>) Character.TYPE, 6, 258);
        boolean[] zArr = new boolean[16];
        for (int i10 = 0; i10 < 16; i10++) {
            if (qLLw0g(1) == 1) {
                zArr[i10] = true;
            } else {
                zArr[i10] = false;
            }
        }
        for (int i11 = 0; i11 < 256; i11++) {
            this.pz7TsV[i11] = false;
        }
        for (int i12 = 0; i12 < 16; i12++) {
            if (zArr[i12]) {
                for (int i13 = 0; i13 < 16; i13++) {
                    if (qLLw0g(1) == 1) {
                        this.pz7TsV[(i12 * 16) + i13] = true;
                    }
                }
            }
        }
        mK94T();
        int i14 = this.dNE3s + 2;
        int iQLLw0g = qLLw0g(3);
        int iQLLw0g2 = qLLw0g(15);
        for (int i15 = 0; i15 < iQLLw0g2; i15++) {
            int i16 = 0;
            while (qLLw0g(1) == 1) {
                i16++;
            }
            this.bBHqyf[i15] = (char) i16;
        }
        char[] cArr2 = new char[6];
        for (char c10 = 0; c10 < iQLLw0g; c10 = (char) (c10 + 1)) {
            cArr2[c10] = c10;
        }
        for (int i17 = 0; i17 < iQLLw0g2; i17++) {
            char c11 = this.bBHqyf[i17];
            char c12 = cArr2[c11];
            while (c11 > 0) {
                int i18 = c11 - 1;
                cArr2[c11] = cArr2[i18];
                c11 = (char) i18;
            }
            cArr2[0] = c12;
            this.ca3iT[i17] = c12;
        }
        for (int i19 = 0; i19 < iQLLw0g; i19++) {
            int iQLLw0g3 = qLLw0g(5);
            for (int i20 = 0; i20 < i14; i20++) {
                while (qLLw0g(1) == 1) {
                    iQLLw0g3 = qLLw0g(1) == 0 ? iQLLw0g3 + 1 : iQLLw0g3 - 1;
                }
                cArr[i19][i20] = (char) iQLLw0g3;
            }
        }
        for (int i21 = 0; i21 < iQLLw0g; i21++) {
            char c13 = 0;
            char c14 = ' ';
            for (int i22 = 0; i22 < i14; i22++) {
                char c15 = cArr[i21][i22];
                if (c15 > c13) {
                    c13 = c15;
                }
                if (c15 < c14) {
                    c14 = c15;
                }
            }
            oyaOvpOs(this.ytgMq[i21], this.lw3QOa[i21], this.qLTwSRg[i21], cArr[i21], c14, c13, i14);
            this.kEFka3[i21] = c14;
        }
    }

    public final void egsKh() {
        if (this.tsE7SX != this.vzUOf) {
            this.lxTJQA = 5;
            this.tEbMphw = 1;
            z3luKc();
            return;
        }
        int i10 = this.tEbMphw + 1;
        this.tEbMphw = i10;
        if (i10 < 4) {
            this.lxTJQA = 5;
            z3luKc();
            return;
        }
        char[] cArr = this.cOkM2;
        int i11 = this.gWHlGdCk;
        this.xDFeab8G = cArr[i11];
        this.gWHlGdCk = this.xnFvJEz[i11];
        this.lxTJQA = 7;
        this.jjhZYMmG = 0;
        f4bPf();
    }

    public final void f4bPf() {
        if (this.jjhZYMmG < this.xDFeab8G) {
            int i10 = this.tsE7SX;
            this.aunfN = i10;
            this.vskcqLTQ.eLbhX59K(i10);
            this.jjhZYMmG++;
            return;
        }
        this.lxTJQA = 5;
        this.hPPIn++;
        this.tEbMphw = 0;
        z3luKc();
    }

    public final void fIz14cTt() {
        int i10 = this.hPPIn;
        if (i10 > this.njNibPNp) {
            jAM6dcNA();
            n84TFkA9();
            gA0EO();
            return;
        }
        this.vzUOf = this.tsE7SX;
        char[] cArr = this.cOkM2;
        int i11 = this.gWHlGdCk;
        char c10 = cArr[i11];
        this.tsE7SX = c10;
        this.gWHlGdCk = this.xnFvJEz[i11];
        if (this.mmRtg == 0) {
            int[] iArr = MY3jR.c1pvtY;
            int i12 = this.iAc5tE;
            this.mmRtg = iArr[i12];
            int i13 = i12 + 1;
            this.iAc5tE = i13;
            if (i13 == 512) {
                this.iAc5tE = 0;
            }
        }
        int i14 = this.mmRtg - 1;
        this.mmRtg = i14;
        int i15 = c10 ^ (i14 == 1 ? (char) 1 : (char) 0);
        this.tsE7SX = i15;
        this.hPPIn = i10 + 1;
        this.aunfN = i15;
        this.lxTJQA = 3;
        this.vskcqLTQ.eLbhX59K(i15);
    }

    public final void gA0EO() {
        int[] iArr = new int[257];
        iArr[0] = 0;
        this.rNBr2J6 = 1;
        while (true) {
            int i10 = this.rNBr2J6;
            if (i10 > 256) {
                break;
            }
            iArr[i10] = this.sRtu3PUY[i10 - 1];
            this.rNBr2J6 = i10 + 1;
        }
        this.rNBr2J6 = 1;
        while (true) {
            int i11 = this.rNBr2J6;
            if (i11 > 256) {
                break;
            }
            iArr[i11] = iArr[i11] + iArr[i11 - 1];
            this.rNBr2J6 = i11 + 1;
        }
        this.rNBr2J6 = 0;
        while (true) {
            int i12 = this.rNBr2J6;
            if (i12 > this.njNibPNp) {
                break;
            }
            char c10 = this.cOkM2[i12];
            this.xnFvJEz[iArr[c10]] = i12;
            iArr[c10] = iArr[c10] + 1;
            this.rNBr2J6 = i12 + 1;
        }
        this.gWHlGdCk = this.xnFvJEz[this.vo5p9AUA];
        this.tEbMphw = 0;
        this.hPPIn = 0;
        this.tsE7SX = 256;
        if (!this.zYD7SXW6) {
            z3luKc();
            return;
        }
        this.mmRtg = 0;
        this.iAc5tE = 0;
        fIz14cTt();
    }

    public final void gOqrBax() {
        if (this.jjhZYMmG < this.xDFeab8G) {
            int i10 = this.tsE7SX;
            this.aunfN = i10;
            this.vskcqLTQ.eLbhX59K(i10);
            this.jjhZYMmG++;
            return;
        }
        this.lxTJQA = 2;
        this.hPPIn++;
        this.tEbMphw = 0;
        fIz14cTt();
    }

    public final void jAM6dcNA() {
        int iEszJ2B0a = this.vskcqLTQ.eszJ2B0a();
        this.jac3rpKK = iEszJ2B0a;
        if (this.c7YX1WU9 != iEszJ2B0a) {
            rJCQt16();
        }
        int i10 = this.egwiL;
        this.egwiL = ((i10 >>> 31) | (i10 << 1)) ^ this.jac3rpKK;
    }

    public final void jdF33N(int i10) {
        this.gmzPK = i10;
        if (i10 == 0) {
            return;
        }
        int i11 = i10 * 100000;
        this.cOkM2 = new char[i11];
        this.xnFvJEz = new int[i11];
    }

    public final void mK94T() {
        this.dNE3s = 0;
        for (int i10 = 0; i10 < 256; i10++) {
            if (this.pz7TsV[i10]) {
                char[] cArr = this.i2VlO;
                int i11 = this.dNE3s;
                cArr[i11] = (char) i10;
                this.zigsCJW[i10] = (char) i11;
                this.dNE3s = i11 + 1;
            }
        }
    }

    public final void n84TFkA9() {
        char cRjljd6i = rjljd6i();
        char cRjljd6i2 = rjljd6i();
        char cRjljd6i3 = rjljd6i();
        char cRjljd6i4 = rjljd6i();
        char cRjljd6i5 = rjljd6i();
        char cRjljd6i6 = rjljd6i();
        if (cRjljd6i == 23 && cRjljd6i2 == 'r' && cRjljd6i3 == 'E' && cRjljd6i4 == '8' && cRjljd6i5 == 'P' && cRjljd6i6 == 144) {
            uYRSwDm();
            return;
        }
        if (cRjljd6i != '1' || cRjljd6i2 != 'A' || cRjljd6i3 != 'Y' || cRjljd6i4 != '&' || cRjljd6i5 != 'S' || cRjljd6i6 != 'Y') {
            eszJ2B0a();
            this.gzG2nSGx = true;
            return;
        }
        this.c7YX1WU9 = dUI84();
        if (qLLw0g(1) == 1) {
            this.zYD7SXW6 = true;
        } else {
            this.zYD7SXW6 = false;
        }
        rtsRj();
        this.vskcqLTQ.aXYSYCVY();
        this.lxTJQA = 1;
    }

    public final int oZ7qYn(int i10) {
        return qLLw0g(i10);
    }

    public final void osx7Pl0E() {
        try {
            InputStream inputStream = this.nhkrxQ;
            if (inputStream == null || inputStream == System.in) {
                return;
            }
            inputStream.close();
            this.nhkrxQ = null;
        } catch (IOException unused) {
        }
    }

    public final void oyaOvpOs(int[] iArr, int[] iArr2, int[] iArr3, char[] cArr, int i10, int i11, int i12) {
        int i13 = 0;
        int i14 = 0;
        for (int i15 = i10; i15 <= i11; i15++) {
            for (int i16 = 0; i16 < i12; i16++) {
                if (cArr[i16] == i15) {
                    iArr3[i14] = i16;
                    i14++;
                }
            }
        }
        for (int i17 = 0; i17 < 23; i17++) {
            iArr2[i17] = 0;
        }
        for (int i18 = 0; i18 < i12; i18++) {
            int i19 = cArr[i18] + 1;
            iArr2[i19] = iArr2[i19] + 1;
        }
        for (int i20 = 1; i20 < 23; i20++) {
            iArr2[i20] = iArr2[i20] + iArr2[i20 - 1];
        }
        for (int i21 = 0; i21 < 23; i21++) {
            iArr[i21] = 0;
        }
        int i22 = i10;
        while (i22 <= i11) {
            int i23 = i22 + 1;
            int i24 = i13 + (iArr2[i23] - iArr2[i22]);
            iArr[i22] = i24 - 1;
            i13 = i24 << 1;
            i22 = i23;
        }
        for (int i25 = i10 + 1; i25 <= i11; i25++) {
            iArr2[i25] = ((iArr[i25 - 1] + 1) << 1) - iArr2[i25];
        }
    }

    public final void q1ORKN(InputStream inputStream) {
        this.nhkrxQ = inputStream;
        this.fdmP9GD = 0;
        this.xINpNt2d = 0;
    }

    public final int qLLw0g(int i10) {
        char c10;
        while (true) {
            int i11 = this.fdmP9GD;
            if (i11 >= i10) {
                int i12 = (this.xINpNt2d >> (i11 - i10)) & ((1 << i10) - 1);
                this.fdmP9GD = i11 - i10;
                return i12;
            }
            try {
                c10 = (char) this.nhkrxQ.read();
            } catch (IOException unused) {
                yxejkub();
                c10 = 0;
            }
            if (c10 == 65535) {
                yxejkub();
            }
            this.xINpNt2d = (c10 & 255) | (this.xINpNt2d << 8);
            this.fdmP9GD += 8;
        }
    }

    @Override // java.io.InputStream
    public int read() {
        if (this.gzG2nSGx) {
            return -1;
        }
        int i10 = this.aunfN;
        int i11 = this.lxTJQA;
        if (i11 == 3) {
            rrOpSI();
            return i10;
        }
        if (i11 == 4) {
            gOqrBax();
            return i10;
        }
        if (i11 == 6) {
            egsKh();
            return i10;
        }
        if (i11 != 7) {
            return i10;
        }
        f4bPf();
        return i10;
    }

    public final char rjljd6i() {
        return (char) qLLw0g(8);
    }

    public final void rrOpSI() {
        if (this.tsE7SX != this.vzUOf) {
            this.lxTJQA = 2;
            this.tEbMphw = 1;
            fIz14cTt();
            return;
        }
        int i10 = this.tEbMphw + 1;
        this.tEbMphw = i10;
        if (i10 < 4) {
            this.lxTJQA = 2;
            fIz14cTt();
            return;
        }
        char[] cArr = this.cOkM2;
        int i11 = this.gWHlGdCk;
        char c10 = cArr[i11];
        this.xDFeab8G = c10;
        this.gWHlGdCk = this.xnFvJEz[i11];
        if (this.mmRtg == 0) {
            int[] iArr = MY3jR.c1pvtY;
            int i12 = this.iAc5tE;
            this.mmRtg = iArr[i12];
            int i13 = i12 + 1;
            this.iAc5tE = i13;
            if (i13 == 512) {
                this.iAc5tE = 0;
            }
        }
        int i14 = this.mmRtg - 1;
        this.mmRtg = i14;
        this.xDFeab8G = (char) (c10 ^ (i14 != 1 ? (char) 0 : (char) 1));
        this.jjhZYMmG = 0;
        this.lxTJQA = 4;
        gOqrBax();
    }

    public final void rtsRj() {
        char c10;
        int i10;
        char c11;
        int i11;
        char c12;
        int i12;
        char c13;
        char[] cArr = new char[256];
        int i13 = this.gmzPK * 100000;
        this.vo5p9AUA = oZ7qYn(24);
        eTQUrp();
        int i14 = this.dNE3s + 1;
        char c14 = 0;
        for (int i15 = 0; i15 <= 255; i15++) {
            this.sRtu3PUY[i15] = 0;
        }
        for (int i16 = 0; i16 <= 255; i16++) {
            cArr[i16] = (char) i16;
        }
        int i17 = -1;
        this.njNibPNp = -1;
        char c15 = this.ca3iT[0];
        int i18 = this.kEFka3[c15];
        int iQLLw0g = qLLw0g(i18);
        while (iQLLw0g > this.ytgMq[c15][i18]) {
            i18++;
            while (true) {
                i12 = this.fdmP9GD;
                if (i12 < 1) {
                    try {
                        c13 = (char) this.nhkrxQ.read();
                    } catch (IOException unused) {
                        yxejkub();
                        c13 = 0;
                    }
                    if (c13 == 65535) {
                        yxejkub();
                    }
                    this.xINpNt2d = (c13 & 255) | (this.xINpNt2d << 8);
                    this.fdmP9GD += 8;
                }
            }
            int i19 = (this.xINpNt2d >> (i12 - 1)) & 1;
            this.fdmP9GD = i12 - 1;
            iQLLw0g = (iQLLw0g << 1) | i19;
        }
        int i20 = this.qLTwSRg[c15][iQLLw0g - this.lw3QOa[c15][i18]];
        int i21 = 49;
        int i22 = 0;
        while (i20 != i14) {
            if (i20 == 0 || i20 == 1) {
                int i23 = 1;
                int i24 = i17;
                while (true) {
                    if (i20 == 0) {
                        i24 += i23;
                    } else if (i20 == 1) {
                        i24 += i23 * 2;
                    }
                    i23 *= 2;
                    if (i21 == 0) {
                        i22++;
                        i21 = 50;
                    }
                    i21 += i17;
                    char c16 = this.ca3iT[i22];
                    int i25 = this.kEFka3[c16];
                    int iQLLw0g2 = qLLw0g(i25);
                    c10 = c14;
                    while (iQLLw0g2 > this.ytgMq[c16][i25]) {
                        i25++;
                        while (true) {
                            i10 = this.fdmP9GD;
                            if (i10 < 1) {
                                try {
                                    c11 = (char) this.nhkrxQ.read();
                                } catch (IOException unused2) {
                                    yxejkub();
                                    c11 = c10;
                                }
                                if (c11 == i17) {
                                    yxejkub();
                                }
                                this.xINpNt2d = (c11 & 255) | (this.xINpNt2d << 8);
                                this.fdmP9GD += 8;
                                i17 = -1;
                            }
                        }
                        int i26 = (this.xINpNt2d >> (i10 - 1)) & 1;
                        this.fdmP9GD = i10 - 1;
                        iQLLw0g2 = (iQLLw0g2 << 1) | i26;
                        i17 = -1;
                    }
                    i20 = this.qLTwSRg[c16][iQLLw0g2 - this.lw3QOa[c16][i25]];
                    if (i20 != 0 && i20 != 1) {
                        break;
                    }
                    c14 = c10;
                    i17 = -1;
                }
                int i27 = i24 + 1;
                char c17 = this.i2VlO[cArr[c10]];
                int[] iArr = this.sRtu3PUY;
                iArr[c17] = iArr[c17] + i27;
                while (i27 > 0) {
                    int i28 = this.njNibPNp + 1;
                    this.njNibPNp = i28;
                    this.cOkM2[i28] = c17;
                    i27--;
                }
                if (this.njNibPNp >= i13) {
                    ivfTYNl();
                }
                c14 = c10;
                i17 = -1;
            } else {
                int i29 = this.njNibPNp + 1;
                this.njNibPNp = i29;
                if (i29 >= i13) {
                    ivfTYNl();
                }
                int i30 = i20 - 1;
                char c18 = cArr[i30];
                int[] iArr2 = this.sRtu3PUY;
                char c19 = this.i2VlO[c18];
                iArr2[c19] = iArr2[c19] + 1;
                this.cOkM2[this.njNibPNp] = c19;
                while (i30 > 3) {
                    int i31 = i30 - 1;
                    cArr[i30] = cArr[i31];
                    int i32 = i30 - 2;
                    cArr[i31] = cArr[i32];
                    int i33 = i30 - 3;
                    cArr[i32] = cArr[i33];
                    cArr[i33] = cArr[i30 - 4];
                    i30 -= 4;
                }
                while (i30 > 0) {
                    cArr[i30] = cArr[i30 - 1];
                    i30--;
                }
                cArr[c14] = c18;
                if (i21 == 0) {
                    i22++;
                    i21 = 50;
                }
                i21 += i17;
                char c20 = this.ca3iT[i22];
                int i34 = this.kEFka3[c20];
                int iQLLw0g3 = qLLw0g(i34);
                while (iQLLw0g3 > this.ytgMq[c20][i34]) {
                    i34++;
                    while (true) {
                        i11 = this.fdmP9GD;
                        if (i11 < 1) {
                            try {
                                c12 = (char) this.nhkrxQ.read();
                            } catch (IOException unused3) {
                                yxejkub();
                                c12 = c14;
                            }
                            this.xINpNt2d = (c12 & 255) | (this.xINpNt2d << 8);
                            this.fdmP9GD += 8;
                        }
                    }
                    int i35 = (this.xINpNt2d >> (i11 - 1)) & 1;
                    this.fdmP9GD = i11 - 1;
                    iQLLw0g3 = (iQLLw0g3 << 1) | i35;
                }
                i20 = this.qLTwSRg[c20][iQLLw0g3 - this.lw3QOa[c20][i34]];
            }
        }
    }

    public final void uYRSwDm() {
        int iDUI84 = dUI84();
        this.unpHX = iDUI84;
        if (iDUI84 != this.egwiL) {
            rJCQt16();
        }
        osx7Pl0E();
        this.gzG2nSGx = true;
    }

    public final void z3luKc() {
        int i10 = this.hPPIn;
        if (i10 > this.njNibPNp) {
            jAM6dcNA();
            n84TFkA9();
            gA0EO();
            return;
        }
        this.vzUOf = this.tsE7SX;
        char[] cArr = this.cOkM2;
        int i11 = this.gWHlGdCk;
        char c10 = cArr[i11];
        this.tsE7SX = c10;
        this.gWHlGdCk = this.xnFvJEz[i11];
        this.hPPIn = i10 + 1;
        this.aunfN = c10;
        this.lxTJQA = 6;
        this.vskcqLTQ.eLbhX59K(c10);
    }

    public final int zPJpxWz() {
        return qLLw0g(8) | (((((qLLw0g(8) << 8) | qLLw0g(8)) << 8) | qLLw0g(8)) << 8);
    }
}
