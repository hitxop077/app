package p307k0;

import com.google.protobuf.DrXCNOo9;
import com.google.protobuf.FsJiNjAN;
import com.google.protobuf.H8UuVVi;
import com.google.protobuf.IMpOqqn;
import com.google.protobuf.RkdvoZ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Lx1jI extends H8UuVVi implements FsJiNjAN {
    private static final Lx1jI DEFAULT_INSTANCE;
    private static volatile DrXCNOo9 PARSER = null;
    public static final int SESSION_ID_FIELD_NUMBER = 1;
    public static final int SESSION_VERBOSITY_FIELD_NUMBER = 2;
    private static final IMpOqqn sessionVerbosity_converter_ = new MY3jR();
    private int bitField0_;
    private String sessionId_ = "";
    private RkdvoZ.LNd998w sessionVerbosity_ = H8UuVVi.eTQUrp();

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class AAnYcst {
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
    public class MY3jR implements IMpOqqn {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends H8UuVVi.MY3jR implements FsJiNjAN {
        public /* synthetic */ RFQ3AA8(MY3jR mY3jR) {
            this();
        }

        public RFQ3AA8 eTQUrp(String str) {
            n84TFkA9();
            ((Lx1jI) this.vo5p9AUA).zlPyDfl(str);
            return this;
        }

        public RFQ3AA8 mK94T(Bv3FS bv3FS) {
            n84TFkA9();
            ((Lx1jI) this.vo5p9AUA).oqgjooY(bv3FS);
            return this;
        }

        public RFQ3AA8() {
            super(Lx1jI.DEFAULT_INSTANCE);
        }
    }

    static {
        Lx1jI lx1jI = new Lx1jI();
        DEFAULT_INSTANCE = lx1jI;
        H8UuVVi.gOqrBax(Lx1jI.class, lx1jI);
    }

    public static RFQ3AA8 baBvqf() {
        return (RFQ3AA8) DEFAULT_INSTANCE.sMxPLer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zlPyDfl(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.sessionId_ = str;
    }

    public Bv3FS dhljW(int i10) {
        Bv3FS bv3FSForNumber = Bv3FS.forNumber(this.sessionVerbosity_.getInt(i10));
        return bv3FSForNumber == null ? Bv3FS.SESSION_VERBOSITY_NONE : bv3FSForNumber;
    }

    public final void htsFy() {
        RkdvoZ.LNd998w lNd998w = this.sessionVerbosity_;
        if (lNd998w.rJCQt16()) {
            return;
        }
        this.sessionVerbosity_ = H8UuVVi.ydGaB1bU(lNd998w);
    }

    @Override // com.google.protobuf.H8UuVVi
    public final Object mK94T(H8UuVVi.LNd998w lNd998w, Object obj, Object obj2) {
        DrXCNOo9 aAnYcst;
        MY3jR mY3jR = null;
        switch (AAnYcst.eszJ2B0a[lNd998w.ordinal()]) {
            case 1:
                return new Lx1jI();
            case 2:
                return new RFQ3AA8(mY3jR);
            case 3:
                return H8UuVVi.sVizei(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001e", new Object[]{"bitField0_", "sessionId_", "sessionVerbosity_", Bv3FS.internalGetVerifier()});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                DrXCNOo9 drXCNOo9 = PARSER;
                if (drXCNOo9 != null) {
                    return drXCNOo9;
                }
                synchronized (Lx1jI.class) {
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

    public final void oqgjooY(Bv3FS bv3FS) {
        bv3FS.getClass();
        htsFy();
        this.sessionVerbosity_.lJEvO(bv3FS.getNumber());
    }

    public int pXVfQS() {
        return this.sessionVerbosity_.size();
    }
}
