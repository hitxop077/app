package tef9i2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class RFQ3AA8 implements W7Cnq5 {
    public final boolean aXYSYCVY;
    public LNd998w eLbhX59K;
    public final int eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public boolean aXYSYCVY;
        public final int eszJ2B0a;

        public MY3jR(int i10) {
            this.eszJ2B0a = i10;
        }

        public RFQ3AA8 eszJ2B0a() {
            return new RFQ3AA8(this.eszJ2B0a, this.aXYSYCVY);
        }
    }

    public RFQ3AA8(int i10, boolean z10) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = z10;
    }

    public final XbU7b aXYSYCVY() {
        if (this.eLbhX59K == null) {
            this.eLbhX59K = new LNd998w(this.eszJ2B0a, this.aXYSYCVY);
        }
        return this.eLbhX59K;
    }

    @Override // tef9i2.W7Cnq5
    public XbU7b eszJ2B0a(wtq3v5k.MY3jR mY3jR, boolean z10) {
        return mY3jR == wtq3v5k.MY3jR.MEMORY_CACHE ? N1vNRFSd.aXYSYCVY() : aXYSYCVY();
    }
}
