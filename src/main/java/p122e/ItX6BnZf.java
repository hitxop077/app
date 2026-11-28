package p122e;

import com.google.crypto.tink.shaded.protobuf.AL02fFI;
import com.google.crypto.tink.shaded.protobuf.IMpOqqn;
import com.google.crypto.tink.shaded.protobuf.LksRT6;
import com.google.crypto.tink.shaded.protobuf.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ItX6BnZf extends LksRT6 implements YcaGN {
    private static final ItX6BnZf DEFAULT_INSTANCE;
    public static final int KEY_INFO_FIELD_NUMBER = 2;
    private static volatile AL02fFI PARSER = null;
    public static final int PRIMARY_KEY_ID_FIELD_NUMBER = 1;
    private IMpOqqn.LNd998w keyInfo_ = LksRT6.oyaOvpOs();
    private int primaryKeyId_;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends LksRT6.MY3jR implements YcaGN {
        public /* synthetic */ AAnYcst(MY3jR mY3jR) {
            this();
        }

        public AAnYcst c1pvtY(RFQ3AA8 rfq3aa8) {
            jAM6dcNA();
            ((ItX6BnZf) this.vo5p9AUA).ydGaB1bU(rfq3aa8);
            return this;
        }

        public AAnYcst eImdmIyv(int i10) {
            jAM6dcNA();
            ((ItX6BnZf) this.vo5p9AUA).m7KrVcu(i10);
            return this;
        }

        public AAnYcst() {
            super(ItX6BnZf.DEFAULT_INSTANCE);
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

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends LksRT6 implements YcaGN {
        private static final RFQ3AA8 DEFAULT_INSTANCE;
        public static final int KEY_ID_FIELD_NUMBER = 3;
        public static final int OUTPUT_PREFIX_TYPE_FIELD_NUMBER = 4;
        private static volatile AL02fFI PARSER = null;
        public static final int STATUS_FIELD_NUMBER = 2;
        public static final int TYPE_URL_FIELD_NUMBER = 1;
        private int keyId_;
        private int outputPrefixType_;
        private int status_;
        private String typeUrl_ = "";

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends LksRT6.MY3jR implements YcaGN {
            public /* synthetic */ MY3jR(MY3jR mY3jR) {
                this();
            }

            public MY3jR c1pvtY(int i10) {
                jAM6dcNA();
                ((RFQ3AA8) this.vo5p9AUA).m7KrVcu(i10);
                return this;
            }

            public MY3jR eImdmIyv(AfGFIA afGFIA) {
                jAM6dcNA();
                ((RFQ3AA8) this.vo5p9AUA).rrOpSI(afGFIA);
                return this;
            }

            public MY3jR eTQUrp(String str) {
                jAM6dcNA();
                ((RFQ3AA8) this.vo5p9AUA).yiLiUsMh(str);
                return this;
            }

            public MY3jR mK94T(RkdvoZ rkdvoZ) {
                jAM6dcNA();
                ((RFQ3AA8) this.vo5p9AUA).hOK23P5(rkdvoZ);
                return this;
            }

            public MY3jR() {
                super(RFQ3AA8.DEFAULT_INSTANCE);
            }
        }

        static {
            RFQ3AA8 rfq3aa8 = new RFQ3AA8();
            DEFAULT_INSTANCE = rfq3aa8;
            LksRT6.ceTXybVl(RFQ3AA8.class, rfq3aa8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void hOK23P5(RkdvoZ rkdvoZ) {
            this.status_ = rkdvoZ.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void m7KrVcu(int i10) {
            this.keyId_ = i10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void rrOpSI(AfGFIA afGFIA) {
            this.outputPrefixType_ = afGFIA.getNumber();
        }

        public static MY3jR sVizei() {
            return (MY3jR) DEFAULT_INSTANCE.mTWLV();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void yiLiUsMh(String str) {
            str.getClass();
            this.typeUrl_ = str;
        }

        public int fIz14cTt() {
            return this.keyId_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.LksRT6
        public final Object rtsRj(LksRT6.LNd998w lNd998w, Object obj, Object obj2) {
            AL02fFI aAnYcst;
            MY3jR mY3jR = null;
            switch (MY3jR.eszJ2B0a[lNd998w.ordinal()]) {
                case 1:
                    return new RFQ3AA8();
                case 2:
                    return new MY3jR(mY3jR);
                case 3:
                    return LksRT6.wtGiK9b(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002\f\u0003\u000b\u0004\f", new Object[]{"typeUrl_", "status_", "keyId_", "outputPrefixType_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    AL02fFI aL02fFI = PARSER;
                    if (aL02fFI != null) {
                        return aL02fFI;
                    }
                    synchronized (RFQ3AA8.class) {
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
    }

    static {
        ItX6BnZf itX6BnZf = new ItX6BnZf();
        DEFAULT_INSTANCE = itX6BnZf;
        LksRT6.ceTXybVl(ItX6BnZf.class, itX6BnZf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m7KrVcu(int i10) {
        this.primaryKeyId_ = i10;
    }

    public static AAnYcst sVizei() {
        return (AAnYcst) DEFAULT_INSTANCE.mTWLV();
    }

    public final void aNB31q() {
        if (this.keyInfo_.rJCQt16()) {
            return;
        }
        this.keyInfo_ = LksRT6.eTQUrp(this.keyInfo_);
    }

    public RFQ3AA8 fIz14cTt(int i10) {
        return (RFQ3AA8) this.keyInfo_.get(i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.LksRT6
    public final Object rtsRj(LksRT6.LNd998w lNd998w, Object obj, Object obj2) {
        AL02fFI aAnYcst;
        MY3jR mY3jR = null;
        switch (MY3jR.eszJ2B0a[lNd998w.ordinal()]) {
            case 1:
                return new ItX6BnZf();
            case 2:
                return new AAnYcst(mY3jR);
            case 3:
                return LksRT6.wtGiK9b(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"primaryKeyId_", "keyInfo_", RFQ3AA8.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                AL02fFI aL02fFI = PARSER;
                if (aL02fFI != null) {
                    return aL02fFI;
                }
                synchronized (ItX6BnZf.class) {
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

    public final void ydGaB1bU(RFQ3AA8 rfq3aa8) {
        rfq3aa8.getClass();
        aNB31q();
        this.keyInfo_.add(rfq3aa8);
    }
}
