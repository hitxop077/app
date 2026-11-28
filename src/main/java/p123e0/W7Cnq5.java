package p123e0;

import Z.AAnYcst;
import com.google.firebase.perf.session.PerfSession;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.session.gauges.GaugeManager;
import com.google.firebase.perf.util.SFMiYa;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p215h0.MY3jR;
import p276j0.Lx1jI;
import p307k0.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class W7Cnq5 extends AAnYcst implements MY3jR {
    public static final p094d0.MY3jR dNE3s = p094d0.MY3jR.ivfTYNl();
    public String fdmP9GD;
    public final Lx1jI gmzPK;
    public final List njNibPNp;
    public boolean pz7TsV;
    public final GaugeManager vo5p9AUA;
    public boolean vskcqLTQ;
    public final WeakReference xINpNt2d;
    public final GU39Hcg.AAnYcst zYD7SXW6;

    public W7Cnq5(Lx1jI lx1jI) {
        this(lx1jI, Z.MY3jR.ivfTYNl(), GaugeManager.getInstance());
    }

    private boolean dUI84() {
        return this.zYD7SXW6.wtGiK9b();
    }

    public static W7Cnq5 eLbhX59K(Lx1jI lx1jI) {
        return new W7Cnq5(lx1jI);
    }

    private boolean oZ7qYn() {
        return this.zYD7SXW6.gA0EO();
    }

    public static boolean rjljd6i(String str) {
        if (str.length() > 128) {
            return false;
        }
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt <= 31 || cCharAt > 127) {
                return false;
            }
        }
        return true;
    }

    public GU39Hcg aXYSYCVY() {
        SessionManager.getInstance().unregisterForSessionUpdates(this.xINpNt2d);
        unregisterForAppState();
        p307k0.Lx1jI[] lx1jIArrAXYSYCVY = PerfSession.aXYSYCVY(zDWsfFRp());
        if (lx1jIArrAXYSYCVY != null) {
            this.zYD7SXW6.mK94T(Arrays.asList(lx1jIArrAXYSYCVY));
        }
        GU39Hcg gU39Hcg = (GU39Hcg) this.zYD7SXW6.jAM6dcNA();
        if (!p184g0.GU39Hcg.eLbhX59K(this.fdmP9GD)) {
            dNE3s.eszJ2B0a("Dropping network request from a 'User-Agent' that is not allowed");
            return gU39Hcg;
        }
        if (this.vskcqLTQ) {
            if (this.pz7TsV) {
                dNE3s.eszJ2B0a("This metric has already been queued for transmission.  Please create a new HttpMetric for each request/response");
            }
            return gU39Hcg;
        }
        this.gmzPK.sMxPLer(gU39Hcg, getAppState());
        this.vskcqLTQ = true;
        return gU39Hcg;
    }

    @Override // p215h0.MY3jR
    public void eszJ2B0a(PerfSession perfSession) {
        if (perfSession == null) {
            dNE3s.zPJpxWz("Unable to add new SessionId to the Network Trace. Continuing without it.");
        } else {
            if (!dUI84() || oZ7qYn()) {
                return;
            }
            this.njNibPNp.add(perfSession);
        }
    }

    public long ivfTYNl() {
        return this.zYD7SXW6.nyeBEo();
    }

    public W7Cnq5 jAM6dcNA(long j10) {
        this.zYD7SXW6.aNB31q(j10);
        if (SessionManager.getInstance().perfSession().ivfTYNl()) {
            this.vo5p9AUA.collectGaugeMetricOnce(SessionManager.getInstance().perfSession().zDWsfFRp());
        }
        return this;
    }

    public W7Cnq5 mTWLV(long j10) {
        this.zYD7SXW6.sgXstV(j10);
        return this;
    }

    public W7Cnq5 n84TFkA9(String str) {
        this.fdmP9GD = str;
        return this;
    }

    public boolean osx7Pl0E() {
        return this.zYD7SXW6.jdF33N();
    }

    public W7Cnq5 oyaOvpOs(String str) {
        if (str != null) {
            this.zYD7SXW6.m7KrVcu(SFMiYa.ivfTYNl(SFMiYa.zDWsfFRp(str), 2000));
        }
        return this;
    }

    public W7Cnq5 q1ORKN() {
        this.zYD7SXW6.d3penA(GU39Hcg.N1vNRFSd.GENERIC_CLIENT_ERROR);
        return this;
    }

    public W7Cnq5 qLLw0g(int i10) {
        this.zYD7SXW6.ceTXybVl(i10);
        return this;
    }

    public W7Cnq5 rJCQt16(long j10) {
        this.zYD7SXW6.ydGaB1bU(j10);
        return this;
    }

    public W7Cnq5 rtsRj(long j10) {
        this.zYD7SXW6.sVizei(j10);
        return this;
    }

    public W7Cnq5 uTIfLNK0(long j10) {
        this.zYD7SXW6.f4bPf(j10);
        return this;
    }

    public W7Cnq5 uYRSwDm(long j10) {
        PerfSession perfSession = SessionManager.getInstance().perfSession();
        SessionManager.getInstance().registerForSessionUpdates(this.xINpNt2d);
        this.zYD7SXW6.fk0tr(j10);
        eszJ2B0a(perfSession);
        if (perfSession.ivfTYNl()) {
            this.vo5p9AUA.collectGaugeMetricOnce(perfSession.zDWsfFRp());
        }
        return this;
    }

    public W7Cnq5 yxejkub(String str) {
        if (str == null) {
            this.zYD7SXW6.eTQUrp();
            return this;
        }
        if (rjljd6i(str)) {
            this.zYD7SXW6.myMyVU(str);
            return this;
        }
        dNE3s.zPJpxWz("The content type of the response is not a valid content-type:" + str);
        return this;
    }

    public List zDWsfFRp() {
        List listUnmodifiableList;
        synchronized (this.njNibPNp) {
            try {
                ArrayList arrayList = new ArrayList();
                for (PerfSession perfSession : this.njNibPNp) {
                    if (perfSession != null) {
                        arrayList.add(perfSession);
                    }
                }
                listUnmodifiableList = Collections.unmodifiableList(arrayList);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return listUnmodifiableList;
    }

    public W7Cnq5 zPJpxWz(String str) {
        GU39Hcg.LNd998w lNd998w;
        if (str != null) {
            GU39Hcg.LNd998w lNd998w2 = GU39Hcg.LNd998w.HTTP_METHOD_UNKNOWN;
            String upperCase = str.toUpperCase();
            upperCase.getClass();
            switch (upperCase) {
                case "OPTIONS":
                    lNd998w = GU39Hcg.LNd998w.OPTIONS;
                    break;
                case "GET":
                    lNd998w = GU39Hcg.LNd998w.GET;
                    break;
                case "PUT":
                    lNd998w = GU39Hcg.LNd998w.PUT;
                    break;
                case "HEAD":
                    lNd998w = GU39Hcg.LNd998w.HEAD;
                    break;
                case "POST":
                    lNd998w = GU39Hcg.LNd998w.POST;
                    break;
                case "PATCH":
                    lNd998w = GU39Hcg.LNd998w.PATCH;
                    break;
                case "TRACE":
                    lNd998w = GU39Hcg.LNd998w.TRACE;
                    break;
                case "CONNECT":
                    lNd998w = GU39Hcg.LNd998w.CONNECT;
                    break;
                case "DELETE":
                    lNd998w = GU39Hcg.LNd998w.DELETE;
                    break;
                default:
                    lNd998w = GU39Hcg.LNd998w.HTTP_METHOD_UNKNOWN;
                    break;
            }
            this.zYD7SXW6.z3luKc(lNd998w);
        }
        return this;
    }

    public W7Cnq5(Lx1jI lx1jI, Z.MY3jR mY3jR, GaugeManager gaugeManager) {
        super(mY3jR);
        this.zYD7SXW6 = GU39Hcg.o2Yc6s8();
        this.xINpNt2d = new WeakReference(this);
        this.gmzPK = lx1jI;
        this.vo5p9AUA = gaugeManager;
        this.njNibPNp = Collections.synchronizedList(new ArrayList());
        registerForAppState();
    }
}
