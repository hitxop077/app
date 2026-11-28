package Bt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class GU39Hcg {
    public int[] aXYSYCVY;
    public int[] eLbhX59K;
    public int eszJ2B0a;

    public static void aXYSYCVY(GU39Hcg gU39Hcg, int i10, int i11) {
        gU39Hcg.eszJ2B0a = i10;
        gU39Hcg.aXYSYCVY = new int[i11 * 1080];
        gU39Hcg.eLbhX59K = new int[i11];
    }

    public static void eszJ2B0a(GU39Hcg gU39Hcg, MY3jR mY3jR) {
        int length = gU39Hcg.eLbhX59K.length;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            gU39Hcg.eLbhX59K[i11] = i10;
            N1vNRFSd.uYRSwDm(gU39Hcg.eszJ2B0a, gU39Hcg.aXYSYCVY, i10, mY3jR);
            i10 += 1080;
        }
    }
}
