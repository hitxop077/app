package p307k0;

import com.google.protobuf.DrXCNOo9;
import com.google.protobuf.FsJiNjAN;
import com.google.protobuf.H8UuVVi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class N1vNRFSd extends H8UuVVi implements FsJiNjAN {
    public static final int CLIENT_TIME_US_FIELD_NUMBER = 1;
    private static final N1vNRFSd DEFAULT_INSTANCE;
    private static volatile DrXCNOo9 PARSER = null;
    public static final int SYSTEM_TIME_US_FIELD_NUMBER = 3;
    public static final int USER_TIME_US_FIELD_NUMBER = 2;
    private int bitField0_;
    private long clientTimeUs_;
    private long systemTimeUs_;
    private long userTimeUs_;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends H8UuVVi.MY3jR implements FsJiNjAN {
        public /* synthetic */ AAnYcst(MY3jR mY3jR) {
            this();
        }

        public AAnYcst eTQUrp(long j10) {
            n84TFkA9();
            ((N1vNRFSd) this.vo5p9AUA).pXVfQS(j10);
            return this;
        }

        public AAnYcst mK94T(long j10) {
            n84TFkA9();
            ((N1vNRFSd) this.vo5p9AUA).dhljW(j10);
            return this;
        }

        public AAnYcst nyeBEo(long j10) {
            n84TFkA9();
            ((N1vNRFSd) this.vo5p9AUA).baBvqf(j10);
            return this;
        }

        public AAnYcst() {
            super(N1vNRFSd.DEFAULT_INSTANCE);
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

    static {
        N1vNRFSd n1vNRFSd = new N1vNRFSd();
        DEFAULT_INSTANCE = n1vNRFSd;
        H8UuVVi.gOqrBax(N1vNRFSd.class, n1vNRFSd);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dhljW(long j10) {
        this.bitField0_ |= 1;
        this.clientTimeUs_ = j10;
    }

    public static AAnYcst htsFy() {
        return (AAnYcst) DEFAULT_INSTANCE.sMxPLer();
    }

    public final void baBvqf(long j10) {
        this.bitField0_ |= 2;
        this.userTimeUs_ = j10;
    }

    @Override // com.google.protobuf.H8UuVVi
    public final Object mK94T(H8UuVVi.LNd998w lNd998w, Object obj, Object obj2) {
        DrXCNOo9 aAnYcst;
        MY3jR mY3jR = null;
        switch (MY3jR.eszJ2B0a[lNd998w.ordinal()]) {
            case 1:
                return new N1vNRFSd();
            case 2:
                return new AAnYcst(mY3jR);
            case 3:
                return H8UuVVi.sVizei(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003ဂ\u0002", new Object[]{"bitField0_", "clientTimeUs_", "userTimeUs_", "systemTimeUs_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                DrXCNOo9 drXCNOo9 = PARSER;
                if (drXCNOo9 != null) {
                    return drXCNOo9;
                }
                synchronized (N1vNRFSd.class) {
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

    public final void pXVfQS(long j10) {
        this.bitField0_ |= 4;
        this.systemTimeUs_ = j10;
    }
}
