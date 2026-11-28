package p122e;

import com.google.crypto.tink.shaded.protobuf.AL02fFI;
import com.google.crypto.tink.shaded.protobuf.Gyx10a;
import com.google.crypto.tink.shaded.protobuf.IMpOqqn;
import com.google.crypto.tink.shaded.protobuf.LksRT6;
import com.google.crypto.tink.shaded.protobuf.YcaGN;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AliKj1I extends LksRT6 implements YcaGN {
    private static final AliKj1I DEFAULT_INSTANCE;
    public static final int KEY_FIELD_NUMBER = 2;
    private static volatile AL02fFI PARSER = null;
    public static final int PRIMARY_KEY_ID_FIELD_NUMBER = 1;
    private IMpOqqn.LNd998w key_ = LksRT6.oyaOvpOs();
    private int primaryKeyId_;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends LksRT6.MY3jR implements YcaGN {
        public /* synthetic */ AAnYcst(MY3jR mY3jR) {
            this();
        }

        public AAnYcst c1pvtY(RFQ3AA8 rfq3aa8) {
            jAM6dcNA();
            ((AliKj1I) this.vo5p9AUA).ydGaB1bU(rfq3aa8);
            return this;
        }

        public RFQ3AA8 eImdmIyv(int i10) {
            return ((AliKj1I) this.vo5p9AUA).fIz14cTt(i10);
        }

        public List eTQUrp() {
            return Collections.unmodifiableList(((AliKj1I) this.vo5p9AUA).m7KrVcu());
        }

        public int mK94T() {
            return ((AliKj1I) this.vo5p9AUA).sVizei();
        }

        public AAnYcst nyeBEo(int i10) {
            jAM6dcNA();
            ((AliKj1I) this.vo5p9AUA).gOqrBax(i10);
            return this;
        }

        public AAnYcst() {
            super(AliKj1I.DEFAULT_INSTANCE);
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
        public static final int KEY_DATA_FIELD_NUMBER = 1;
        public static final int KEY_ID_FIELD_NUMBER = 3;
        public static final int OUTPUT_PREFIX_TYPE_FIELD_NUMBER = 4;
        private static volatile AL02fFI PARSER = null;
        public static final int STATUS_FIELD_NUMBER = 2;
        private LksRT6 keyData_;
        private int keyId_;
        private int outputPrefixType_;
        private int status_;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends LksRT6.MY3jR implements YcaGN {
            public /* synthetic */ MY3jR(MY3jR mY3jR) {
                this();
            }

            public MY3jR c1pvtY(LksRT6 lksRT6) {
                jAM6dcNA();
                ((RFQ3AA8) this.vo5p9AUA).gOqrBax(lksRT6);
                return this;
            }

            public MY3jR eImdmIyv(int i10) {
                jAM6dcNA();
                ((RFQ3AA8) this.vo5p9AUA).bzHsCEa(i10);
                return this;
            }

            public MY3jR eTQUrp(RkdvoZ rkdvoZ) {
                jAM6dcNA();
                ((RFQ3AA8) this.vo5p9AUA).kOOHmYh(rkdvoZ);
                return this;
            }

            public MY3jR mK94T(AfGFIA afGFIA) {
                jAM6dcNA();
                ((RFQ3AA8) this.vo5p9AUA).jNLC3lHE(afGFIA);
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
        public void jNLC3lHE(AfGFIA afGFIA) {
            this.outputPrefixType_ = afGFIA.getNumber();
        }

        public static MY3jR yiLiUsMh() {
            return (MY3jR) DEFAULT_INSTANCE.mTWLV();
        }

        public final void bzHsCEa(int i10) {
            this.keyId_ = i10;
        }

        public LksRT6 fIz14cTt() {
            LksRT6 lksRT6 = this.keyData_;
            return lksRT6 == null ? LksRT6.aNB31q() : lksRT6;
        }

        public final void gOqrBax(LksRT6 lksRT6) {
            lksRT6.getClass();
            this.keyData_ = lksRT6;
        }

        public boolean hOK23P5() {
            return this.keyData_ != null;
        }

        public final void kOOHmYh(RkdvoZ rkdvoZ) {
            this.status_ = rkdvoZ.getNumber();
        }

        public AfGFIA m7KrVcu() {
            AfGFIA afGFIAForNumber = AfGFIA.forNumber(this.outputPrefixType_);
            return afGFIAForNumber == null ? AfGFIA.UNRECOGNIZED : afGFIAForNumber;
        }

        public RkdvoZ rrOpSI() {
            RkdvoZ rkdvoZForNumber = RkdvoZ.forNumber(this.status_);
            return rkdvoZForNumber == null ? RkdvoZ.UNRECOGNIZED : rkdvoZForNumber;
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
                    return LksRT6.wtGiK9b(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\t\u0002\f\u0003\u000b\u0004\f", new Object[]{"keyData_", "status_", "keyId_", "outputPrefixType_"});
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

        public int sVizei() {
            return this.keyId_;
        }
    }

    static {
        AliKj1I aliKj1I = new AliKj1I();
        DEFAULT_INSTANCE = aliKj1I;
        LksRT6.ceTXybVl(AliKj1I.class, aliKj1I);
    }

    public static AAnYcst hOK23P5() {
        return (AAnYcst) DEFAULT_INSTANCE.mTWLV();
    }

    public static AliKj1I yiLiUsMh(byte[] bArr, Gyx10a gyx10a) {
        return (AliKj1I) LksRT6.gA0EO(DEFAULT_INSTANCE, bArr, gyx10a);
    }

    public final void aNB31q() {
        if (this.key_.rJCQt16()) {
            return;
        }
        this.key_ = LksRT6.eTQUrp(this.key_);
    }

    public RFQ3AA8 fIz14cTt(int i10) {
        return (RFQ3AA8) this.key_.get(i10);
    }

    public final void gOqrBax(int i10) {
        this.primaryKeyId_ = i10;
    }

    public List m7KrVcu() {
        return this.key_;
    }

    public int rrOpSI() {
        return this.primaryKeyId_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.LksRT6
    public final Object rtsRj(LksRT6.LNd998w lNd998w, Object obj, Object obj2) {
        AL02fFI aAnYcst;
        MY3jR mY3jR = null;
        switch (MY3jR.eszJ2B0a[lNd998w.ordinal()]) {
            case 1:
                return new AliKj1I();
            case 2:
                return new AAnYcst(mY3jR);
            case 3:
                return LksRT6.wtGiK9b(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"primaryKeyId_", "key_", RFQ3AA8.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                AL02fFI aL02fFI = PARSER;
                if (aL02fFI != null) {
                    return aL02fFI;
                }
                synchronized (AliKj1I.class) {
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
        return this.key_.size();
    }

    public final void ydGaB1bU(RFQ3AA8 rfq3aa8) {
        rfq3aa8.getClass();
        aNB31q();
        this.key_.add(rfq3aa8);
    }
}
