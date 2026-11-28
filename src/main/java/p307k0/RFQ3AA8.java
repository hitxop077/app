package p307k0;

import com.google.protobuf.DrXCNOo9;
import com.google.protobuf.FsJiNjAN;
import com.google.protobuf.H8UuVVi;
import com.google.protobuf.MCUSO;
import com.google.protobuf.QChIE25g;
import com.google.protobuf.UjGBKKw;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 extends H8UuVVi implements FsJiNjAN {
    public static final int ANDROID_APP_INFO_FIELD_NUMBER = 3;
    public static final int APPLICATION_PROCESS_STATE_FIELD_NUMBER = 5;
    public static final int APP_INSTANCE_ID_FIELD_NUMBER = 2;
    public static final int CUSTOM_ATTRIBUTES_FIELD_NUMBER = 6;
    private static final RFQ3AA8 DEFAULT_INSTANCE;
    public static final int GOOGLE_APP_ID_FIELD_NUMBER = 1;
    private static volatile DrXCNOo9 PARSER;
    private p307k0.MY3jR androidAppInfo_;
    private int applicationProcessState_;
    private int bitField0_;
    private QChIE25g customAttributes_ = QChIE25g.emptyMapField();
    private String googleAppId_ = "";
    private String appInstanceId_ = "";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends H8UuVVi.MY3jR implements FsJiNjAN {
        public /* synthetic */ AAnYcst(MY3jR mY3jR) {
            this();
        }

        public AAnYcst eTQUrp(Map map) {
            n84TFkA9();
            ((RFQ3AA8) this.vo5p9AUA).zlPyDfl().putAll(map);
            return this;
        }

        public AAnYcst gA0EO(String str) {
            n84TFkA9();
            ((RFQ3AA8) this.vo5p9AUA).rCZ0V(str);
            return this;
        }

        public AAnYcst jdF33N(LNd998w lNd998w) {
            n84TFkA9();
            ((RFQ3AA8) this.vo5p9AUA).iQPti(lNd998w);
            return this;
        }

        public boolean mK94T() {
            return ((RFQ3AA8) this.vo5p9AUA).gbFHS2();
        }

        public AAnYcst nyeBEo(k0.MY3jR.AAnYcst aAnYcst) {
            n84TFkA9();
            ((RFQ3AA8) this.vo5p9AUA).ajI4U((p307k0.MY3jR) aAnYcst.jAM6dcNA());
            return this;
        }

        public AAnYcst wtGiK9b(String str) {
            n84TFkA9();
            ((RFQ3AA8) this.vo5p9AUA).yRhi0ouT(str);
            return this;
        }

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

    /* JADX INFO: renamed from: k0.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1487RFQ3AA8 {
        public static final UjGBKKw eszJ2B0a;

        static {
            MCUSO.AAnYcst aAnYcst = MCUSO.AAnYcst.STRING;
            eszJ2B0a = UjGBKKw.zDWsfFRp(aAnYcst, "", aAnYcst, "");
        }
    }

    static {
        RFQ3AA8 rfq3aa8 = new RFQ3AA8();
        DEFAULT_INSTANCE = rfq3aa8;
        H8UuVVi.gOqrBax(RFQ3AA8.class, rfq3aa8);
    }

    public static RFQ3AA8 baBvqf() {
        return DEFAULT_INSTANCE;
    }

    public static AAnYcst e13FQ6() {
        return (AAnYcst) DEFAULT_INSTANCE.sMxPLer();
    }

    public final void ajI4U(p307k0.MY3jR mY3jR) {
        mY3jR.getClass();
        this.androidAppInfo_ = mY3jR;
        this.bitField0_ |= 4;
    }

    public boolean cn2fu() {
        return (this.bitField0_ & 1) != 0;
    }

    public boolean gbFHS2() {
        return (this.bitField0_ & 2) != 0;
    }

    public final void iQPti(LNd998w lNd998w) {
        this.applicationProcessState_ = lNd998w.getNumber();
        this.bitField0_ |= 8;
    }

    @Override // com.google.protobuf.H8UuVVi
    public final Object mK94T(H8UuVVi.LNd998w lNd998w, Object obj, Object obj2) {
        DrXCNOo9 aAnYcst;
        MY3jR mY3jR = null;
        switch (MY3jR.eszJ2B0a[lNd998w.ordinal()]) {
            case 1:
                return new RFQ3AA8();
            case 2:
                return new AAnYcst(mY3jR);
            case 3:
                return H8UuVVi.sVizei(DEFAULT_INSTANCE, "\u0001\u0005\u0000\u0001\u0001\u0006\u0005\u0001\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0005ဌ\u0003\u00062", new Object[]{"bitField0_", "googleAppId_", "appInstanceId_", "androidAppInfo_", "applicationProcessState_", LNd998w.internalGetVerifier(), "customAttributes_", C1487RFQ3AA8.eszJ2B0a});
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

    public boolean oFBLnx7() {
        return (this.bitField0_ & 4) != 0;
    }

    public p307k0.MY3jR pXVfQS() {
        p307k0.MY3jR mY3jR = this.androidAppInfo_;
        return mY3jR == null ? p307k0.MY3jR.htsFy() : mY3jR;
    }

    public final QChIE25g qCP0O() {
        if (!this.customAttributes_.isMutable()) {
            this.customAttributes_ = this.customAttributes_.mutableCopy();
        }
        return this.customAttributes_;
    }

    public final void rCZ0V(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.googleAppId_ = str;
    }

    public boolean supclA() {
        return (this.bitField0_ & 8) != 0;
    }

    public final void yRhi0ouT(String str) {
        str.getClass();
        this.bitField0_ |= 2;
        this.appInstanceId_ = str;
    }

    public final Map zlPyDfl() {
        return qCP0O();
    }
}
