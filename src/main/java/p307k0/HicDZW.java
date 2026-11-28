package p307k0;

import com.google.protobuf.DrXCNOo9;
import com.google.protobuf.H8UuVVi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class HicDZW extends H8UuVVi implements JQAVH {
    public static final int APPLICATION_INFO_FIELD_NUMBER = 1;
    private static final HicDZW DEFAULT_INSTANCE;
    public static final int GAUGE_METRIC_FIELD_NUMBER = 4;
    public static final int NETWORK_REQUEST_METRIC_FIELD_NUMBER = 3;
    private static volatile DrXCNOo9 PARSER = null;
    public static final int TRACE_METRIC_FIELD_NUMBER = 2;
    public static final int TRANSPORT_INFO_FIELD_NUMBER = 5;
    private RFQ3AA8 applicationInfo_;
    private int bitField0_;
    private W7Cnq5 gaugeMetric_;
    private GU39Hcg networkRequestMetric_;
    private VVpVRy traceMetric_;
    private SFMiYa transportInfo_;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends H8UuVVi.MY3jR implements JQAVH {
        public /* synthetic */ AAnYcst(MY3jR mY3jR) {
            this();
        }

        public AAnYcst eTQUrp(W7Cnq5 w7Cnq5) {
            n84TFkA9();
            ((HicDZW) this.vo5p9AUA).oFBLnx7(w7Cnq5);
            return this;
        }

        public AAnYcst mK94T(RFQ3AA8.AAnYcst aAnYcst) {
            n84TFkA9();
            ((HicDZW) this.vo5p9AUA).zlPyDfl((RFQ3AA8) aAnYcst.jAM6dcNA());
            return this;
        }

        public AAnYcst nyeBEo(GU39Hcg gU39Hcg) {
            n84TFkA9();
            ((HicDZW) this.vo5p9AUA).gbFHS2(gU39Hcg);
            return this;
        }

        @Override // p307k0.JQAVH
        public boolean oZ7qYn() {
            return ((HicDZW) this.vo5p9AUA).oZ7qYn();
        }

        @Override // p307k0.JQAVH
        public W7Cnq5 osx7Pl0E() {
            return ((HicDZW) this.vo5p9AUA).osx7Pl0E();
        }

        @Override // p307k0.JQAVH
        public boolean rjljd6i() {
            return ((HicDZW) this.vo5p9AUA).rjljd6i();
        }

        @Override // p307k0.JQAVH
        public VVpVRy uTIfLNK0() {
            return ((HicDZW) this.vo5p9AUA).uTIfLNK0();
        }

        public AAnYcst wtGiK9b(VVpVRy vVpVRy) {
            n84TFkA9();
            ((HicDZW) this.vo5p9AUA).supclA(vVpVRy);
            return this;
        }

        @Override // p307k0.JQAVH
        public GU39Hcg zDWsfFRp() {
            return ((HicDZW) this.vo5p9AUA).zDWsfFRp();
        }

        @Override // p307k0.JQAVH
        public boolean zPJpxWz() {
            return ((HicDZW) this.vo5p9AUA).zPJpxWz();
        }

        public AAnYcst() {
            super(HicDZW.DEFAULT_INSTANCE);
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
        HicDZW hicDZW = new HicDZW();
        DEFAULT_INSTANCE = hicDZW;
        H8UuVVi.gOqrBax(HicDZW.class, hicDZW);
    }

    public static AAnYcst baBvqf() {
        return (AAnYcst) DEFAULT_INSTANCE.sMxPLer();
    }

    public RFQ3AA8 dhljW() {
        RFQ3AA8 rfq3aa8 = this.applicationInfo_;
        return rfq3aa8 == null ? RFQ3AA8.baBvqf() : rfq3aa8;
    }

    public final void gbFHS2(GU39Hcg gU39Hcg) {
        gU39Hcg.getClass();
        this.networkRequestMetric_ = gU39Hcg;
        this.bitField0_ |= 4;
    }

    @Override // com.google.protobuf.H8UuVVi
    public final Object mK94T(H8UuVVi.LNd998w lNd998w, Object obj, Object obj2) {
        DrXCNOo9 aAnYcst;
        MY3jR mY3jR = null;
        switch (MY3jR.eszJ2B0a[lNd998w.ordinal()]) {
            case 1:
                return new HicDZW();
            case 2:
                return new AAnYcst(mY3jR);
            case 3:
                return H8UuVVi.sVizei(DEFAULT_INSTANCE, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005ဉ\u0004", new Object[]{"bitField0_", "applicationInfo_", "traceMetric_", "networkRequestMetric_", "gaugeMetric_", "transportInfo_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                DrXCNOo9 drXCNOo9 = PARSER;
                if (drXCNOo9 != null) {
                    return drXCNOo9;
                }
                synchronized (HicDZW.class) {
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

    public final void oFBLnx7(W7Cnq5 w7Cnq5) {
        w7Cnq5.getClass();
        this.gaugeMetric_ = w7Cnq5;
        this.bitField0_ |= 8;
    }

    @Override // p307k0.JQAVH
    public boolean oZ7qYn() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // p307k0.JQAVH
    public W7Cnq5 osx7Pl0E() {
        W7Cnq5 w7Cnq5 = this.gaugeMetric_;
        return w7Cnq5 == null ? W7Cnq5.supclA() : w7Cnq5;
    }

    public boolean pXVfQS() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // p307k0.JQAVH
    public boolean rjljd6i() {
        return (this.bitField0_ & 4) != 0;
    }

    public final void supclA(VVpVRy vVpVRy) {
        vVpVRy.getClass();
        this.traceMetric_ = vVpVRy;
        this.bitField0_ |= 2;
    }

    @Override // p307k0.JQAVH
    public VVpVRy uTIfLNK0() {
        VVpVRy vVpVRy = this.traceMetric_;
        return vVpVRy == null ? VVpVRy.zgyCN88q() : vVpVRy;
    }

    @Override // p307k0.JQAVH
    public GU39Hcg zDWsfFRp() {
        GU39Hcg gU39Hcg = this.networkRequestMetric_;
        return gU39Hcg == null ? GU39Hcg.rCZ0V() : gU39Hcg;
    }

    @Override // p307k0.JQAVH
    public boolean zPJpxWz() {
        return (this.bitField0_ & 2) != 0;
    }

    public final void zlPyDfl(RFQ3AA8 rfq3aa8) {
        rfq3aa8.getClass();
        this.applicationInfo_ = rfq3aa8;
        this.bitField0_ |= 1;
    }
}
