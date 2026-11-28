package p307k0;

import com.google.protobuf.DrXCNOo9;
import com.google.protobuf.FsJiNjAN;
import com.google.protobuf.H8UuVVi;
import com.google.protobuf.RkdvoZ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class W7Cnq5 extends H8UuVVi implements FsJiNjAN {
    public static final int ANDROID_MEMORY_READINGS_FIELD_NUMBER = 4;
    public static final int CPU_METRIC_READINGS_FIELD_NUMBER = 2;
    private static final W7Cnq5 DEFAULT_INSTANCE;
    public static final int GAUGE_METADATA_FIELD_NUMBER = 3;
    private static volatile DrXCNOo9 PARSER = null;
    public static final int SESSION_ID_FIELD_NUMBER = 1;
    private int bitField0_;
    private XbU7b gaugeMetadata_;
    private String sessionId_ = "";
    private RkdvoZ.N1vNRFSd cpuMetricReadings_ = H8UuVVi.nyeBEo();
    private RkdvoZ.N1vNRFSd androidMemoryReadings_ = H8UuVVi.nyeBEo();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class AAnYcst extends H8UuVVi.MY3jR implements FsJiNjAN {
        public /* synthetic */ AAnYcst(MY3jR mY3jR) {
            this();
        }

        public AAnYcst eTQUrp(N1vNRFSd n1vNRFSd) {
            n84TFkA9();
            ((W7Cnq5) this.vo5p9AUA).pXVfQS(n1vNRFSd);
            return this;
        }

        public AAnYcst mK94T(p307k0.AAnYcst aAnYcst) {
            n84TFkA9();
            ((W7Cnq5) this.vo5p9AUA).dhljW(aAnYcst);
            return this;
        }

        public AAnYcst nyeBEo(XbU7b xbU7b) {
            n84TFkA9();
            ((W7Cnq5) this.vo5p9AUA).yRhi0ouT(xbU7b);
            return this;
        }

        public AAnYcst wtGiK9b(String str) {
            n84TFkA9();
            ((W7Cnq5) this.vo5p9AUA).iQPti(str);
            return this;
        }

        public AAnYcst() {
            super(W7Cnq5.DEFAULT_INSTANCE);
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

    static {
        W7Cnq5 w7Cnq5 = new W7Cnq5();
        DEFAULT_INSTANCE = w7Cnq5;
        H8UuVVi.gOqrBax(W7Cnq5.class, w7Cnq5);
    }

    public static AAnYcst ajI4U() {
        return (AAnYcst) DEFAULT_INSTANCE.sMxPLer();
    }

    public static W7Cnq5 supclA() {
        return DEFAULT_INSTANCE;
    }

    public final void baBvqf() {
        RkdvoZ.N1vNRFSd n1vNRFSd = this.androidMemoryReadings_;
        if (n1vNRFSd.rJCQt16()) {
            return;
        }
        this.androidMemoryReadings_ = H8UuVVi.aNB31q(n1vNRFSd);
    }

    public XbU7b cn2fu() {
        XbU7b xbU7b = this.gaugeMetadata_;
        return xbU7b == null ? XbU7b.htsFy() : xbU7b;
    }

    public final void dhljW(p307k0.AAnYcst aAnYcst) {
        aAnYcst.getClass();
        baBvqf();
        this.androidMemoryReadings_.add(aAnYcst);
    }

    public boolean e13FQ6() {
        return (this.bitField0_ & 1) != 0;
    }

    public int gbFHS2() {
        return this.cpuMetricReadings_.size();
    }

    public final void iQPti(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.sessionId_ = str;
    }

    @Override // com.google.protobuf.H8UuVVi
    public final Object mK94T(H8UuVVi.LNd998w lNd998w, Object obj, Object obj2) {
        DrXCNOo9 aAnYcst;
        MY3jR mY3jR = null;
        switch (MY3jR.eszJ2B0a[lNd998w.ordinal()]) {
            case 1:
                return new W7Cnq5();
            case 2:
                return new AAnYcst(mY3jR);
            case 3:
                return H8UuVVi.sVizei(DEFAULT_INSTANCE, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဈ\u0000\u0002\u001b\u0003ဉ\u0001\u0004\u001b", new Object[]{"bitField0_", "sessionId_", "cpuMetricReadings_", N1vNRFSd.class, "gaugeMetadata_", "androidMemoryReadings_", p307k0.AAnYcst.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                DrXCNOo9 drXCNOo9 = PARSER;
                if (drXCNOo9 != null) {
                    return drXCNOo9;
                }
                synchronized (W7Cnq5.class) {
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

    public int oFBLnx7() {
        return this.androidMemoryReadings_.size();
    }

    public final void pXVfQS(N1vNRFSd n1vNRFSd) {
        n1vNRFSd.getClass();
        zlPyDfl();
        this.cpuMetricReadings_.add(n1vNRFSd);
    }

    public boolean qCP0O() {
        return (this.bitField0_ & 2) != 0;
    }

    public final void yRhi0ouT(XbU7b xbU7b) {
        xbU7b.getClass();
        this.gaugeMetadata_ = xbU7b;
        this.bitField0_ |= 2;
    }

    public final void zlPyDfl() {
        RkdvoZ.N1vNRFSd n1vNRFSd = this.cpuMetricReadings_;
        if (n1vNRFSd.rJCQt16()) {
            return;
        }
        this.cpuMetricReadings_ = H8UuVVi.aNB31q(n1vNRFSd);
    }
}
