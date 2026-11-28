package p122e;

import com.google.crypto.tink.shaded.protobuf.AL02fFI;
import com.google.crypto.tink.shaded.protobuf.Gyx10a;
import com.google.crypto.tink.shaded.protobuf.HicDZW;
import com.google.crypto.tink.shaded.protobuf.LksRT6;
import com.google.crypto.tink.shaded.protobuf.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LNd998w extends LksRT6 implements YcaGN {
    public static final int AES_CTR_KEY_FIELD_NUMBER = 2;
    private static final LNd998w DEFAULT_INSTANCE;
    public static final int HMAC_KEY_FIELD_NUMBER = 3;
    private static volatile AL02fFI PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private XbU7b aesCtrKey_;
    private Jg4Z0Io9 hmacKey_;
    private int version_;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends LksRT6.MY3jR implements YcaGN {
        public /* synthetic */ AAnYcst(MY3jR mY3jR) {
            this();
        }

        public AAnYcst c1pvtY(XbU7b xbU7b) {
            jAM6dcNA();
            ((LNd998w) this.vo5p9AUA).hOK23P5(xbU7b);
            return this;
        }

        public AAnYcst eImdmIyv(Jg4Z0Io9 jg4Z0Io9) {
            jAM6dcNA();
            ((LNd998w) this.vo5p9AUA).yiLiUsMh(jg4Z0Io9);
            return this;
        }

        public AAnYcst mK94T(int i10) {
            jAM6dcNA();
            ((LNd998w) this.vo5p9AUA).gOqrBax(i10);
            return this;
        }

        public AAnYcst() {
            super(LNd998w.DEFAULT_INSTANCE);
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
        LNd998w lNd998w = new LNd998w();
        DEFAULT_INSTANCE = lNd998w;
        LksRT6.ceTXybVl(LNd998w.class, lNd998w);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gOqrBax(int i10) {
        this.version_ = i10;
    }

    public static AAnYcst m7KrVcu() {
        return (AAnYcst) DEFAULT_INSTANCE.mTWLV();
    }

    public static LNd998w rrOpSI(HicDZW hicDZW, Gyx10a gyx10a) {
        return (LNd998w) LksRT6.jdF33N(DEFAULT_INSTANCE, hicDZW, gyx10a);
    }

    public XbU7b aNB31q() {
        XbU7b xbU7b = this.aesCtrKey_;
        return xbU7b == null ? XbU7b.aNB31q() : xbU7b;
    }

    public Jg4Z0Io9 fIz14cTt() {
        Jg4Z0Io9 jg4Z0Io9 = this.hmacKey_;
        return jg4Z0Io9 == null ? Jg4Z0Io9.aNB31q() : jg4Z0Io9;
    }

    public final void hOK23P5(XbU7b xbU7b) {
        xbU7b.getClass();
        this.aesCtrKey_ = xbU7b;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.LksRT6
    public final Object rtsRj(LksRT6.LNd998w lNd998w, Object obj, Object obj2) {
        AL02fFI aAnYcst;
        MY3jR mY3jR = null;
        switch (MY3jR.eszJ2B0a[lNd998w.ordinal()]) {
            case 1:
                return new LNd998w();
            case 2:
                return new AAnYcst(mY3jR);
            case 3:
                return LksRT6.wtGiK9b(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\t", new Object[]{"version_", "aesCtrKey_", "hmacKey_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                AL02fFI aL02fFI = PARSER;
                if (aL02fFI != null) {
                    return aL02fFI;
                }
                synchronized (LNd998w.class) {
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

    public final void yiLiUsMh(Jg4Z0Io9 jg4Z0Io9) {
        jg4Z0Io9.getClass();
        this.hmacKey_ = jg4Z0Io9;
    }
}
