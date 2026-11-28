package D7;

import com.google.firebase.perf.metrics.Trace;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import p497q7.FtRxP0tp;
import p497q7.KpPYc30;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class RFQ3AA8 implements W7Cnq5 {
    public static RFQ3AA8 qLLw0g;
    public static final MY3jR rjljd6i = new MY3jR(null);
    public static final int zPJpxWz = 8;
    public Trace aXYSYCVY;
    public final HashSet dUI84;
    public AAnYcst eLbhX59K;
    public final HicDZW eszJ2B0a;
    public String ivfTYNl;
    public boolean oZ7qYn;
    public int osx7Pl0E;
    public XbU7b zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RFQ3AA8 aXYSYCVY(GU39Hcg groupInfo) {
            String strZDWsfFRp;
            Intrinsics.checkNotNullParameter(groupInfo, "groupInfo");
            if (groupInfo.eszJ2B0a().contains(D7.MY3jR.PULSE) && ((strZDWsfFRp = groupInfo.zDWsfFRp()) == null || strZDWsfFRp.length() == 0)) {
                Ac.HicDZW.zDWsfFRp(new IllegalArgumentException("Pulse trace should have vertical name as per 10.40.0 Events without pulse trace will be dropped from backend"));
            }
            JQAVH jqavh = JQAVH.eszJ2B0a;
            LNd998w lNd998wEszJ2B0a = N1vNRFSd.eszJ2B0a.eszJ2B0a();
            DefaultConstructorMarker defaultConstructorMarker = null;
            HicDZW hicDZW = new HicDZW(groupInfo, jqavh.eszJ2B0a(lNd998wEszJ2B0a != null ? lNd998wEszJ2B0a.getAppContext() : null));
            hicDZW.toString();
            RFQ3AA8 rfq3aa8 = new RFQ3AA8(hicDZW, defaultConstructorMarker);
            ivfTYNl(rfq3aa8);
            RFQ3AA8 rfq3aa8EszJ2B0a = eszJ2B0a();
            if (rfq3aa8EszJ2B0a != null) {
                rfq3aa8EszJ2B0a.oZ7qYn = groupInfo.ivfTYNl();
            }
            return rfq3aa8;
        }

        public final RFQ3AA8 eLbhX59K(GU39Hcg groupInfo) {
            Intrinsics.checkNotNullParameter(groupInfo, "groupInfo");
            JQAVH jqavh = JQAVH.eszJ2B0a;
            LNd998w lNd998wEszJ2B0a = N1vNRFSd.eszJ2B0a.eszJ2B0a();
            DefaultConstructorMarker defaultConstructorMarker = null;
            HicDZW hicDZW = new HicDZW(groupInfo, jqavh.eszJ2B0a(lNd998wEszJ2B0a != null ? lNd998wEszJ2B0a.getAppContext() : null));
            hicDZW.toString();
            RFQ3AA8 rfq3aa8 = new RFQ3AA8(hicDZW, defaultConstructorMarker);
            ivfTYNl(rfq3aa8);
            RFQ3AA8 rfq3aa8EszJ2B0a = eszJ2B0a();
            if (rfq3aa8EszJ2B0a != null) {
                rfq3aa8EszJ2B0a.oZ7qYn = groupInfo.ivfTYNl();
            }
            return rfq3aa8;
        }

        public final RFQ3AA8 eszJ2B0a() {
            return RFQ3AA8.qLLw0g;
        }

        public final void ivfTYNl(RFQ3AA8 rfq3aa8) {
            RFQ3AA8.qLLw0g = rfq3aa8;
        }

        public final RFQ3AA8 zDWsfFRp(HicDZW traceInfo) {
            Intrinsics.checkNotNullParameter(traceInfo, "traceInfo");
            Objects.toString(traceInfo);
            return new RFQ3AA8(HicDZW.dUI84(traceInfo, null, null, 3, null), null);
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ RFQ3AA8(HicDZW hicDZW, DefaultConstructorMarker defaultConstructorMarker) {
        this(hicDZW);
    }

    @Override // D7.W7Cnq5
    public W7Cnq5 aXYSYCVY(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (str != null) {
            Trace trace = this.aXYSYCVY;
            if (trace != null) {
                trace.putAttribute(key, str);
            }
            AAnYcst aAnYcst = this.eLbhX59K;
            if (aAnYcst != null) {
                aAnYcst.putAttribute(key, str);
            }
            XbU7b xbU7b = this.zDWsfFRp;
            if (xbU7b != null) {
                xbU7b.putAttribute(key, str);
            }
        }
        return this;
    }

    public final HicDZW dUI84() {
        return this.eszJ2B0a;
    }

    @Override // D7.W7Cnq5
    public void eszJ2B0a(boolean z10) {
        Trace trace;
        XbU7b xbU7b;
        if (this.eszJ2B0a.eszJ2B0a().contains(D7.MY3jR.HAWKEYE) && this.osx7Pl0E != 4) {
            if (this.oZ7qYn) {
                AAnYcst aAnYcst = this.eLbhX59K;
                if (aAnYcst != null) {
                    aAnYcst.stopTrace(z10);
                }
            } else if (Intrinsics.areEqual(this, qLLw0g)) {
                this.dUI84.isEmpty();
                Iterator it2 = this.dUI84.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                long traceTime = 0;
                while (it2.hasNext()) {
                    Object next = it2.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    RFQ3AA8 rfq3aa8 = (RFQ3AA8) next;
                    AAnYcst aAnYcst2 = rfq3aa8.eLbhX59K;
                    if (aAnYcst2 != null) {
                        traceTime += aAnYcst2.getTraceTime();
                        rfq3aa8.qLLw0g("subFlow", "true");
                        AAnYcst aAnYcst3 = rfq3aa8.eLbhX59K;
                        if (aAnYcst3 != null) {
                            aAnYcst3.pushTrace$android_module_utilityCommon_paytmRelease();
                        }
                    }
                }
                AAnYcst aAnYcst4 = this.eLbhX59K;
                if (aAnYcst4 != null) {
                    aAnYcst4.stopParentTrace(traceTime, z10);
                }
            } else {
                AAnYcst aAnYcst5 = this.eLbhX59K;
                if (aAnYcst5 != null) {
                    aAnYcst5.stopTrace(false);
                }
            }
        }
        if (this.eszJ2B0a.eszJ2B0a().contains(D7.MY3jR.PULSE) && this.osx7Pl0E != 4 && (xbU7b = this.zDWsfFRp) != null) {
            xbU7b.stopTrace(z10);
        }
        if (this.eszJ2B0a.eszJ2B0a().contains(D7.MY3jR.FIREBASE) && (trace = this.aXYSYCVY) != null) {
            trace.stop();
        }
        this.osx7Pl0E = 4;
    }

    public final int oZ7qYn() {
        return this.osx7Pl0E;
    }

    public void osx7Pl0E() {
        this.aXYSYCVY = null;
        this.eLbhX59K = null;
    }

    public void q1ORKN() {
        if (this.osx7Pl0E == 2) {
            this.osx7Pl0E = 3;
            AAnYcst aAnYcst = this.eLbhX59K;
            if (aAnYcst != null) {
                aAnYcst.resumeTrace();
            }
        }
    }

    public W7Cnq5 qLLw0g(String key, String str) {
        AAnYcst aAnYcst;
        Intrinsics.checkNotNullParameter(key, "key");
        if (str != null && (aAnYcst = this.eLbhX59K) != null) {
            aAnYcst.putAttribute(key, str);
        }
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0027  */
    public final long rjljd6i() {
        Long lValueOf = -1L;
        if (this.osx7Pl0E != 4) {
            this.eszJ2B0a.eLbhX59K();
            this.eszJ2B0a.aXYSYCVY();
        } else if (this.eszJ2B0a.eszJ2B0a().contains(D7.MY3jR.PULSE)) {
            XbU7b xbU7b = this.zDWsfFRp;
            if (xbU7b != null) {
                lValueOf = Long.valueOf(xbU7b.getTraceTime());
            } else {
                lValueOf = null;
            }
        } else {
            AAnYcst aAnYcst = this.eLbhX59K;
            if (aAnYcst != null) {
                lValueOf = Long.valueOf(aAnYcst.getTraceTime());
            } else {
                lValueOf = null;
            }
        }
        if (lValueOf != null) {
            return lValueOf.longValue();
        }
        return -1L;
    }

    public void uTIfLNK0(String traceName) {
        Intrinsics.checkNotNullParameter(traceName, "traceName");
        this.osx7Pl0E = 1;
        this.ivfTYNl = traceName;
        if (this.eszJ2B0a.eszJ2B0a().contains(D7.MY3jR.FIREBASE)) {
            Trace traceOsx7Pl0E = Y.N1vNRFSd.osx7Pl0E(traceName);
            traceOsx7Pl0E.putAttribute("device_class", p763z6.AAnYcst.Provider.eszJ2B0a().toString());
            KpPYc30 kpPYc30ELbhX59K = FtRxP0tp.eLbhX59K();
            if (kpPYc30ELbhX59K != null) {
                traceOsx7Pl0E.putAttribute("home_ui_variant", kpPYc30ELbhX59K.eszJ2B0a());
                traceOsx7Pl0E.putAttribute("is_ads_flow", String.valueOf(kpPYc30ELbhX59K.rjljd6i()));
            }
            this.aXYSYCVY = traceOsx7Pl0E;
        }
        if (this.eszJ2B0a.eszJ2B0a().contains(D7.MY3jR.HAWKEYE)) {
            AAnYcst aAnYcst = new AAnYcst(this.eszJ2B0a.eLbhX59K(), this.eszJ2B0a.oZ7qYn(), this.eszJ2B0a.aXYSYCVY(), traceName);
            this.eLbhX59K = aAnYcst;
            aAnYcst.startTrace();
        }
        if (this.eszJ2B0a.eszJ2B0a().contains(D7.MY3jR.PULSE)) {
            XbU7b xbU7b = new XbU7b(this.eszJ2B0a.eLbhX59K(), this.eszJ2B0a.oZ7qYn(), this.eszJ2B0a.aXYSYCVY(), traceName, LongCompanionObject.MAX_VALUE, this.eszJ2B0a.zDWsfFRp());
            this.zDWsfFRp = xbU7b;
            xbU7b.startTrace();
        }
    }

    public void uYRSwDm(String traceName, long j10) {
        Intrinsics.checkNotNullParameter(traceName, "traceName");
        this.osx7Pl0E = 1;
        this.ivfTYNl = traceName;
        if (this.eszJ2B0a.eszJ2B0a().contains(D7.MY3jR.FIREBASE)) {
            Trace traceOsx7Pl0E = Y.N1vNRFSd.osx7Pl0E(traceName);
            traceOsx7Pl0E.putAttribute("device_class", p763z6.AAnYcst.Provider.eszJ2B0a().toString());
            KpPYc30 kpPYc30ELbhX59K = FtRxP0tp.eLbhX59K();
            if (kpPYc30ELbhX59K != null) {
                traceOsx7Pl0E.putAttribute("home_ui_variant", kpPYc30ELbhX59K.eszJ2B0a());
                traceOsx7Pl0E.putAttribute("is_ads_flow", String.valueOf(kpPYc30ELbhX59K.rjljd6i()));
            }
            this.aXYSYCVY = traceOsx7Pl0E;
        }
        if (this.eszJ2B0a.eszJ2B0a().contains(D7.MY3jR.HAWKEYE)) {
            AAnYcst aAnYcst = new AAnYcst(this.eszJ2B0a.eLbhX59K(), this.eszJ2B0a.oZ7qYn(), this.eszJ2B0a.aXYSYCVY(), traceName);
            this.eLbhX59K = aAnYcst;
            aAnYcst.startTrace();
        }
        if (this.eszJ2B0a.eszJ2B0a().contains(D7.MY3jR.PULSE)) {
            XbU7b xbU7b = new XbU7b(this.eszJ2B0a.eLbhX59K(), this.eszJ2B0a.oZ7qYn(), this.eszJ2B0a.aXYSYCVY(), traceName, j10, this.eszJ2B0a.zDWsfFRp());
            this.zDWsfFRp = xbU7b;
            xbU7b.startTrace();
        }
    }

    public void zPJpxWz() {
        int i10 = this.osx7Pl0E;
        if (i10 == 1 || i10 == 3) {
            this.osx7Pl0E = 2;
            Trace trace = this.aXYSYCVY;
            if (trace != null) {
                trace.stop();
            }
            AAnYcst aAnYcst = this.eLbhX59K;
            if (aAnYcst != null) {
                aAnYcst.pauseTrace();
            }
        }
    }

    public RFQ3AA8(HicDZW hicDZW) {
        this.eszJ2B0a = hicDZW;
        this.dUI84 = new HashSet();
        this.oZ7qYn = true;
    }
}
