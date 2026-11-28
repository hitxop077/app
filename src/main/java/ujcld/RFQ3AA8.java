package ujcld;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class RFQ3AA8 {

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst extends RFQ3AA8 {
        public volatile boolean eszJ2B0a;

        public AAnYcst() {
            super();
        }

        @Override // ujcld.RFQ3AA8
        public void aXYSYCVY(boolean z10) {
            this.eszJ2B0a = z10;
        }

        @Override // ujcld.RFQ3AA8
        public void eLbhX59K() {
            if (this.eszJ2B0a) {
                throw new IllegalStateException("Already released");
            }
        }
    }

    public static RFQ3AA8 eszJ2B0a() {
        return new AAnYcst();
    }

    public abstract void aXYSYCVY(boolean z10);

    public abstract void eLbhX59K();

    public RFQ3AA8() {
    }
}
