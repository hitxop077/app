package Et;

import com.google.protobuf.DrXCNOo9;
import com.google.protobuf.FsJiNjAN;
import com.google.protobuf.GU39Hcg;
import com.google.protobuf.H8UuVVi;
import com.google.protobuf.RkdvoZ;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR extends H8UuVVi implements FsJiNjAN {
    public static final int CONSTRAINED_VALUES_FIELD_NUMBER = 8;
    private static final MY3jR DEFAULT_INSTANCE;
    private static volatile DrXCNOo9 PARSER;
    private RkdvoZ.N1vNRFSd constrainedValues_ = H8UuVVi.nyeBEo();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends H8UuVVi.MY3jR implements FsJiNjAN {
        public AAnYcst() {
            super(MY3jR.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: renamed from: Et.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class C0038MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[H8UuVVi.LNd998w.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[H8UuVVi.LNd998w.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[H8UuVVi.LNd998w.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[H8UuVVi.LNd998w.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[H8UuVVi.LNd998w.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                eszJ2B0a[H8UuVVi.LNd998w.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                eszJ2B0a[H8UuVVi.LNd998w.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                eszJ2B0a[H8UuVVi.LNd998w.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends H8UuVVi implements FsJiNjAN {
        public static final int APPLY_EVEN_IF_CRONET_TELEMETRY_DISABLED_FIELD_NUMBER = 8;
        public static final int APP_ID_FIELD_NUMBER = 1;
        public static final int BOOL_VALUE_FIELD_NUMBER = 3;
        public static final int BYTES_VALUE_FIELD_NUMBER = 7;
        private static final RFQ3AA8 DEFAULT_INSTANCE;
        public static final int FLOAT_VALUE_FIELD_NUMBER = 5;
        public static final int INT_VALUE_FIELD_NUMBER = 4;
        public static final int MIN_VERSION_FIELD_NUMBER = 2;
        private static volatile DrXCNOo9 PARSER = null;
        public static final int STRING_VALUE_FIELD_NUMBER = 6;
        private boolean applyEvenIfCronetTelemetryDisabled_;
        private int bitField0_;
        private Object value_;
        private int valueCase_ = 0;
        private String appId_ = "";
        private String minVersion_ = "";

        /* JADX INFO: compiled from: Obfuscated */
        public enum AAnYcst {
            BOOL_VALUE(3),
            INT_VALUE(4),
            FLOAT_VALUE(5),
            STRING_VALUE(6),
            BYTES_VALUE(7),
            VALUE_NOT_SET(0);

            private final int value;

            AAnYcst(int i10) {
                this.value = i10;
            }

            public static AAnYcst forNumber(int i10) {
                if (i10 == 0) {
                    return VALUE_NOT_SET;
                }
                if (i10 == 3) {
                    return BOOL_VALUE;
                }
                if (i10 == 4) {
                    return INT_VALUE;
                }
                if (i10 == 5) {
                    return FLOAT_VALUE;
                }
                if (i10 == 6) {
                    return STRING_VALUE;
                }
                if (i10 != 7) {
                    return null;
                }
                return BYTES_VALUE;
            }

            public int getNumber() {
                return this.value;
            }

            @Deprecated
            public static AAnYcst valueOf(int i10) {
                return forNumber(i10);
            }
        }

        /* JADX INFO: renamed from: Et.MY3jR$RFQ3AA8$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0039MY3jR extends H8UuVVi.MY3jR implements FsJiNjAN {
            public C0039MY3jR() {
                super(RFQ3AA8.DEFAULT_INSTANCE);
            }
        }

        static {
            RFQ3AA8 rfq3aa8 = new RFQ3AA8();
            DEFAULT_INSTANCE = rfq3aa8;
            H8UuVVi.gOqrBax(RFQ3AA8.class, rfq3aa8);
        }

        public boolean akPTh9t() {
            return this.applyEvenIfCronetTelemetryDisabled_;
        }

        public String baBvqf() {
            return this.minVersion_;
        }

        public float dhljW() {
            if (this.valueCase_ == 5) {
                return ((Float) this.value_).floatValue();
            }
            return 0.0f;
        }

        public boolean gbFHS2() {
            return (this.bitField0_ & 1) != 0;
        }

        public GU39Hcg htsFy() {
            return this.valueCase_ == 7 ? (GU39Hcg) this.value_ : GU39Hcg.EMPTY;
        }

        @Override // com.google.protobuf.H8UuVVi
        public final Object mK94T(H8UuVVi.LNd998w lNd998w, Object obj, Object obj2) {
            DrXCNOo9 aAnYcst;
            switch (C0038MY3jR.eszJ2B0a[lNd998w.ordinal()]) {
                case 1:
                    return new RFQ3AA8();
                case 2:
                    return new C0039MY3jR();
                case 3:
                    return H8UuVVi.sVizei(DEFAULT_INSTANCE, "\u0001\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003:\u0000\u00045\u0000\u00054\u0000\u0006;\u0000\u0007=\u0000\bဇ\u0002", new Object[]{"value_", "valueCase_", "bitField0_", "appId_", "minVersion_", "applyEvenIfCronetTelemetryDisabled_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    DrXCNOo9 drXCNOo9 = PARSER;
                    if (drXCNOo9 != null) {
                        return drXCNOo9;
                    }
                    synchronized (RFQ3AA8.class) {
                        try {
                            aAnYcst = PARSER;
                            if (aAnYcst == null) {
                                aAnYcst = new H8UuVVi.AAnYcst(DEFAULT_INSTANCE);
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

        public AAnYcst oFBLnx7() {
            return AAnYcst.forNumber(this.valueCase_);
        }

        public boolean oqgjooY() {
            if (this.valueCase_ == 3) {
                return ((Boolean) this.value_).booleanValue();
            }
            return false;
        }

        public long pXVfQS() {
            if (this.valueCase_ == 4) {
                return ((Long) this.value_).longValue();
            }
            return 0L;
        }

        public boolean supclA() {
            return (this.bitField0_ & 2) != 0;
        }

        public String wZvYQ() {
            return this.appId_;
        }

        public String zlPyDfl() {
            return this.valueCase_ == 6 ? (String) this.value_ : "";
        }
    }

    static {
        MY3jR mY3jR = new MY3jR();
        DEFAULT_INSTANCE = mY3jR;
        H8UuVVi.gOqrBax(MY3jR.class, mY3jR);
    }

    public static MY3jR akPTh9t() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.H8UuVVi
    public final Object mK94T(H8UuVVi.LNd998w lNd998w, Object obj, Object obj2) {
        DrXCNOo9 aAnYcst;
        switch (C0038MY3jR.eszJ2B0a[lNd998w.ordinal()]) {
            case 1:
                return new MY3jR();
            case 2:
                return new AAnYcst();
            case 3:
                return H8UuVVi.sVizei(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\b\b\u0001\u0000\u0001\u0000\b\u001b", new Object[]{"constrainedValues_", RFQ3AA8.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                DrXCNOo9 drXCNOo9 = PARSER;
                if (drXCNOo9 != null) {
                    return drXCNOo9;
                }
                synchronized (MY3jR.class) {
                    try {
                        aAnYcst = PARSER;
                        if (aAnYcst == null) {
                            aAnYcst = new H8UuVVi.AAnYcst(DEFAULT_INSTANCE);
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

    public List wZvYQ() {
        return this.constrainedValues_;
    }
}
