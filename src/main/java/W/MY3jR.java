package W;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR {
    public static final MY3jR mTWLV = new C0215MY3jR().eszJ2B0a();
    public final String aXYSYCVY;
    public final String dUI84;
    public final String eLbhX59K;
    public final long eszJ2B0a;
    public final LNd998w ivfTYNl;
    public final int oZ7qYn;
    public final String osx7Pl0E;
    public final AAnYcst q1ORKN;
    public final long qLLw0g;
    public final int rjljd6i;
    public final String uTIfLNK0;
    public final long uYRSwDm;
    public final String yxejkub;
    public final RFQ3AA8 zDWsfFRp;
    public final String zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst implements L.RFQ3AA8 {
        UNKNOWN_EVENT(0),
        MESSAGE_DELIVERED(1),
        MESSAGE_OPEN(2);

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
    public enum LNd998w implements L.RFQ3AA8 {
        UNKNOWN_OS(0),
        ANDROID(1),
        IOS(2),
        WEB(3);

        private final int number_;

        LNd998w(int i10) {
            this.number_ = i10;
        }

        @Override // L.RFQ3AA8
        public int getNumber() {
            return this.number_;
        }
    }

    /* JADX INFO: renamed from: W.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0215MY3jR {
        public long eszJ2B0a = 0;
        public String aXYSYCVY = "";
        public String eLbhX59K = "";
        public RFQ3AA8 zDWsfFRp = RFQ3AA8.UNKNOWN;
        public LNd998w ivfTYNl = LNd998w.UNKNOWN_OS;
        public String osx7Pl0E = "";
        public String dUI84 = "";
        public int oZ7qYn = 0;
        public int rjljd6i = 0;
        public String zPJpxWz = "";
        public long qLLw0g = 0;
        public AAnYcst q1ORKN = AAnYcst.UNKNOWN_EVENT;
        public String uTIfLNK0 = "";
        public long uYRSwDm = 0;
        public String yxejkub = "";

        public C0215MY3jR aXYSYCVY(String str) {
            this.uTIfLNK0 = str;
            return this;
        }

        public C0215MY3jR dUI84(String str) {
            this.aXYSYCVY = str;
            return this;
        }

        public C0215MY3jR eLbhX59K(String str) {
            this.dUI84 = str;
            return this;
        }

        public MY3jR eszJ2B0a() {
            return new MY3jR(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, this.dUI84, this.oZ7qYn, this.rjljd6i, this.zPJpxWz, this.qLLw0g, this.q1ORKN, this.uTIfLNK0, this.uYRSwDm, this.yxejkub);
        }

        public C0215MY3jR ivfTYNl(AAnYcst aAnYcst) {
            this.q1ORKN = aAnYcst;
            return this;
        }

        public C0215MY3jR oZ7qYn(RFQ3AA8 rfq3aa8) {
            this.zDWsfFRp = rfq3aa8;
            return this;
        }

        public C0215MY3jR osx7Pl0E(String str) {
            this.eLbhX59K = str;
            return this;
        }

        public C0215MY3jR q1ORKN(String str) {
            this.zPJpxWz = str;
            return this;
        }

        public C0215MY3jR qLLw0g(LNd998w lNd998w) {
            this.ivfTYNl = lNd998w;
            return this;
        }

        public C0215MY3jR rjljd6i(String str) {
            this.osx7Pl0E = str;
            return this;
        }

        public C0215MY3jR uTIfLNK0(int i10) {
            this.rjljd6i = i10;
            return this;
        }

        public C0215MY3jR zDWsfFRp(String str) {
            this.yxejkub = str;
            return this;
        }

        public C0215MY3jR zPJpxWz(long j10) {
            this.eszJ2B0a = j10;
            return this;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum RFQ3AA8 implements L.RFQ3AA8 {
        UNKNOWN(0),
        DATA_MESSAGE(1),
        TOPIC(2),
        DISPLAY_NOTIFICATION(3);

        private final int number_;

        RFQ3AA8(int i10) {
            this.number_ = i10;
        }

        @Override // L.RFQ3AA8
        public int getNumber() {
            return this.number_;
        }
    }

    public MY3jR(long j10, String str, String str2, RFQ3AA8 rfq3aa8, LNd998w lNd998w, String str3, String str4, int i10, int i11, String str5, long j11, AAnYcst aAnYcst, String str6, long j12, String str7) {
        this.eszJ2B0a = j10;
        this.aXYSYCVY = str;
        this.eLbhX59K = str2;
        this.zDWsfFRp = rfq3aa8;
        this.ivfTYNl = lNd998w;
        this.osx7Pl0E = str3;
        this.dUI84 = str4;
        this.oZ7qYn = i10;
        this.rjljd6i = i11;
        this.zPJpxWz = str5;
        this.qLLw0g = j11;
        this.q1ORKN = aAnYcst;
        this.uTIfLNK0 = str6;
        this.uYRSwDm = j12;
        this.yxejkub = str7;
    }

    public static C0215MY3jR mTWLV() {
        return new C0215MY3jR();
    }

    public long aXYSYCVY() {
        return this.qLLw0g;
    }

    public String dUI84() {
        return this.eLbhX59K;
    }

    public long eLbhX59K() {
        return this.uYRSwDm;
    }

    public String eszJ2B0a() {
        return this.uTIfLNK0;
    }

    public String ivfTYNl() {
        return this.yxejkub;
    }

    public String oZ7qYn() {
        return this.aXYSYCVY;
    }

    public AAnYcst osx7Pl0E() {
        return this.q1ORKN;
    }

    public long q1ORKN() {
        return this.eszJ2B0a;
    }

    public int qLLw0g() {
        return this.oZ7qYn;
    }

    public RFQ3AA8 rjljd6i() {
        return this.zDWsfFRp;
    }

    public LNd998w uTIfLNK0() {
        return this.ivfTYNl;
    }

    public String uYRSwDm() {
        return this.zPJpxWz;
    }

    public int yxejkub() {
        return this.rjljd6i;
    }

    public String zDWsfFRp() {
        return this.dUI84;
    }

    public String zPJpxWz() {
        return this.osx7Pl0E;
    }
}
