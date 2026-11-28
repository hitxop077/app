package p729y1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class RFQ3AA8 {
    private static final /* synthetic */ RFQ3AA8[] $VALUES;
    public static final RFQ3AA8 DATA_MASK_000;
    public static final RFQ3AA8 DATA_MASK_001;
    public static final RFQ3AA8 DATA_MASK_010;
    public static final RFQ3AA8 DATA_MASK_011;
    public static final RFQ3AA8 DATA_MASK_100;
    public static final RFQ3AA8 DATA_MASK_101;
    public static final RFQ3AA8 DATA_MASK_110;
    public static final RFQ3AA8 DATA_MASK_111;

    /* JADX INFO: compiled from: Obfuscated */
    public static enum MY3jR extends RFQ3AA8 {
        public MY3jR(String str, int i10) {
            super(str, i10, null);
        }

        @Override // p729y1.RFQ3AA8
        public boolean isMasked(int i10, int i11) {
            return ((i10 + i11) & 1) == 0;
        }
    }

    static {
        MY3jR mY3jR = new MY3jR("DATA_MASK_000", 0);
        DATA_MASK_000 = mY3jR;
        RFQ3AA8 rfq3aa8 = new RFQ3AA8("DATA_MASK_001", 1) { // from class: y1.RFQ3AA8.AAnYcst
            {
                MY3jR mY3jR2 = null;
            }

            @Override // p729y1.RFQ3AA8
            public boolean isMasked(int i10, int i11) {
                return (i10 & 1) == 0;
            }
        };
        DATA_MASK_001 = rfq3aa8;
        RFQ3AA8 rfq3aa9 = new RFQ3AA8("DATA_MASK_010", 2) { // from class: y1.RFQ3AA8.RFQ3AA8
            {
                MY3jR mY3jR2 = null;
            }

            @Override // p729y1.RFQ3AA8
            public boolean isMasked(int i10, int i11) {
                return i11 % 3 == 0;
            }
        };
        DATA_MASK_010 = rfq3aa9;
        RFQ3AA8 rfq3aa10 = new RFQ3AA8("DATA_MASK_011", 3) { // from class: y1.RFQ3AA8.LNd998w
            {
                MY3jR mY3jR2 = null;
            }

            @Override // p729y1.RFQ3AA8
            public boolean isMasked(int i10, int i11) {
                return (i10 + i11) % 3 == 0;
            }
        };
        DATA_MASK_011 = rfq3aa10;
        RFQ3AA8 rfq3aa11 = new RFQ3AA8("DATA_MASK_100", 4) { // from class: y1.RFQ3AA8.N1vNRFSd
            {
                MY3jR mY3jR2 = null;
            }

            @Override // p729y1.RFQ3AA8
            public boolean isMasked(int i10, int i11) {
                return (((i10 / 2) + (i11 / 3)) & 1) == 0;
            }
        };
        DATA_MASK_100 = rfq3aa11;
        RFQ3AA8 rfq3aa12 = new RFQ3AA8("DATA_MASK_101", 5) { // from class: y1.RFQ3AA8.XbU7b
            {
                MY3jR mY3jR2 = null;
            }

            @Override // p729y1.RFQ3AA8
            public boolean isMasked(int i10, int i11) {
                return (i10 * i11) % 6 == 0;
            }
        };
        DATA_MASK_101 = rfq3aa12;
        RFQ3AA8 rfq3aa13 = new RFQ3AA8("DATA_MASK_110", 6) { // from class: y1.RFQ3AA8.W7Cnq5
            {
                MY3jR mY3jR2 = null;
            }

            @Override // p729y1.RFQ3AA8
            public boolean isMasked(int i10, int i11) {
                return (i10 * i11) % 6 < 3;
            }
        };
        DATA_MASK_110 = rfq3aa13;
        RFQ3AA8 rfq3aa14 = new RFQ3AA8("DATA_MASK_111", 7) { // from class: y1.RFQ3AA8.GU39Hcg
            {
                MY3jR mY3jR2 = null;
            }

            @Override // p729y1.RFQ3AA8
            public boolean isMasked(int i10, int i11) {
                return (((i10 + i11) + ((i10 * i11) % 3)) & 1) == 0;
            }
        };
        DATA_MASK_111 = rfq3aa14;
        $VALUES = new RFQ3AA8[]{mY3jR, rfq3aa8, rfq3aa9, rfq3aa10, rfq3aa11, rfq3aa12, rfq3aa13, rfq3aa14};
    }

    private RFQ3AA8(String str, int i10) {
        super(str, i10);
    }

    public static RFQ3AA8 valueOf(String str) {
        return (RFQ3AA8) Enum.valueOf(RFQ3AA8.class, str);
    }

    public static RFQ3AA8[] values() {
        return (RFQ3AA8[]) $VALUES.clone();
    }

    public abstract boolean isMasked(int i10, int i11);

    public final void unmaskBitMatrix(p095d1.AAnYcst aAnYcst, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            for (int i12 = 0; i12 < i10; i12++) {
                if (isMasked(i11, i12)) {
                    aAnYcst.zDWsfFRp(i12, i11);
                }
            }
        }
    }

    public /* synthetic */ RFQ3AA8(String str, int i10, MY3jR mY3jR) {
        this(str, i10);
    }
}
