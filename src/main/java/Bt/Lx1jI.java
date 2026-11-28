package Bt;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Lx1jI {
    public int aNB31q;
    public int aXYSYCVY;
    public int bzHsCEa;
    public int c1pvtY;
    public int ceTXybVl;
    public int d3penA;
    public int dUI84;
    public int eImdmIyv;
    public byte[] eTQUrp;
    public byte[] egsKh;
    public int f4bPf;
    public int fIz14cTt;
    public int fk0tr;
    public int gA0EO;
    public int gOqrBax;
    public int jNLC3lHE;
    public int jdF33N;
    public int kOOHmYh;
    public byte[] mK94T;
    public int myMyVU;
    public int nyeBEo;
    public boolean oZ7qYn;
    public boolean rjljd6i;
    public int sMxPLer;
    public int sgXstV;
    public byte[] wZvYQ;
    public int wtGiK9b;
    public int ydGaB1bU;
    public int yiLiUsMh;
    public int z3luKc;
    public byte[] zDWsfFRp;
    public boolean zPJpxWz;
    public int eszJ2B0a = 0;
    public final MY3jR eLbhX59K = new MY3jR();
    public final int[] ivfTYNl = new int[3240];
    public final int[] osx7Pl0E = new int[3240];
    public final GU39Hcg qLLw0g = new GU39Hcg();
    public final GU39Hcg q1ORKN = new GU39Hcg();
    public final GU39Hcg uTIfLNK0 = new GU39Hcg();
    public final int[] uYRSwDm = new int[3];
    public final int[] yxejkub = new int[3];
    public final int[] mTWLV = new int[6];
    public final int[] rJCQt16 = {16, 15, 11, 4};
    public int jAM6dcNA = 0;
    public int rtsRj = 0;
    public int oyaOvpOs = 0;
    public boolean n84TFkA9 = false;
    public int bsO5Vo = 0;
    public int sVizei = 0;
    public long m7KrVcu = 0;
    public byte[] rrOpSI = new byte[0];
    public int hOK23P5 = 0;

    public static int aXYSYCVY(MY3jR mY3jR) {
        if (MY3jR.rjljd6i(mY3jR, 1) == 0) {
            return 16;
        }
        int iRjljd6i = MY3jR.rjljd6i(mY3jR, 3);
        if (iRjljd6i != 0) {
            return iRjljd6i + 17;
        }
        int iRjljd6i2 = MY3jR.rjljd6i(mY3jR, 3);
        if (iRjljd6i2 != 0) {
            return iRjljd6i2 + 8;
        }
        return 17;
    }

    public static void eLbhX59K(Lx1jI lx1jI, InputStream inputStream) {
        if (lx1jI.eszJ2B0a != 0) {
            throw new IllegalStateException("State MUST be uninitialized");
        }
        MY3jR.ivfTYNl(lx1jI.eLbhX59K, inputStream);
        int iAXYSYCVY = aXYSYCVY(lx1jI.eLbhX59K);
        if (iAXYSYCVY == 9) {
            throw new RFQ3AA8("Invalid 'windowBits' code");
        }
        int i10 = 1 << iAXYSYCVY;
        lx1jI.fIz14cTt = i10;
        lx1jI.aNB31q = i10 - 16;
        lx1jI.eszJ2B0a = 1;
    }

    public static void eszJ2B0a(Lx1jI lx1jI) throws IOException {
        int i10 = lx1jI.eszJ2B0a;
        if (i10 == 0) {
            throw new IllegalStateException("State MUST be initialized");
        }
        if (i10 == 11) {
            return;
        }
        lx1jI.eszJ2B0a = 11;
        MY3jR.aXYSYCVY(lx1jI.eLbhX59K);
    }
}
