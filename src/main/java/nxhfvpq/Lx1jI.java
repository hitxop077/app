package nxhfvpq;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Lx1jI {
    public static boolean[] eszJ2B0a = new boolean[3];

    public static final boolean aXYSYCVY(int i10, int i11) {
        return (i10 & i11) == i11;
    }

    public static void eszJ2B0a(XbU7b xbU7b, olb60wb.LNd998w lNd998w, N1vNRFSd n1vNRFSd) {
        n1vNRFSd.oyaOvpOs = -1;
        n1vNRFSd.n84TFkA9 = -1;
        N1vNRFSd.AAnYcst aAnYcst = xbU7b.oqgjooY[0];
        N1vNRFSd.AAnYcst aAnYcst2 = N1vNRFSd.AAnYcst.WRAP_CONTENT;
        if (aAnYcst != aAnYcst2 && n1vNRFSd.oqgjooY[0] == N1vNRFSd.AAnYcst.MATCH_PARENT) {
            int i10 = n1vNRFSd.sVizei.dUI84;
            int iAkPTh9t = xbU7b.akPTh9t() - n1vNRFSd.rrOpSI.dUI84;
            LNd998w lNd998w2 = n1vNRFSd.sVizei;
            lNd998w2.rjljd6i = lNd998w.rJCQt16(lNd998w2);
            LNd998w lNd998w3 = n1vNRFSd.rrOpSI;
            lNd998w3.rjljd6i = lNd998w.rJCQt16(lNd998w3);
            lNd998w.osx7Pl0E(n1vNRFSd.sVizei.rjljd6i, i10);
            lNd998w.osx7Pl0E(n1vNRFSd.rrOpSI.rjljd6i, iAkPTh9t);
            n1vNRFSd.oyaOvpOs = 2;
            n1vNRFSd.elpzZmY(i10, iAkPTh9t);
        }
        if (xbU7b.oqgjooY[1] == aAnYcst2 || n1vNRFSd.oqgjooY[1] != N1vNRFSd.AAnYcst.MATCH_PARENT) {
            return;
        }
        int i11 = n1vNRFSd.m7KrVcu.dUI84;
        int iMK94T = xbU7b.mK94T() - n1vNRFSd.hOK23P5.dUI84;
        LNd998w lNd998w4 = n1vNRFSd.m7KrVcu;
        lNd998w4.rjljd6i = lNd998w.rJCQt16(lNd998w4);
        LNd998w lNd998w5 = n1vNRFSd.hOK23P5;
        lNd998w5.rjljd6i = lNd998w.rJCQt16(lNd998w5);
        lNd998w.osx7Pl0E(n1vNRFSd.m7KrVcu.rjljd6i, i11);
        lNd998w.osx7Pl0E(n1vNRFSd.hOK23P5.rjljd6i, iMK94T);
        if (n1vNRFSd.ajI4U > 0 || n1vNRFSd.wZvYQ() == 8) {
            LNd998w lNd998w6 = n1vNRFSd.yiLiUsMh;
            lNd998w6.rjljd6i = lNd998w.rJCQt16(lNd998w6);
            lNd998w.osx7Pl0E(n1vNRFSd.yiLiUsMh.rjljd6i, n1vNRFSd.ajI4U + i11);
        }
        n1vNRFSd.n84TFkA9 = 2;
        n1vNRFSd.r1Qlf(i11, iMK94T);
    }
}
