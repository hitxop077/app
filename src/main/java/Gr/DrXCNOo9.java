package Gr;

/* JADX INFO: loaded from: classes5.dex */
public class DrXCNOo9 implements org.bouncycastle.crypto.N1vNRFSd {
    public static int[] oZ7qYn;
    public static int[] qLLw0g;
    public static int[] rjljd6i;
    public static int[] zPJpxWz;
    public int aXYSYCVY;
    public boolean dUI84;
    public long[] eLbhX59K;
    public int eszJ2B0a;
    public long[] ivfTYNl;
    public LNd998w osx7Pl0E;
    public long[] zDWsfFRp;

    public static final class AAnYcst extends LNd998w {
        public AAnYcst(long[] jArr, long[] jArr2) {
            super(jArr, jArr2);
        }

        @Override // Gr.DrXCNOo9.LNd998w
        public void aXYSYCVY(long[] jArr, long[] jArr2) {
            long[] jArr3 = this.aXYSYCVY;
            long[] jArr4 = this.eszJ2B0a;
            int[] iArr = DrXCNOo9.zPJpxWz;
            int[] iArr2 = DrXCNOo9.qLLw0g;
            if (jArr3.length != 9) {
                throw new IllegalArgumentException();
            }
            if (jArr4.length != 5) {
                throw new IllegalArgumentException();
            }
            long j10 = jArr[0];
            boolean z10 = true;
            long j11 = jArr[1];
            long j12 = jArr[2];
            char c10 = 3;
            long j13 = jArr[3];
            long j14 = j10 + jArr3[0];
            long j15 = j11 + jArr3[1] + jArr4[0];
            int i10 = 1;
            long j16 = j12 + jArr3[2] + jArr4[1];
            long j17 = j13 + jArr3[3];
            while (i10 < 18) {
                int i11 = iArr[i10];
                int i12 = iArr2[i10];
                long j18 = j14 + j15;
                boolean z11 = z10;
                long jQLLw0g = DrXCNOo9.qLLw0g(j15, 14, j18);
                long j19 = j16 + j17;
                long jQLLw0g2 = DrXCNOo9.qLLw0g(j17, 16, j19);
                long[] jArr5 = jArr3;
                long j20 = j18 + jQLLw0g2;
                long jQLLw0g3 = DrXCNOo9.qLLw0g(jQLLw0g2, 52, j20);
                long j21 = j19 + jQLLw0g;
                long jQLLw0g4 = DrXCNOo9.qLLw0g(jQLLw0g, 57, j21);
                long j22 = j20 + jQLLw0g4;
                long jQLLw0g5 = DrXCNOo9.qLLw0g(jQLLw0g4, 23, j22);
                long j23 = j21 + jQLLw0g3;
                long jQLLw0g6 = DrXCNOo9.qLLw0g(jQLLw0g3, 40, j23);
                long j24 = j22 + jQLLw0g6;
                long jQLLw0g7 = DrXCNOo9.qLLw0g(jQLLw0g6, 5, j24);
                long j25 = j23 + jQLLw0g5;
                long jQLLw0g8 = DrXCNOo9.qLLw0g(jQLLw0g5, 37, j25);
                long j26 = j24 + jArr5[i11];
                int i13 = i11 + 1;
                long j27 = jQLLw0g8 + jArr5[i13] + jArr4[i12];
                int i14 = i11 + 2;
                int i15 = i12 + 1;
                long j28 = j25 + jArr5[i14] + jArr4[i15];
                int i16 = i11 + 3;
                long j29 = i10;
                long j30 = jQLLw0g7 + jArr5[i16] + j29;
                long j31 = j26 + j27;
                long jQLLw0g9 = DrXCNOo9.qLLw0g(j27, 25, j31);
                long j32 = j28 + j30;
                long jQLLw0g10 = DrXCNOo9.qLLw0g(j30, 33, j32);
                long j33 = j31 + jQLLw0g10;
                long jQLLw0g11 = DrXCNOo9.qLLw0g(jQLLw0g10, 46, j33);
                long j34 = j32 + jQLLw0g9;
                long jQLLw0g12 = DrXCNOo9.qLLw0g(jQLLw0g9, 12, j34);
                long j35 = j33 + jQLLw0g12;
                long jQLLw0g13 = DrXCNOo9.qLLw0g(jQLLw0g12, 58, j35);
                long j36 = j34 + jQLLw0g11;
                long jQLLw0g14 = DrXCNOo9.qLLw0g(jQLLw0g11, 22, j36);
                long j37 = j35 + jQLLw0g14;
                long jQLLw0g15 = DrXCNOo9.qLLw0g(jQLLw0g14, 32, j37);
                long j38 = j36 + jQLLw0g13;
                long jQLLw0g16 = DrXCNOo9.qLLw0g(jQLLw0g13, 32, j38);
                long j39 = j37 + jArr5[i13];
                long j40 = jQLLw0g16 + jArr5[i14] + jArr4[i15];
                j16 = j38 + jArr5[i16] + jArr4[i12 + 2];
                j17 = jQLLw0g15 + jArr5[i11 + 4] + j29 + 1;
                i10 += 2;
                j15 = j40;
                z10 = z11;
                c10 = c10;
                j14 = j39;
                jArr3 = jArr5;
            }
            jArr2[0] = j14;
            jArr2[z10 ? 1 : 0] = j15;
            jArr2[2] = j16;
            jArr2[c10] = j17;
        }

        @Override // Gr.DrXCNOo9.LNd998w
        public void eszJ2B0a(long[] jArr, long[] jArr2) {
            long[] jArr3 = this.aXYSYCVY;
            long[] jArr4 = this.eszJ2B0a;
            int[] iArr = DrXCNOo9.zPJpxWz;
            int[] iArr2 = DrXCNOo9.qLLw0g;
            if (jArr3.length != 9) {
                throw new IllegalArgumentException();
            }
            if (jArr4.length != 5) {
                throw new IllegalArgumentException();
            }
            long j10 = jArr[0];
            int i10 = 1;
            long j11 = jArr[1];
            char c10 = 2;
            long j12 = jArr[2];
            long jUYRSwDm = jArr[3];
            int i11 = 17;
            while (i11 >= i10) {
                int i12 = iArr[i11];
                int i13 = iArr2[i11];
                int i14 = i12 + 1;
                long j13 = j10 - jArr3[i14];
                int i15 = i12 + 2;
                int i16 = i13 + 1;
                long j14 = j11 - (jArr3[i15] + jArr4[i16]);
                int i17 = i12 + 3;
                long j15 = j12 - (jArr3[i17] + jArr4[i13 + 2]);
                int i18 = i10;
                long j16 = i11;
                char c11 = c10;
                long jUYRSwDm2 = DrXCNOo9.uYRSwDm(jUYRSwDm - ((jArr3[i12 + 4] + j16) + 1), 32, j13);
                long j17 = j13 - jUYRSwDm2;
                long[] jArr5 = jArr3;
                long jUYRSwDm3 = DrXCNOo9.uYRSwDm(j14, 32, j15);
                long j18 = j15 - jUYRSwDm3;
                long[] jArr6 = jArr4;
                long jUYRSwDm4 = DrXCNOo9.uYRSwDm(jUYRSwDm3, 58, j17);
                long j19 = j17 - jUYRSwDm4;
                long jUYRSwDm5 = DrXCNOo9.uYRSwDm(jUYRSwDm2, 22, j18);
                long j20 = j18 - jUYRSwDm5;
                long jUYRSwDm6 = DrXCNOo9.uYRSwDm(jUYRSwDm5, 46, j19);
                long j21 = j19 - jUYRSwDm6;
                long jUYRSwDm7 = DrXCNOo9.uYRSwDm(jUYRSwDm4, 12, j20);
                long j22 = j20 - jUYRSwDm7;
                long jUYRSwDm8 = DrXCNOo9.uYRSwDm(jUYRSwDm7, 25, j21);
                long jUYRSwDm9 = DrXCNOo9.uYRSwDm(jUYRSwDm6, 33, j22);
                long j23 = (j21 - jUYRSwDm8) - jArr5[i12];
                long j24 = jUYRSwDm8 - (jArr5[i14] + jArr6[i13]);
                long j25 = (j22 - jUYRSwDm9) - (jArr5[i15] + jArr6[i16]);
                long jUYRSwDm10 = DrXCNOo9.uYRSwDm(jUYRSwDm9 - (jArr5[i17] + j16), 5, j23);
                long j26 = j23 - jUYRSwDm10;
                long jUYRSwDm11 = DrXCNOo9.uYRSwDm(j24, 37, j25);
                long j27 = j25 - jUYRSwDm11;
                long jUYRSwDm12 = DrXCNOo9.uYRSwDm(jUYRSwDm11, 23, j26);
                long j28 = j26 - jUYRSwDm12;
                long jUYRSwDm13 = DrXCNOo9.uYRSwDm(jUYRSwDm10, 40, j27);
                long j29 = j27 - jUYRSwDm13;
                long jUYRSwDm14 = DrXCNOo9.uYRSwDm(jUYRSwDm13, 52, j28);
                long j30 = j28 - jUYRSwDm14;
                long jUYRSwDm15 = DrXCNOo9.uYRSwDm(jUYRSwDm12, 57, j29);
                long j31 = j29 - jUYRSwDm15;
                long jUYRSwDm16 = DrXCNOo9.uYRSwDm(jUYRSwDm15, 14, j30);
                jUYRSwDm = DrXCNOo9.uYRSwDm(jUYRSwDm14, 16, j31);
                j12 = j31 - jUYRSwDm;
                i11 -= 2;
                j11 = jUYRSwDm16;
                i10 = i18;
                jArr3 = jArr5;
                c10 = c11;
                j10 = j30 - jUYRSwDm16;
                jArr4 = jArr6;
                iArr = iArr;
            }
            long[] jArr7 = jArr3;
            long[] jArr8 = jArr4;
            int i19 = i10;
            char c12 = c10;
            long j32 = j10 - jArr7[0];
            long j33 = j11 - (jArr7[i19] + jArr8[0]);
            long j34 = j12 - (jArr7[c12] + jArr8[i19]);
            long j35 = jUYRSwDm - jArr7[3];
            jArr2[0] = j32;
            jArr2[i19] = j33;
            jArr2[c12] = j34;
            jArr2[3] = j35;
        }
    }

    public static abstract class LNd998w {
        public final long[] aXYSYCVY;
        public final long[] eszJ2B0a;

        public LNd998w(long[] jArr, long[] jArr2) {
            this.aXYSYCVY = jArr;
            this.eszJ2B0a = jArr2;
        }

        public abstract void aXYSYCVY(long[] jArr, long[] jArr2);

        public abstract void eszJ2B0a(long[] jArr, long[] jArr2);
    }

    public static final class MY3jR extends LNd998w {
        public MY3jR(long[] jArr, long[] jArr2) {
            super(jArr, jArr2);
        }

        @Override // Gr.DrXCNOo9.LNd998w
        public void aXYSYCVY(long[] jArr, long[] jArr2) {
            long[] jArr3 = this.aXYSYCVY;
            long[] jArr4 = this.eszJ2B0a;
            int[] iArr = DrXCNOo9.rjljd6i;
            int[] iArr2 = DrXCNOo9.qLLw0g;
            if (jArr3.length != 33) {
                throw new IllegalArgumentException();
            }
            if (jArr4.length != 5) {
                throw new IllegalArgumentException();
            }
            long j10 = jArr[0];
            long j11 = jArr[1];
            long j12 = jArr[2];
            long j13 = jArr[3];
            long j14 = jArr[4];
            long j15 = jArr[5];
            long j16 = jArr[6];
            long j17 = jArr[7];
            long j18 = jArr[8];
            long j19 = jArr[9];
            long j20 = jArr[10];
            long j21 = jArr[11];
            int i10 = 9;
            long j22 = jArr[12];
            int i11 = 12;
            int i12 = 13;
            long j23 = jArr[13];
            long j24 = jArr[14];
            long j25 = jArr[15];
            long j26 = j10 + jArr3[0];
            long j27 = j11 + jArr3[1];
            long j28 = j12 + jArr3[2];
            long j29 = j13 + jArr3[3];
            long j30 = j14 + jArr3[4];
            long j31 = j15 + jArr3[5];
            long j32 = j16 + jArr3[6];
            long j33 = j17 + jArr3[7];
            long j34 = j18 + jArr3[8];
            long j35 = j19 + jArr3[9];
            long j36 = j20 + jArr3[10];
            long j37 = j21 + jArr3[11];
            long j38 = j22 + jArr3[12];
            long j39 = j23 + jArr3[13] + jArr4[0];
            long j40 = j24 + jArr3[14] + jArr4[1];
            long j41 = j31;
            long j42 = j33;
            long j43 = j35;
            long j44 = j37;
            long j45 = j39;
            long j46 = j25 + jArr3[15];
            long j47 = j30;
            long j48 = j26;
            long j49 = j29;
            int i13 = 1;
            while (i13 < 20) {
                int i14 = iArr[i13];
                int i15 = iArr2[i13];
                long j50 = j49;
                long j51 = j48 + j27;
                long jQLLw0g = DrXCNOo9.qLLw0g(j27, 24, j51);
                long j52 = j28 + j50;
                long jQLLw0g2 = DrXCNOo9.qLLw0g(j50, i12, j52);
                int i16 = i13;
                long j53 = j41;
                long j54 = j47 + j53;
                long jQLLw0g3 = DrXCNOo9.qLLw0g(j53, 8, j54);
                long[] jArr5 = jArr3;
                long j55 = j42;
                long j56 = j32 + j55;
                long[] jArr6 = jArr4;
                long jQLLw0g4 = DrXCNOo9.qLLw0g(j55, 47, j56);
                long j57 = j43;
                long j58 = j34 + j57;
                int[] iArr3 = iArr2;
                long jQLLw0g5 = DrXCNOo9.qLLw0g(j57, 8, j58);
                long j59 = j44;
                long j60 = j36 + j59;
                long jQLLw0g6 = DrXCNOo9.qLLw0g(j59, 17, j60);
                long j61 = j45;
                long j62 = j38 + j61;
                long jQLLw0g7 = DrXCNOo9.qLLw0g(j61, 22, j62);
                long j63 = j46;
                long j64 = j40 + j63;
                long jQLLw0g8 = DrXCNOo9.qLLw0g(j63, 37, j64);
                long j65 = j51 + jQLLw0g5;
                long jQLLw0g9 = DrXCNOo9.qLLw0g(jQLLw0g5, 38, j65);
                long j66 = j52 + jQLLw0g7;
                long jQLLw0g10 = DrXCNOo9.qLLw0g(jQLLw0g7, 19, j66);
                long j67 = j56 + jQLLw0g6;
                long jQLLw0g11 = DrXCNOo9.qLLw0g(jQLLw0g6, 10, j67);
                long j68 = j54 + jQLLw0g8;
                long jQLLw0g12 = DrXCNOo9.qLLw0g(jQLLw0g8, 55, j68);
                long j69 = j60 + jQLLw0g4;
                long jQLLw0g13 = DrXCNOo9.qLLw0g(jQLLw0g4, 49, j69);
                long j70 = j62 + jQLLw0g2;
                long jQLLw0g14 = DrXCNOo9.qLLw0g(jQLLw0g2, 18, j70);
                long j71 = j64 + jQLLw0g3;
                long jQLLw0g15 = DrXCNOo9.qLLw0g(jQLLw0g3, 23, j71);
                long j72 = j58 + jQLLw0g;
                long jQLLw0g16 = DrXCNOo9.qLLw0g(jQLLw0g, 52, j72);
                long j73 = j65 + jQLLw0g13;
                long jQLLw0g17 = DrXCNOo9.qLLw0g(jQLLw0g13, 33, j73);
                long j74 = j66 + jQLLw0g15;
                long jQLLw0g18 = DrXCNOo9.qLLw0g(jQLLw0g15, 4, j74);
                long j75 = j68 + jQLLw0g14;
                long jQLLw0g19 = DrXCNOo9.qLLw0g(jQLLw0g14, 51, j75);
                long j76 = j67 + jQLLw0g16;
                long jQLLw0g20 = DrXCNOo9.qLLw0g(jQLLw0g16, 13, j76);
                long j77 = j70 + jQLLw0g12;
                long jQLLw0g21 = DrXCNOo9.qLLw0g(jQLLw0g12, 34, j77);
                long j78 = j71 + jQLLw0g10;
                long jQLLw0g22 = DrXCNOo9.qLLw0g(jQLLw0g10, 41, j78);
                long j79 = j72 + jQLLw0g11;
                long jQLLw0g23 = DrXCNOo9.qLLw0g(jQLLw0g11, 59, j79);
                long j80 = j69 + jQLLw0g9;
                long jQLLw0g24 = DrXCNOo9.qLLw0g(jQLLw0g9, 17, j80);
                long j81 = j73 + jQLLw0g21;
                long jQLLw0g25 = DrXCNOo9.qLLw0g(jQLLw0g21, 5, j81);
                long j82 = j74 + jQLLw0g23;
                long jQLLw0g26 = DrXCNOo9.qLLw0g(jQLLw0g23, 20, j82);
                long j83 = j76 + jQLLw0g22;
                long jQLLw0g27 = DrXCNOo9.qLLw0g(jQLLw0g22, 48, j83);
                long j84 = j75 + jQLLw0g24;
                long jQLLw0g28 = DrXCNOo9.qLLw0g(jQLLw0g24, 41, j84);
                long j85 = j78 + jQLLw0g20;
                long jQLLw0g29 = DrXCNOo9.qLLw0g(jQLLw0g20, 47, j85);
                long j86 = j79 + jQLLw0g18;
                long jQLLw0g30 = DrXCNOo9.qLLw0g(jQLLw0g18, 28, j86);
                long j87 = j80 + jQLLw0g19;
                long jQLLw0g31 = DrXCNOo9.qLLw0g(jQLLw0g19, 16, j87);
                long j88 = j77 + jQLLw0g17;
                long jQLLw0g32 = DrXCNOo9.qLLw0g(jQLLw0g17, 25, j88);
                long j89 = j81 + jArr5[i14];
                int i17 = i14 + 1;
                long j90 = jQLLw0g29 + jArr5[i17];
                int i18 = i14 + 2;
                long j91 = j82 + jArr5[i18];
                int i19 = i14 + 3;
                long j92 = jQLLw0g31 + jArr5[i19];
                int i20 = i14 + 4;
                long j93 = j84 + jArr5[i20];
                int i21 = i14 + 5;
                long j94 = jQLLw0g30 + jArr5[i21];
                int i22 = i14 + 6;
                long j95 = j83 + jArr5[i22];
                int i23 = i14 + 7;
                long j96 = jQLLw0g32 + jArr5[i23];
                int i24 = i14 + 8;
                long j97 = j86 + jArr5[i24];
                int i25 = i14 + 9;
                long j98 = jQLLw0g28 + jArr5[i25];
                int i26 = i14 + 10;
                long j99 = j87 + jArr5[i26];
                int i27 = i14 + 11;
                long j100 = jQLLw0g26 + jArr5[i27];
                int i28 = i14 + 12;
                long j101 = j88 + jArr5[i28];
                int i29 = i14 + 13;
                long j102 = jQLLw0g27 + jArr5[i29] + jArr6[i15];
                int i30 = i14 + 14;
                int i31 = i15 + 1;
                long j103 = j85 + jArr5[i30] + jArr6[i31];
                int i32 = i14 + 15;
                long j104 = i16;
                long j105 = jQLLw0g25 + jArr5[i32] + j104;
                long j106 = j89 + j90;
                long jQLLw0g33 = DrXCNOo9.qLLw0g(j90, 41, j106);
                long j107 = j91 + j92;
                long jQLLw0g34 = DrXCNOo9.qLLw0g(j92, i10, j107);
                long j108 = j93 + j94;
                long jQLLw0g35 = DrXCNOo9.qLLw0g(j94, 37, j108);
                long j109 = j95 + j96;
                long jQLLw0g36 = DrXCNOo9.qLLw0g(j96, 31, j109);
                long j110 = j97 + j98;
                long jQLLw0g37 = DrXCNOo9.qLLw0g(j98, i11, j110);
                long j111 = j99 + j100;
                long jQLLw0g38 = DrXCNOo9.qLLw0g(j100, 47, j111);
                long j112 = j101 + j102;
                long jQLLw0g39 = DrXCNOo9.qLLw0g(j102, 44, j112);
                long j113 = j103 + j105;
                long jQLLw0g40 = DrXCNOo9.qLLw0g(j105, 30, j113);
                long j114 = j106 + jQLLw0g37;
                long jQLLw0g41 = DrXCNOo9.qLLw0g(jQLLw0g37, 16, j114);
                long j115 = j107 + jQLLw0g39;
                long jQLLw0g42 = DrXCNOo9.qLLw0g(jQLLw0g39, 34, j115);
                long j116 = j109 + jQLLw0g38;
                long jQLLw0g43 = DrXCNOo9.qLLw0g(jQLLw0g38, 56, j116);
                long j117 = j108 + jQLLw0g40;
                long jQLLw0g44 = DrXCNOo9.qLLw0g(jQLLw0g40, 51, j117);
                long j118 = j111 + jQLLw0g36;
                long jQLLw0g45 = DrXCNOo9.qLLw0g(jQLLw0g36, 4, j118);
                long j119 = j112 + jQLLw0g34;
                long jQLLw0g46 = DrXCNOo9.qLLw0g(jQLLw0g34, 53, j119);
                long j120 = j113 + jQLLw0g35;
                long jQLLw0g47 = DrXCNOo9.qLLw0g(jQLLw0g35, 42, j120);
                long j121 = j110 + jQLLw0g33;
                long jQLLw0g48 = DrXCNOo9.qLLw0g(jQLLw0g33, 41, j121);
                long j122 = j114 + jQLLw0g45;
                long jQLLw0g49 = DrXCNOo9.qLLw0g(jQLLw0g45, 31, j122);
                long j123 = j115 + jQLLw0g47;
                long jQLLw0g50 = DrXCNOo9.qLLw0g(jQLLw0g47, 44, j123);
                long j124 = j117 + jQLLw0g46;
                long jQLLw0g51 = DrXCNOo9.qLLw0g(jQLLw0g46, 47, j124);
                long j125 = j116 + jQLLw0g48;
                long jQLLw0g52 = DrXCNOo9.qLLw0g(jQLLw0g48, 46, j125);
                long j126 = j119 + jQLLw0g44;
                long jQLLw0g53 = DrXCNOo9.qLLw0g(jQLLw0g44, 19, j126);
                long j127 = j120 + jQLLw0g42;
                long jQLLw0g54 = DrXCNOo9.qLLw0g(jQLLw0g42, 42, j127);
                long j128 = j121 + jQLLw0g43;
                long jQLLw0g55 = DrXCNOo9.qLLw0g(jQLLw0g43, 44, j128);
                long j129 = j118 + jQLLw0g41;
                long jQLLw0g56 = DrXCNOo9.qLLw0g(jQLLw0g41, 25, j129);
                long j130 = j122 + jQLLw0g53;
                long jQLLw0g57 = DrXCNOo9.qLLw0g(jQLLw0g53, 9, j130);
                long j131 = j123 + jQLLw0g55;
                long jQLLw0g58 = DrXCNOo9.qLLw0g(jQLLw0g55, 48, j131);
                long j132 = j125 + jQLLw0g54;
                long jQLLw0g59 = DrXCNOo9.qLLw0g(jQLLw0g54, 35, j132);
                long j133 = j124 + jQLLw0g56;
                long jQLLw0g60 = DrXCNOo9.qLLw0g(jQLLw0g56, 52, j133);
                long j134 = j127 + jQLLw0g52;
                long jQLLw0g61 = DrXCNOo9.qLLw0g(jQLLw0g52, 23, j134);
                long j135 = j128 + jQLLw0g50;
                long jQLLw0g62 = DrXCNOo9.qLLw0g(jQLLw0g50, 31, j135);
                long j136 = j129 + jQLLw0g51;
                long jQLLw0g63 = DrXCNOo9.qLLw0g(jQLLw0g51, 37, j136);
                long j137 = j126 + jQLLw0g49;
                long jQLLw0g64 = DrXCNOo9.qLLw0g(jQLLw0g49, 20, j137);
                long j138 = jArr5[i17] + j130;
                long j139 = jQLLw0g61 + jArr5[i18];
                long j140 = j131 + jArr5[i19];
                long j141 = jQLLw0g63 + jArr5[i20];
                long j142 = j133 + jArr5[i21];
                long j143 = jQLLw0g62 + jArr5[i22];
                long j144 = j132 + jArr5[i23];
                long j145 = jQLLw0g64 + jArr5[i24];
                long j146 = j135 + jArr5[i25];
                j43 = jQLLw0g60 + jArr5[i26];
                long j147 = j136 + jArr5[i27];
                j44 = jQLLw0g58 + jArr5[i28];
                long j148 = j137 + jArr5[i29];
                j45 = jQLLw0g59 + jArr5[i30] + jArr6[i31];
                j40 = j134 + jArr5[i32] + jArr6[i15 + 2];
                j46 = jQLLw0g57 + jArr5[i14 + 16] + j104 + 1;
                j42 = j145;
                j36 = j147;
                j32 = j144;
                j27 = j139;
                i13 = i16 + 2;
                j41 = j143;
                jArr3 = jArr5;
                j47 = j142;
                i10 = 9;
                i11 = 12;
                j48 = j138;
                j34 = j146;
                j28 = j140;
                j49 = j141;
                iArr2 = iArr3;
                i12 = 13;
                j38 = j148;
                jArr4 = jArr6;
                iArr = iArr;
            }
            jArr2[0] = j48;
            jArr2[1] = j27;
            jArr2[2] = j28;
            jArr2[3] = j49;
            jArr2[4] = j47;
            jArr2[5] = j41;
            jArr2[6] = j32;
            jArr2[7] = j42;
            jArr2[8] = j34;
            jArr2[9] = j43;
            jArr2[10] = j36;
            jArr2[11] = j44;
            jArr2[12] = j38;
            jArr2[13] = j45;
            jArr2[14] = j40;
            jArr2[15] = j46;
        }

        @Override // Gr.DrXCNOo9.LNd998w
        public void eszJ2B0a(long[] jArr, long[] jArr2) {
            long[] jArr3 = this.aXYSYCVY;
            long[] jArr4 = this.eszJ2B0a;
            int[] iArr = DrXCNOo9.rjljd6i;
            int[] iArr2 = DrXCNOo9.qLLw0g;
            if (jArr3.length != 33) {
                throw new IllegalArgumentException();
            }
            if (jArr4.length != 5) {
                throw new IllegalArgumentException();
            }
            long j10 = jArr[0];
            int i10 = 1;
            long j11 = jArr[1];
            long j12 = jArr[2];
            long j13 = jArr[3];
            long j14 = jArr[4];
            long j15 = jArr[5];
            long j16 = jArr[6];
            long j17 = jArr[7];
            long j18 = jArr[8];
            int i11 = 9;
            long j19 = jArr[9];
            long j20 = jArr[10];
            long j21 = jArr[11];
            long j22 = jArr[12];
            long jUYRSwDm = jArr[13];
            long j23 = jArr[14];
            long jUYRSwDm2 = jArr[15];
            int i12 = 19;
            while (i12 >= i10) {
                int i13 = iArr[i12];
                int i14 = iArr2[i12];
                int i15 = i13 + 1;
                long j24 = j10 - jArr3[i15];
                int i16 = i13 + 2;
                long j25 = j11 - jArr3[i16];
                int i17 = i13 + 3;
                long j26 = j12 - jArr3[i17];
                int i18 = i13 + 4;
                long j27 = j13 - jArr3[i18];
                int i19 = i13 + 5;
                int i20 = i10;
                long j28 = j14 - jArr3[i19];
                int i21 = i13 + 6;
                long[] jArr5 = jArr3;
                long j29 = j15 - jArr3[i21];
                int i22 = i13 + 7;
                long[] jArr6 = jArr4;
                long j30 = j16 - jArr5[i22];
                int i23 = i13 + 8;
                int[] iArr3 = iArr2;
                long j31 = j17 - jArr5[i23];
                int i24 = i13 + 9;
                long j32 = j18 - jArr5[i24];
                int i25 = i13 + 10;
                long j33 = j19 - jArr5[i25];
                int i26 = i13 + 11;
                long j34 = j20 - jArr5[i26];
                int i27 = i13 + 12;
                long j35 = j21 - jArr5[i27];
                int i28 = i13 + 13;
                long j36 = j22 - jArr5[i28];
                int i29 = i13 + 14;
                int i30 = i14 + 1;
                long j37 = jUYRSwDm - (jArr5[i29] + jArr6[i30]);
                int i31 = i13 + 15;
                long j38 = j23 - (jArr5[i31] + jArr6[i14 + 2]);
                long j39 = i12;
                long jUYRSwDm3 = DrXCNOo9.uYRSwDm(jUYRSwDm2 - ((jArr5[i13 + 16] + j39) + 1), i11, j24);
                long j40 = j24 - jUYRSwDm3;
                long jUYRSwDm4 = DrXCNOo9.uYRSwDm(j35, 48, j26);
                long j41 = j26 - jUYRSwDm4;
                long jUYRSwDm5 = DrXCNOo9.uYRSwDm(j37, 35, j30);
                long j42 = j30 - jUYRSwDm5;
                long jUYRSwDm6 = DrXCNOo9.uYRSwDm(j33, 52, j28);
                long j43 = j28 - jUYRSwDm6;
                long jUYRSwDm7 = DrXCNOo9.uYRSwDm(j25, 23, j38);
                long j44 = j38 - jUYRSwDm7;
                long jUYRSwDm8 = DrXCNOo9.uYRSwDm(j29, 31, j32);
                long j45 = j32 - jUYRSwDm8;
                long jUYRSwDm9 = DrXCNOo9.uYRSwDm(j27, 37, j34);
                long j46 = j34 - jUYRSwDm9;
                long jUYRSwDm10 = DrXCNOo9.uYRSwDm(j31, 20, j36);
                long j47 = j36 - jUYRSwDm10;
                long jUYRSwDm11 = DrXCNOo9.uYRSwDm(jUYRSwDm10, 31, j40);
                long j48 = j40 - jUYRSwDm11;
                long jUYRSwDm12 = DrXCNOo9.uYRSwDm(jUYRSwDm8, 44, j41);
                long j49 = j41 - jUYRSwDm12;
                long jUYRSwDm13 = DrXCNOo9.uYRSwDm(jUYRSwDm9, 47, j43);
                long j50 = j43 - jUYRSwDm13;
                long jUYRSwDm14 = DrXCNOo9.uYRSwDm(jUYRSwDm7, 46, j42);
                long j51 = j42 - jUYRSwDm14;
                long jUYRSwDm15 = DrXCNOo9.uYRSwDm(jUYRSwDm3, 19, j47);
                long j52 = j47 - jUYRSwDm15;
                long jUYRSwDm16 = DrXCNOo9.uYRSwDm(jUYRSwDm5, 42, j44);
                long j53 = j44 - jUYRSwDm16;
                long jUYRSwDm17 = DrXCNOo9.uYRSwDm(jUYRSwDm4, 44, j45);
                long j54 = j45 - jUYRSwDm17;
                long jUYRSwDm18 = DrXCNOo9.uYRSwDm(jUYRSwDm6, 25, j46);
                long j55 = j46 - jUYRSwDm18;
                long jUYRSwDm19 = DrXCNOo9.uYRSwDm(jUYRSwDm18, 16, j48);
                long j56 = j48 - jUYRSwDm19;
                long jUYRSwDm20 = DrXCNOo9.uYRSwDm(jUYRSwDm16, 34, j49);
                long j57 = j49 - jUYRSwDm20;
                long jUYRSwDm21 = DrXCNOo9.uYRSwDm(jUYRSwDm17, 56, j51);
                long j58 = j51 - jUYRSwDm21;
                long jUYRSwDm22 = DrXCNOo9.uYRSwDm(jUYRSwDm15, 51, j50);
                long j59 = j50 - jUYRSwDm22;
                long jUYRSwDm23 = DrXCNOo9.uYRSwDm(jUYRSwDm11, 4, j55);
                long j60 = j55 - jUYRSwDm23;
                long jUYRSwDm24 = DrXCNOo9.uYRSwDm(jUYRSwDm13, 53, j52);
                long j61 = j52 - jUYRSwDm24;
                long jUYRSwDm25 = DrXCNOo9.uYRSwDm(jUYRSwDm12, 42, j53);
                long j62 = j53 - jUYRSwDm25;
                long jUYRSwDm26 = DrXCNOo9.uYRSwDm(jUYRSwDm14, 41, j54);
                long j63 = j54 - jUYRSwDm26;
                long jUYRSwDm27 = DrXCNOo9.uYRSwDm(jUYRSwDm26, 41, j56);
                long j64 = j56 - jUYRSwDm27;
                long jUYRSwDm28 = DrXCNOo9.uYRSwDm(jUYRSwDm24, 9, j57);
                long jUYRSwDm29 = DrXCNOo9.uYRSwDm(jUYRSwDm25, 37, j59);
                long j65 = j59 - jUYRSwDm29;
                long jUYRSwDm30 = DrXCNOo9.uYRSwDm(jUYRSwDm23, 31, j58);
                long j66 = j58 - jUYRSwDm30;
                long jUYRSwDm31 = DrXCNOo9.uYRSwDm(jUYRSwDm19, 12, j63);
                long j67 = j63 - jUYRSwDm31;
                long jUYRSwDm32 = DrXCNOo9.uYRSwDm(jUYRSwDm21, 47, j60);
                long j68 = j60 - jUYRSwDm32;
                long jUYRSwDm33 = DrXCNOo9.uYRSwDm(jUYRSwDm20, 44, j61);
                long j69 = j61 - jUYRSwDm33;
                long jUYRSwDm34 = DrXCNOo9.uYRSwDm(jUYRSwDm22, 30, j62);
                long j70 = j62 - jUYRSwDm34;
                long j71 = j64 - jArr5[i13];
                long j72 = jUYRSwDm27 - jArr5[i15];
                long j73 = (j57 - jUYRSwDm28) - jArr5[i16];
                long j74 = jUYRSwDm28 - jArr5[i17];
                long j75 = j65 - jArr5[i18];
                long j76 = jUYRSwDm29 - jArr5[i19];
                long j77 = j66 - jArr5[i21];
                long j78 = jUYRSwDm30 - jArr5[i22];
                long j79 = j67 - jArr5[i23];
                long j80 = jUYRSwDm31 - jArr5[i24];
                long j81 = j68 - jArr5[i25];
                long j82 = jUYRSwDm32 - jArr5[i26];
                long j83 = j69 - jArr5[i27];
                long j84 = jUYRSwDm33 - (jArr5[i28] + jArr6[i14]);
                long j85 = j70 - (jArr5[i29] + jArr6[i30]);
                long jUYRSwDm35 = DrXCNOo9.uYRSwDm(jUYRSwDm34 - (jArr5[i31] + j39), 5, j71);
                long j86 = j71 - jUYRSwDm35;
                long jUYRSwDm36 = DrXCNOo9.uYRSwDm(j82, 20, j73);
                long j87 = j73 - jUYRSwDm36;
                long jUYRSwDm37 = DrXCNOo9.uYRSwDm(j84, 48, j77);
                long j88 = j77 - jUYRSwDm37;
                long jUYRSwDm38 = DrXCNOo9.uYRSwDm(j80, 41, j75);
                long j89 = j75 - jUYRSwDm38;
                long jUYRSwDm39 = DrXCNOo9.uYRSwDm(j72, 47, j85);
                long j90 = j85 - jUYRSwDm39;
                long jUYRSwDm40 = DrXCNOo9.uYRSwDm(j76, 28, j79);
                long j91 = j79 - jUYRSwDm40;
                long jUYRSwDm41 = DrXCNOo9.uYRSwDm(j74, 16, j81);
                long j92 = j81 - jUYRSwDm41;
                long jUYRSwDm42 = DrXCNOo9.uYRSwDm(j78, 25, j83);
                long j93 = j83 - jUYRSwDm42;
                long jUYRSwDm43 = DrXCNOo9.uYRSwDm(jUYRSwDm42, 33, j86);
                long j94 = j86 - jUYRSwDm43;
                long jUYRSwDm44 = DrXCNOo9.uYRSwDm(jUYRSwDm40, 4, j87);
                long j95 = j87 - jUYRSwDm44;
                long jUYRSwDm45 = DrXCNOo9.uYRSwDm(jUYRSwDm41, 51, j89);
                long j96 = j89 - jUYRSwDm45;
                long jUYRSwDm46 = DrXCNOo9.uYRSwDm(jUYRSwDm39, 13, j88);
                long j97 = j88 - jUYRSwDm46;
                long jUYRSwDm47 = DrXCNOo9.uYRSwDm(jUYRSwDm35, 34, j93);
                long j98 = j93 - jUYRSwDm47;
                long jUYRSwDm48 = DrXCNOo9.uYRSwDm(jUYRSwDm37, 41, j90);
                long j99 = j90 - jUYRSwDm48;
                long jUYRSwDm49 = DrXCNOo9.uYRSwDm(jUYRSwDm36, 59, j91);
                long j100 = j91 - jUYRSwDm49;
                long jUYRSwDm50 = DrXCNOo9.uYRSwDm(jUYRSwDm38, 17, j92);
                long j101 = j92 - jUYRSwDm50;
                long jUYRSwDm51 = DrXCNOo9.uYRSwDm(jUYRSwDm50, 38, j94);
                long j102 = j94 - jUYRSwDm51;
                long jUYRSwDm52 = DrXCNOo9.uYRSwDm(jUYRSwDm48, 19, j95);
                long j103 = j95 - jUYRSwDm52;
                long jUYRSwDm53 = DrXCNOo9.uYRSwDm(jUYRSwDm49, 10, j97);
                long j104 = j97 - jUYRSwDm53;
                long jUYRSwDm54 = DrXCNOo9.uYRSwDm(jUYRSwDm47, 55, j96);
                long j105 = j96 - jUYRSwDm54;
                long jUYRSwDm55 = DrXCNOo9.uYRSwDm(jUYRSwDm43, 49, j101);
                long j106 = j101 - jUYRSwDm55;
                long jUYRSwDm56 = DrXCNOo9.uYRSwDm(jUYRSwDm45, 18, j98);
                long j107 = j98 - jUYRSwDm56;
                long jUYRSwDm57 = DrXCNOo9.uYRSwDm(jUYRSwDm44, 23, j99);
                long j108 = j99 - jUYRSwDm57;
                long jUYRSwDm58 = DrXCNOo9.uYRSwDm(jUYRSwDm46, 52, j100);
                long j109 = j100 - jUYRSwDm58;
                long jUYRSwDm59 = DrXCNOo9.uYRSwDm(jUYRSwDm58, 24, j102);
                j10 = j102 - jUYRSwDm59;
                long jUYRSwDm60 = DrXCNOo9.uYRSwDm(jUYRSwDm56, 13, j103);
                j12 = j103 - jUYRSwDm60;
                long jUYRSwDm61 = DrXCNOo9.uYRSwDm(jUYRSwDm57, 8, j105);
                long j110 = j105 - jUYRSwDm61;
                long jUYRSwDm62 = DrXCNOo9.uYRSwDm(jUYRSwDm55, 47, j104);
                long j111 = j104 - jUYRSwDm62;
                long jUYRSwDm63 = DrXCNOo9.uYRSwDm(jUYRSwDm51, 8, j109);
                long j112 = j109 - jUYRSwDm63;
                long jUYRSwDm64 = DrXCNOo9.uYRSwDm(jUYRSwDm53, 17, j106);
                jUYRSwDm = DrXCNOo9.uYRSwDm(jUYRSwDm52, 22, j107);
                jUYRSwDm2 = DrXCNOo9.uYRSwDm(jUYRSwDm54, 37, j108);
                j23 = j108 - jUYRSwDm2;
                j22 = j107 - jUYRSwDm;
                j15 = jUYRSwDm61;
                j18 = j112;
                j20 = j106 - jUYRSwDm64;
                j19 = jUYRSwDm63;
                j21 = jUYRSwDm64;
                jArr3 = jArr5;
                jArr4 = jArr6;
                iArr = iArr;
                iArr2 = iArr3;
                j17 = jUYRSwDm62;
                i11 = 9;
                j13 = jUYRSwDm60;
                i12 -= 2;
                i10 = i20;
                j11 = jUYRSwDm59;
                j16 = j111;
                j14 = j110;
            }
            long[] jArr7 = jArr3;
            long[] jArr8 = jArr4;
            int i32 = i10;
            long j113 = j10 - jArr7[0];
            long j114 = j11 - jArr7[i32];
            long j115 = j12 - jArr7[2];
            long j116 = j13 - jArr7[3];
            long j117 = j14 - jArr7[4];
            long j118 = j15 - jArr7[5];
            long j119 = j16 - jArr7[6];
            long j120 = j17 - jArr7[7];
            long j121 = j18 - jArr7[8];
            long j122 = j19 - jArr7[9];
            long j123 = j20 - jArr7[10];
            long j124 = j21 - jArr7[11];
            long j125 = j22 - jArr7[12];
            long j126 = jUYRSwDm - (jArr7[13] + jArr8[0]);
            long j127 = j23 - (jArr7[14] + jArr8[i32]);
            long j128 = jUYRSwDm2 - jArr7[15];
            jArr2[0] = j113;
            jArr2[i32] = j114;
            jArr2[2] = j115;
            jArr2[3] = j116;
            jArr2[4] = j117;
            jArr2[5] = j118;
            jArr2[6] = j119;
            jArr2[7] = j120;
            jArr2[8] = j121;
            jArr2[9] = j122;
            jArr2[10] = j123;
            jArr2[11] = j124;
            jArr2[12] = j125;
            jArr2[13] = j126;
            jArr2[14] = j127;
            jArr2[15] = j128;
        }
    }

    public static final class RFQ3AA8 extends LNd998w {
        public RFQ3AA8(long[] jArr, long[] jArr2) {
            super(jArr, jArr2);
        }

        @Override // Gr.DrXCNOo9.LNd998w
        public void aXYSYCVY(long[] jArr, long[] jArr2) {
            long[] jArr3 = this.aXYSYCVY;
            long[] jArr4 = this.eszJ2B0a;
            int[] iArr = DrXCNOo9.oZ7qYn;
            int[] iArr2 = DrXCNOo9.qLLw0g;
            if (jArr3.length != 17) {
                throw new IllegalArgumentException();
            }
            if (jArr4.length != 5) {
                throw new IllegalArgumentException();
            }
            long j10 = jArr[0];
            long j11 = jArr[1];
            long j12 = jArr[2];
            long j13 = jArr[3];
            long j14 = jArr[4];
            long j15 = jArr[5];
            long j16 = jArr[6];
            long j17 = jArr[7];
            long j18 = j10 + jArr3[0];
            long j19 = j11 + jArr3[1];
            long j20 = j12 + jArr3[2];
            long j21 = j13 + jArr3[3];
            long j22 = j14 + jArr3[4];
            long j23 = j15 + jArr3[5] + jArr4[0];
            long j24 = j16 + jArr3[6] + jArr4[1];
            int i10 = 1;
            long j25 = j18;
            long j26 = j21;
            long j27 = j17 + jArr3[7];
            long j28 = j24;
            long j29 = j20;
            long j30 = j23;
            long j31 = j22;
            while (i10 < 18) {
                int i11 = iArr[i10];
                int i12 = iArr2[i10];
                long j32 = j26;
                long j33 = j25 + j19;
                long jQLLw0g = DrXCNOo9.qLLw0g(j19, 46, j33);
                long[] jArr5 = jArr3;
                long j34 = j29 + j32;
                long[] jArr6 = jArr4;
                int[] iArr3 = iArr;
                int[] iArr4 = iArr2;
                long jQLLw0g2 = DrXCNOo9.qLLw0g(j32, 36, j34);
                long j35 = j31 + j30;
                long jQLLw0g3 = DrXCNOo9.qLLw0g(j30, 19, j35);
                long j36 = j28 + j27;
                long jQLLw0g4 = DrXCNOo9.qLLw0g(j27, 37, j36);
                long j37 = j34 + jQLLw0g;
                long jQLLw0g5 = DrXCNOo9.qLLw0g(jQLLw0g, 33, j37);
                long j38 = j35 + jQLLw0g4;
                long jQLLw0g6 = DrXCNOo9.qLLw0g(jQLLw0g4, 27, j38);
                long j39 = j36 + jQLLw0g3;
                long jQLLw0g7 = DrXCNOo9.qLLw0g(jQLLw0g3, 14, j39);
                long j40 = j33 + jQLLw0g2;
                long jQLLw0g8 = DrXCNOo9.qLLw0g(jQLLw0g2, 42, j40);
                long j41 = j38 + jQLLw0g5;
                long jQLLw0g9 = DrXCNOo9.qLLw0g(jQLLw0g5, 17, j41);
                long j42 = j39 + jQLLw0g8;
                long jQLLw0g10 = DrXCNOo9.qLLw0g(jQLLw0g8, 49, j42);
                long j43 = j40 + jQLLw0g7;
                long jQLLw0g11 = DrXCNOo9.qLLw0g(jQLLw0g7, 36, j43);
                long j44 = j37 + jQLLw0g6;
                long jQLLw0g12 = DrXCNOo9.qLLw0g(jQLLw0g6, 39, j44);
                int i13 = i10;
                long j45 = j42 + jQLLw0g9;
                long jQLLw0g13 = DrXCNOo9.qLLw0g(jQLLw0g9, 44, j45);
                long j46 = j43 + jQLLw0g12;
                long jQLLw0g14 = DrXCNOo9.qLLw0g(jQLLw0g12, 9, j46);
                long j47 = j44 + jQLLw0g11;
                long jQLLw0g15 = DrXCNOo9.qLLw0g(jQLLw0g11, 54, j47);
                long j48 = j41 + jQLLw0g10;
                long jQLLw0g16 = DrXCNOo9.qLLw0g(jQLLw0g10, 56, j48);
                long j49 = j46 + jArr5[i11];
                int i14 = i11 + 1;
                long j50 = jQLLw0g13 + jArr5[i14];
                int i15 = i11 + 2;
                long j51 = j47 + jArr5[i15];
                int i16 = i11 + 3;
                long j52 = jQLLw0g16 + jArr5[i16];
                int i17 = i11 + 4;
                long j53 = j48 + jArr5[i17];
                int i18 = i11 + 5;
                long j54 = jQLLw0g15 + jArr5[i18] + jArr6[i12];
                int i19 = i11 + 6;
                int i20 = i12 + 1;
                long j55 = j45 + jArr5[i19] + jArr6[i20];
                int i21 = i11 + 7;
                long j56 = i13;
                long j57 = jQLLw0g14 + jArr5[i21] + j56;
                long j58 = j49 + j50;
                long jQLLw0g17 = DrXCNOo9.qLLw0g(j50, 39, j58);
                long j59 = j51 + j52;
                long jQLLw0g18 = DrXCNOo9.qLLw0g(j52, 30, j59);
                long j60 = j53 + j54;
                long jQLLw0g19 = DrXCNOo9.qLLw0g(j54, 34, j60);
                long j61 = j55 + j57;
                long jQLLw0g20 = DrXCNOo9.qLLw0g(j57, 24, j61);
                long j62 = j59 + jQLLw0g17;
                long jQLLw0g21 = DrXCNOo9.qLLw0g(jQLLw0g17, 13, j62);
                long j63 = j60 + jQLLw0g20;
                long jQLLw0g22 = DrXCNOo9.qLLw0g(jQLLw0g20, 50, j63);
                long j64 = j61 + jQLLw0g19;
                long jQLLw0g23 = DrXCNOo9.qLLw0g(jQLLw0g19, 10, j64);
                long j65 = j58 + jQLLw0g18;
                long jQLLw0g24 = DrXCNOo9.qLLw0g(jQLLw0g18, 17, j65);
                long j66 = j63 + jQLLw0g21;
                long jQLLw0g25 = DrXCNOo9.qLLw0g(jQLLw0g21, 25, j66);
                long j67 = j64 + jQLLw0g24;
                long jQLLw0g26 = DrXCNOo9.qLLw0g(jQLLw0g24, 29, j67);
                long j68 = j65 + jQLLw0g23;
                long jQLLw0g27 = DrXCNOo9.qLLw0g(jQLLw0g23, 39, j68);
                long j69 = j62 + jQLLw0g22;
                long jQLLw0g28 = DrXCNOo9.qLLw0g(jQLLw0g22, 43, j69);
                long j70 = j67 + jQLLw0g25;
                long jQLLw0g29 = DrXCNOo9.qLLw0g(jQLLw0g25, 8, j70);
                long j71 = j68 + jQLLw0g28;
                long jQLLw0g30 = DrXCNOo9.qLLw0g(jQLLw0g28, 35, j71);
                long j72 = j69 + jQLLw0g27;
                long jQLLw0g31 = DrXCNOo9.qLLw0g(jQLLw0g27, 56, j72);
                long j73 = j66 + jQLLw0g26;
                long jQLLw0g32 = DrXCNOo9.qLLw0g(jQLLw0g26, 22, j73);
                long j74 = j71 + jArr5[i14];
                long j75 = jQLLw0g29 + jArr5[i15];
                long j76 = j72 + jArr5[i16];
                long j77 = jQLLw0g32 + jArr5[i17];
                long j78 = j73 + jArr5[i18];
                long j79 = jQLLw0g31 + jArr5[i19] + jArr6[i20];
                j28 = j70 + jArr5[i21] + jArr6[i12 + 2];
                j29 = j76;
                j25 = j74;
                j31 = j78;
                jArr4 = jArr6;
                iArr = iArr3;
                j19 = j75;
                j30 = j79;
                j27 = jArr5[i11 + 8] + j56 + 1 + jQLLw0g30;
                i10 = i13 + 2;
                iArr2 = iArr4;
                j26 = j77;
                jArr3 = jArr5;
            }
            jArr2[0] = j25;
            jArr2[1] = j19;
            jArr2[2] = j29;
            jArr2[3] = j26;
            jArr2[4] = j31;
            jArr2[5] = j30;
            jArr2[6] = j28;
            jArr2[7] = j27;
        }

        @Override // Gr.DrXCNOo9.LNd998w
        public void eszJ2B0a(long[] jArr, long[] jArr2) {
            long[] jArr3 = this.aXYSYCVY;
            long[] jArr4 = this.eszJ2B0a;
            int[] iArr = DrXCNOo9.oZ7qYn;
            int[] iArr2 = DrXCNOo9.qLLw0g;
            if (jArr3.length != 17) {
                throw new IllegalArgumentException();
            }
            char c10 = 5;
            if (jArr4.length != 5) {
                throw new IllegalArgumentException();
            }
            long j10 = jArr[0];
            int i10 = 1;
            long j11 = jArr[1];
            char c11 = 2;
            long j12 = jArr[2];
            long jUYRSwDm = jArr[3];
            long j13 = jArr[4];
            long jUYRSwDm2 = jArr[5];
            long j14 = jArr[6];
            long jUYRSwDm3 = jArr[7];
            int i11 = 17;
            while (i11 >= i10) {
                int i12 = iArr[i11];
                int i13 = iArr2[i11];
                int i14 = i12 + 1;
                long j15 = j10 - jArr3[i14];
                int i15 = i12 + 2;
                long j16 = j11 - jArr3[i15];
                int i16 = i12 + 3;
                long j17 = j12 - jArr3[i16];
                int i17 = i12 + 4;
                long j18 = jUYRSwDm - jArr3[i17];
                int i18 = i12 + 5;
                char c12 = c11;
                long j19 = j13 - jArr3[i18];
                int i19 = i12 + 6;
                int i20 = i13 + 1;
                int i21 = i10;
                long j20 = jUYRSwDm2 - (jArr3[i19] + jArr4[i20]);
                int i22 = i12 + 7;
                long[] jArr5 = jArr3;
                long j21 = j14 - (jArr3[i22] + jArr4[i13 + 2]);
                long[] jArr6 = jArr4;
                long j22 = i11;
                long j23 = jUYRSwDm3 - ((jArr5[i12 + 8] + j22) + 1);
                int[] iArr3 = iArr2;
                long jUYRSwDm4 = DrXCNOo9.uYRSwDm(j16, 8, j21);
                long j24 = j21 - jUYRSwDm4;
                long jUYRSwDm5 = DrXCNOo9.uYRSwDm(j23, 35, j15);
                long j25 = j15 - jUYRSwDm5;
                long jUYRSwDm6 = DrXCNOo9.uYRSwDm(j20, 56, j17);
                long j26 = j17 - jUYRSwDm6;
                long jUYRSwDm7 = DrXCNOo9.uYRSwDm(j18, 22, j19);
                long j27 = j19 - jUYRSwDm7;
                long jUYRSwDm8 = DrXCNOo9.uYRSwDm(jUYRSwDm4, 25, j27);
                long j28 = j27 - jUYRSwDm8;
                long jUYRSwDm9 = DrXCNOo9.uYRSwDm(jUYRSwDm7, 29, j24);
                long j29 = j24 - jUYRSwDm9;
                long jUYRSwDm10 = DrXCNOo9.uYRSwDm(jUYRSwDm6, 39, j25);
                long j30 = j25 - jUYRSwDm10;
                long jUYRSwDm11 = DrXCNOo9.uYRSwDm(jUYRSwDm5, 43, j26);
                long j31 = j26 - jUYRSwDm11;
                long jUYRSwDm12 = DrXCNOo9.uYRSwDm(jUYRSwDm8, 13, j31);
                long j32 = j31 - jUYRSwDm12;
                long jUYRSwDm13 = DrXCNOo9.uYRSwDm(jUYRSwDm11, 50, j28);
                long j33 = j28 - jUYRSwDm13;
                long jUYRSwDm14 = DrXCNOo9.uYRSwDm(jUYRSwDm10, 10, j29);
                long j34 = j29 - jUYRSwDm14;
                long jUYRSwDm15 = DrXCNOo9.uYRSwDm(jUYRSwDm9, 17, j30);
                long j35 = j30 - jUYRSwDm15;
                long jUYRSwDm16 = DrXCNOo9.uYRSwDm(jUYRSwDm12, 39, j35);
                long j36 = j35 - jUYRSwDm16;
                long jUYRSwDm17 = DrXCNOo9.uYRSwDm(jUYRSwDm15, 30, j32);
                long jUYRSwDm18 = DrXCNOo9.uYRSwDm(jUYRSwDm14, 34, j33);
                long jUYRSwDm19 = DrXCNOo9.uYRSwDm(jUYRSwDm13, 24, j34);
                long j37 = j34 - jUYRSwDm19;
                long j38 = j36 - jArr5[i12];
                long j39 = jUYRSwDm16 - jArr5[i14];
                long j40 = (j32 - jUYRSwDm17) - jArr5[i15];
                long j41 = jUYRSwDm17 - jArr5[i16];
                long j42 = (j33 - jUYRSwDm18) - jArr5[i17];
                long j43 = jUYRSwDm18 - (jArr5[i18] + jArr6[i13]);
                long j44 = j37 - (jArr5[i19] + jArr6[i20]);
                long j45 = jUYRSwDm19 - (jArr5[i22] + j22);
                long jUYRSwDm20 = DrXCNOo9.uYRSwDm(j39, 44, j44);
                long j46 = j44 - jUYRSwDm20;
                long jUYRSwDm21 = DrXCNOo9.uYRSwDm(j45, 9, j38);
                long j47 = j38 - jUYRSwDm21;
                long jUYRSwDm22 = DrXCNOo9.uYRSwDm(j43, 54, j40);
                long j48 = j40 - jUYRSwDm22;
                long jUYRSwDm23 = DrXCNOo9.uYRSwDm(j41, 56, j42);
                long j49 = j42 - jUYRSwDm23;
                long jUYRSwDm24 = DrXCNOo9.uYRSwDm(jUYRSwDm20, 17, j49);
                long j50 = j49 - jUYRSwDm24;
                long jUYRSwDm25 = DrXCNOo9.uYRSwDm(jUYRSwDm23, 49, j46);
                long j51 = j46 - jUYRSwDm25;
                long jUYRSwDm26 = DrXCNOo9.uYRSwDm(jUYRSwDm22, 36, j47);
                long j52 = j47 - jUYRSwDm26;
                long jUYRSwDm27 = DrXCNOo9.uYRSwDm(jUYRSwDm21, 39, j48);
                long j53 = j48 - jUYRSwDm27;
                long jUYRSwDm28 = DrXCNOo9.uYRSwDm(jUYRSwDm24, 33, j53);
                long j54 = j53 - jUYRSwDm28;
                long jUYRSwDm29 = DrXCNOo9.uYRSwDm(jUYRSwDm27, 27, j50);
                long j55 = j50 - jUYRSwDm29;
                long jUYRSwDm30 = DrXCNOo9.uYRSwDm(jUYRSwDm26, 14, j51);
                long j56 = j51 - jUYRSwDm30;
                long jUYRSwDm31 = DrXCNOo9.uYRSwDm(jUYRSwDm25, 42, j52);
                long j57 = j52 - jUYRSwDm31;
                long jUYRSwDm32 = DrXCNOo9.uYRSwDm(jUYRSwDm28, 46, j57);
                long j58 = j57 - jUYRSwDm32;
                jUYRSwDm = DrXCNOo9.uYRSwDm(jUYRSwDm31, 36, j54);
                jUYRSwDm2 = DrXCNOo9.uYRSwDm(jUYRSwDm30, 19, j55);
                jUYRSwDm3 = DrXCNOo9.uYRSwDm(jUYRSwDm29, 37, j56);
                j14 = j56 - jUYRSwDm3;
                j12 = j54 - jUYRSwDm;
                j13 = j55 - jUYRSwDm2;
                j11 = jUYRSwDm32;
                i11 -= 2;
                i10 = i21;
                jArr3 = jArr5;
                c11 = c12;
                jArr4 = jArr6;
                iArr = iArr;
                iArr2 = iArr3;
                j10 = j58;
                c10 = c10;
            }
            long[] jArr7 = jArr3;
            long[] jArr8 = jArr4;
            char c13 = c10;
            int i23 = i10;
            char c14 = c11;
            long j59 = j10 - jArr7[0];
            long j60 = j11 - jArr7[i23];
            long j61 = j12 - jArr7[c14];
            long j62 = jUYRSwDm - jArr7[3];
            long j63 = j13 - jArr7[4];
            long j64 = jUYRSwDm2 - (jArr7[c13] + jArr8[0]);
            long j65 = j14 - (jArr7[6] + jArr8[i23]);
            long j66 = jUYRSwDm3 - jArr7[7];
            jArr2[0] = j59;
            jArr2[i23] = j60;
            jArr2[c14] = j61;
            jArr2[3] = j62;
            jArr2[4] = j63;
            jArr2[c13] = j64;
            jArr2[6] = j65;
            jArr2[7] = j66;
        }
    }

    static {
        int[] iArr = new int[80];
        oZ7qYn = iArr;
        rjljd6i = new int[iArr.length];
        zPJpxWz = new int[iArr.length];
        qLLw0g = new int[iArr.length];
        int i10 = 0;
        while (true) {
            int[] iArr2 = oZ7qYn;
            if (i10 >= iArr2.length) {
                return;
            }
            rjljd6i[i10] = i10 % 17;
            iArr2[i10] = i10 % 9;
            zPJpxWz[i10] = i10 % 5;
            qLLw0g[i10] = i10 % 3;
            i10++;
        }
    }

    public DrXCNOo9(int i10) {
        LNd998w aAnYcst;
        long[] jArr = new long[5];
        this.zDWsfFRp = jArr;
        int i11 = i10 / 8;
        this.eszJ2B0a = i11;
        int i12 = i11 / 8;
        this.aXYSYCVY = i12;
        this.eLbhX59K = new long[i12];
        long[] jArr2 = new long[(i12 * 2) + 1];
        this.ivfTYNl = jArr2;
        if (i10 == 256) {
            aAnYcst = new AAnYcst(jArr2, jArr);
        } else if (i10 == 512) {
            aAnYcst = new RFQ3AA8(jArr2, jArr);
        } else {
            if (i10 != 1024) {
                throw new IllegalArgumentException("Invalid blocksize - Threefish is defined with block size of 256, 512, or 1024 bits");
            }
            aAnYcst = new MY3jR(jArr2, jArr);
        }
        this.osx7Pl0E = aAnYcst;
    }

    public static long qLLw0g(long j10, int i10, long j11) {
        return ((j10 >>> (-i10)) | (j10 << i10)) ^ j11;
    }

    public static long uYRSwDm(long j10, int i10, long j11) {
        long j12 = j10 ^ j11;
        return (j12 << (-i10)) | (j12 >>> i10);
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eLbhX59K(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int i12 = this.eszJ2B0a;
        if (i10 + i12 > bArr.length) {
            throw new org.bouncycastle.crypto.AXWzg4r("Input buffer too short");
        }
        if (i12 + i11 > bArr2.length) {
            throw new org.bouncycastle.crypto.AfGFIA("Output buffer too short");
        }
        wt.SFMiYa.jAM6dcNA(bArr, i10, this.eLbhX59K);
        long[] jArr = this.eLbhX59K;
        zPJpxWz(jArr, jArr);
        wt.SFMiYa.mK94T(this.eLbhX59K, bArr2, i11);
        return this.eszJ2B0a;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eszJ2B0a() {
        return this.eszJ2B0a;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public String getAlgorithmName() {
        return "Threefish-" + (this.eszJ2B0a * 8);
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        long[] jArr;
        if (!(jqavh instanceof Or.VX4rr)) {
            throw new IllegalArgumentException("Invalid parameter passed to Threefish init - " + jqavh.getClass().getName());
        }
        byte[] bArrAXYSYCVY = ((Or.VX4rr) jqavh).aXYSYCVY();
        if (bArrAXYSYCVY == null) {
            jArr = null;
        } else {
            if (bArrAXYSYCVY.length != this.eszJ2B0a) {
                throw new IllegalArgumentException("Threefish key must be same size as block (" + this.eszJ2B0a + " bytes)");
            }
            jArr = new long[this.aXYSYCVY];
            wt.SFMiYa.jAM6dcNA(bArrAXYSYCVY, 0, jArr);
        }
        rjljd6i(z10, jArr, null);
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(new Dr.AAnYcst(getAlgorithmName(), 256, jqavh, TPlO3.eszJ2B0a(z10)));
    }

    public final void q1ORKN(long[] jArr) {
        if (jArr.length != this.aXYSYCVY) {
            throw new IllegalArgumentException("Threefish key must be same size as block (" + this.aXYSYCVY + " words)");
        }
        long j10 = 2004413935125273122L;
        int i10 = 0;
        while (true) {
            int i11 = this.aXYSYCVY;
            if (i10 >= i11) {
                long[] jArr2 = this.ivfTYNl;
                jArr2[i11] = j10;
                System.arraycopy(jArr2, 0, jArr2, i11 + 1, i11);
                return;
            } else {
                long[] jArr3 = this.ivfTYNl;
                long j11 = jArr[i10];
                jArr3[i10] = j11;
                j10 ^= j11;
                i10++;
            }
        }
    }

    public void rjljd6i(boolean z10, long[] jArr, long[] jArr2) {
        this.dUI84 = z10;
        if (jArr != null) {
            q1ORKN(jArr);
        }
        if (jArr2 != null) {
            uTIfLNK0(jArr2);
        }
    }

    public final void uTIfLNK0(long[] jArr) {
        if (jArr.length != 2) {
            throw new IllegalArgumentException("Tweak must be 2 words.");
        }
        long[] jArr2 = this.zDWsfFRp;
        long j10 = jArr[0];
        jArr2[0] = j10;
        long j11 = jArr[1];
        jArr2[1] = j11;
        jArr2[2] = j10 ^ j11;
        jArr2[3] = j10;
        jArr2[4] = j11;
    }

    public int zPJpxWz(long[] jArr, long[] jArr2) {
        long[] jArr3 = this.ivfTYNl;
        int i10 = this.aXYSYCVY;
        if (jArr3[i10] == 0) {
            throw new IllegalStateException("Threefish engine not initialised");
        }
        if (jArr.length != i10) {
            throw new org.bouncycastle.crypto.AXWzg4r("Input buffer too short");
        }
        if (jArr2.length != i10) {
            throw new org.bouncycastle.crypto.AfGFIA("Output buffer too short");
        }
        if (this.dUI84) {
            this.osx7Pl0E.aXYSYCVY(jArr, jArr2);
        } else {
            this.osx7Pl0E.eszJ2B0a(jArr, jArr2);
        }
        return this.aXYSYCVY;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void reset() {
    }
}
