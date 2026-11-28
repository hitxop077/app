package p307k0;

import com.google.protobuf.DrXCNOo9;
import com.google.protobuf.FsJiNjAN;
import com.google.protobuf.H8UuVVi;
import com.google.protobuf.MCUSO;
import com.google.protobuf.QChIE25g;
import com.google.protobuf.RkdvoZ;
import com.google.protobuf.UjGBKKw;
import com.paytm.network.utils.RedirectTrail;
import java.util.List;
import kotlin.io.ConstantsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class GU39Hcg extends H8UuVVi implements FsJiNjAN {
    public static final int CLIENT_START_TIME_US_FIELD_NUMBER = 7;
    public static final int CUSTOM_ATTRIBUTES_FIELD_NUMBER = 12;
    private static final GU39Hcg DEFAULT_INSTANCE;
    public static final int HTTP_METHOD_FIELD_NUMBER = 2;
    public static final int HTTP_RESPONSE_CODE_FIELD_NUMBER = 5;
    public static final int NETWORK_CLIENT_ERROR_REASON_FIELD_NUMBER = 11;
    private static volatile DrXCNOo9 PARSER = null;
    public static final int PERF_SESSIONS_FIELD_NUMBER = 13;
    public static final int REQUEST_PAYLOAD_BYTES_FIELD_NUMBER = 3;
    public static final int RESPONSE_CONTENT_TYPE_FIELD_NUMBER = 6;
    public static final int RESPONSE_PAYLOAD_BYTES_FIELD_NUMBER = 4;
    public static final int TIME_TO_REQUEST_COMPLETED_US_FIELD_NUMBER = 8;
    public static final int TIME_TO_RESPONSE_COMPLETED_US_FIELD_NUMBER = 10;
    public static final int TIME_TO_RESPONSE_INITIATED_US_FIELD_NUMBER = 9;
    public static final int URL_FIELD_NUMBER = 1;
    private int bitField0_;
    private long clientStartTimeUs_;
    private int httpMethod_;
    private int httpResponseCode_;
    private int networkClientErrorReason_;
    private long requestPayloadBytes_;
    private long responsePayloadBytes_;
    private long timeToRequestCompletedUs_;
    private long timeToResponseCompletedUs_;
    private long timeToResponseInitiatedUs_;
    private QChIE25g customAttributes_ = QChIE25g.emptyMapField();
    private String url_ = "";
    private String responseContentType_ = "";
    private RkdvoZ.N1vNRFSd perfSessions_ = H8UuVVi.nyeBEo();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends H8UuVVi.MY3jR implements FsJiNjAN {
        public /* synthetic */ AAnYcst(MY3jR mY3jR) {
            this();
        }

        public AAnYcst aNB31q(long j10) {
            n84TFkA9();
            ((GU39Hcg) this.vo5p9AUA).sxIF4R1(j10);
            return this;
        }

        public AAnYcst ceTXybVl(int i10) {
            n84TFkA9();
            ((GU39Hcg) this.vo5p9AUA).oZuW0(i10);
            return this;
        }

        public AAnYcst d3penA(N1vNRFSd n1vNRFSd) {
            n84TFkA9();
            ((GU39Hcg) this.vo5p9AUA).rD35B(n1vNRFSd);
            return this;
        }

        public AAnYcst eTQUrp() {
            n84TFkA9();
            ((GU39Hcg) this.vo5p9AUA).ajI4U();
            return this;
        }

        public AAnYcst f4bPf(long j10) {
            n84TFkA9();
            ((GU39Hcg) this.vo5p9AUA).pwNLHN6(j10);
            return this;
        }

        public AAnYcst fk0tr(long j10) {
            n84TFkA9();
            ((GU39Hcg) this.vo5p9AUA).cSo0B(j10);
            return this;
        }

        public boolean gA0EO() {
            return ((GU39Hcg) this.vo5p9AUA).r5PETn();
        }

        public boolean jdF33N() {
            return ((GU39Hcg) this.vo5p9AUA).rE2D9ww();
        }

        public AAnYcst m7KrVcu(String str) {
            n84TFkA9();
            ((GU39Hcg) this.vo5p9AUA).elpzZmY(str);
            return this;
        }

        public AAnYcst mK94T(Iterable iterable) {
            n84TFkA9();
            ((GU39Hcg) this.vo5p9AUA).e13FQ6(iterable);
            return this;
        }

        public AAnYcst myMyVU(String str) {
            n84TFkA9();
            ((GU39Hcg) this.vo5p9AUA).h50zL1N(str);
            return this;
        }

        public long nyeBEo() {
            return ((GU39Hcg) this.vo5p9AUA).aB0u11();
        }

        public AAnYcst sVizei(long j10) {
            n84TFkA9();
            ((GU39Hcg) this.vo5p9AUA).hFmLjv(j10);
            return this;
        }

        public AAnYcst sgXstV(long j10) {
            n84TFkA9();
            ((GU39Hcg) this.vo5p9AUA).xAepMXB(j10);
            return this;
        }

        public boolean wtGiK9b() {
            return ((GU39Hcg) this.vo5p9AUA).pv6OM();
        }

        public AAnYcst ydGaB1bU(long j10) {
            n84TFkA9();
            ((GU39Hcg) this.vo5p9AUA).tV9jQB5(j10);
            return this;
        }

        public AAnYcst z3luKc(LNd998w lNd998w) {
            n84TFkA9();
            ((GU39Hcg) this.vo5p9AUA).bJd1xA(lNd998w);
            return this;
        }

        public AAnYcst() {
            super(GU39Hcg.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes2.dex */
    public enum LNd998w implements RkdvoZ.MY3jR {
        HTTP_METHOD_UNKNOWN(0),
        GET(1),
        PUT(2),
        POST(3),
        DELETE(4),
        HEAD(5),
        PATCH(6),
        OPTIONS(7),
        TRACE(8),
        CONNECT(9);

        public static final int CONNECT_VALUE = 9;
        public static final int DELETE_VALUE = 4;
        public static final int GET_VALUE = 1;
        public static final int HEAD_VALUE = 5;
        public static final int HTTP_METHOD_UNKNOWN_VALUE = 0;
        public static final int OPTIONS_VALUE = 7;
        public static final int PATCH_VALUE = 6;
        public static final int POST_VALUE = 3;
        public static final int PUT_VALUE = 2;
        public static final int TRACE_VALUE = 8;
        private static final RkdvoZ.AAnYcst internalValueMap = new MY3jR();
        private final int value;

        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes.dex */
        public static final class AAnYcst implements RkdvoZ.RFQ3AA8 {
            public static final RkdvoZ.RFQ3AA8 eszJ2B0a = new AAnYcst();

            @Override // com.google.protobuf.RkdvoZ.RFQ3AA8
            public boolean eszJ2B0a(int i10) {
                return LNd998w.forNumber(i10) != null;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes.dex */
        public class MY3jR implements RkdvoZ.AAnYcst {
        }

        LNd998w(int i10) {
            this.value = i10;
        }

        public static LNd998w forNumber(int i10) {
            switch (i10) {
                case 0:
                    return HTTP_METHOD_UNKNOWN;
                case 1:
                    return GET;
                case 2:
                    return PUT;
                case 3:
                    return POST;
                case 4:
                    return DELETE;
                case 5:
                    return HEAD;
                case 6:
                    return PATCH;
                case 7:
                    return OPTIONS;
                case 8:
                    return TRACE;
                case 9:
                    return CONNECT;
                default:
                    return null;
            }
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
        public static LNd998w valueOf(int i10) {
            return forNumber(i10);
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

    /* JADX INFO: compiled from: Obfuscated */
    public enum N1vNRFSd implements RkdvoZ.MY3jR {
        NETWORK_CLIENT_ERROR_REASON_UNKNOWN(0),
        GENERIC_CLIENT_ERROR(1);

        public static final int GENERIC_CLIENT_ERROR_VALUE = 1;
        public static final int NETWORK_CLIENT_ERROR_REASON_UNKNOWN_VALUE = 0;
        private static final RkdvoZ.AAnYcst internalValueMap = new MY3jR();
        private final int value;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements RkdvoZ.RFQ3AA8 {
            public static final RkdvoZ.RFQ3AA8 eszJ2B0a = new AAnYcst();

            @Override // com.google.protobuf.RkdvoZ.RFQ3AA8
            public boolean eszJ2B0a(int i10) {
                return N1vNRFSd.forNumber(i10) != null;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements RkdvoZ.AAnYcst {
        }

        N1vNRFSd(int i10) {
            this.value = i10;
        }

        public static N1vNRFSd forNumber(int i10) {
            if (i10 == 0) {
                return NETWORK_CLIENT_ERROR_REASON_UNKNOWN;
            }
            if (i10 != 1) {
                return null;
            }
            return GENERIC_CLIENT_ERROR;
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
        public static N1vNRFSd valueOf(int i10) {
            return forNumber(i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public static final UjGBKKw eszJ2B0a;

        static {
            MCUSO.AAnYcst aAnYcst = MCUSO.AAnYcst.STRING;
            eszJ2B0a = UjGBKKw.zDWsfFRp(aAnYcst, "", aAnYcst, "");
        }
    }

    static {
        GU39Hcg gU39Hcg = new GU39Hcg();
        DEFAULT_INSTANCE = gU39Hcg;
        H8UuVVi.gOqrBax(GU39Hcg.class, gU39Hcg);
    }

    public static AAnYcst o2Yc6s8() {
        return (AAnYcst) DEFAULT_INSTANCE.sMxPLer();
    }

    public static GU39Hcg rCZ0V() {
        return DEFAULT_INSTANCE;
    }

    public long aB0u11() {
        return this.timeToResponseInitiatedUs_;
    }

    public final void ajI4U() {
        this.bitField0_ &= -65;
        this.responseContentType_ = rCZ0V().k1RnCK1W();
    }

    public long asrpyB() {
        return this.requestPayloadBytes_;
    }

    public List ax4dV() {
        return this.perfSessions_;
    }

    public final void bJd1xA(LNd998w lNd998w) {
        this.httpMethod_ = lNd998w.getNumber();
        this.bitField0_ |= 2;
    }

    public long cNOKsX() {
        return this.timeToRequestCompletedUs_;
    }

    public final void cSo0B(long j10) {
        this.bitField0_ |= 128;
        this.clientStartTimeUs_ = j10;
    }

    public final void e13FQ6(Iterable iterable) {
        yRhi0ouT();
        com.google.protobuf.MY3jR.dUI84(iterable, this.perfSessions_);
    }

    public final void elpzZmY(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.url_ = str;
    }

    public boolean gGesuy64() {
        return (this.bitField0_ & 8) != 0;
    }

    public final void h50zL1N(String str) {
        str.getClass();
        this.bitField0_ |= 64;
        this.responseContentType_ = str;
    }

    public final void hFmLjv(long j10) {
        this.bitField0_ |= ConstantsKt.MINIMUM_BLOCK_SIZE;
        this.timeToResponseInitiatedUs_ = j10;
    }

    public long iQPti() {
        return this.clientStartTimeUs_;
    }

    public boolean jwHWK() {
        return (this.bitField0_ & 256) != 0;
    }

    public String k1RnCK1W() {
        return this.responseContentType_;
    }

    @Override // com.google.protobuf.H8UuVVi
    public final Object mK94T(H8UuVVi.LNd998w lNd998w, Object obj, Object obj2) {
        DrXCNOo9 aAnYcst;
        MY3jR mY3jR = null;
        switch (MY3jR.eszJ2B0a[lNd998w.ordinal()]) {
            case 1:
                return new GU39Hcg();
            case 2:
                return new AAnYcst(mY3jR);
            case 3:
                return H8UuVVi.sVizei(DEFAULT_INSTANCE, "\u0001\r\u0000\u0001\u0001\r\r\u0001\u0001\u0000\u0001ဈ\u0000\u0002ဌ\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005င\u0005\u0006ဈ\u0006\u0007ဂ\u0007\bဂ\b\tဂ\t\nဂ\n\u000bဌ\u0004\f2\r\u001b", new Object[]{"bitField0_", "url_", "httpMethod_", LNd998w.internalGetVerifier(), "requestPayloadBytes_", "responsePayloadBytes_", "httpResponseCode_", "responseContentType_", "clientStartTimeUs_", "timeToRequestCompletedUs_", "timeToResponseInitiatedUs_", "timeToResponseCompletedUs_", "networkClientErrorReason_", N1vNRFSd.internalGetVerifier(), "customAttributes_", RFQ3AA8.eszJ2B0a, "perfSessions_", Lx1jI.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                DrXCNOo9 drXCNOo9 = PARSER;
                if (drXCNOo9 != null) {
                    return drXCNOo9;
                }
                synchronized (GU39Hcg.class) {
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

    public boolean nZaGFW() {
        return (this.bitField0_ & 2) != 0;
    }

    public boolean oG3PNj() {
        return (this.bitField0_ & 4) != 0;
    }

    public final void oZuW0(int i10) {
        this.bitField0_ |= 32;
        this.httpResponseCode_ = i10;
    }

    public LNd998w pGHyP() {
        LNd998w lNd998wForNumber = LNd998w.forNumber(this.httpMethod_);
        return lNd998wForNumber == null ? LNd998w.HTTP_METHOD_UNKNOWN : lNd998wForNumber;
    }

    public long pIeOLUO0() {
        return this.responsePayloadBytes_;
    }

    public boolean pfHToxF() {
        return (this.bitField0_ & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0;
    }

    public boolean pv6OM() {
        return (this.bitField0_ & 128) != 0;
    }

    public final void pwNLHN6(long j10) {
        this.bitField0_ |= 4;
        this.requestPayloadBytes_ = j10;
    }

    public boolean r5PETn() {
        return (this.bitField0_ & RedirectTrail.MAX_SERIALIZED_LEN) != 0;
    }

    public final void rD35B(N1vNRFSd n1vNRFSd) {
        this.networkClientErrorReason_ = n1vNRFSd.getNumber();
        this.bitField0_ |= 16;
    }

    public boolean rE2D9ww() {
        return (this.bitField0_ & 32) != 0;
    }

    public String sgCXktTD() {
        return this.url_;
    }

    public final void sxIF4R1(long j10) {
        this.bitField0_ |= RedirectTrail.MAX_SERIALIZED_LEN;
        this.timeToResponseCompletedUs_ = j10;
    }

    public final void tV9jQB5(long j10) {
        this.bitField0_ |= 256;
        this.timeToRequestCompletedUs_ = j10;
    }

    public long u4hrVG5i() {
        return this.timeToResponseCompletedUs_;
    }

    public final void xAepMXB(long j10) {
        this.bitField0_ |= 8;
        this.responsePayloadBytes_ = j10;
    }

    public final void yRhi0ouT() {
        RkdvoZ.N1vNRFSd n1vNRFSd = this.perfSessions_;
        if (n1vNRFSd.rJCQt16()) {
            return;
        }
        this.perfSessions_ = H8UuVVi.aNB31q(n1vNRFSd);
    }

    public int zgyCN88q() {
        return this.httpResponseCode_;
    }
}
