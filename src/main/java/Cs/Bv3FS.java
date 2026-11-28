package Cs;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Bv3FS {
    public static void aXYSYCVY(int[] iArr, int[] iArr2) {
        GU39Hcg.z3luKc(iArr, iArr2);
        GU39Hcg.fk0tr(iArr, 8, iArr2, 16);
        int iIvfTYNl = GU39Hcg.ivfTYNl(iArr2, 8, iArr2, 16);
        int iELbhX59K = iIvfTYNl + GU39Hcg.eLbhX59K(iArr2, 24, iArr2, 16, GU39Hcg.eLbhX59K(iArr2, 0, iArr2, 8, 0) + iIvfTYNl);
        int[] iArrRjljd6i = GU39Hcg.rjljd6i();
        GU39Hcg.uTIfLNK0(iArr, 8, iArr, 0, iArrRjljd6i, 0);
        int[] iArrQLLw0g = GU39Hcg.qLLw0g();
        GU39Hcg.z3luKc(iArrRjljd6i, iArrQLLw0g);
        SFMiYa.osx7Pl0E(32, iELbhX59K + SFMiYa.yiLiUsMh(16, iArrQLLw0g, 0, iArr2, 8), iArr2, 24);
    }

    public static void eszJ2B0a(int[] iArr, int[] iArr2, int[] iArr3) {
        GU39Hcg.eImdmIyv(iArr, iArr2, iArr3);
        GU39Hcg.c1pvtY(iArr, 8, iArr2, 8, iArr3, 16);
        int iIvfTYNl = GU39Hcg.ivfTYNl(iArr3, 8, iArr3, 16);
        int iELbhX59K = iIvfTYNl + GU39Hcg.eLbhX59K(iArr3, 24, iArr3, 16, GU39Hcg.eLbhX59K(iArr3, 0, iArr3, 8, 0) + iIvfTYNl);
        int[] iArrRjljd6i = GU39Hcg.rjljd6i();
        int[] iArrRjljd6i2 = GU39Hcg.rjljd6i();
        boolean z10 = GU39Hcg.uTIfLNK0(iArr, 8, iArr, 0, iArrRjljd6i, 0) != GU39Hcg.uTIfLNK0(iArr2, 8, iArr2, 0, iArrRjljd6i2, 0);
        int[] iArrQLLw0g = GU39Hcg.qLLw0g();
        GU39Hcg.eImdmIyv(iArrRjljd6i, iArrRjljd6i2, iArrQLLw0g);
        SFMiYa.osx7Pl0E(32, iELbhX59K + (z10 ? SFMiYa.zDWsfFRp(16, iArrQLLw0g, 0, iArr3, 8) : SFMiYa.yiLiUsMh(16, iArrQLLw0g, 0, iArr3, 8)), iArr3, 24);
    }
}
