package L;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class HicDZW implements I.GU39Hcg {
    public I.LNd998w eLbhX59K;
    public final XbU7b zDWsfFRp;
    public boolean eszJ2B0a = false;
    public boolean aXYSYCVY = false;

    public HicDZW(XbU7b xbU7b) {
        this.zDWsfFRp = xbU7b;
    }

    public void aXYSYCVY(I.LNd998w lNd998w, boolean z10) {
        this.eszJ2B0a = false;
        this.eLbhX59K = lNd998w;
        this.aXYSYCVY = z10;
    }

    @Override // I.GU39Hcg
    public I.GU39Hcg add(String str) {
        eszJ2B0a();
        this.zDWsfFRp.rjljd6i(this.eLbhX59K, str, this.aXYSYCVY);
        return this;
    }

    public final void eszJ2B0a() {
        if (this.eszJ2B0a) {
            throw new I.RFQ3AA8("Cannot encode a second value in the ValueEncoderContext");
        }
        this.eszJ2B0a = true;
    }

    @Override // I.GU39Hcg
    public I.GU39Hcg osx7Pl0E(boolean z10) {
        eszJ2B0a();
        this.zDWsfFRp.yxejkub(this.eLbhX59K, z10, this.aXYSYCVY);
        return this;
    }
}
