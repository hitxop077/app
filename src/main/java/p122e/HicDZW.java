package p122e;

import com.google.crypto.tink.shaded.protobuf.AL02fFI;
import com.google.crypto.tink.shaded.protobuf.Gyx10a;
import com.google.crypto.tink.shaded.protobuf.LksRT6;
import com.google.crypto.tink.shaded.protobuf.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class HicDZW extends LksRT6 implements YcaGN {
    private static final HicDZW DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 3;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile AL02fFI PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private com.google.crypto.tink.shaded.protobuf.HicDZW keyValue_ = com.google.crypto.tink.shaded.protobuf.HicDZW.EMPTY;
    private Lx1jI params_;
    private int version_;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends LksRT6.MY3jR implements YcaGN {
        public /* synthetic */ AAnYcst(MY3jR mY3jR) {
            this();
        }

        public AAnYcst c1pvtY(com.google.crypto.tink.shaded.protobuf.HicDZW hicDZW) {
            jAM6dcNA();
            ((HicDZW) this.vo5p9AUA).hOK23P5(hicDZW);
            return this;
        }

        public AAnYcst eImdmIyv(Lx1jI lx1jI) {
            jAM6dcNA();
            ((HicDZW) this.vo5p9AUA).yiLiUsMh(lx1jI);
            return this;
        }

        public AAnYcst mK94T(int i10) {
            jAM6dcNA();
            ((HicDZW) this.vo5p9AUA).gOqrBax(i10);
            return this;
        }

        public AAnYcst() {
            super(HicDZW.DEFAULT_INSTANCE);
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
        HicDZW hicDZW = new HicDZW();
        DEFAULT_INSTANCE = hicDZW;
        LksRT6.ceTXybVl(HicDZW.class, hicDZW);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gOqrBax(int i10) {
        this.version_ = i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hOK23P5(com.google.crypto.tink.shaded.protobuf.HicDZW hicDZW) {
        hicDZW.getClass();
        this.keyValue_ = hicDZW;
    }

    public static AAnYcst m7KrVcu() {
        return (AAnYcst) DEFAULT_INSTANCE.mTWLV();
    }

    public static HicDZW rrOpSI(com.google.crypto.tink.shaded.protobuf.HicDZW hicDZW, Gyx10a gyx10a) {
        return (HicDZW) LksRT6.jdF33N(DEFAULT_INSTANCE, hicDZW, gyx10a);
    }

    public com.google.crypto.tink.shaded.protobuf.HicDZW aNB31q() {
        return this.keyValue_;
    }

    public Lx1jI fIz14cTt() {
        Lx1jI lx1jI = this.params_;
        return lx1jI == null ? Lx1jI.myMyVU() : lx1jI;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.LksRT6
    public final Object rtsRj(LksRT6.LNd998w lNd998w, Object obj, Object obj2) {
        AL02fFI aAnYcst;
        MY3jR mY3jR = null;
        switch (MY3jR.eszJ2B0a[lNd998w.ordinal()]) {
            case 1:
                return new HicDZW();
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
                synchronized (HicDZW.class) {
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

    public int sVizei() {
        return this.version_;
    }

    public final void yiLiUsMh(Lx1jI lx1jI) {
        lx1jI.getClass();
        this.params_ = lx1jI;
    }
}
