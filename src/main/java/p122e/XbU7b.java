package p122e;

import com.google.crypto.tink.shaded.protobuf.AL02fFI;
import com.google.crypto.tink.shaded.protobuf.Gyx10a;
import com.google.crypto.tink.shaded.protobuf.HicDZW;
import com.google.crypto.tink.shaded.protobuf.LksRT6;
import com.google.crypto.tink.shaded.protobuf.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XbU7b extends LksRT6 implements YcaGN {
    private static final XbU7b DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 3;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile AL02fFI PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private HicDZW keyValue_ = HicDZW.EMPTY;
    private GU39Hcg params_;
    private int version_;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends LksRT6.MY3jR implements YcaGN {
        public /* synthetic */ AAnYcst(MY3jR mY3jR) {
            this();
        }

        public AAnYcst c1pvtY(HicDZW hicDZW) {
            jAM6dcNA();
            ((XbU7b) this.vo5p9AUA).yiLiUsMh(hicDZW);
            return this;
        }

        public AAnYcst eImdmIyv(GU39Hcg gU39Hcg) {
            jAM6dcNA();
            ((XbU7b) this.vo5p9AUA).gOqrBax(gU39Hcg);
            return this;
        }

        public AAnYcst mK94T(int i10) {
            jAM6dcNA();
            ((XbU7b) this.vo5p9AUA).bzHsCEa(i10);
            return this;
        }

        public AAnYcst() {
            super(XbU7b.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[LksRT6.LNd998w.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[LksRT6.LNd998w.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[LksRT6.LNd998w.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[LksRT6.LNd998w.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[LksRT6.LNd998w.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                eszJ2B0a[LksRT6.LNd998w.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                eszJ2B0a[LksRT6.LNd998w.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                eszJ2B0a[LksRT6.LNd998w.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    static {
        XbU7b xbU7b = new XbU7b();
        DEFAULT_INSTANCE = xbU7b;
        LksRT6.ceTXybVl(XbU7b.class, xbU7b);
    }

    public static XbU7b aNB31q() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bzHsCEa(int i10) {
        this.version_ = i10;
    }

    public static XbU7b hOK23P5(HicDZW hicDZW, Gyx10a gyx10a) {
        return (XbU7b) LksRT6.jdF33N(DEFAULT_INSTANCE, hicDZW, gyx10a);
    }

    public static AAnYcst rrOpSI() {
        return (AAnYcst) DEFAULT_INSTANCE.mTWLV();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void yiLiUsMh(HicDZW hicDZW) {
        hicDZW.getClass();
        this.keyValue_ = hicDZW;
    }

    public HicDZW fIz14cTt() {
        return this.keyValue_;
    }

    public final void gOqrBax(GU39Hcg gU39Hcg) {
        gU39Hcg.getClass();
        this.params_ = gU39Hcg;
    }

    public int m7KrVcu() {
        return this.version_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.LksRT6
    public final Object rtsRj(LksRT6.LNd998w lNd998w, Object obj, Object obj2) {
        AL02fFI aAnYcst;
        MY3jR mY3jR = null;
        switch (MY3jR.eszJ2B0a[lNd998w.ordinal()]) {
            case 1:
                return new XbU7b();
            case 2:
                return new AAnYcst(mY3jR);
            case 3:
                return LksRT6.wtGiK9b(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\n", new Object[]{"version_", "params_", "keyValue_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                AL02fFI aL02fFI = PARSER;
                if (aL02fFI != null) {
                    return aL02fFI;
                }
                synchronized (XbU7b.class) {
                    try {
                        aAnYcst = PARSER;
                        if (aAnYcst == null) {
                            aAnYcst = new LksRT6.AAnYcst(DEFAULT_INSTANCE);
                            PARSER = aAnYcst;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return aAnYcst;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public GU39Hcg sVizei() {
        GU39Hcg gU39Hcg = this.params_;
        return gU39Hcg == null ? GU39Hcg.myMyVU() : gU39Hcg;
    }
}
