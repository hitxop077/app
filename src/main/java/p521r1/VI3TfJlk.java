package p521r1;

import com.google.zxing.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VI3TfJlk extends Gyx10a {
    public final int aXYSYCVY;
    public final int eLbhX59K;

    public VI3TfJlk(int i10, int i11, int i12) throws GU39Hcg {
        super(i10);
        if (i11 < 0 || i11 > 10 || i12 < 0 || i12 > 10) {
            throw GU39Hcg.getFormatInstance();
        }
        this.aXYSYCVY = i11;
        this.eLbhX59K = i12;
    }

    public int aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public int eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean ivfTYNl() {
        return this.eLbhX59K == 10;
    }

    public boolean zDWsfFRp() {
        return this.aXYSYCVY == 10;
    }
}
