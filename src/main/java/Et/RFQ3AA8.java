package Et;

import com.google.protobuf.DrXCNOo9;
import com.google.protobuf.FsJiNjAN;
import com.google.protobuf.H8UuVVi;
import com.google.protobuf.MCUSO;
import com.google.protobuf.QChIE25g;
import com.google.protobuf.UjGBKKw;
import java.io.InputStream;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class RFQ3AA8 extends H8UuVVi implements FsJiNjAN {
    private static final RFQ3AA8 DEFAULT_INSTANCE;
    public static final int FLAGS_FIELD_NUMBER = 1;
    private static volatile DrXCNOo9 PARSER;
    private QChIE25g flags_ = QChIE25g.emptyMapField();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends H8UuVVi.MY3jR implements FsJiNjAN {
        public AAnYcst() {
            super(RFQ3AA8.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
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

    /* JADX INFO: renamed from: Et.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0040RFQ3AA8 {
        public static final UjGBKKw eszJ2B0a = UjGBKKw.zDWsfFRp(MCUSO.AAnYcst.STRING, "", MCUSO.AAnYcst.MESSAGE, Et.MY3jR.akPTh9t());
    }

    static {
        RFQ3AA8 rfq3aa8 = new RFQ3AA8();
        DEFAULT_INSTANCE = rfq3aa8;
        H8UuVVi.gOqrBax(RFQ3AA8.class, rfq3aa8);
    }

    public static RFQ3AA8 htsFy(InputStream inputStream) {
        return (RFQ3AA8) H8UuVVi.rrOpSI(DEFAULT_INSTANCE, inputStream);
    }

    public static AAnYcst oqgjooY() {
        return (AAnYcst) DEFAULT_INSTANCE.sMxPLer();
    }

    public final QChIE25g akPTh9t() {
        return this.flags_;
    }

    @Override // com.google.protobuf.H8UuVVi
    public final Object mK94T(H8UuVVi.LNd998w lNd998w, Object obj, Object obj2) {
        DrXCNOo9 aAnYcst;
        switch (MY3jR.eszJ2B0a[lNd998w.ordinal()]) {
            case 1:
                return new RFQ3AA8();
            case 2:
                return new AAnYcst();
            case 3:
                return H8UuVVi.sVizei(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"flags_", C0040RFQ3AA8.eszJ2B0a});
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

    public Map wZvYQ() {
        return Collections.unmodifiableMap(akPTh9t());
    }
}
