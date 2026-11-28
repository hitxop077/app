package p122e;

import com.google.crypto.tink.shaded.protobuf.AL02fFI;
import com.google.crypto.tink.shaded.protobuf.HicDZW;
import com.google.crypto.tink.shaded.protobuf.IMpOqqn;
import com.google.crypto.tink.shaded.protobuf.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LksRT6 extends com.google.crypto.tink.shaded.protobuf.LksRT6 implements YcaGN {
    private static final LksRT6 DEFAULT_INSTANCE;
    public static final int KEY_MATERIAL_TYPE_FIELD_NUMBER = 3;
    private static volatile AL02fFI PARSER = null;
    public static final int TYPE_URL_FIELD_NUMBER = 1;
    public static final int VALUE_FIELD_NUMBER = 2;
    private int keyMaterialType_;
    private String typeUrl_ = "";
    private HicDZW value_ = HicDZW.EMPTY;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends com.google.crypto.tink.shaded.protobuf.LksRT6.MY3jR implements YcaGN {
        public /* synthetic */ AAnYcst(MY3jR mY3jR) {
            this();
        }

        public AAnYcst c1pvtY(RFQ3AA8 rfq3aa8) {
            jAM6dcNA();
            ((LksRT6) this.vo5p9AUA).hOK23P5(rfq3aa8);
            return this;
        }

        public AAnYcst eImdmIyv(String str) {
            jAM6dcNA();
            ((LksRT6) this.vo5p9AUA).yiLiUsMh(str);
            return this;
        }

        public AAnYcst mK94T(HicDZW hicDZW) {
            jAM6dcNA();
            ((LksRT6) this.vo5p9AUA).gOqrBax(hicDZW);
            return this;
        }

        public AAnYcst() {
            super(LksRT6.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[com.google.crypto.tink.shaded.protobuf.LksRT6.LNd998w.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[com.google.crypto.tink.shaded.protobuf.LksRT6.LNd998w.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[com.google.crypto.tink.shaded.protobuf.LksRT6.LNd998w.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[com.google.crypto.tink.shaded.protobuf.LksRT6.LNd998w.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[com.google.crypto.tink.shaded.protobuf.LksRT6.LNd998w.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                eszJ2B0a[com.google.crypto.tink.shaded.protobuf.LksRT6.LNd998w.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                eszJ2B0a[com.google.crypto.tink.shaded.protobuf.LksRT6.LNd998w.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                eszJ2B0a[com.google.crypto.tink.shaded.protobuf.LksRT6.LNd998w.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum RFQ3AA8 implements IMpOqqn.MY3jR {
        UNKNOWN_KEYMATERIAL(0),
        SYMMETRIC(1),
        ASYMMETRIC_PRIVATE(2),
        ASYMMETRIC_PUBLIC(3),
        REMOTE(4),
        UNRECOGNIZED(-1);

        public static final int ASYMMETRIC_PRIVATE_VALUE = 2;
        public static final int ASYMMETRIC_PUBLIC_VALUE = 3;
        public static final int REMOTE_VALUE = 4;
        public static final int SYMMETRIC_VALUE = 1;
        public static final int UNKNOWN_KEYMATERIAL_VALUE = 0;
        private static final IMpOqqn.AAnYcst internalValueMap = new MY3jR();
        private final int value;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements IMpOqqn.RFQ3AA8 {
            public static final IMpOqqn.RFQ3AA8 eszJ2B0a = new AAnYcst();

            @Override // com.google.crypto.tink.shaded.protobuf.IMpOqqn.RFQ3AA8
            public boolean eszJ2B0a(int i10) {
                return RFQ3AA8.forNumber(i10) != null;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements IMpOqqn.AAnYcst {
        }

        RFQ3AA8(int i10) {
            this.value = i10;
        }

        public static RFQ3AA8 forNumber(int i10) {
            if (i10 == 0) {
                return UNKNOWN_KEYMATERIAL;
            }
            if (i10 == 1) {
                return SYMMETRIC;
            }
            if (i10 == 2) {
                return ASYMMETRIC_PRIVATE;
            }
            if (i10 == 3) {
                return ASYMMETRIC_PUBLIC;
            }
            if (i10 != 4) {
                return null;
            }
            return REMOTE;
        }

        public static IMpOqqn.AAnYcst internalGetValueMap() {
            return internalValueMap;
        }

        public static IMpOqqn.RFQ3AA8 internalGetVerifier() {
            return AAnYcst.eszJ2B0a;
        }

        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static RFQ3AA8 valueOf(int i10) {
            return forNumber(i10);
        }
    }

    static {
        LksRT6 lksRT6 = new LksRT6();
        DEFAULT_INSTANCE = lksRT6;
        com.google.crypto.tink.shaded.protobuf.LksRT6.ceTXybVl(LksRT6.class, lksRT6);
    }

    public static LksRT6 aNB31q() {
        return DEFAULT_INSTANCE;
    }

    public static AAnYcst rrOpSI() {
        return (AAnYcst) DEFAULT_INSTANCE.mTWLV();
    }

    public RFQ3AA8 fIz14cTt() {
        RFQ3AA8 rfq3aa8ForNumber = RFQ3AA8.forNumber(this.keyMaterialType_);
        return rfq3aa8ForNumber == null ? RFQ3AA8.UNRECOGNIZED : rfq3aa8ForNumber;
    }

    public final void gOqrBax(HicDZW hicDZW) {
        hicDZW.getClass();
        this.value_ = hicDZW;
    }

    public final void hOK23P5(RFQ3AA8 rfq3aa8) {
        this.keyMaterialType_ = rfq3aa8.getNumber();
    }

    public HicDZW m7KrVcu() {
        return this.value_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.LksRT6
    public final Object rtsRj(com.google.crypto.tink.shaded.protobuf.LksRT6.LNd998w lNd998w, Object obj, Object obj2) {
        AL02fFI aAnYcst;
        MY3jR mY3jR = null;
        switch (MY3jR.eszJ2B0a[lNd998w.ordinal()]) {
            case 1:
                return new LksRT6();
            case 2:
                return new AAnYcst(mY3jR);
            case 3:
                return com.google.crypto.tink.shaded.protobuf.LksRT6.wtGiK9b(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"typeUrl_", "value_", "keyMaterialType_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                AL02fFI aL02fFI = PARSER;
                if (aL02fFI != null) {
                    return aL02fFI;
                }
                synchronized (LksRT6.class) {
                    try {
                        aAnYcst = PARSER;
                        if (aAnYcst == null) {
                            aAnYcst = new com.google.crypto.tink.shaded.protobuf.LksRT6.AAnYcst(DEFAULT_INSTANCE);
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

    public final void yiLiUsMh(String str) {
        str.getClass();
        this.typeUrl_ = str;
    }
}
