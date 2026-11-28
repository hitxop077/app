package p307k0;

import com.google.protobuf.DrXCNOo9;
import com.google.protobuf.FsJiNjAN;
import com.google.protobuf.H8UuVVi;
import com.google.protobuf.RkdvoZ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class SFMiYa extends H8UuVVi implements FsJiNjAN {
    private static final SFMiYa DEFAULT_INSTANCE;
    public static final int DISPATCH_DESTINATION_FIELD_NUMBER = 1;
    private static volatile DrXCNOo9 PARSER;
    private int bitField0_;
    private int dispatchDestination_;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class AAnYcst extends H8UuVVi.MY3jR implements FsJiNjAN {
        public /* synthetic */ AAnYcst(MY3jR mY3jR) {
            this();
        }

        public AAnYcst() {
            super(SFMiYa.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static /* synthetic */ class MY3jR {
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
    /* JADX INFO: loaded from: classes8.dex */
    public enum RFQ3AA8 implements RkdvoZ.MY3jR {
        SOURCE_UNKNOWN(0),
        FL_LEGACY_V1(1);

        public static final int FL_LEGACY_V1_VALUE = 1;
        public static final int SOURCE_UNKNOWN_VALUE = 0;
        private static final RkdvoZ.AAnYcst internalValueMap = new MY3jR();
        private final int value;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements RkdvoZ.RFQ3AA8 {
            public static final RkdvoZ.RFQ3AA8 eszJ2B0a = new AAnYcst();

            @Override // com.google.protobuf.RkdvoZ.RFQ3AA8
            public boolean eszJ2B0a(int i10) {
                return RFQ3AA8.forNumber(i10) != null;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements RkdvoZ.AAnYcst {
        }

        RFQ3AA8(int i10) {
            this.value = i10;
        }

        public static RFQ3AA8 forNumber(int i10) {
            if (i10 == 0) {
                return SOURCE_UNKNOWN;
            }
            if (i10 != 1) {
                return null;
            }
            return FL_LEGACY_V1;
        }

        public static RkdvoZ.AAnYcst internalGetValueMap() {
            return internalValueMap;
        }

        public static RkdvoZ.RFQ3AA8 internalGetVerifier() {
            return AAnYcst.eszJ2B0a;
        }

        @Override // com.google.protobuf.RkdvoZ.MY3jR
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static RFQ3AA8 valueOf(int i10) {
            return forNumber(i10);
        }
    }

    static {
        SFMiYa sFMiYa = new SFMiYa();
        DEFAULT_INSTANCE = sFMiYa;
        H8UuVVi.gOqrBax(SFMiYa.class, sFMiYa);
    }

    @Override // com.google.protobuf.H8UuVVi
    public final Object mK94T(H8UuVVi.LNd998w lNd998w, Object obj, Object obj2) {
        DrXCNOo9 aAnYcst;
        MY3jR mY3jR = null;
        switch (MY3jR.eszJ2B0a[lNd998w.ordinal()]) {
            case 1:
                return new SFMiYa();
            case 2:
                return new AAnYcst(mY3jR);
            case 3:
                return H8UuVVi.sVizei(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဌ\u0000", new Object[]{"bitField0_", "dispatchDestination_", RFQ3AA8.internalGetVerifier()});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                DrXCNOo9 drXCNOo9 = PARSER;
                if (drXCNOo9 != null) {
                    return drXCNOo9;
                }
                synchronized (SFMiYa.class) {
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
}
