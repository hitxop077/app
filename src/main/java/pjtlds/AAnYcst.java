package pjtlds;

import android.content.Context;
import android.text.TextUtils;
import androidx.work.H8UuVVi;
import androidx.work.I1KGSb0S;
import androidx.work.N1vNRFSd;
import androidx.work.QLaNltKD;
import androidx.work.impl.AXWzg4r;
import androidx.work.impl.FsJiNjAN;
import androidx.work.impl.IMpOqqn;
import androidx.work.impl.Jg4Z0Io9;
import androidx.work.impl.constraints.HicDZW;
import androidx.work.impl.constraints.JQAVH;
import androidx.work.impl.constraints.XbU7b;
import androidx.work.impl.utils.GMtmhHQ;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import kotlinx.coroutines.IDClkQ0;
import v1rhqhyl.VVpVRy;
import weea2.JmXmcSi;
import weea2.RkdvoZ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class AAnYcst implements Jg4Z0Io9, XbU7b, androidx.work.impl.XbU7b {
    public static final String cOkM2 = H8UuVVi.rjljd6i("GreedyScheduler");
    public final k5en3m.AAnYcst bBHqyf;
    public final HicDZW ca3iT;
    public final androidx.work.RFQ3AA8 dNE3s;
    public pjtlds.MY3jR gmzPK;
    public final Context njNibPNp;
    public final FsJiNjAN pz7TsV;
    public final AXWzg4r vskcqLTQ;
    public final LNd998w xnFvJEz;
    public boolean zYD7SXW6;
    public Boolean zigsCJW;
    public final Map vo5p9AUA = new HashMap();
    public final Object xINpNt2d = new Object();
    public final IMpOqqn fdmP9GD = IMpOqqn.create();
    public final Map i2VlO = new HashMap();

    /* JADX INFO: renamed from: pjtlds.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C2190AAnYcst {
        public final long aXYSYCVY;
        public final int eszJ2B0a;

        public C2190AAnYcst(int i10, long j10) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = j10;
        }
    }

    public AAnYcst(Context context, androidx.work.RFQ3AA8 rfq3aa8, VVpVRy vVpVRy, AXWzg4r aXWzg4r, FsJiNjAN fsJiNjAN, k5en3m.AAnYcst aAnYcst) {
        this.njNibPNp = context;
        I1KGSb0S i1KGSb0SQLLw0g = rfq3aa8.qLLw0g();
        this.gmzPK = new pjtlds.MY3jR(this, i1KGSb0SQLLw0g, rfq3aa8.eszJ2B0a());
        this.xnFvJEz = new LNd998w(i1KGSb0SQLLw0g, fsJiNjAN);
        this.bBHqyf = aAnYcst;
        this.ca3iT = new HicDZW(vVpVRy);
        this.dNE3s = rfq3aa8;
        this.vskcqLTQ = aXWzg4r;
        this.pz7TsV = fsJiNjAN;
    }

    @Override // androidx.work.impl.Jg4Z0Io9
    public boolean aXYSYCVY() {
        return false;
    }

    public final void dUI84() {
        if (this.zYD7SXW6) {
            return;
        }
        this.vskcqLTQ.ivfTYNl(this);
        this.zYD7SXW6 = true;
    }

    @Override // androidx.work.impl.constraints.XbU7b
    public void eLbhX59K(JmXmcSi jmXmcSi, androidx.work.impl.constraints.AAnYcst aAnYcst) {
        weea2.VVpVRy vVpVRyEszJ2B0a = RkdvoZ.eszJ2B0a(jmXmcSi);
        if (aAnYcst instanceof androidx.work.impl.constraints.AAnYcst.MY3jR) {
            if (this.fdmP9GD.eszJ2B0a(vVpVRyEszJ2B0a)) {
                return;
            }
            H8UuVVi.ivfTYNl().eszJ2B0a(cOkM2, "Constraints met: Scheduling work ID " + vVpVRyEszJ2B0a);
            androidx.work.impl.RkdvoZ rkdvoZELbhX59K = this.fdmP9GD.eLbhX59K(vVpVRyEszJ2B0a);
            this.xnFvJEz.eLbhX59K(rkdvoZELbhX59K);
            this.pz7TsV.aXYSYCVY(rkdvoZELbhX59K);
            return;
        }
        H8UuVVi.ivfTYNl().eszJ2B0a(cOkM2, "Constraints not met: Cancelling work ID " + vVpVRyEszJ2B0a);
        androidx.work.impl.RkdvoZ rkdvoZZDWsfFRp = this.fdmP9GD.zDWsfFRp(vVpVRyEszJ2B0a);
        if (rkdvoZZDWsfFRp != null) {
            this.xnFvJEz.aXYSYCVY(rkdvoZZDWsfFRp);
            this.pz7TsV.eszJ2B0a(rkdvoZZDWsfFRp, ((androidx.work.impl.constraints.AAnYcst.C0733AAnYcst) aAnYcst).eszJ2B0a());
        }
    }

    @Override // androidx.work.impl.XbU7b
    public void eszJ2B0a(weea2.VVpVRy vVpVRy, boolean z10) {
        androidx.work.impl.RkdvoZ rkdvoZZDWsfFRp = this.fdmP9GD.zDWsfFRp(vVpVRy);
        if (rkdvoZZDWsfFRp != null) {
            this.xnFvJEz.aXYSYCVY(rkdvoZZDWsfFRp);
        }
        oZ7qYn(vVpVRy);
        if (z10) {
            return;
        }
        synchronized (this.xINpNt2d) {
            this.i2VlO.remove(vVpVRy);
        }
    }

    @Override // androidx.work.impl.Jg4Z0Io9
    public void ivfTYNl(JmXmcSi... jmXmcSiArr) {
        if (this.zigsCJW == null) {
            osx7Pl0E();
        }
        if (!this.zigsCJW.booleanValue()) {
            H8UuVVi.ivfTYNl().osx7Pl0E(cOkM2, "Ignoring schedule request in a secondary process");
            return;
        }
        dUI84();
        HashSet<JmXmcSi> hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (JmXmcSi jmXmcSi : jmXmcSiArr) {
            if (!this.fdmP9GD.eszJ2B0a(RkdvoZ.eszJ2B0a(jmXmcSi))) {
                long jMax = Math.max(jmXmcSi.eLbhX59K(), rjljd6i(jmXmcSi));
                long jCurrentTimeMillis = this.dNE3s.eszJ2B0a().currentTimeMillis();
                if (jmXmcSi.aXYSYCVY == QLaNltKD.RFQ3AA8.ENQUEUED) {
                    if (jCurrentTimeMillis < jMax) {
                        pjtlds.MY3jR mY3jR = this.gmzPK;
                        if (mY3jR != null) {
                            mY3jR.eszJ2B0a(jmXmcSi, jMax);
                        }
                    } else if (jmXmcSi.q1ORKN()) {
                        N1vNRFSd n1vNRFSd = jmXmcSi.zPJpxWz;
                        if (n1vNRFSd.zPJpxWz()) {
                            H8UuVVi.ivfTYNl().eszJ2B0a(cOkM2, "Ignoring " + jmXmcSi + ". Requires device idle.");
                        } else if (n1vNRFSd.dUI84()) {
                            H8UuVVi.ivfTYNl().eszJ2B0a(cOkM2, "Ignoring " + jmXmcSi + ". Requires ContentUri triggers.");
                        } else {
                            hashSet.add(jmXmcSi);
                            hashSet2.add(jmXmcSi.eszJ2B0a);
                        }
                    } else if (!this.fdmP9GD.eszJ2B0a(RkdvoZ.eszJ2B0a(jmXmcSi))) {
                        H8UuVVi.ivfTYNl().eszJ2B0a(cOkM2, "Starting work for " + jmXmcSi.eszJ2B0a);
                        androidx.work.impl.RkdvoZ rkdvoZAXYSYCVY = this.fdmP9GD.aXYSYCVY(jmXmcSi);
                        this.xnFvJEz.eLbhX59K(rkdvoZAXYSYCVY);
                        this.pz7TsV.aXYSYCVY(rkdvoZAXYSYCVY);
                    }
                }
            }
        }
        synchronized (this.xINpNt2d) {
            try {
                if (!hashSet.isEmpty()) {
                    H8UuVVi.ivfTYNl().eszJ2B0a(cOkM2, "Starting tracking for " + TextUtils.join(",", hashSet2));
                    for (JmXmcSi jmXmcSi2 : hashSet) {
                        weea2.VVpVRy vVpVRyEszJ2B0a = RkdvoZ.eszJ2B0a(jmXmcSi2);
                        if (!this.vo5p9AUA.containsKey(vVpVRyEszJ2B0a)) {
                            this.vo5p9AUA.put(vVpVRyEszJ2B0a, JQAVH.eLbhX59K(this.ca3iT, jmXmcSi2, this.bBHqyf.eszJ2B0a(), this));
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void oZ7qYn(weea2.VVpVRy vVpVRy) {
        IDClkQ0 iDClkQ0;
        synchronized (this.xINpNt2d) {
            iDClkQ0 = (IDClkQ0) this.vo5p9AUA.remove(vVpVRy);
        }
        if (iDClkQ0 != null) {
            H8UuVVi.ivfTYNl().eszJ2B0a(cOkM2, "Stopping tracking for " + vVpVRy);
            iDClkQ0.dUI84(null);
        }
    }

    public final void osx7Pl0E() {
        this.zigsCJW = Boolean.valueOf(GMtmhHQ.aXYSYCVY(this.njNibPNp, this.dNE3s));
    }

    public final long rjljd6i(JmXmcSi jmXmcSi) {
        long jMax;
        synchronized (this.xINpNt2d) {
            try {
                weea2.VVpVRy vVpVRyEszJ2B0a = RkdvoZ.eszJ2B0a(jmXmcSi);
                C2190AAnYcst c2190AAnYcst = (C2190AAnYcst) this.i2VlO.get(vVpVRyEszJ2B0a);
                if (c2190AAnYcst == null) {
                    c2190AAnYcst = new C2190AAnYcst(jmXmcSi.qLLw0g, this.dNE3s.eszJ2B0a().currentTimeMillis());
                    this.i2VlO.put(vVpVRyEszJ2B0a, c2190AAnYcst);
                }
                jMax = c2190AAnYcst.aXYSYCVY + (((long) Math.max((jmXmcSi.qLLw0g - c2190AAnYcst.eszJ2B0a) - 5, 0)) * 30000);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return jMax;
    }

    @Override // androidx.work.impl.Jg4Z0Io9
    public void zDWsfFRp(String str) {
        if (this.zigsCJW == null) {
            osx7Pl0E();
        }
        if (!this.zigsCJW.booleanValue()) {
            H8UuVVi.ivfTYNl().osx7Pl0E(cOkM2, "Ignoring schedule request in non-main process");
            return;
        }
        dUI84();
        H8UuVVi.ivfTYNl().eszJ2B0a(cOkM2, "Cancelling work ID " + str);
        pjtlds.MY3jR mY3jR = this.gmzPK;
        if (mY3jR != null) {
            mY3jR.aXYSYCVY(str);
        }
        for (androidx.work.impl.RkdvoZ rkdvoZ : this.fdmP9GD.remove(str)) {
            this.xnFvJEz.aXYSYCVY(rkdvoZ);
            this.pz7TsV.ivfTYNl(rkdvoZ);
        }
    }
}
