package p276j0;

import Q.AAnYcst;
import R.GU39Hcg;
import Y.N1vNRFSd;
import Z.MY3jR;
import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.google.firebase.perf.session.SessionManager;
import java.lang.ref.WeakReference;
import java.text.DecimalFormat;
import java.util.Collections;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import p183g.W7Cnq5;
import p307k0.HicDZW;
import p307k0.JQAVH;
import p307k0.LNd998w;
import p307k0.RFQ3AA8;
import p307k0.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class Lx1jI implements MY3jR.AAnYcst {
    public static final p094d0.MY3jR lw3QOa = p094d0.MY3jR.ivfTYNl();
    public static final Lx1jI qLTwSRg = new Lx1jI();
    public MY3jR bBHqyf;
    public String cOkM2;
    public LNd998w ca3iT;
    public GU39Hcg fdmP9GD;
    public Context i2VlO;
    public final Map njNibPNp;
    public AAnYcst pz7TsV;
    public String sRtu3PUY;
    public AAnYcst vskcqLTQ;
    public N1vNRFSd xINpNt2d;
    public RFQ3AA8.AAnYcst xnFvJEz;
    public W7Cnq5 zYD7SXW6;
    public p004a0.MY3jR zigsCJW;
    public final ConcurrentLinkedQueue vo5p9AUA = new ConcurrentLinkedQueue();
    public final AtomicBoolean gmzPK = new AtomicBoolean(false);
    public boolean ytgMq = false;
    public ExecutorService dNE3s = new ThreadPoolExecutor(0, 1, 10, TimeUnit.SECONDS, new LinkedBlockingQueue());

    public Lx1jI() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.njNibPNp = concurrentHashMap;
        concurrentHashMap.put("KEY_AVAILABLE_TRACES_FOR_CACHING", 50);
        concurrentHashMap.put("KEY_AVAILABLE_NETWORK_REQUESTS_FOR_CACHING", 50);
        concurrentHashMap.put("KEY_AVAILABLE_GAUGES_FOR_CACHING", 50);
    }

    public static /* synthetic */ void aXYSYCVY(Lx1jI lx1jI, RFQ3AA8 rfq3aa8) {
        lx1jI.getClass();
        lx1jI.eTQUrp(rfq3aa8.eszJ2B0a, rfq3aa8.aXYSYCVY);
    }

    public static /* synthetic */ void eLbhX59K(Lx1jI lx1jI, VVpVRy vVpVRy, LNd998w lNd998w) {
        lx1jI.getClass();
        lx1jI.eTQUrp(HicDZW.baBvqf().wtGiK9b(vVpVRy), lNd998w);
    }

    public static String mTWLV(Context context) {
        try {
            String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            return str == null ? "" : str;
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }

    public static /* synthetic */ void osx7Pl0E(Lx1jI lx1jI, p307k0.W7Cnq5 w7Cnq5, LNd998w lNd998w) {
        lx1jI.getClass();
        lx1jI.eTQUrp(HicDZW.baBvqf().eTQUrp(w7Cnq5), lNd998w);
    }

    public static String q1ORKN(p307k0.W7Cnq5 w7Cnq5) {
        return String.format(Locale.ENGLISH, "gauges (hasMetadata: %b, cpuGaugeCount: %d, memoryGaugeCount: %d)", Boolean.valueOf(w7Cnq5.qCP0O()), Integer.valueOf(w7Cnq5.gbFHS2()), Integer.valueOf(w7Cnq5.oFBLnx7()));
    }

    public static Lx1jI qLLw0g() {
        return qLTwSRg;
    }

    public static String uTIfLNK0(p307k0.GU39Hcg gU39Hcg) {
        return String.format(Locale.ENGLISH, "network request trace: %s (responseCode: %s, responseTime: %sms)", gU39Hcg.sgCXktTD(), gU39Hcg.rE2D9ww() ? String.valueOf(gU39Hcg.zgyCN88q()) : "UNKNOWN", new DecimalFormat("#.####").format((gU39Hcg.r5PETn() ? gU39Hcg.u4hrVG5i() : 0L) / 1000.0d));
    }

    public static String uYRSwDm(JQAVH jqavh) {
        if (jqavh.zPJpxWz()) {
            return yxejkub(jqavh.uTIfLNK0());
        }
        if (jqavh.rjljd6i()) {
            return uTIfLNK0(jqavh.zDWsfFRp());
        }
        return jqavh.oZ7qYn() ? q1ORKN(jqavh.osx7Pl0E()) : "log";
    }

    public static String yxejkub(VVpVRy vVpVRy) {
        return String.format(Locale.ENGLISH, "trace metric: %s (duration: %sms)", vVpVRy.pIeOLUO0(), new DecimalFormat("#.####").format(vVpVRy.ax4dV() / 1000.0d));
    }

    public static /* synthetic */ void zDWsfFRp(Lx1jI lx1jI, p307k0.GU39Hcg gU39Hcg, LNd998w lNd998w) {
        lx1jI.getClass();
        lx1jI.eTQUrp(HicDZW.baBvqf().nyeBEo(gU39Hcg), lNd998w);
    }

    public void bsO5Vo(final p307k0.W7Cnq5 w7Cnq5, final LNd998w lNd998w) {
        this.dNE3s.execute(new Runnable() { // from class: j0.XbU7b
            @Override // java.lang.Runnable
            public final void run() {
                Lx1jI.osx7Pl0E(this.njNibPNp, w7Cnq5, lNd998w);
            }
        });
    }

    public void c1pvtY(final VVpVRy vVpVRy, final LNd998w lNd998w) {
        this.dNE3s.execute(new Runnable() { // from class: j0.W7Cnq5
            @Override // java.lang.Runnable
            public final void run() {
                Lx1jI.eLbhX59K(this.njNibPNp, vVpVRy, lNd998w);
            }
        });
    }

    public final void dUI84(HicDZW hicDZW) {
        if (hicDZW.zPJpxWz()) {
            lw3QOa.dUI84("Logging %s. In a minute, visit the Firebase console to view your data: %s", uYRSwDm(hicDZW), rjljd6i(hicDZW.uTIfLNK0()));
        } else {
            lw3QOa.dUI84("Logging %s", uYRSwDm(hicDZW));
        }
        this.pz7TsV.aXYSYCVY(hicDZW);
    }

    public final HicDZW eImdmIyv(HicDZW.AAnYcst aAnYcst, LNd998w lNd998w) {
        nyeBEo();
        RFQ3AA8.AAnYcst aAnYcstJdF33N = this.xnFvJEz.jdF33N(lNd998w);
        if (aAnYcst.zPJpxWz() || aAnYcst.rjljd6i()) {
            aAnYcstJdF33N = ((RFQ3AA8.AAnYcst) aAnYcstJdF33N.clone()).eTQUrp(zPJpxWz());
        }
        return (HicDZW) aAnYcst.mK94T(aAnYcstJdF33N).jAM6dcNA();
    }

    public final void eTQUrp(HicDZW.AAnYcst aAnYcst, LNd998w lNd998w) {
        if (!n84TFkA9()) {
            if (rtsRj(aAnYcst)) {
                lw3QOa.aXYSYCVY("Transport is not initialized yet, %s will be queued for to be dispatched later", uYRSwDm(aAnYcst));
                this.vo5p9AUA.add(new RFQ3AA8(aAnYcst, lNd998w));
                return;
            }
            return;
        }
        HicDZW hicDZWEImdmIyv = eImdmIyv(aAnYcst, lNd998w);
        if (oyaOvpOs(hicDZWEImdmIyv)) {
            dUI84(hicDZWEImdmIyv);
            SessionManager.getInstance().stopGaugeCollectionIfSessionRunningTooLong();
        }
    }

    public void jAM6dcNA(W7Cnq5 w7Cnq5, GU39Hcg gU39Hcg, AAnYcst aAnYcst) {
        this.zYD7SXW6 = w7Cnq5;
        this.sRtu3PUY = w7Cnq5.rJCQt16().ivfTYNl();
        this.fdmP9GD = gU39Hcg;
        this.vskcqLTQ = aAnYcst;
        this.dNE3s.execute(new Runnable() { // from class: j0.HicDZW
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.mK94T();
            }
        });
    }

    public final void mK94T() {
        Context contextQ1ORKN = this.zYD7SXW6.q1ORKN();
        this.i2VlO = contextQ1ORKN;
        this.cOkM2 = contextQ1ORKN.getPackageName();
        this.zigsCJW = p004a0.MY3jR.dUI84();
        this.ca3iT = new LNd998w(this.i2VlO, new com.google.firebase.perf.util.HicDZW(100L, 1L, TimeUnit.MINUTES), 500L);
        this.bBHqyf = MY3jR.ivfTYNl();
        this.pz7TsV = new AAnYcst(this.vskcqLTQ, this.zigsCJW.eszJ2B0a());
        oZ7qYn();
    }

    public boolean n84TFkA9() {
        return this.gmzPK.get();
    }

    public final void nyeBEo() {
        String str;
        if (this.zigsCJW.f4bPf()) {
            if (!this.xnFvJEz.mK94T() || this.ytgMq) {
                try {
                    str = (String) a4dh7ol.Lx1jI.aXYSYCVY(this.fdmP9GD.getId(), 60000L, TimeUnit.MILLISECONDS);
                } catch (InterruptedException e10) {
                    lw3QOa.zDWsfFRp("Task to retrieve Installation Id is interrupted: %s", e10.getMessage());
                    str = null;
                } catch (ExecutionException e11) {
                    lw3QOa.zDWsfFRp("Unable to retrieve Installation Id: %s", e11.getMessage());
                    str = null;
                } catch (TimeoutException e12) {
                    lw3QOa.zDWsfFRp("Task to retrieve Installation Id is timed out: %s", e12.getMessage());
                    str = null;
                }
                if (TextUtils.isEmpty(str)) {
                    lw3QOa.zPJpxWz("Firebase Installation Id is empty, contact Firebase Support for debugging.");
                } else {
                    this.xnFvJEz.wtGiK9b(str);
                }
            }
        }
    }

    public final void oZ7qYn() {
        this.bBHqyf.uYRSwDm(new WeakReference(qLTwSRg));
        RFQ3AA8.AAnYcst aAnYcstE13FQ6 = RFQ3AA8.e13FQ6();
        this.xnFvJEz = aAnYcstE13FQ6;
        aAnYcstE13FQ6.gA0EO(this.zYD7SXW6.rJCQt16().eLbhX59K()).nyeBEo(p307k0.MY3jR.baBvqf().mK94T(this.cOkM2).eTQUrp(Y.MY3jR.aXYSYCVY).nyeBEo(mTWLV(this.i2VlO)));
        this.gmzPK.set(true);
        while (!this.vo5p9AUA.isEmpty()) {
            final RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.vo5p9AUA.poll();
            if (rfq3aa8 != null) {
                this.dNE3s.execute(new Runnable() { // from class: j0.JQAVH
                    @Override // java.lang.Runnable
                    public final void run() {
                        Lx1jI.aXYSYCVY(this.njNibPNp, rfq3aa8);
                    }
                });
            }
        }
    }

    @Override // Z.MY3jR.AAnYcst
    public void onUpdateAppState(LNd998w lNd998w) {
        this.ytgMq = lNd998w == LNd998w.FOREGROUND;
        if (n84TFkA9()) {
            this.dNE3s.execute(new Runnable() { // from class: j0.N1vNRFSd
                @Override // java.lang.Runnable
                public final void run() {
                    Lx1jI lx1jI = this.njNibPNp;
                    lx1jI.ca3iT.eszJ2B0a(lx1jI.ytgMq);
                }
            });
        }
    }

    public final boolean oyaOvpOs(HicDZW hicDZW) {
        if (!this.zigsCJW.f4bPf()) {
            lw3QOa.dUI84("Performance collection is not enabled, dropping %s", uYRSwDm(hicDZW));
            return false;
        }
        if (!hicDZW.dhljW().gbFHS2()) {
            lw3QOa.qLLw0g("App Instance ID is null or empty, dropping %s", uYRSwDm(hicDZW));
            return false;
        }
        if (!p154f0.N1vNRFSd.aXYSYCVY(hicDZW, this.i2VlO)) {
            lw3QOa.qLLw0g("Unable to process the PerfMetric (%s) due to missing or invalid values. See earlier log statements for additional information on the specific missing/invalid values.", uYRSwDm(hicDZW));
            return false;
        }
        if (!this.ca3iT.oZ7qYn(hicDZW)) {
            rJCQt16(hicDZW);
            lw3QOa.dUI84("Event dropped due to device sampling - %s", uYRSwDm(hicDZW));
            return false;
        }
        if (!this.ca3iT.dUI84(hicDZW)) {
            return true;
        }
        rJCQt16(hicDZW);
        lw3QOa.dUI84("Rate limited (per device) - %s", uYRSwDm(hicDZW));
        return false;
    }

    public final void rJCQt16(HicDZW hicDZW) {
        if (hicDZW.zPJpxWz()) {
            this.bBHqyf.dUI84(com.google.firebase.perf.util.AAnYcst.TRACE_EVENT_RATE_LIMITED.toString(), 1L);
        } else if (hicDZW.rjljd6i()) {
            this.bBHqyf.dUI84(com.google.firebase.perf.util.AAnYcst.NETWORK_TRACE_EVENT_RATE_LIMITED.toString(), 1L);
        }
    }

    public final String rjljd6i(VVpVRy vVpVRy) {
        String strPIeOLUO0 = vVpVRy.pIeOLUO0();
        return strPIeOLUO0.startsWith("_st_") ? p094d0.AAnYcst.eLbhX59K(this.sRtu3PUY, this.cOkM2, strPIeOLUO0) : p094d0.AAnYcst.eszJ2B0a(this.sRtu3PUY, this.cOkM2, strPIeOLUO0);
    }

    public final boolean rtsRj(JQAVH jqavh) {
        Integer num = (Integer) this.njNibPNp.get("KEY_AVAILABLE_TRACES_FOR_CACHING");
        int iIntValue = num.intValue();
        Integer num2 = (Integer) this.njNibPNp.get("KEY_AVAILABLE_NETWORK_REQUESTS_FOR_CACHING");
        int iIntValue2 = num2.intValue();
        Integer num3 = (Integer) this.njNibPNp.get("KEY_AVAILABLE_GAUGES_FOR_CACHING");
        int iIntValue3 = num3.intValue();
        if (jqavh.zPJpxWz() && iIntValue > 0) {
            this.njNibPNp.put("KEY_AVAILABLE_TRACES_FOR_CACHING", Integer.valueOf(iIntValue - 1));
            return true;
        }
        if (jqavh.rjljd6i() && iIntValue2 > 0) {
            this.njNibPNp.put("KEY_AVAILABLE_NETWORK_REQUESTS_FOR_CACHING", Integer.valueOf(iIntValue2 - 1));
            return true;
        }
        if (!jqavh.oZ7qYn() || iIntValue3 <= 0) {
            lw3QOa.aXYSYCVY("%s is not allowed to cache. Cache exhausted the limit (availableTracesForCaching: %d, availableNetworkRequestsForCaching: %d, availableGaugesForCaching: %d).", uYRSwDm(jqavh), num, num2, num3);
            return false;
        }
        this.njNibPNp.put("KEY_AVAILABLE_GAUGES_FOR_CACHING", Integer.valueOf(iIntValue3 - 1));
        return true;
    }

    public void sMxPLer(final p307k0.GU39Hcg gU39Hcg, final LNd998w lNd998w) {
        this.dNE3s.execute(new Runnable() { // from class: j0.GU39Hcg
            @Override // java.lang.Runnable
            public final void run() {
                Lx1jI.zDWsfFRp(this.njNibPNp, gU39Hcg, lNd998w);
            }
        });
    }

    public final void wtGiK9b() {
        if (this.xINpNt2d == null && n84TFkA9()) {
            this.xINpNt2d = N1vNRFSd.eLbhX59K();
        }
    }

    public final Map zPJpxWz() {
        wtGiK9b();
        N1vNRFSd n1vNRFSd = this.xINpNt2d;
        return n1vNRFSd != null ? n1vNRFSd.aXYSYCVY() : Collections.EMPTY_MAP;
    }
}
