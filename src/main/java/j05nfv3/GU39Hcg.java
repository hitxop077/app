package j05nfv3;

import p4g65ppv.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class GU39Hcg {
    public final String[] eszJ2B0a = new String[5];
    public final long[] aXYSYCVY = new long[5];
    public int eLbhX59K = 0;
    public int zDWsfFRp = 0;

    public float aXYSYCVY(String str) {
        int i10 = this.zDWsfFRp;
        if (i10 > 0) {
            this.zDWsfFRp = i10 - 1;
            return 0.0f;
        }
        int i11 = this.eLbhX59K - 1;
        this.eLbhX59K = i11;
        if (i11 == -1) {
            throw new IllegalStateException("Can't end trace section. There are none.");
        }
        if (str.equals(this.eszJ2B0a[i11])) {
            VI3TfJlk.aXYSYCVY();
            return (System.nanoTime() - this.aXYSYCVY[this.eLbhX59K]) / 1000000.0f;
        }
        throw new IllegalStateException("Unbalanced trace call " + str + ". Expected " + this.eszJ2B0a[this.eLbhX59K] + ".");
    }

    public void eszJ2B0a(String str) {
        int i10 = this.eLbhX59K;
        if (i10 == 5) {
            this.zDWsfFRp++;
            return;
        }
        this.eszJ2B0a[i10] = str;
        this.aXYSYCVY[i10] = System.nanoTime();
        VI3TfJlk.eszJ2B0a(str);
        this.eLbhX59K++;
    }
}
