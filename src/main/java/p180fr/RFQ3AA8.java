package p180fr;

import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes5.dex */
public abstract class RFQ3AA8 extends OutputStream implements p180fr.MY3jR, AutoCloseable {
    public int aunfN;
    public char[] bBHqyf;
    public int c7YX1WU9;
    public char[] cOkM2;
    public char[] ca3iT;
    public LNd998w dNE3s;
    public int egwiL;
    public int fdmP9GD;
    public OutputStream gWHlGdCk;
    public int gmzPK;
    public int[] gzG2nSGx;
    public int hPPIn;
    public boolean[] i2VlO;
    public int jac3rpKK;
    public int[] kEFka3;
    public int[] lw3QOa;
    public int lxTJQA;
    public int[] mmRtg;
    public int nhkrxQ;
    public boolean njNibPNp;
    public int pz7TsV;
    public short[] qLTwSRg;
    public int rNBr2J6;
    public char[] sRtu3PUY;
    public boolean tEbMphw;
    public int tsE7SX;
    public boolean unpHX;
    public int vo5p9AUA;
    public int vskcqLTQ;
    public int vzUOf;
    public boolean xINpNt2d;
    public char[] xnFvJEz;
    public int[] ytgMq;
    public int zYD7SXW6;
    public int zigsCJW;

    public static class AAnYcst {
        public int aXYSYCVY;
        public int eLbhX59K;
        public int eszJ2B0a;

        public AAnYcst() {
        }
    }

    public RFQ3AA8(OutputStream outputStream) {
        this(outputStream, 9);
    }

    public static void gA0EO() {
        System.out.getClass();
    }

    private void ivfTYNl() throws IOException {
        while (this.pz7TsV > 0) {
            this.gWHlGdCk.write(this.vskcqLTQ >> 24);
            this.vskcqLTQ <<= 8;
            this.pz7TsV -= 8;
            this.fdmP9GD++;
        }
    }

    private void mK94T() {
        this.zigsCJW = 0;
        for (int i10 = 0; i10 < 256; i10++) {
            if (this.i2VlO[i10]) {
                char[] cArr = this.ca3iT;
                int i11 = this.zigsCJW;
                cArr[i11] = (char) i10;
                this.bBHqyf[i10] = (char) i11;
                this.zigsCJW = i11 + 1;
            }
        }
    }

    private void n84TFkA9() throws IOException {
        this.fdmP9GD = 0;
        this.jac3rpKK = 0;
        dUI84(104);
        dUI84(this.zYD7SXW6 + 48);
        this.tsE7SX = 0;
    }

    private void oyaOvpOs() {
        this.dNE3s.aXYSYCVY();
        this.vo5p9AUA = -1;
        for (int i10 = 0; i10 < 256; i10++) {
            this.i2VlO[i10] = false;
        }
        this.rNBr2J6 = (this.zYD7SXW6 * 100000) - 20;
    }

    private void q1ORKN() throws IOException {
        int iEszJ2B0a = this.dNE3s.eszJ2B0a();
        this.vzUOf = iEszJ2B0a;
        int i10 = this.tsE7SX;
        this.tsE7SX = iEszJ2B0a ^ ((i10 >>> 31) | (i10 << 1));
        qLLw0g();
        dUI84(49);
        dUI84(65);
        dUI84(89);
        dUI84(38);
        dUI84(83);
        dUI84(89);
        oZ7qYn(this.vzUOf);
        if (this.xINpNt2d) {
            zPJpxWz(1, 1);
            this.jac3rpKK++;
        } else {
            zPJpxWz(1, 0);
        }
        jdF33N();
    }

    public static void rtsRj(char[] cArr, int[] iArr, int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int i16 = 260;
        int[] iArr2 = new int[260];
        int[] iArr3 = new int[516];
        int[] iArr4 = new int[516];
        int i17 = 0;
        int i18 = 0;
        while (true) {
            i12 = 1;
            if (i18 >= i10) {
                break;
            }
            int i19 = i18 + 1;
            int i20 = iArr[i18];
            if (i20 != 0) {
                i12 = i20;
            }
            iArr3[i19] = i12 << 8;
            i18 = i19;
        }
        while (true) {
            iArr2[i17] = i17;
            iArr3[i17] = i17;
            iArr4[i17] = -2;
            int i21 = i17;
            int i22 = i12;
            while (true) {
                i13 = -1;
                if (i22 > i10) {
                    break;
                }
                iArr4[i22] = -1;
                i21++;
                iArr2[i21] = i22;
                int i23 = i21;
                while (true) {
                    int i24 = iArr3[i22];
                    int i25 = i23 >> 1;
                    int i26 = iArr2[i25];
                    if (i24 < iArr3[i26]) {
                        iArr2[i23] = i26;
                        i23 = i25;
                    }
                }
                iArr2[i23] = i22;
                i22++;
            }
            if (i21 >= i16) {
                gA0EO();
            }
            int i27 = i10;
            while (i21 > i12) {
                int i28 = iArr2[i12];
                int i29 = iArr2[i21];
                iArr2[i12] = i29;
                int i30 = i21 - 1;
                int i31 = i12;
                while (true) {
                    int i32 = i31 << 1;
                    if (i32 > i30) {
                        i14 = i12;
                        break;
                    }
                    if (i32 < i30) {
                        int i33 = i32 + 1;
                        if (iArr3[iArr2[i33]] < iArr3[iArr2[i32]]) {
                            i32 = i33;
                        }
                    }
                    int i34 = iArr3[i29];
                    int i35 = iArr2[i32];
                    i14 = i12;
                    if (i34 < iArr3[i35]) {
                        break;
                    }
                    iArr2[i31] = i35;
                    i31 = i32;
                    i12 = i14;
                }
                iArr2[i31] = i29;
                int i36 = iArr2[i14];
                int i37 = iArr2[i30];
                iArr2[i14] = i37;
                int i38 = i21 - 2;
                int i39 = i14;
                while (true) {
                    int i40 = i39 << 1;
                    if (i40 > i38) {
                        i15 = i13;
                        break;
                    }
                    if (i40 < i38) {
                        int i41 = i40 + 1;
                        i15 = i13;
                        if (iArr3[iArr2[i41]] < iArr3[iArr2[i40]]) {
                            i40 = i41;
                        }
                    } else {
                        i15 = i13;
                    }
                    int i42 = iArr3[i37];
                    int i43 = iArr2[i40];
                    if (i42 < iArr3[i43]) {
                        break;
                    }
                    iArr2[i39] = i43;
                    i13 = i15;
                    i39 = i40;
                }
                iArr2[i39] = i37;
                i27++;
                iArr4[i36] = i27;
                iArr4[i28] = i27;
                int i44 = iArr3[i28];
                int i45 = iArr3[i36];
                iArr3[i27] = (((i44 & 255) > (i45 & 255) ? i44 & 255 : i45 & 255) + 1) | ((i44 & (-256)) + (i45 & (-256)));
                iArr4[i27] = i15;
                i21--;
                iArr2[i21] = i27;
                int i46 = i21;
                while (true) {
                    int i47 = iArr3[i27];
                    int i48 = i46 >> 1;
                    int i49 = iArr2[i48];
                    if (i47 < iArr3[i49]) {
                        iArr2[i46] = i49;
                        i46 = i48;
                    }
                }
                iArr2[i46] = i27;
                i13 = i15;
                i12 = i14;
            }
            int i50 = i12;
            if (i27 >= 516) {
                gA0EO();
            }
            int i51 = 0;
            for (int i52 = i50; i52 <= i10; i52++) {
                int i53 = i52;
                int i54 = 0;
                while (true) {
                    i53 = iArr4[i53];
                    if (i53 < 0) {
                        break;
                    } else {
                        i54++;
                    }
                }
                cArr[i52 - 1] = (char) i54;
                if (i54 > i11) {
                    i51 = i50;
                }
            }
            if (i51 == 0) {
                return;
            }
            for (int i55 = i50; i55 < i10; i55++) {
                iArr3[i55] = (((iArr3[i55] >> 8) / 2) + 1) << 8;
            }
            i12 = i50;
            i16 = 260;
            i17 = 0;
        }
    }

    public final void bsO5Vo() {
        int i10;
        int i11;
        boolean z10;
        int i12;
        int i13;
        int i14;
        int[] iArr = new int[256];
        int[] iArr2 = new int[256];
        boolean[] zArr = new boolean[256];
        int i15 = 0;
        while (true) {
            i10 = 2;
            i11 = 20;
            z10 = true;
            if (i15 >= 20) {
                break;
            }
            char[] cArr = this.sRtu3PUY;
            int i16 = this.vo5p9AUA;
            cArr[i16 + i15 + 2] = cArr[(i15 % (i16 + 1)) + 1];
            i15++;
        }
        int i17 = 0;
        while (true) {
            i12 = this.vo5p9AUA;
            if (i17 > i12 + 20) {
                break;
            }
            this.ytgMq[i17] = 0;
            i17++;
        }
        char[] cArr2 = this.sRtu3PUY;
        cArr2[0] = cArr2[i12 + 1];
        if (i12 >= 4000) {
            for (int i18 = 0; i18 <= 255; i18++) {
                zArr[i18] = false;
            }
            for (int i19 = 0; i19 <= 65536; i19++) {
                this.kEFka3[i19] = 0;
            }
            char c10 = this.sRtu3PUY[0];
            int i20 = 0;
            while (i20 <= this.vo5p9AUA) {
                i20++;
                char c11 = this.sRtu3PUY[i20];
                int[] iArr3 = this.kEFka3;
                int i21 = (c10 << '\b') + c11;
                iArr3[i21] = iArr3[i21] + 1;
                c10 = c11;
            }
            for (int i22 = 1; i22 <= 65536; i22++) {
                int[] iArr4 = this.kEFka3;
                iArr4[i22] = iArr4[i22] + iArr4[i22 - 1];
            }
            char c12 = this.sRtu3PUY[1];
            int i23 = 0;
            while (true) {
                i13 = this.vo5p9AUA;
                if (i23 >= i13) {
                    break;
                }
                char c13 = this.sRtu3PUY[i23 + 2];
                int i24 = (c12 << '\b') + c13;
                int[] iArr5 = this.kEFka3;
                int i25 = iArr5[i24] - 1;
                iArr5[i24] = i25;
                this.lw3QOa[i25] = i23;
                i23++;
                c12 = c13;
            }
            char[] cArr3 = this.sRtu3PUY;
            int i26 = (cArr3[i13 + 1] << '\b') + cArr3[1];
            int[] iArr6 = this.kEFka3;
            int i27 = iArr6[i26] - 1;
            iArr6[i26] = i27;
            this.lw3QOa[i27] = i13;
            for (int i28 = 0; i28 <= 255; i28++) {
                iArr[i28] = i28;
            }
            int i29 = 1;
            do {
                i29 = (i29 * 3) + 1;
            } while (i29 <= 256);
            do {
                i29 /= 3;
                for (int i30 = i29; i30 <= 255; i30++) {
                    int i31 = iArr[i30];
                    int i32 = i30;
                    do {
                        int[] iArr7 = this.kEFka3;
                        i14 = i32 - i29;
                        int i33 = iArr[i14];
                        if (iArr7[(i33 + 1) << 8] - iArr7[i33 << 8] <= iArr7[(i31 + 1) << 8] - iArr7[i31 << 8]) {
                            break;
                        }
                        iArr[i32] = i33;
                        i32 = i14;
                    } while (i14 > i29 - 1);
                    iArr[i32] = i31;
                }
            } while (i29 != 1);
            int i34 = 0;
            while (i34 <= 255) {
                int i35 = iArr[i34];
                int i36 = 0;
                while (i36 <= 255) {
                    int i37 = (i35 << 8) + i36;
                    int[] iArr8 = this.kEFka3;
                    int i38 = iArr8[i37];
                    boolean z11 = z10;
                    if ((i38 & 2097152) != 2097152) {
                        int i39 = i38 & (-2097153);
                        int i40 = ((-2097153) & iArr8[i37 + 1]) - 1;
                        if (i40 > i39) {
                            z3luKc(i39, i40, i10);
                            if (this.lxTJQA > this.c7YX1WU9 && this.unpHX) {
                                return;
                            }
                        }
                        int[] iArr9 = this.kEFka3;
                        iArr9[i37] = 2097152 | iArr9[i37];
                    }
                    i36++;
                    z10 = z11;
                }
                boolean z12 = z10;
                zArr[i35] = z12;
                if (i34 < 255) {
                    int[] iArr10 = this.kEFka3;
                    int i41 = iArr10[i35 << 8] & (-2097153);
                    int i42 = (iArr10[(i35 + 1) << 8] & (-2097153)) - i41;
                    int i43 = 0;
                    while ((i42 >> i43) > 65534) {
                        i43++;
                    }
                    int i44 = 0;
                    while (i44 < i42) {
                        int i45 = this.lw3QOa[i41 + i44];
                        int i46 = i44 >> i43;
                        int[] iArr11 = this.ytgMq;
                        iArr11[i45] = i46;
                        if (i45 < i11) {
                            iArr11[i45 + this.vo5p9AUA + 1] = i46;
                        }
                        i44++;
                        i11 = 20;
                    }
                    if (((i42 - 1) >> i43) > 65535) {
                        gA0EO();
                    }
                }
                for (int i47 = 0; i47 <= 255; i47++) {
                    iArr2[i47] = this.kEFka3[(i47 << 8) + i35] & (-2097153);
                }
                for (int i48 = this.kEFka3[i35 << 8] & (-2097153); i48 < (this.kEFka3[(i35 + 1) << 8] & (-2097153)); i48++) {
                    char[] cArr4 = this.sRtu3PUY;
                    int[] iArr12 = this.lw3QOa;
                    int i49 = iArr12[i48];
                    char c14 = cArr4[i49];
                    if (!zArr[c14]) {
                        iArr12[iArr2[c14]] = i49 == 0 ? this.vo5p9AUA : i49 - 1;
                        iArr2[c14] = iArr2[c14] + 1;
                    }
                }
                for (int i50 = 0; i50 <= 255; i50++) {
                    int[] iArr13 = this.kEFka3;
                    int i51 = (i50 << 8) + i35;
                    iArr13[i51] = iArr13[i51] | 2097152;
                }
                i34++;
                z10 = z12;
                i10 = 2;
                i11 = 20;
            }
            return;
        }
        int i52 = 0;
        while (true) {
            int i53 = this.vo5p9AUA;
            if (i52 > i53) {
                this.unpHX = false;
                this.c7YX1WU9 = 0;
                this.lxTJQA = 0;
                fIz14cTt(0, i53, 0);
                return;
            }
            this.lw3QOa[i52] = i52;
            i52++;
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public abstract void close();

    public final void dUI84(int i10) throws IOException {
        zPJpxWz(8, i10);
    }

    public final char eTQUrp(char c10, char c11, char c12) {
        if (c10 <= c11) {
            c11 = c10;
            c10 = c11;
        }
        if (c10 <= c12) {
            c12 = c10;
        }
        return c11 > c12 ? c11 : c12;
    }

    public final void egsKh() {
        for (int i10 = 0; i10 < 256; i10++) {
            this.i2VlO[i10] = false;
        }
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i11 <= this.vo5p9AUA) {
            if (i12 == 0) {
                i12 = (char) p180fr.MY3jR.c1pvtY[i13];
                i13++;
                if (i13 == 512) {
                    i13 = 0;
                }
            }
            i12--;
            char[] cArr = this.sRtu3PUY;
            i11++;
            char c10 = (char) (cArr[i11] ^ (i12 == 1 ? (char) 1 : (char) 0));
            cArr[i11] = c10;
            char c11 = (char) (c10 & 255);
            cArr[i11] = c11;
            this.i2VlO[c11] = true;
        }
    }

    public final void eszJ2B0a() {
        int i10 = this.zYD7SXW6;
        int i11 = 100000 * i10;
        this.sRtu3PUY = new char[i11 + 21];
        this.ytgMq = new int[i11 + 20];
        this.lw3QOa = new int[i11];
        this.kEFka3 = new int[65537];
        this.qLTwSRg = new short[i10 * 200000];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v10, types: [int] */
    /* JADX WARN: Type inference failed for: r14v11, types: [int] */
    /* JADX WARN: Type inference failed for: r14v12, types: [int] */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9, types: [int] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v32 */
    public final void f4bPf() throws IOException {
        char c10;
        int i10;
        int[][] iArr;
        int i11;
        char c11;
        int i12 = 2;
        char c12 = 1;
        ?? r10 = 0;
        int i13 = 6;
        char[][] cArr = (char[][]) Array.newInstance((Class<?>) Character.TYPE, 6, 258);
        int i14 = this.zigsCJW;
        int i15 = i14 + 2;
        int i16 = 0;
        while (true) {
            c10 = 15;
            if (i16 >= 6) {
                break;
            }
            for (int i17 = 0; i17 < i15; i17++) {
                cArr[i16][i17] = 15;
            }
            i16++;
        }
        if (this.nhkrxQ <= 0) {
            gA0EO();
        }
        int i18 = this.nhkrxQ;
        char c13 = 4;
        if (i18 < 200) {
            i10 = 2;
        } else if (i18 < 600) {
            i10 = 3;
        } else if (i18 < 1200) {
            i10 = 4;
        } else {
            i10 = i18 < 2400 ? 5 : 6;
        }
        int i19 = 0;
        int i20 = i10;
        while (i20 > 0) {
            int i21 = i18 / i20;
            ?? r14 = r10;
            char c14 = c10;
            int i22 = i19 - 1;
            while (true) {
                c11 = r10;
                if (r14 >= i21 || i22 >= i14 + 1) {
                    break;
                }
                i22++;
                r14 += this.gzG2nSGx[i22];
                r10 = c11;
            }
            if (i22 > i19 && i20 != i10 && i20 != 1 && (i10 - i20) % 2 == 1) {
                r14 -= this.gzG2nSGx[i22];
                i22--;
            }
            for (int i23 = c11; i23 < i15; i23++) {
                if (i23 < i19 || i23 > i22) {
                    cArr[i20 - 1][i23] = c14;
                } else {
                    cArr[i20 - 1][i23] = c11;
                }
            }
            i20--;
            i19 = i22 + 1;
            i18 -= r14;
            c10 = c14;
            r10 = c11;
        }
        boolean z10 = r10;
        char c15 = c10;
        int i24 = 5;
        int[] iArr2 = new int[2];
        iArr2[1] = 258;
        iArr2[z10 ? 1 : 0] = 6;
        Class cls = Integer.TYPE;
        int[][] iArr3 = (int[][]) Array.newInstance((Class<?>) cls, iArr2);
        int[] iArr4 = new int[6];
        short[] sArr = new short[6];
        int i25 = z10 ? 1 : 0;
        int i26 = i25;
        while (true) {
            int i27 = 20;
            if (i25 >= c13) {
                break;
            }
            for (int i28 = z10 ? 1 : 0; i28 < i10; i28++) {
                iArr4[i28] = z10 ? 1 : 0;
            }
            for (int i29 = z10 ? 1 : 0; i29 < i10; i29++) {
                for (int i30 = z10 ? 1 : 0; i30 < i15; i30++) {
                    iArr3[i29][i30] = z10 ? 1 : 0;
                }
            }
            char c16 = c13;
            i26 = z10 ? 1 : 0;
            int i31 = i26;
            while (true) {
                int i32 = this.nhkrxQ;
                if (i31 >= i32) {
                    break;
                }
                char c17 = c12;
                int i33 = i31 + 49;
                if (i33 >= i32) {
                    i33 = i32 - 1;
                }
                for (int i34 = z10 ? 1 : 0; i34 < i10; i34++) {
                    sArr[i34] = z10 ? (short) 1 : (short) 0;
                }
                if (i10 == i13) {
                    int i35 = i31;
                    short s10 = z10 ? 1 : 0;
                    short s11 = s10;
                    short s12 = s11;
                    short s13 = s12;
                    short s14 = s13;
                    short s15 = s14;
                    while (i35 <= i33) {
                        int i36 = i12;
                        short s16 = this.qLTwSRg[i35];
                        s10 = (short) (s10 + cArr[z10 ? 1 : 0][s16]);
                        short s17 = (short) (s11 + cArr[c17][s16]);
                        s12 = (short) (s12 + cArr[i36][s16]);
                        s13 = (short) (s13 + cArr[3][s16]);
                        i35++;
                        s14 = (short) (s14 + cArr[c16][s16]);
                        s11 = s17;
                        s15 = (short) (s15 + cArr[5][s16]);
                        i12 = i36;
                        iArr3 = iArr3;
                    }
                    iArr = iArr3;
                    i11 = i12;
                    sArr[z10 ? 1 : 0] = s10;
                    sArr[c17] = s11;
                    sArr[i11] = s12;
                    sArr[3] = s13;
                    sArr[c16] = s14;
                    sArr[5] = s15;
                } else {
                    iArr = iArr3;
                    i11 = i12;
                    for (int i37 = i31; i37 <= i33; i37++) {
                        short s18 = this.qLTwSRg[i37];
                        for (int i38 = z10 ? 1 : 0; i38 < i10; i38++) {
                            sArr[i38] = (short) (sArr[i38] + cArr[i38][s18]);
                        }
                    }
                }
                int i39 = -1;
                short s19 = 999999999;
                for (int i40 = z10 ? 1 : 0; i40 < i10; i40++) {
                    short s20 = sArr[i40];
                    if (s20 < s19) {
                        i39 = i40;
                        s19 = s20;
                    }
                }
                iArr4[i39 == true ? 1 : 0] = iArr4[i39 == true ? 1 : 0] + 1;
                this.xnFvJEz[i26 == true ? 1 : 0] = i39 == true ? (char) 1 : (char) 0;
                i26 = (i26 == true ? 1 : 0) + 1;
                while (i31 <= i33) {
                    int[] iArr5 = iArr[i39 == true ? 1 : 0];
                    short s21 = this.qLTwSRg[i31];
                    iArr5[s21] = iArr5[s21] + 1;
                    i31++;
                }
                i31 = i33 + 1;
                c12 = c17;
                i12 = i11;
                iArr3 = iArr;
                i13 = 6;
                i27 = 20;
            }
            int i41 = z10 ? 1 : 0;
            while (i41 < i10) {
                rtsRj(cArr[i41], iArr3[i41], i15, i27);
                i41++;
                c12 = c12;
            }
            i25++;
            c13 = c16;
        }
        int i42 = i12;
        char c18 = c12;
        if (i10 >= 8) {
            gA0EO();
        }
        if (i26 >= 32768 || i26 > 18002) {
            gA0EO();
        }
        char[] cArr2 = new char[6];
        for (int i43 = z10 ? 1 : 0; i43 < i10; i43++) {
            cArr2[i43] = (char) i43;
        }
        for (int i44 = z10 ? 1 : 0; i44 < i26; i44++) {
            char c19 = this.xnFvJEz[i44];
            char c20 = cArr2[z10 ? 1 : 0];
            int i45 = z10 ? 1 : 0;
            while (c19 != c20) {
                i45++;
                char c21 = cArr2[i45];
                cArr2[i45] = c20;
                c20 = c21;
            }
            cArr2[z10 ? 1 : 0] = c20;
            this.cOkM2[i44] = (char) i45;
        }
        int[] iArr6 = new int[i42];
        iArr6[c18] = 258;
        iArr6[z10 ? 1 : 0] = 6;
        int[][] iArr7 = (int[][]) Array.newInstance((Class<?>) cls, iArr6);
        int i46 = z10 ? 1 : 0;
        while (i46 < i10) {
            char c22 = ' ';
            int i47 = z10 ? 1 : 0;
            int i48 = i47;
            while (i47 < i15) {
                char c23 = cArr[i46][i47];
                int i49 = i48;
                if (c23 > i48) {
                    i49 = c23;
                }
                if (c23 < c22) {
                    c22 = c23;
                }
                i47++;
                i48 = i49;
            }
            if (i48 > 20) {
                gA0EO();
            }
            if (c22 < c18) {
                gA0EO();
            }
            jAM6dcNA(iArr7[i46], cArr[i46], c22 == true ? 1 : 0, i48 == true ? 1 : 0, i15);
            i46++;
            c18 = 1;
        }
        boolean[] zArr = new boolean[16];
        for (int i50 = z10 ? 1 : 0; i50 < 16; i50++) {
            zArr[i50] = z10;
            for (int i51 = z10 ? 1 : 0; i51 < 16; i51++) {
                if (this.i2VlO[(i50 * 16) + i51]) {
                    zArr[i50] = true;
                }
            }
        }
        int i52 = z10 ? 1 : 0;
        while (i52 < 16) {
            if (zArr[i52]) {
                zPJpxWz(1, 1);
            } else {
                zPJpxWz(1, z10 ? 1 : 0);
            }
            i52++;
            z10 = false;
        }
        for (int i53 = 0; i53 < 16; i53++) {
            if (zArr[i53]) {
                for (int i54 = 0; i54 < 16; i54++) {
                    if (this.i2VlO[(i53 * 16) + i54]) {
                        zPJpxWz(1, 1);
                    } else {
                        zPJpxWz(1, 0);
                    }
                }
            }
        }
        zPJpxWz(3, i10);
        zPJpxWz(c15, i26);
        for (int i55 = 0; i55 < i26; i55++) {
            for (int i56 = 0; i56 < this.cOkM2[i55]; i56++) {
                zPJpxWz(1, 1);
            }
            zPJpxWz(1, 0);
        }
        int i57 = 0;
        int i58 = 0;
        while (i58 < i10) {
            char c24 = cArr[i58][i57];
            int i59 = i24;
            zPJpxWz(i59, c24);
            int i60 = 0;
            int i61 = c24;
            while (i60 < i15) {
                while (i61 < cArr[i58][i60]) {
                    zPJpxWz(2, 2);
                    i61++;
                }
                int i62 = i61;
                while (i62 > cArr[i58][i60]) {
                    zPJpxWz(2, 3);
                    i62--;
                }
                zPJpxWz(1, 0);
                i60++;
                i61 = i62;
            }
            i58++;
            i24 = i59;
            i57 = 0;
        }
        int i63 = i57;
        int i64 = i63;
        while (true) {
            int i65 = this.nhkrxQ;
            if (i64 >= i65) {
                break;
            }
            int i66 = i64 + 49;
            if (i66 >= i65) {
                i66 = i65 - 1;
            }
            while (i64 <= i66) {
                char c25 = this.xnFvJEz[i63];
                char[] cArr3 = cArr[c25];
                short s22 = this.qLTwSRg[i64];
                zPJpxWz(cArr3[s22], iArr7[c25][s22]);
                i64++;
            }
            i64 = i66 + 1;
            i63++;
        }
        if (i63 != i26) {
            gA0EO();
        }
    }

    public final void fIz14cTt(int i10, int i11, int i12) {
        int i13 = (i11 - i10) + 1;
        if (i13 < 2) {
            return;
        }
        int i14 = 0;
        while (this.mmRtg[i14] < i13) {
            i14++;
        }
        while (true) {
            i14--;
            if (i14 < 0) {
                return;
            }
            int i15 = this.mmRtg[i14];
            int i16 = i10 + i15;
            int i17 = i16;
            while (i17 <= i11) {
                int i18 = this.lw3QOa[i17];
                int i19 = i17;
                while (true) {
                    int i20 = i19 - i15;
                    if (!yxejkub(this.lw3QOa[i20] + i12, i18 + i12)) {
                        break;
                    }
                    int[] iArr = this.lw3QOa;
                    iArr[i19] = iArr[i20];
                    if (i20 <= i16 - 1) {
                        i19 = i20;
                        break;
                    }
                    i19 = i20;
                }
                int[] iArr2 = this.lw3QOa;
                iArr2[i19] = i18;
                int i21 = i17 + 1;
                if (i21 > i11) {
                    break;
                }
                int i22 = iArr2[i21];
                while (true) {
                    int i23 = i21 - i15;
                    if (!yxejkub(this.lw3QOa[i23] + i12, i22 + i12)) {
                        break;
                    }
                    int[] iArr3 = this.lw3QOa;
                    iArr3[i21] = iArr3[i23];
                    if (i23 <= i16 - 1) {
                        i21 = i23;
                        break;
                    }
                    i21 = i23;
                }
                int[] iArr4 = this.lw3QOa;
                iArr4[i21] = i22;
                int i24 = i17 + 2;
                if (i24 > i11) {
                    break;
                }
                int i25 = iArr4[i24];
                while (true) {
                    int i26 = i24 - i15;
                    if (!yxejkub(this.lw3QOa[i26] + i12, i25 + i12)) {
                        break;
                    }
                    int[] iArr5 = this.lw3QOa;
                    iArr5[i24] = iArr5[i26];
                    if (i26 <= i16 - 1) {
                        i24 = i26;
                        break;
                    }
                    i24 = i26;
                }
                this.lw3QOa[i24] = i25;
                i17 += 3;
                if (this.lxTJQA > this.c7YX1WU9 && this.unpHX) {
                    return;
                }
            }
        }
    }

    public void finalize() throws Throwable {
        close();
        super.finalize();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        super.flush();
        this.gWHlGdCk.flush();
    }

    public final void gOqrBax() throws IOException {
        int i10;
        if (this.vo5p9AUA >= this.rNBr2J6) {
            q1ORKN();
            oyaOvpOs();
            gOqrBax();
            return;
        }
        this.i2VlO[this.egwiL] = true;
        int i11 = 0;
        while (true) {
            i10 = this.hPPIn;
            if (i11 >= i10) {
                break;
            }
            this.dNE3s.eLbhX59K((char) this.egwiL);
            i11++;
        }
        if (i10 == 1) {
            int i12 = this.vo5p9AUA;
            this.vo5p9AUA = i12 + 1;
            this.sRtu3PUY[i12 + 2] = (char) this.egwiL;
            return;
        }
        if (i10 == 2) {
            int i13 = this.vo5p9AUA;
            this.vo5p9AUA = i13 + 1;
            char[] cArr = this.sRtu3PUY;
            int i14 = this.egwiL;
            cArr[i13 + 2] = (char) i14;
            this.vo5p9AUA = i13 + 2;
            cArr[i13 + 3] = (char) i14;
            return;
        }
        if (i10 == 3) {
            int i15 = this.vo5p9AUA;
            this.vo5p9AUA = i15 + 1;
            char[] cArr2 = this.sRtu3PUY;
            int i16 = this.egwiL;
            cArr2[i15 + 2] = (char) i16;
            this.vo5p9AUA = i15 + 2;
            cArr2[i15 + 3] = (char) i16;
            this.vo5p9AUA = i15 + 3;
            cArr2[i15 + 4] = (char) i16;
            return;
        }
        this.i2VlO[i10 - 4] = true;
        int i17 = this.vo5p9AUA;
        this.vo5p9AUA = i17 + 1;
        char[] cArr3 = this.sRtu3PUY;
        int i18 = this.egwiL;
        cArr3[i17 + 2] = (char) i18;
        this.vo5p9AUA = i17 + 2;
        cArr3[i17 + 3] = (char) i18;
        this.vo5p9AUA = i17 + 3;
        cArr3[i17 + 4] = (char) i18;
        this.vo5p9AUA = i17 + 4;
        cArr3[i17 + 5] = (char) i18;
        this.vo5p9AUA = i17 + 5;
        cArr3[i17 + 6] = (char) (i10 - 4);
    }

    public final void jAM6dcNA(int[] iArr, char[] cArr, int i10, int i11, int i12) {
        int i13 = 0;
        while (i10 <= i11) {
            for (int i14 = 0; i14 < i12; i14++) {
                if (cArr[i14] == i10) {
                    iArr[i14] = i13;
                    i13++;
                }
            }
            i13 <<= 1;
            i10++;
        }
    }

    public final void jdF33N() throws IOException {
        osx7Pl0E(24, this.gmzPK);
        rJCQt16();
        f4bPf();
    }

    public final void oZ7qYn(int i10) throws IOException {
        zPJpxWz(8, (i10 >> 24) & 255);
        zPJpxWz(8, (i10 >> 16) & 255);
        zPJpxWz(8, (i10 >> 8) & 255);
        zPJpxWz(8, i10 & 255);
    }

    public final void osx7Pl0E(int i10, int i11) throws IOException {
        zPJpxWz(i10, i11);
    }

    public final void qLLw0g() {
        this.c7YX1WU9 = this.aunfN * this.vo5p9AUA;
        this.lxTJQA = 0;
        this.xINpNt2d = false;
        this.unpHX = true;
        bsO5Vo();
        if (this.lxTJQA > this.c7YX1WU9 && this.unpHX) {
            egsKh();
            this.lxTJQA = 0;
            this.c7YX1WU9 = 0;
            this.xINpNt2d = true;
            this.unpHX = false;
            bsO5Vo();
        }
        this.gmzPK = -1;
        for (int i10 = 0; i10 <= this.vo5p9AUA; i10++) {
            if (this.lw3QOa[i10] == 0) {
                this.gmzPK = i10;
                break;
            }
        }
        if (this.gmzPK == -1) {
            gA0EO();
        }
    }

    public final void rJCQt16() {
        char[] cArr = new char[256];
        mK94T();
        int i10 = this.zigsCJW + 1;
        for (int i11 = 0; i11 <= i10; i11++) {
            this.gzG2nSGx[i11] = 0;
        }
        for (int i12 = 0; i12 < this.zigsCJW; i12++) {
            cArr[i12] = (char) i12;
        }
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 <= this.vo5p9AUA; i15++) {
            char c10 = this.bBHqyf[this.sRtu3PUY[this.lw3QOa[i15]]];
            char c11 = cArr[0];
            int i16 = 0;
            while (c10 != c11) {
                i16++;
                char c12 = cArr[i16];
                cArr[i16] = c11;
                c11 = c12;
            }
            cArr[0] = c11;
            if (i16 == 0) {
                i13++;
            } else {
                if (i13 > 0) {
                    int i17 = i13 - 1;
                    while (true) {
                        int i18 = i17 % 2;
                        if (i18 == 0) {
                            this.qLTwSRg[i14] = 0;
                            i14++;
                            int[] iArr = this.gzG2nSGx;
                            iArr[0] = iArr[0] + 1;
                        } else if (i18 == 1) {
                            this.qLTwSRg[i14] = 1;
                            i14++;
                            int[] iArr2 = this.gzG2nSGx;
                            iArr2[1] = iArr2[1] + 1;
                        }
                        if (i17 < 2) {
                            break;
                        } else {
                            i17 = (i17 - 2) / 2;
                        }
                    }
                    i13 = 0;
                }
                int i19 = i16 + 1;
                this.qLTwSRg[i14] = (short) i19;
                i14++;
                int[] iArr3 = this.gzG2nSGx;
                iArr3[i19] = iArr3[i19] + 1;
            }
        }
        if (i13 > 0) {
            int i20 = i13 - 1;
            while (true) {
                int i21 = i20 % 2;
                if (i21 == 0) {
                    this.qLTwSRg[i14] = 0;
                    i14++;
                    int[] iArr4 = this.gzG2nSGx;
                    iArr4[0] = iArr4[0] + 1;
                } else if (i21 == 1) {
                    this.qLTwSRg[i14] = 1;
                    i14++;
                    int[] iArr5 = this.gzG2nSGx;
                    iArr5[1] = iArr5[1] + 1;
                }
                if (i20 < 2) {
                    break;
                } else {
                    i20 = (i20 - 2) / 2;
                }
            }
        }
        this.qLTwSRg[i14] = (short) i10;
        int[] iArr6 = this.gzG2nSGx;
        iArr6[i10] = iArr6[i10] + 1;
        this.nhkrxQ = i14 + 1;
    }

    public final void rjljd6i(OutputStream outputStream) {
        this.gWHlGdCk = outputStream;
        this.pz7TsV = 0;
        this.vskcqLTQ = 0;
        this.fdmP9GD = 0;
    }

    public final void rrOpSI(int i10, int i11, int i12) {
        while (i12 > 0) {
            int[] iArr = this.lw3QOa;
            int i13 = iArr[i10];
            iArr[i10] = iArr[i11];
            iArr[i11] = i13;
            i10++;
            i11++;
            i12--;
        }
    }

    public final void uTIfLNK0() throws IOException {
        dUI84(23);
        dUI84(114);
        dUI84(69);
        dUI84(56);
        dUI84(80);
        dUI84(144);
        oZ7qYn(this.tsE7SX);
        ivfTYNl();
    }

    public void uYRSwDm() throws IOException {
        if (this.njNibPNp) {
            return;
        }
        if (this.hPPIn > 0) {
            gOqrBax();
        }
        this.egwiL = -1;
        q1ORKN();
        uTIfLNK0();
        this.njNibPNp = true;
        flush();
    }

    @Override // java.io.OutputStream
    public void write(int i10) throws IOException {
        int i11 = (i10 + 256) % 256;
        int i12 = this.egwiL;
        if (i12 == -1) {
            this.egwiL = i11;
            this.hPPIn++;
            return;
        }
        if (i12 != i11) {
            gOqrBax();
            this.hPPIn = 1;
            this.egwiL = i11;
            return;
        }
        int i13 = this.hPPIn + 1;
        this.hPPIn = i13;
        if (i13 > 254) {
            gOqrBax();
            this.egwiL = -1;
            this.hPPIn = 0;
        }
    }

    public final boolean yxejkub(int i10, int i11) {
        char[] cArr = this.sRtu3PUY;
        char c10 = cArr[i10 + 1];
        char c11 = cArr[i11 + 1];
        if (c10 != c11) {
            return c10 > c11;
        }
        char c12 = cArr[i10 + 2];
        char c13 = cArr[i11 + 2];
        if (c12 != c13) {
            return c12 > c13;
        }
        char c14 = cArr[i10 + 3];
        char c15 = cArr[i11 + 3];
        if (c14 != c15) {
            return c14 > c15;
        }
        char c16 = cArr[i10 + 4];
        char c17 = cArr[i11 + 4];
        if (c16 != c17) {
            return c16 > c17;
        }
        char c18 = cArr[i10 + 5];
        char c19 = cArr[i11 + 5];
        if (c18 != c19) {
            return c18 > c19;
        }
        int i12 = i10 + 6;
        char c20 = cArr[i12];
        int i13 = i11 + 6;
        char c21 = cArr[i13];
        if (c20 != c21) {
            return c20 > c21;
        }
        int i14 = this.vo5p9AUA + 1;
        do {
            char[] cArr2 = this.sRtu3PUY;
            int i15 = i12 + 1;
            char c22 = cArr2[i15];
            int i16 = i13 + 1;
            char c23 = cArr2[i16];
            if (c22 != c23) {
                return c22 > c23;
            }
            int[] iArr = this.ytgMq;
            int i17 = iArr[i12];
            int i18 = iArr[i13];
            if (i17 != i18) {
                return i17 > i18;
            }
            int i19 = i12 + 2;
            char c24 = cArr2[i19];
            int i20 = i13 + 2;
            char c25 = cArr2[i20];
            if (c24 != c25) {
                return c24 > c25;
            }
            int i21 = iArr[i15];
            int i22 = iArr[i16];
            if (i21 != i22) {
                return i21 > i22;
            }
            int i23 = i12 + 3;
            char c26 = cArr2[i23];
            int i24 = i13 + 3;
            char c27 = cArr2[i24];
            if (c26 != c27) {
                return c26 > c27;
            }
            int i25 = iArr[i19];
            int i26 = iArr[i20];
            if (i25 != i26) {
                return i25 > i26;
            }
            i12 += 4;
            char c28 = cArr2[i12];
            i13 += 4;
            char c29 = cArr2[i13];
            if (c28 != c29) {
                return c28 > c29;
            }
            int i27 = iArr[i23];
            int i28 = iArr[i24];
            if (i27 != i28) {
                return i27 > i28;
            }
            int i29 = this.vo5p9AUA;
            if (i12 > i29) {
                i12 = (i12 - i29) - 1;
            }
            if (i13 > i29) {
                i13 = (i13 - i29) - 1;
            }
            i14 -= 4;
            this.lxTJQA++;
        } while (i14 >= 0);
        return false;
    }

    public final void z3luKc(int i10, int i11, int i12) {
        AAnYcst[] aAnYcstArr = new AAnYcst[1000];
        for (int i13 = 0; i13 < 1000; i13++) {
            aAnYcstArr[i13] = new AAnYcst();
        }
        AAnYcst aAnYcst = aAnYcstArr[0];
        aAnYcst.eszJ2B0a = i10;
        aAnYcst.aXYSYCVY = i11;
        aAnYcst.eLbhX59K = i12;
        int i14 = 1;
        while (i14 > 0) {
            if (i14 >= 1000) {
                gA0EO();
            }
            int i15 = i14 - 1;
            AAnYcst aAnYcst2 = aAnYcstArr[i15];
            int i16 = aAnYcst2.eszJ2B0a;
            int i17 = aAnYcst2.aXYSYCVY;
            int i18 = aAnYcst2.eLbhX59K;
            if (i17 - i16 < 20 || i18 > 10) {
                fIz14cTt(i16, i17, i18);
                if (this.lxTJQA > this.c7YX1WU9 && this.unpHX) {
                    return;
                } else {
                    i14 = i15;
                }
            } else {
                char[] cArr = this.sRtu3PUY;
                int[] iArr = this.lw3QOa;
                char cETQUrp = eTQUrp(cArr[iArr[i16] + i18 + 1], cArr[iArr[i17] + i18 + 1], cArr[iArr[(i16 + i17) >> 1] + i18 + 1]);
                int i19 = i16;
                int i20 = i19;
                int i21 = i17;
                int i22 = i21;
                while (true) {
                    if (i19 <= i21) {
                        char[] cArr2 = this.sRtu3PUY;
                        int[] iArr2 = this.lw3QOa;
                        int i23 = iArr2[i19];
                        int i24 = cArr2[(i23 + i18) + 1] - cETQUrp;
                        if (i24 == 0) {
                            iArr2[i19] = iArr2[i20];
                            iArr2[i20] = i23;
                            i20++;
                        } else if (i24 > 0) {
                        }
                        i19++;
                    }
                    while (i19 <= i21) {
                        char[] cArr3 = this.sRtu3PUY;
                        int[] iArr3 = this.lw3QOa;
                        int i25 = iArr3[i21];
                        int i26 = cArr3[(i25 + i18) + 1] - cETQUrp;
                        if (i26 != 0) {
                            if (i26 < 0) {
                                break;
                            }
                        } else {
                            iArr3[i21] = iArr3[i22];
                            iArr3[i22] = i25;
                            i22--;
                        }
                        i21--;
                    }
                    if (i19 > i21) {
                        break;
                    }
                    int[] iArr4 = this.lw3QOa;
                    int i27 = iArr4[i19];
                    iArr4[i19] = iArr4[i21];
                    iArr4[i21] = i27;
                    i19++;
                    i21--;
                }
                if (i22 < i20) {
                    AAnYcst aAnYcst3 = aAnYcstArr[i15];
                    aAnYcst3.eszJ2B0a = i16;
                    aAnYcst3.aXYSYCVY = i17;
                    aAnYcst3.eLbhX59K = i18 + 1;
                } else {
                    int i28 = i20 - i16;
                    int i29 = i19 - i20;
                    if (i28 >= i29) {
                        i28 = i29;
                    }
                    rrOpSI(i16, i19 - i28, i28);
                    int i30 = i17 - i22;
                    int i31 = i22 - i21;
                    if (i30 >= i31) {
                        i30 = i31;
                    }
                    rrOpSI(i19, (i17 - i30) + 1, i30);
                    int i32 = (i19 + i16) - i20;
                    int i33 = i17 - i31;
                    AAnYcst aAnYcst4 = aAnYcstArr[i15];
                    aAnYcst4.eszJ2B0a = i16;
                    aAnYcst4.aXYSYCVY = i32 - 1;
                    aAnYcst4.eLbhX59K = i18;
                    AAnYcst aAnYcst5 = aAnYcstArr[i14];
                    aAnYcst5.eszJ2B0a = i32;
                    aAnYcst5.aXYSYCVY = i33;
                    aAnYcst5.eLbhX59K = i18 + 1;
                    AAnYcst aAnYcst6 = aAnYcstArr[i14 + 1];
                    aAnYcst6.eszJ2B0a = i33 + 1;
                    aAnYcst6.aXYSYCVY = i17;
                    aAnYcst6.eLbhX59K = i18;
                    i14 += 2;
                }
            }
        }
    }

    public final void zPJpxWz(int i10, int i11) throws IOException {
        while (true) {
            int i12 = this.pz7TsV;
            if (i12 < 8) {
                this.vskcqLTQ = (i11 << ((32 - i12) - i10)) | this.vskcqLTQ;
                this.pz7TsV = i12 + i10;
                return;
            } else {
                this.gWHlGdCk.write(this.vskcqLTQ >> 24);
                this.vskcqLTQ <<= 8;
                this.pz7TsV -= 8;
                this.fdmP9GD++;
            }
        }
    }

    public RFQ3AA8(OutputStream outputStream, int i10) throws IOException {
        this.dNE3s = new LNd998w();
        this.i2VlO = new boolean[256];
        this.ca3iT = new char[256];
        this.bBHqyf = new char[256];
        this.xnFvJEz = new char[18002];
        this.cOkM2 = new char[18002];
        this.gzG2nSGx = new int[258];
        this.egwiL = -1;
        this.hPPIn = 0;
        this.tEbMphw = false;
        this.mmRtg = new int[]{1, 4, 13, 40, 121, 364, 1093, 3280, 9841, 29524, 88573, 265720, 797161, 2391484};
        this.sRtu3PUY = null;
        this.ytgMq = null;
        this.lw3QOa = null;
        this.kEFka3 = null;
        outputStream.write(66);
        outputStream.write(90);
        rjljd6i(outputStream);
        this.aunfN = 50;
        i10 = i10 > 9 ? 9 : i10;
        this.zYD7SXW6 = i10 >= 1 ? i10 : 1;
        eszJ2B0a();
        n84TFkA9();
        oyaOvpOs();
    }
}
