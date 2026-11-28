package tl6r9inj;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 {
    public static final RFQ3AA8 eLbhX59K = new MY3jR().eszJ2B0a();
    public final AAnYcst aXYSYCVY;
    public final long eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public enum AAnYcst implements L.RFQ3AA8 {
        REASON_UNKNOWN(0),
        MESSAGE_TOO_OLD(1),
        CACHE_FULL(2),
        PAYLOAD_TOO_BIG(3),
        MAX_RETRIES_REACHED(4),
        INVALID_PAYLOD(5),
        SERVER_ERROR(6);

        private final int number_;

        AAnYcst(int i10) {
            this.number_ = i10;
        }

        @Override // L.RFQ3AA8
        public int getNumber() {
            return this.number_;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class MY3jR {
        public long eszJ2B0a = 0;
        public AAnYcst aXYSYCVY = AAnYcst.REASON_UNKNOWN;

        public MY3jR aXYSYCVY(long j10) {
            this.eszJ2B0a = j10;
            return this;
        }

        public MY3jR eLbhX59K(AAnYcst aAnYcst) {
            this.aXYSYCVY = aAnYcst;
            return this;
        }

        public RFQ3AA8 eszJ2B0a() {
            return new RFQ3AA8(this.eszJ2B0a, this.aXYSYCVY);
        }
    }

    public RFQ3AA8(long j10, AAnYcst aAnYcst) {
        this.eszJ2B0a = j10;
        this.aXYSYCVY = aAnYcst;
    }

    public static MY3jR eLbhX59K() {
        return new MY3jR();
    }

    public AAnYcst aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public long eszJ2B0a() {
        return this.eszJ2B0a;
    }
}
