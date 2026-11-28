package p122e;

import com.google.crypto.tink.shaded.protobuf.AL02fFI;
import com.google.crypto.tink.shaded.protobuf.HicDZW;
import com.google.crypto.tink.shaded.protobuf.LksRT6;
import com.google.crypto.tink.shaded.protobuf.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class IMpOqqn extends LksRT6 implements YcaGN {
    private static final IMpOqqn DEFAULT_INSTANCE;
    public static final int OUTPUT_PREFIX_TYPE_FIELD_NUMBER = 3;
    private static volatile AL02fFI PARSER = null;
    public static final int TYPE_URL_FIELD_NUMBER = 1;
    public static final int VALUE_FIELD_NUMBER = 2;
    private int outputPrefixType_;
    private String typeUrl_ = "";
    private HicDZW value_ = HicDZW.EMPTY;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends LksRT6.MY3jR implements YcaGN {
        public /* synthetic */ AAnYcst(MY3jR mY3jR) {
            this();
        }

        public AAnYcst c1pvtY(AfGFIA afGFIA) {
            jAM6dcNA();
            ((IMpOqqn) this.vo5p9AUA).hOK23P5(afGFIA);
            return this;
        }

        public AAnYcst eImdmIyv(String str) {
            jAM6dcNA();
            ((IMpOqqn) this.vo5p9AUA).yiLiUsMh(str);
            return this;
        }

        public AAnYcst mK94T(HicDZW hicDZW) {
            jAM6dcNA();
            ((IMpOqqn) this.vo5p9AUA).gOqrBax(hicDZW);
            return this;
        }

        public AAnYcst() {
            super(IMpOqqn.DEFAULT_INSTANCE);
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
        IMpOqqn iMpOqqn = new IMpOqqn();
        DEFAULT_INSTANCE = iMpOqqn;
        LksRT6.ceTXybVl(IMpOqqn.class, iMpOqqn);
    }

    public static IMpOqqn aNB31q() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gOqrBax(HicDZW hicDZW) {
        hicDZW.getClass();
        this.value_ = hicDZW;
    }

    public static AAnYcst rrOpSI() {
        return (AAnYcst) DEFAULT_INSTANCE.mTWLV();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void yiLiUsMh(String str) {
        str.getClass();
        this.typeUrl_ = str;
    }

    public AfGFIA fIz14cTt() {
        AfGFIA afGFIAForNumber = AfGFIA.forNumber(this.outputPrefixType_);
        return afGFIAForNumber == null ? AfGFIA.UNRECOGNIZED : afGFIAForNumber;
    }

    public final void hOK23P5(AfGFIA afGFIA) {
        this.outputPrefixType_ = afGFIA.getNumber();
    }

    public HicDZW m7KrVcu() {
        return this.value_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.LksRT6
    public final Object rtsRj(LksRT6.LNd998w lNd998w, Object obj, Object obj2) {
        AL02fFI aAnYcst;
        MY3jR mY3jR = null;
        switch (MY3jR.eszJ2B0a[lNd998w.ordinal()]) {
            case 1:
                return new IMpOqqn();
            case 2:
                return new AAnYcst(mY3jR);
            case 3:
                return LksRT6.wtGiK9b(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"typeUrl_", "value_", "outputPrefixType_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                AL02fFI aL02fFI = PARSER;
                if (aL02fFI != null) {
                    return aL02fFI;
                }
                synchronized (IMpOqqn.class) {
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

    public String sVizei() {
        return this.typeUrl_;
    }
}
