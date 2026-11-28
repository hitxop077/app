package It;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class XbU7b {
    public long aXYSYCVY = -1;
    public LNd998w eszJ2B0a;

    public XbU7b(String str, String str2, GU39Hcg gU39Hcg) {
        this.eszJ2B0a = null;
        this.eszJ2B0a = new LNd998w(str, str2, gU39Hcg);
    }

    public void aXYSYCVY() {
        this.eszJ2B0a.rJCQt16().eLbhX59K();
    }

    public AAnYcst dUI84(Rt.W7Cnq5[] w7Cnq5Arr, MY3jR[] mY3jRArr) throws Exception {
        AAnYcst aAnYcstC1pvtY = this.eszJ2B0a.c1pvtY(w7Cnq5Arr, null, null, mY3jRArr, new St.Lx1jI());
        aAnYcstC1pvtY.aXYSYCVY(eLbhX59K());
        return aAnYcstC1pvtY;
    }

    public long eLbhX59K() {
        return this.aXYSYCVY;
    }

    public void eszJ2B0a(HicDZW hicDZW) {
        this.eszJ2B0a.uYRSwDm(hicDZW, null, null).aXYSYCVY(eLbhX59K());
    }

    public void ivfTYNl(N1vNRFSd n1vNRFSd) {
        this.eszJ2B0a.n84TFkA9(n1vNRFSd);
    }

    public AAnYcst oZ7qYn(String[] strArr, int[] iArr) {
        if (strArr.length != iArr.length) {
            throw new Rt.AAnYcst(6);
        }
        Rt.W7Cnq5[] w7Cnq5Arr = new Rt.W7Cnq5[strArr.length];
        for (int i10 = 0; i10 < strArr.length; i10++) {
            w7Cnq5Arr[i10] = new Rt.W7Cnq5(strArr[i10], iArr[i10]);
        }
        return osx7Pl0E(w7Cnq5Arr);
    }

    public AAnYcst osx7Pl0E(Rt.W7Cnq5[] w7Cnq5Arr) {
        return dUI84(w7Cnq5Arr, null);
    }

    public boolean zDWsfFRp() {
        return this.eszJ2B0a.oyaOvpOs();
    }
}
