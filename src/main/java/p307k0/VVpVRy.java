package p307k0;

import com.google.protobuf.DrXCNOo9;
import com.google.protobuf.FsJiNjAN;
import com.google.protobuf.H8UuVVi;
import com.google.protobuf.MCUSO;
import com.google.protobuf.QChIE25g;
import com.google.protobuf.RkdvoZ;
import com.google.protobuf.UjGBKKw;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class VVpVRy extends H8UuVVi implements FsJiNjAN {
    public static final int CLIENT_START_TIME_US_FIELD_NUMBER = 4;
    public static final int COUNTERS_FIELD_NUMBER = 6;
    public static final int CUSTOM_ATTRIBUTES_FIELD_NUMBER = 8;
    private static final VVpVRy DEFAULT_INSTANCE;
    public static final int DURATION_US_FIELD_NUMBER = 5;
    public static final int IS_AUTO_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile DrXCNOo9 PARSER = null;
    public static final int PERF_SESSIONS_FIELD_NUMBER = 9;
    public static final int SUBTRACES_FIELD_NUMBER = 7;
    private int bitField0_;
    private long clientStartTimeUs_;
    private long durationUs_;
    private boolean isAuto_;
    private QChIE25g counters_ = QChIE25g.emptyMapField();
    private QChIE25g customAttributes_ = QChIE25g.emptyMapField();
    private String name_ = "";
    private RkdvoZ.N1vNRFSd subtraces_ = H8UuVVi.nyeBEo();
    private RkdvoZ.N1vNRFSd perfSessions_ = H8UuVVi.nyeBEo();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends H8UuVVi.MY3jR implements FsJiNjAN {
        public /* synthetic */ AAnYcst(MY3jR mY3jR) {
            this();
        }

        public AAnYcst ceTXybVl(long j10) {
            n84TFkA9();
            ((VVpVRy) this.vo5p9AUA).gGesuy64(j10);
            return this;
        }

        public AAnYcst d3penA(long j10) {
            n84TFkA9();
            ((VVpVRy) this.vo5p9AUA).jwHWK(j10);
            return this;
        }

        public AAnYcst eTQUrp(Iterable iterable) {
            n84TFkA9();
            ((VVpVRy) this.vo5p9AUA).supclA(iterable);
            return this;
        }

        public AAnYcst f4bPf(String str) {
            n84TFkA9();
            ((VVpVRy) this.vo5p9AUA).r5PETn(str);
            return this;
        }

        public AAnYcst fk0tr(String str, long j10) {
            str.getClass();
            n84TFkA9();
            ((VVpVRy) this.vo5p9AUA).asrpyB().put(str, Long.valueOf(j10));
            return this;
        }

        public AAnYcst gA0EO(Map map) {
            n84TFkA9();
            ((VVpVRy) this.vo5p9AUA).k1RnCK1W().putAll(map);
            return this;
        }

        public AAnYcst jdF33N(Map map) {
            n84TFkA9();
            ((VVpVRy) this.vo5p9AUA).asrpyB().putAll(map);
            return this;
        }

        public AAnYcst mK94T(Iterable iterable) {
            n84TFkA9();
            ((VVpVRy) this.vo5p9AUA).gbFHS2(iterable);
            return this;
        }

        public AAnYcst nyeBEo(Lx1jI lx1jI) {
            n84TFkA9();
            ((VVpVRy) this.vo5p9AUA).cn2fu(lx1jI);
            return this;
        }

        public AAnYcst wtGiK9b(VVpVRy vVpVRy) {
            n84TFkA9();
            ((VVpVRy) this.vo5p9AUA).qCP0O(vVpVRy);
            return this;
        }

        public AAnYcst z3luKc(String str, String str2) {
            str.getClass();
            str2.getClass();
            n84TFkA9();
            ((VVpVRy) this.vo5p9AUA).k1RnCK1W().put(str, str2);
            return this;
        }

        public AAnYcst() {
            super(VVpVRy.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w {
        public static final UjGBKKw eszJ2B0a;

        static {
            MCUSO.AAnYcst aAnYcst = MCUSO.AAnYcst.STRING;
            eszJ2B0a = UjGBKKw.zDWsfFRp(aAnYcst, "", aAnYcst, "");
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
    public static final class RFQ3AA8 {
        public static final UjGBKKw eszJ2B0a = UjGBKKw.zDWsfFRp(MCUSO.AAnYcst.STRING, "", MCUSO.AAnYcst.INT64, 0L);
    }

    static {
        VVpVRy vVpVRy = new VVpVRy();
        DEFAULT_INSTANCE = vVpVRy;
        H8UuVVi.gOqrBax(VVpVRy.class, vVpVRy);
    }

    private void ajI4U() {
        RkdvoZ.N1vNRFSd n1vNRFSd = this.perfSessions_;
        if (n1vNRFSd.rJCQt16()) {
            return;
        }
        this.perfSessions_ = H8UuVVi.aNB31q(n1vNRFSd);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gGesuy64(long j10) {
        this.bitField0_ |= 4;
        this.clientStartTimeUs_ = j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gbFHS2(Iterable iterable) {
        ajI4U();
        com.google.protobuf.MY3jR.dUI84(iterable, this.perfSessions_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map k1RnCK1W() {
        return rE2D9ww();
    }

    public static AAnYcst oG3PNj() {
        return (AAnYcst) DEFAULT_INSTANCE.sMxPLer();
    }

    private QChIE25g rE2D9ww() {
        if (!this.customAttributes_.isMutable()) {
            this.customAttributes_ = this.customAttributes_.mutableCopy();
        }
        return this.customAttributes_;
    }

    public static VVpVRy zgyCN88q() {
        return DEFAULT_INSTANCE;
    }

    public boolean aB0u11() {
        return (this.bitField0_ & 4) != 0;
    }

    public final Map asrpyB() {
        return nZaGFW();
    }

    public long ax4dV() {
        return this.durationUs_;
    }

    public List cNOKsX() {
        return this.perfSessions_;
    }

    public final void cn2fu(Lx1jI lx1jI) {
        lx1jI.getClass();
        ajI4U();
        this.perfSessions_.add(lx1jI);
    }

    public boolean e13FQ6(String str) {
        str.getClass();
        return pv6OM().containsKey(str);
    }

    public int iQPti() {
        return sgCXktTD().size();
    }

    public final void jwHWK(long j10) {
        this.bitField0_ |= 8;
        this.durationUs_ = j10;
    }

    @Override // com.google.protobuf.H8UuVVi
    public final Object mK94T(H8UuVVi.LNd998w lNd998w, Object obj, Object obj2) {
        DrXCNOo9 aAnYcst;
        MY3jR mY3jR = null;
        switch (MY3jR.eszJ2B0a[lNd998w.ordinal()]) {
            case 1:
                return new VVpVRy();
            case 2:
                return new AAnYcst(mY3jR);
            case 3:
                return H8UuVVi.sVizei(DEFAULT_INSTANCE, "\u0001\b\u0000\u0001\u0001\t\b\u0002\u0002\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0004ဂ\u0002\u0005ဂ\u0003\u00062\u0007\u001b\b2\t\u001b", new Object[]{"bitField0_", "name_", "isAuto_", "clientStartTimeUs_", "durationUs_", "counters_", RFQ3AA8.eszJ2B0a, "subtraces_", VVpVRy.class, "customAttributes_", LNd998w.eszJ2B0a, "perfSessions_", Lx1jI.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                DrXCNOo9 drXCNOo9 = PARSER;
                if (drXCNOo9 != null) {
                    return drXCNOo9;
                }
                synchronized (VVpVRy.class) {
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

    public final QChIE25g nZaGFW() {
        if (!this.counters_.isMutable()) {
            this.counters_ = this.counters_.mutableCopy();
        }
        return this.counters_;
    }

    public Map pGHyP() {
        return Collections.unmodifiableMap(pv6OM());
    }

    public String pIeOLUO0() {
        return this.name_;
    }

    public final QChIE25g pv6OM() {
        return this.customAttributes_;
    }

    public final void qCP0O(VVpVRy vVpVRy) {
        vVpVRy.getClass();
        yRhi0ouT();
        this.subtraces_.add(vVpVRy);
    }

    public final void r5PETn(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.name_ = str;
    }

    public Map rCZ0V() {
        return Collections.unmodifiableMap(sgCXktTD());
    }

    public final QChIE25g sgCXktTD() {
        return this.counters_;
    }

    public final void supclA(Iterable iterable) {
        yRhi0ouT();
        com.google.protobuf.MY3jR.dUI84(iterable, this.subtraces_);
    }

    public List u4hrVG5i() {
        return this.subtraces_;
    }

    public final void yRhi0ouT() {
        RkdvoZ.N1vNRFSd n1vNRFSd = this.subtraces_;
        if (n1vNRFSd.rJCQt16()) {
            return;
        }
        this.subtraces_ = H8UuVVi.aNB31q(n1vNRFSd);
    }
}
