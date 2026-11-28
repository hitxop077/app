package Jt;

import St.JmXmcSi;
import java.io.EOFException;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class AAnYcst implements Lx1jI {
    public static final String gA0EO = "Jt.AAnYcst";
    public int aXYSYCVY;
    public boolean bsO5Vo;
    public ConcurrentHashMap c1pvtY;
    public MY3jR dUI84;
    public ConcurrentHashMap eImdmIyv;
    public ConcurrentHashMap eLbhX59K;
    public It.Lx1jI eTQUrp;
    public Kt.MY3jR eszJ2B0a;
    public volatile Vector ivfTYNl;
    public long jAM6dcNA;
    public HicDZW jdF33N;
    public ConcurrentHashMap mK94T;
    public long mTWLV;
    public int n84TFkA9;
    public Hashtable nyeBEo;
    public RFQ3AA8 oZ7qYn;
    public XbU7b osx7Pl0E;
    public final Object oyaOvpOs;
    public int q1ORKN;
    public int qLLw0g;
    public long rJCQt16;
    public boolean rjljd6i;
    public JmXmcSi rtsRj;
    public ConcurrentHashMap sMxPLer;
    public final Object uTIfLNK0;
    public final Object uYRSwDm;
    public Hashtable wtGiK9b;
    public boolean yxejkub;
    public volatile Vector zDWsfFRp;
    public It.GU39Hcg zPJpxWz;

    public AAnYcst(It.GU39Hcg gU39Hcg, XbU7b xbU7b, RFQ3AA8 rfq3aa8, MY3jR mY3jR, It.Lx1jI lx1jI, HicDZW hicDZW) throws Rt.AAnYcst {
        String str = gA0EO;
        Kt.MY3jR mY3jREszJ2B0a = Kt.AAnYcst.eszJ2B0a("org.eclipse.paho.mqttv5.client.internal.nls.logcat", str);
        this.eszJ2B0a = mY3jREszJ2B0a;
        this.aXYSYCVY = 0;
        this.dUI84 = null;
        this.oZ7qYn = null;
        this.qLLw0g = 0;
        this.q1ORKN = 0;
        this.uTIfLNK0 = new Object();
        this.uYRSwDm = new Object();
        this.yxejkub = false;
        this.mTWLV = 0L;
        this.rJCQt16 = 0L;
        this.jAM6dcNA = 0L;
        this.oyaOvpOs = new Object();
        this.n84TFkA9 = 0;
        this.bsO5Vo = false;
        this.sMxPLer = null;
        this.c1pvtY = null;
        this.eImdmIyv = null;
        this.mK94T = null;
        this.eTQUrp = null;
        mY3jREszJ2B0a.setResourceName(mY3jR.rtsRj().getClientId());
        this.eszJ2B0a.finer(str, "<Init>", "");
        this.eLbhX59K = new ConcurrentHashMap();
        this.ivfTYNl = new Vector();
        this.zDWsfFRp = new Vector(hicDZW.rjljd6i().intValue());
        this.sMxPLer = new ConcurrentHashMap();
        this.c1pvtY = new ConcurrentHashMap();
        this.eImdmIyv = new ConcurrentHashMap();
        this.mK94T = new ConcurrentHashMap();
        this.rtsRj = new St.HicDZW();
        this.q1ORKN = 0;
        this.qLLw0g = 0;
        this.nyeBEo = new Hashtable();
        this.wtGiK9b = new Hashtable();
        this.zPJpxWz = gU39Hcg;
        this.oZ7qYn = rfq3aa8;
        this.osx7Pl0E = xbU7b;
        this.dUI84 = mY3jR;
        this.eTQUrp = lx1jI;
        this.jdF33N = hicDZW;
        ceTXybVl();
    }

    @Override // Jt.Lx1jI
    public Long aXYSYCVY() {
        return this.jdF33N.dUI84();
    }

    public final void bsO5Vo(Vector vector, JmXmcSi jmXmcSi) {
        int iUTIfLNK0 = jmXmcSi.uTIfLNK0();
        for (int i10 = 0; i10 < vector.size(); i10++) {
            if (((JmXmcSi) vector.elementAt(i10)).uTIfLNK0() > iUTIfLNK0) {
                vector.insertElementAt(jmXmcSi, i10);
                return;
            }
        }
        vector.addElement(jmXmcSi);
    }

    public void c1pvtY() {
        synchronized (this.uTIfLNK0) {
            this.eszJ2B0a.fine(gA0EO, "notifyQueueLock", "638");
            this.uTIfLNK0.notifyAll();
        }
    }

    public void ceTXybVl() throws Rt.AAnYcst {
        Enumeration enumerationELbhX59K = this.zPJpxWz.eLbhX59K();
        int iMax = this.aXYSYCVY;
        Vector vector = new Vector();
        this.eszJ2B0a.fine(gA0EO, "restoreState", "600");
        while (enumerationELbhX59K.hasMoreElements()) {
            String str = (String) enumerationELbhX59K.nextElement();
            JmXmcSi jmXmcSiEgsKh = egsKh(str, this.zPJpxWz.get(str));
            if (jmXmcSiEgsKh != null) {
                if (str.startsWith("r-")) {
                    this.eszJ2B0a.fine(gA0EO, "restoreState", "604", new Object[]{str, jmXmcSiEgsKh});
                    this.mK94T.put(Integer.valueOf(jmXmcSiEgsKh.uTIfLNK0()), jmXmcSiEgsKh);
                } else if (str.startsWith("s-")) {
                    St.VI3TfJlk vI3TfJlk = (St.VI3TfJlk) jmXmcSiEgsKh;
                    iMax = Math.max(vI3TfJlk.uTIfLNK0(), iMax);
                    if (this.zPJpxWz.zDWsfFRp(jAM6dcNA(vI3TfJlk))) {
                        St.U080F u080f = (St.U080F) egsKh(str, this.zPJpxWz.get(jAM6dcNA(vI3TfJlk)));
                        if (u080f != null) {
                            this.eszJ2B0a.fine(gA0EO, "restoreState", "605", new Object[]{str, jmXmcSiEgsKh});
                            this.sMxPLer.put(Integer.valueOf(u080f.uTIfLNK0()), u080f);
                        } else {
                            this.eszJ2B0a.fine(gA0EO, "restoreState", "606", new Object[]{str, jmXmcSiEgsKh});
                        }
                    } else {
                        vI3TfJlk.n84TFkA9(true);
                        if (vI3TfJlk.eImdmIyv().zDWsfFRp() == 2) {
                            this.eszJ2B0a.fine(gA0EO, "restoreState", "607", new Object[]{str, jmXmcSiEgsKh});
                            this.sMxPLer.put(Integer.valueOf(vI3TfJlk.uTIfLNK0()), vI3TfJlk);
                        } else {
                            this.eszJ2B0a.fine(gA0EO, "restoreState", "608", new Object[]{str, jmXmcSiEgsKh});
                            this.c1pvtY.put(Integer.valueOf(vI3TfJlk.uTIfLNK0()), vI3TfJlk);
                        }
                    }
                    this.osx7Pl0E.qLLw0g(vI3TfJlk).aXYSYCVY.jAM6dcNA(this.dUI84.rtsRj());
                    this.eLbhX59K.put(Integer.valueOf(vI3TfJlk.uTIfLNK0()), Integer.valueOf(vI3TfJlk.uTIfLNK0()));
                } else if (str.startsWith("sb-")) {
                    St.VI3TfJlk vI3TfJlk2 = (St.VI3TfJlk) jmXmcSiEgsKh;
                    iMax = Math.max(vI3TfJlk2.uTIfLNK0(), iMax);
                    if (vI3TfJlk2.eImdmIyv().zDWsfFRp() == 2) {
                        this.eszJ2B0a.fine(gA0EO, "restoreState", "607", new Object[]{str, jmXmcSiEgsKh});
                        this.sMxPLer.put(Integer.valueOf(vI3TfJlk2.uTIfLNK0()), vI3TfJlk2);
                    } else if (vI3TfJlk2.eImdmIyv().zDWsfFRp() == 1) {
                        this.eszJ2B0a.fine(gA0EO, "restoreState", "608", new Object[]{str, jmXmcSiEgsKh});
                        this.c1pvtY.put(Integer.valueOf(vI3TfJlk2.uTIfLNK0()), vI3TfJlk2);
                    } else {
                        this.eszJ2B0a.fine(gA0EO, "restoreState", "511", new Object[]{str, jmXmcSiEgsKh});
                        this.eImdmIyv.put(Integer.valueOf(vI3TfJlk2.uTIfLNK0()), vI3TfJlk2);
                        this.zPJpxWz.remove(str);
                    }
                    this.osx7Pl0E.qLLw0g(vI3TfJlk2).aXYSYCVY.jAM6dcNA(this.dUI84.rtsRj());
                    this.eLbhX59K.put(Integer.valueOf(vI3TfJlk2.uTIfLNK0()), Integer.valueOf(vI3TfJlk2.uTIfLNK0()));
                } else if (str.startsWith("sc-") && !this.zPJpxWz.zDWsfFRp(rtsRj((St.U080F) jmXmcSiEgsKh))) {
                    vector.addElement(str);
                }
            }
        }
        Enumeration enumerationElements = vector.elements();
        while (enumerationElements.hasMoreElements()) {
            String str2 = (String) enumerationElements.nextElement();
            this.eszJ2B0a.fine(gA0EO, "restoreState", "609", new Object[]{str2});
            this.zPJpxWz.remove(str2);
        }
        this.aXYSYCVY = iMax;
    }

    public void d3penA(JmXmcSi jmXmcSi, It.Bv3FS bv3FS) {
        HicDZW hicDZW;
        if (jmXmcSi.oyaOvpOs() && jmXmcSi.uTIfLNK0() == 0) {
            jmXmcSi.bsO5Vo(yxejkub());
        }
        boolean z10 = jmXmcSi instanceof St.VI3TfJlk;
        if (z10) {
            St.VI3TfJlk vI3TfJlk = (St.VI3TfJlk) jmXmcSi;
            if (vI3TfJlk.mK94T() != null && (hicDZW = this.jdF33N) != null && hicDZW.oZ7qYn().intValue() > 0) {
                String strMK94T = vI3TfJlk.mK94T();
                if (this.nyeBEo.containsKey(strMK94T)) {
                    vI3TfJlk.mTWLV().mK94T((Integer) this.nyeBEo.get(strMK94T));
                    vI3TfJlk.nyeBEo(null);
                } else {
                    Integer numOsx7Pl0E = this.jdF33N.osx7Pl0E();
                    if (numOsx7Pl0E.intValue() <= this.jdF33N.oZ7qYn().intValue()) {
                        vI3TfJlk.mTWLV().mK94T(numOsx7Pl0E);
                        this.nyeBEo.put(vI3TfJlk.mK94T(), numOsx7Pl0E);
                    }
                }
            }
        }
        if (bv3FS != null) {
            try {
                bv3FS.aXYSYCVY.bsO5Vo(jmXmcSi.uTIfLNK0());
            } catch (Exception unused) {
            }
        }
        if (z10) {
            synchronized (this.uTIfLNK0) {
                try {
                    if (this.qLLw0g >= this.jdF33N.rjljd6i().intValue()) {
                        this.eszJ2B0a.fine(gA0EO, ScanNPayPaymentsConstants.PAYMENT_TYPE_SEND, "613", new Object[]{Integer.valueOf(this.qLLw0g)});
                        throw new Rt.AAnYcst(32202);
                    }
                    Rt.RFQ3AA8 rfq3aa8EImdmIyv = ((St.VI3TfJlk) jmXmcSi).eImdmIyv();
                    this.eszJ2B0a.fine(gA0EO, ScanNPayPaymentsConstants.PAYMENT_TYPE_SEND, "628", new Object[]{Integer.valueOf(jmXmcSi.uTIfLNK0()), Integer.valueOf(rfq3aa8EImdmIyv.zDWsfFRp()), jmXmcSi});
                    int iZDWsfFRp = rfq3aa8EImdmIyv.zDWsfFRp();
                    if (iZDWsfFRp == 1) {
                        this.c1pvtY.put(Integer.valueOf(jmXmcSi.uTIfLNK0()), jmXmcSi);
                        this.zPJpxWz.aXYSYCVY(rtsRj(jmXmcSi), (St.VI3TfJlk) jmXmcSi);
                    } else if (iZDWsfFRp == 2) {
                        this.sMxPLer.put(Integer.valueOf(jmXmcSi.uTIfLNK0()), jmXmcSi);
                        this.zPJpxWz.aXYSYCVY(rtsRj(jmXmcSi), (St.VI3TfJlk) jmXmcSi);
                    }
                    this.osx7Pl0E.q1ORKN(bv3FS, jmXmcSi);
                    this.zDWsfFRp.addElement(jmXmcSi);
                    this.uTIfLNK0.notifyAll();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return;
        }
        this.eszJ2B0a.fine(gA0EO, ScanNPayPaymentsConstants.PAYMENT_TYPE_SEND, "615", new Object[]{Integer.valueOf(jmXmcSi.uTIfLNK0()), jmXmcSi});
        if (jmXmcSi instanceof St.LNd998w) {
            synchronized (this.uTIfLNK0) {
                this.osx7Pl0E.q1ORKN(bv3FS, jmXmcSi);
                this.ivfTYNl.insertElementAt(jmXmcSi, 0);
                this.uTIfLNK0.notifyAll();
            }
            return;
        }
        if (jmXmcSi instanceof St.HicDZW) {
            this.rtsRj = jmXmcSi;
        } else if (jmXmcSi instanceof St.U080F) {
            this.sMxPLer.put(Integer.valueOf(jmXmcSi.uTIfLNK0()), jmXmcSi);
            this.zPJpxWz.aXYSYCVY(jAM6dcNA(jmXmcSi), (St.U080F) jmXmcSi);
        } else if (jmXmcSi instanceof St.VVpVRy) {
            this.zPJpxWz.remove(mTWLV(jmXmcSi));
        }
        synchronized (this.uTIfLNK0) {
            try {
                if (!(jmXmcSi instanceof St.MY3jR)) {
                    this.osx7Pl0E.q1ORKN(bv3FS, jmXmcSi);
                }
                this.ivfTYNl.addElement(jmXmcSi);
                this.uTIfLNK0.notifyAll();
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public void dUI84() {
        this.eszJ2B0a.fine(gA0EO, "clearConnectionState", "665");
        this.nyeBEo.clear();
        this.wtGiK9b.clear();
    }

    public void eImdmIyv(St.MY3jR mY3jR) throws Rt.AAnYcst {
        this.rJCQt16 = System.nanoTime();
        Kt.MY3jR mY3jR2 = this.eszJ2B0a;
        String str = gA0EO;
        mY3jR2.fine(str, "notifyReceivedAck", "627", new Object[]{Integer.valueOf(mY3jR.uTIfLNK0()), mY3jR});
        It.Bv3FS bv3FSIvfTYNl = this.osx7Pl0E.ivfTYNl(mY3jR);
        if (bv3FSIvfTYNl == null) {
            this.eszJ2B0a.fine(str, "notifyReceivedAck", "662", new Object[]{Integer.valueOf(mY3jR.uTIfLNK0())});
        } else if (mY3jR instanceof St.SFMiYa) {
            St.SFMiYa sFMiYa = (St.SFMiYa) mY3jR;
            if (sFMiYa.rJCQt16()[0] > 128) {
                this.eszJ2B0a.severe(str, "notifyReceivedAck", "664", new Object[]{Integer.valueOf(mY3jR.uTIfLNK0()), Integer.valueOf(mY3jR.rJCQt16()[0]), mY3jR.toString()});
                throw new Rt.AAnYcst(sFMiYa.rJCQt16()[0]);
            }
            sgXstV(mY3jR, bv3FSIvfTYNl, null);
            d3penA(new St.U080F(0, mY3jR.uTIfLNK0(), new St.Lx1jI()), bv3FSIvfTYNl);
        } else if ((mY3jR instanceof St.Bv3FS) || (mY3jR instanceof St.VVpVRy)) {
            eTQUrp(mY3jR, bv3FSIvfTYNl, null);
        } else if (mY3jR instanceof St.JQAVH) {
            synchronized (this.oyaOvpOs) {
                try {
                    this.n84TFkA9 = Math.max(0, this.n84TFkA9 - 1);
                    eTQUrp(mY3jR, bv3FSIvfTYNl, null);
                    if (this.n84TFkA9 == 0) {
                        this.osx7Pl0E.rjljd6i(mY3jR);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.eszJ2B0a.fine(str, "notifyReceivedAck", "636", new Object[]{Integer.valueOf(this.n84TFkA9)});
        } else if (mY3jR instanceof St.RFQ3AA8) {
            St.RFQ3AA8 rfq3aa8 = (St.RFQ3AA8) mY3jR;
            int iEImdmIyv = rfq3aa8.eImdmIyv();
            if (iEImdmIyv != 0) {
                throw GU39Hcg.eszJ2B0a(iEImdmIyv);
            }
            synchronized (this.uTIfLNK0) {
                try {
                    if (this.rjljd6i) {
                        oZ7qYn();
                        this.osx7Pl0E.q1ORKN(bv3FSIvfTYNl, mY3jR);
                    }
                    this.q1ORKN = 0;
                    this.qLLw0g = 0;
                    z3luKc();
                    zPJpxWz();
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            this.dUI84.rJCQt16(rfq3aa8, null);
            eTQUrp(mY3jR, bv3FSIvfTYNl, null);
            this.osx7Pl0E.rjljd6i(mY3jR);
            synchronized (this.uTIfLNK0) {
                this.uTIfLNK0.notifyAll();
            }
        } else {
            eTQUrp(mY3jR, bv3FSIvfTYNl, null);
            gA0EO(mY3jR.uTIfLNK0());
            this.osx7Pl0E.rjljd6i(mY3jR);
        }
        osx7Pl0E();
    }

    @Override // Jt.Lx1jI
    public Long eLbhX59K() {
        return this.jdF33N.aXYSYCVY();
    }

    public void eTQUrp(JmXmcSi jmXmcSi, It.Bv3FS bv3FS, Rt.AAnYcst aAnYcst) {
        bv3FS.aXYSYCVY.uYRSwDm(jmXmcSi, aAnYcst);
        bv3FS.aXYSYCVY.yxejkub();
        if (jmXmcSi != null && (jmXmcSi instanceof St.MY3jR) && !(jmXmcSi instanceof St.SFMiYa)) {
            this.eszJ2B0a.fine(gA0EO, "notifyResult", "648", new Object[]{bv3FS.aXYSYCVY.ivfTYNl(), jmXmcSi, aAnYcst});
            this.oZ7qYn.aXYSYCVY(bv3FS);
        }
        if (jmXmcSi == null) {
            this.eszJ2B0a.fine(gA0EO, "notifyResult", "649", new Object[]{bv3FS.aXYSYCVY.ivfTYNl(), aAnYcst});
            this.oZ7qYn.aXYSYCVY(bv3FS);
        }
    }

    public final JmXmcSi egsKh(String str, Rt.LNd998w lNd998w) throws Rt.AAnYcst {
        JmXmcSi jmXmcSiDUI84;
        try {
            jmXmcSiDUI84 = JmXmcSi.dUI84(lNd998w);
        } catch (Rt.AAnYcst e10) {
            this.eszJ2B0a.fine(gA0EO, "restoreMessage", "602", new Object[]{str}, e10);
            if (!(e10.getCause() instanceof EOFException)) {
                throw e10;
            }
            if (str != null) {
                this.zPJpxWz.remove(str);
            }
            jmXmcSiDUI84 = null;
        }
        this.eszJ2B0a.fine(gA0EO, "restoreMessage", "601", new Object[]{str, jmXmcSiDUI84});
        return jmXmcSiDUI84;
    }

    @Override // Jt.Lx1jI
    public void eszJ2B0a(int i10) {
        if (i10 > 0) {
            this.mTWLV = System.nanoTime();
        }
        this.eszJ2B0a.fine(gA0EO, "notifySentBytes", "643", new Object[]{Integer.valueOf(i10)});
    }

    public void f4bPf(boolean z10) {
        this.rjljd6i = z10;
    }

    public Vector fk0tr(Rt.AAnYcst aAnYcst) {
        this.eszJ2B0a.fine(gA0EO, "resolveOldTokens", "632", new Object[]{aAnYcst});
        if (aAnYcst == null) {
            aAnYcst = new Rt.AAnYcst(32102);
        }
        Vector vectorZDWsfFRp = this.osx7Pl0E.zDWsfFRp();
        Enumeration enumerationElements = vectorZDWsfFRp.elements();
        while (enumerationElements.hasMoreElements()) {
            It.Bv3FS bv3FS = (It.Bv3FS) enumerationElements.nextElement();
            synchronized (bv3FS) {
                try {
                    if (!bv3FS.dUI84() && !bv3FS.aXYSYCVY.qLLw0g() && bv3FS.ivfTYNl() == null) {
                        bv3FS.aXYSYCVY.oyaOvpOs(aAnYcst);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (!bv3FS.aXYSYCVY.q1ORKN()) {
                this.osx7Pl0E.zPJpxWz(bv3FS.aXYSYCVY.ivfTYNl());
            }
        }
        return vectorZDWsfFRp;
    }

    public final synchronized void gA0EO(int i10) {
        this.eLbhX59K.remove(Integer.valueOf(i10));
    }

    public It.Bv3FS ivfTYNl(It.RFQ3AA8 rfq3aa8) {
        Kt.MY3jR mY3jR = this.eszJ2B0a;
        String str = gA0EO;
        mY3jR.fine(str, "checkForActivity", "616", new Object[0]);
        synchronized (this.uYRSwDm) {
            try {
                It.Bv3FS bv3FS = null;
                if (this.yxejkub) {
                    return null;
                }
                long nanos = TimeUnit.MILLISECONDS.toNanos(this.jdF33N.zDWsfFRp());
                if (!this.bsO5Vo || this.jdF33N.zDWsfFRp() <= 0) {
                    return null;
                }
                long jNanoTime = System.nanoTime();
                synchronized (this.oyaOvpOs) {
                    try {
                        int i10 = this.n84TFkA9;
                        if (i10 > 0 && jNanoTime - this.rJCQt16 >= ((long) 100000) + nanos) {
                            this.eszJ2B0a.severe(str, "checkForActivity", "619", new Object[]{Long.valueOf(nanos), Long.valueOf(this.mTWLV), Long.valueOf(this.rJCQt16), Long.valueOf(jNanoTime), Long.valueOf(this.jAM6dcNA)});
                            throw GU39Hcg.eszJ2B0a(32000);
                        }
                        if (i10 == 0 && jNanoTime - this.mTWLV >= 2 * nanos) {
                            this.eszJ2B0a.severe(str, "checkForActivity", "642", new Object[]{Long.valueOf(nanos), Long.valueOf(this.mTWLV), Long.valueOf(this.rJCQt16), Long.valueOf(jNanoTime), Long.valueOf(this.jAM6dcNA)});
                            throw GU39Hcg.eszJ2B0a(32002);
                        }
                        if ((i10 != 0 || jNanoTime - this.rJCQt16 < nanos - ((long) 100000)) && jNanoTime - this.mTWLV < nanos - ((long) 100000)) {
                            this.eszJ2B0a.fine(str, "checkForActivity", "634", null);
                            nanos = Math.max(1L, nanos - (jNanoTime - this.mTWLV));
                        } else {
                            this.eszJ2B0a.fine(str, "checkForActivity", "620", new Object[]{Long.valueOf(nanos), Long.valueOf(this.mTWLV), Long.valueOf(this.rJCQt16)});
                            bv3FS = new It.Bv3FS(this.dUI84.rtsRj().getClientId());
                            if (rfq3aa8 != null) {
                                bv3FS.oZ7qYn(rfq3aa8);
                            }
                            this.osx7Pl0E.q1ORKN(bv3FS, this.rtsRj);
                            this.ivfTYNl.insertElementAt(this.rtsRj, 0);
                            c1pvtY();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                this.eszJ2B0a.fine(str, "checkForActivity", "624", new Object[]{Long.valueOf(nanos)});
                this.eTQUrp.aXYSYCVY(TimeUnit.NANOSECONDS.toMillis(nanos));
                return bv3FS;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final String jAM6dcNA(JmXmcSi jmXmcSi) {
        return "sc-" + jmXmcSi.uTIfLNK0();
    }

    public final Vector jdF33N(Vector vector) {
        Vector vector2 = new Vector();
        if (vector.size() != 0) {
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            int i13 = 0;
            while (i10 < vector.size()) {
                int iUTIfLNK0 = ((JmXmcSi) vector.elementAt(i10)).uTIfLNK0();
                int i14 = iUTIfLNK0 - i11;
                if (i14 > i12) {
                    i13 = i10;
                    i12 = i14;
                }
                i10++;
                i11 = iUTIfLNK0;
            }
            int i15 = (65535 - i11) + ((JmXmcSi) vector.elementAt(0)).uTIfLNK0() > i12 ? 0 : i13;
            for (int i16 = i15; i16 < vector.size(); i16++) {
                vector2.addElement((JmXmcSi) vector.elementAt(i16));
            }
            for (int i17 = 0; i17 < i15; i17++) {
                vector2.addElement((JmXmcSi) vector.elementAt(i17));
            }
        }
        return vector2;
    }

    public void mK94T(JmXmcSi jmXmcSi) throws Rt.AAnYcst {
        this.rJCQt16 = System.nanoTime();
        Kt.MY3jR mY3jR = this.eszJ2B0a;
        String str = gA0EO;
        mY3jR.fine(str, "notifyReceivedMsg", "651", new Object[]{Integer.valueOf(jmXmcSi.uTIfLNK0()), jmXmcSi});
        if (this.yxejkub) {
            return;
        }
        if (!(jmXmcSi instanceof St.VI3TfJlk)) {
            if (jmXmcSi instanceof St.U080F) {
                oyaOvpOs((St.U080F) jmXmcSi);
                return;
            } else {
                if (jmXmcSi instanceof St.AAnYcst) {
                    this.oZ7qYn.eLbhX59K((St.AAnYcst) jmXmcSi);
                    return;
                }
                return;
            }
        }
        St.VI3TfJlk vI3TfJlk = (St.VI3TfJlk) jmXmcSi;
        if (vI3TfJlk.mTWLV().qLLw0g() != null) {
            Integer numQLLw0g = vI3TfJlk.mTWLV().qLLw0g();
            int iIntValue = numQLLw0g.intValue();
            if (iIntValue > this.jdF33N.eLbhX59K().intValue() || iIntValue == 0) {
                Kt.MY3jR mY3jR2 = this.eszJ2B0a;
                Integer numELbhX59K = this.jdF33N.eLbhX59K();
                numELbhX59K.intValue();
                mY3jR2.severe(str, "notifyReceivedMsg", "653", new Object[]{numELbhX59K, numQLLw0g});
                RFQ3AA8 rfq3aa8 = this.oZ7qYn;
                if (rfq3aa8 != null) {
                    rfq3aa8.uYRSwDm(new Rt.AAnYcst(Rt.AAnYcst.REASON_CODE_INVALID_TOPIC_ALAS));
                }
                throw new Rt.AAnYcst(32301);
            }
            if (vI3TfJlk.mK94T() != null) {
                Kt.MY3jR mY3jR3 = this.eszJ2B0a;
                Integer numQLLw0g2 = vI3TfJlk.mTWLV().qLLw0g();
                numQLLw0g2.intValue();
                mY3jR3.fine(str, "notifyReceivedMsg", "652", new Object[]{numQLLw0g2, vI3TfJlk.mK94T()});
                this.wtGiK9b.put(vI3TfJlk.mTWLV().qLLw0g(), vI3TfJlk.mK94T());
            } else {
                if (!this.wtGiK9b.contains(numQLLw0g)) {
                    Kt.MY3jR mY3jR4 = this.eszJ2B0a;
                    Integer numQLLw0g3 = vI3TfJlk.mTWLV().qLLw0g();
                    numQLLw0g3.intValue();
                    mY3jR4.severe(str, "notifyReceivedMsg", "654", new Object[]{numQLLw0g3});
                    throw new Rt.AAnYcst(32302);
                }
                vI3TfJlk.nyeBEo((String) this.wtGiK9b.get(numQLLw0g));
            }
        }
        int iZDWsfFRp = vI3TfJlk.eImdmIyv().zDWsfFRp();
        if (iZDWsfFRp == 0 || iZDWsfFRp == 1) {
            RFQ3AA8 rfq3aa9 = this.oZ7qYn;
            if (rfq3aa9 != null) {
                rfq3aa9.uTIfLNK0(vI3TfJlk);
                return;
            }
            return;
        }
        if (iZDWsfFRp != 2) {
            return;
        }
        this.zPJpxWz.aXYSYCVY(mTWLV(jmXmcSi), vI3TfJlk);
        this.mK94T.put(Integer.valueOf(vI3TfJlk.uTIfLNK0()), vI3TfJlk);
        RFQ3AA8 rfq3aa10 = this.oZ7qYn;
        if (rfq3aa10 != null) {
            rfq3aa10.uTIfLNK0(vI3TfJlk);
        }
        d3penA(new St.SFMiYa(0, vI3TfJlk.uTIfLNK0(), new St.Lx1jI()), null);
    }

    public final String mTWLV(JmXmcSi jmXmcSi) {
        return "r-" + jmXmcSi.uTIfLNK0();
    }

    public void myMyVU(St.VI3TfJlk vI3TfJlk) {
        synchronized (this.uTIfLNK0) {
            try {
                this.eszJ2B0a.fine(gA0EO, "undo", "618", new Object[]{Integer.valueOf(vI3TfJlk.uTIfLNK0()), Integer.valueOf(vI3TfJlk.eImdmIyv().zDWsfFRp())});
                if (vI3TfJlk.eImdmIyv().zDWsfFRp() == 1) {
                    this.c1pvtY.remove(Integer.valueOf(vI3TfJlk.uTIfLNK0()));
                } else {
                    this.sMxPLer.remove(Integer.valueOf(vI3TfJlk.uTIfLNK0()));
                }
                this.zDWsfFRp.removeElement(vI3TfJlk);
                this.zPJpxWz.remove(rtsRj(vI3TfJlk));
                this.osx7Pl0E.rjljd6i(vI3TfJlk);
                if (vI3TfJlk.eImdmIyv().zDWsfFRp() > 0) {
                    gA0EO(vI3TfJlk.uTIfLNK0());
                    vI3TfJlk.bsO5Vo(0);
                }
                osx7Pl0E();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void n84TFkA9(St.MY3jR mY3jR) {
        this.eszJ2B0a.fine(gA0EO, "handleOrphanedAcks", "666", new Object[]{Integer.valueOf(mY3jR.uTIfLNK0()), mY3jR});
        if (mY3jR instanceof St.Bv3FS) {
            return;
        }
        if (!(mY3jR instanceof St.SFMiYa)) {
            boolean z10 = mY3jR instanceof St.VVpVRy;
            return;
        }
        St.Lx1jI lx1jI = new St.Lx1jI();
        if (this.jdF33N.qLLw0g()) {
            lx1jI.n84TFkA9(String.format("Message identifier [%d] was not found. Discontinuing QoS 2 flow.", Integer.valueOf(mY3jR.uTIfLNK0())));
        }
        d3penA(new St.U080F(146, mY3jR.uTIfLNK0(), new St.Lx1jI()), null);
    }

    public void nyeBEo(JmXmcSi jmXmcSi) {
        int i10;
        this.mTWLV = System.nanoTime();
        Kt.MY3jR mY3jR = this.eszJ2B0a;
        String str = gA0EO;
        mY3jR.fine(str, "notifySent", "625", new Object[]{jmXmcSi.q1ORKN()});
        It.Bv3FS bv3FSIvfTYNl = this.osx7Pl0E.ivfTYNl(jmXmcSi);
        if (bv3FSIvfTYNl == null) {
            return;
        }
        bv3FSIvfTYNl.aXYSYCVY.mTWLV();
        if (jmXmcSi instanceof St.HicDZW) {
            synchronized (this.oyaOvpOs) {
                long jNanoTime = System.nanoTime();
                synchronized (this.oyaOvpOs) {
                    this.jAM6dcNA = jNanoTime;
                    i10 = this.n84TFkA9 + 1;
                    this.n84TFkA9 = i10;
                }
                this.eszJ2B0a.fine(str, "notifySent", "635", new Object[]{Integer.valueOf(i10)});
            }
            return;
        }
        if ((jmXmcSi instanceof St.VI3TfJlk) && ((St.VI3TfJlk) jmXmcSi).eImdmIyv().zDWsfFRp() == 0) {
            bv3FSIvfTYNl.aXYSYCVY.uYRSwDm(null, null);
            this.oZ7qYn.aXYSYCVY(bv3FSIvfTYNl);
            qLLw0g();
            gA0EO(jmXmcSi.uTIfLNK0());
            this.osx7Pl0E.rjljd6i(jmXmcSi);
            osx7Pl0E();
        }
    }

    public void oZ7qYn() {
        this.eszJ2B0a.fine(gA0EO, "clearState", ">");
        this.zPJpxWz.clear();
        this.eLbhX59K.clear();
        this.zDWsfFRp.clear();
        this.ivfTYNl.clear();
        this.sMxPLer.clear();
        this.c1pvtY.clear();
        this.eImdmIyv.clear();
        this.mK94T.clear();
        this.osx7Pl0E.eszJ2B0a();
        this.nyeBEo.clear();
        this.wtGiK9b.clear();
    }

    public boolean osx7Pl0E() {
        int iAXYSYCVY = this.osx7Pl0E.aXYSYCVY();
        if (!this.yxejkub || iAXYSYCVY != 0 || this.ivfTYNl.size() != 0 || !this.oZ7qYn.zPJpxWz()) {
            return false;
        }
        this.eszJ2B0a.fine(gA0EO, "checkQuiesceLock", "626", new Object[]{Boolean.valueOf(this.yxejkub), Integer.valueOf(this.qLLw0g), Integer.valueOf(this.ivfTYNl.size()), Integer.valueOf(this.q1ORKN), Boolean.valueOf(this.oZ7qYn.zPJpxWz()), Integer.valueOf(iAXYSYCVY)});
        synchronized (this.uYRSwDm) {
            this.uYRSwDm.notifyAll();
        }
        return true;
    }

    public void oyaOvpOs(St.U080F u080f) throws Rt.AAnYcst {
        if (u080f.rJCQt16()[0] > 128) {
            this.eszJ2B0a.severe(gA0EO, "handleInboundPubRel", "667", new Object[]{Integer.valueOf(u080f.uTIfLNK0()), u080f.toString(), Integer.valueOf(u080f.rJCQt16()[0])});
            throw new Rt.AAnYcst(u080f.rJCQt16()[0]);
        }
        St.VVpVRy vVpVRy = new St.VVpVRy(0, u080f.uTIfLNK0(), new St.Lx1jI());
        this.eszJ2B0a.info(gA0EO, "handleInboundPubRel", "668", new Object[]{vVpVRy.toString()});
        d3penA(vVpVRy, null);
    }

    public void q1ORKN(Rt.AAnYcst aAnYcst) {
        this.eszJ2B0a.fine(gA0EO, "disconnected", "633", new Object[]{aAnYcst});
        this.bsO5Vo = false;
        try {
            if (this.rjljd6i) {
                oZ7qYn();
            }
            dUI84();
            this.zDWsfFRp.clear();
            this.ivfTYNl.clear();
            synchronized (this.oyaOvpOs) {
                this.n84TFkA9 = 0;
            }
        } catch (Rt.AAnYcst unused) {
        }
    }

    public final void qLLw0g() {
        synchronized (this.uTIfLNK0) {
            try {
                int i10 = this.qLLw0g - 1;
                this.qLLw0g = i10;
                this.eszJ2B0a.fine(gA0EO, "decrementInFlight", "646", new Object[]{Integer.valueOf(i10)});
                if (!osx7Pl0E()) {
                    this.uTIfLNK0.notifyAll();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final String rJCQt16(JmXmcSi jmXmcSi) {
        return "sb-" + jmXmcSi.uTIfLNK0();
    }

    public void rjljd6i() {
        this.eLbhX59K.clear();
        if (this.zDWsfFRp != null) {
            this.zDWsfFRp.clear();
        }
        this.ivfTYNl.clear();
        this.sMxPLer.clear();
        this.c1pvtY.clear();
        this.eImdmIyv.clear();
        this.mK94T.clear();
        this.osx7Pl0E.eszJ2B0a();
        this.eLbhX59K = null;
        this.zDWsfFRp = null;
        this.ivfTYNl = null;
        this.sMxPLer = null;
        this.c1pvtY = null;
        this.eImdmIyv = null;
        this.mK94T = null;
        this.osx7Pl0E = null;
        this.oZ7qYn = null;
        this.dUI84 = null;
        this.zPJpxWz = null;
        this.rtsRj = null;
    }

    public final String rtsRj(JmXmcSi jmXmcSi) {
        return "s-" + jmXmcSi.uTIfLNK0();
    }

    public void sMxPLer(It.Bv3FS bv3FS) {
        JmXmcSi jmXmcSiRjljd6i = bv3FS.aXYSYCVY.rjljd6i();
        if (jmXmcSiRjljd6i == null || !(jmXmcSiRjljd6i instanceof St.MY3jR)) {
            return;
        }
        Kt.MY3jR mY3jR = this.eszJ2B0a;
        String str = gA0EO;
        mY3jR.fine(str, "notifyComplete", "629", new Object[]{Integer.valueOf(jmXmcSiRjljd6i.uTIfLNK0()), bv3FS, jmXmcSiRjljd6i});
        St.MY3jR mY3jR2 = (St.MY3jR) jmXmcSiRjljd6i;
        if (mY3jR2 instanceof St.Bv3FS) {
            this.zPJpxWz.remove(rtsRj(jmXmcSiRjljd6i));
            this.zPJpxWz.remove(rJCQt16(jmXmcSiRjljd6i));
            this.c1pvtY.remove(Integer.valueOf(mY3jR2.uTIfLNK0()));
            qLLw0g();
            gA0EO(jmXmcSiRjljd6i.uTIfLNK0());
            this.osx7Pl0E.rjljd6i(jmXmcSiRjljd6i);
            this.eszJ2B0a.fine(str, "notifyComplete", "650", new Object[]{Integer.valueOf(mY3jR2.uTIfLNK0())});
        } else if (mY3jR2 instanceof St.VVpVRy) {
            this.zPJpxWz.remove(rtsRj(jmXmcSiRjljd6i));
            this.zPJpxWz.remove(jAM6dcNA(jmXmcSiRjljd6i));
            this.zPJpxWz.remove(rJCQt16(jmXmcSiRjljd6i));
            this.sMxPLer.remove(Integer.valueOf(mY3jR2.uTIfLNK0()));
            this.q1ORKN--;
            qLLw0g();
            gA0EO(jmXmcSiRjljd6i.uTIfLNK0());
            this.osx7Pl0E.rjljd6i(jmXmcSiRjljd6i);
            this.eszJ2B0a.fine(str, "notifyComplete", "645", new Object[]{Integer.valueOf(mY3jR2.uTIfLNK0()), Integer.valueOf(this.q1ORKN)});
        }
        osx7Pl0E();
    }

    public void sgXstV(JmXmcSi jmXmcSi, It.Bv3FS bv3FS, Rt.AAnYcst aAnYcst) {
        bv3FS.aXYSYCVY.mK94T(jmXmcSi, aAnYcst);
    }

    public JmXmcSi uTIfLNK0() {
        synchronized (this.uTIfLNK0) {
            JmXmcSi jmXmcSi = null;
            while (jmXmcSi == null) {
                try {
                    if ((this.zDWsfFRp.isEmpty() && this.ivfTYNl.isEmpty()) || (this.ivfTYNl.isEmpty() && this.qLLw0g >= this.jdF33N.rjljd6i().intValue())) {
                        try {
                            Kt.MY3jR mY3jR = this.eszJ2B0a;
                            String str = gA0EO;
                            mY3jR.fine(str, CJRConstants.KEY_ACTION_GET, "644");
                            this.uTIfLNK0.wait();
                            this.eszJ2B0a.fine(str, CJRConstants.KEY_ACTION_GET, "647");
                        } catch (InterruptedException unused) {
                        }
                    }
                    if (this.ivfTYNl != null && (this.bsO5Vo || (!this.ivfTYNl.isEmpty() && (((JmXmcSi) this.ivfTYNl.elementAt(0)) instanceof St.LNd998w)))) {
                        if (!this.ivfTYNl.isEmpty()) {
                            jmXmcSi = (JmXmcSi) this.ivfTYNl.remove(0);
                            if (jmXmcSi instanceof St.U080F) {
                                int i10 = this.q1ORKN + 1;
                                this.q1ORKN = i10;
                                this.eszJ2B0a.fine(gA0EO, CJRConstants.KEY_ACTION_GET, "617", new Object[]{Integer.valueOf(i10)});
                            }
                            osx7Pl0E();
                        } else if (!this.zDWsfFRp.isEmpty()) {
                            if (this.qLLw0g < this.jdF33N.rjljd6i().intValue()) {
                                jmXmcSi = (JmXmcSi) this.zDWsfFRp.elementAt(0);
                                this.zDWsfFRp.removeElementAt(0);
                                int i11 = this.qLLw0g + 1;
                                this.qLLw0g = i11;
                                this.eszJ2B0a.fine(gA0EO, CJRConstants.KEY_ACTION_GET, "623", new Object[]{Integer.valueOf(i11)});
                            } else {
                                this.eszJ2B0a.fine(gA0EO, CJRConstants.KEY_ACTION_GET, "622");
                            }
                        }
                    }
                    this.eszJ2B0a.fine(gA0EO, CJRConstants.KEY_ACTION_GET, "621");
                    return null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return jmXmcSi;
        }
    }

    public boolean uYRSwDm() {
        return this.rjljd6i;
    }

    public void wtGiK9b(long j10) {
        if (j10 > 0) {
            Kt.MY3jR mY3jR = this.eszJ2B0a;
            String str = gA0EO;
            mY3jR.fine(str, "quiesce", "637", new Object[]{Long.valueOf(j10)});
            synchronized (this.uTIfLNK0) {
                this.yxejkub = true;
            }
            this.oZ7qYn.yxejkub();
            c1pvtY();
            synchronized (this.uYRSwDm) {
                try {
                    try {
                        int iAXYSYCVY = this.osx7Pl0E.aXYSYCVY();
                        if (iAXYSYCVY > 0 || this.ivfTYNl.size() > 0 || !this.oZ7qYn.zPJpxWz()) {
                            this.eszJ2B0a.fine(str, "quiesce", "639", new Object[]{Integer.valueOf(this.qLLw0g), Integer.valueOf(this.ivfTYNl.size()), Integer.valueOf(this.q1ORKN), Integer.valueOf(iAXYSYCVY)});
                            this.uYRSwDm.wait(j10);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                } catch (InterruptedException unused) {
                }
            }
            synchronized (this.uTIfLNK0) {
                this.zDWsfFRp.clear();
                this.ivfTYNl.clear();
                this.yxejkub = false;
                this.qLLw0g = 0;
            }
            this.eszJ2B0a.fine(gA0EO, "quiesce", "640");
        }
    }

    public final synchronized int yxejkub() {
        int i10;
        try {
            int i11 = this.aXYSYCVY;
            int i12 = 0;
            do {
                int i13 = this.aXYSYCVY + 1;
                this.aXYSYCVY = i13;
                if (i13 > 65535) {
                    this.aXYSYCVY = 1;
                }
                i10 = this.aXYSYCVY;
                if (i10 == i11 && (i12 = i12 + 1) == 2) {
                    throw GU39Hcg.eszJ2B0a(32001);
                }
            } while (this.eLbhX59K.containsKey(Integer.valueOf(i10)));
            Integer numValueOf = Integer.valueOf(this.aXYSYCVY);
            this.eLbhX59K.put(numValueOf, numValueOf);
        } catch (Throwable th2) {
            throw th2;
        }
        return this.aXYSYCVY;
    }

    public final void z3luKc() {
        this.zDWsfFRp = new Vector(this.jdF33N.rjljd6i().intValue());
        this.ivfTYNl = new Vector();
        Enumeration enumerationKeys = this.sMxPLer.keys();
        while (enumerationKeys.hasMoreElements()) {
            Integer num = (Integer) enumerationKeys.nextElement();
            JmXmcSi jmXmcSi = (JmXmcSi) this.sMxPLer.get(num);
            if (jmXmcSi instanceof St.VI3TfJlk) {
                this.eszJ2B0a.fine(gA0EO, "restoreInflightMessages", "610", new Object[]{num});
                jmXmcSi.n84TFkA9(true);
                bsO5Vo(this.zDWsfFRp, (St.VI3TfJlk) jmXmcSi);
            } else if (jmXmcSi instanceof St.U080F) {
                this.eszJ2B0a.fine(gA0EO, "restoreInflightMessages", "611", new Object[]{num});
                bsO5Vo(this.ivfTYNl, (St.U080F) jmXmcSi);
            }
        }
        Enumeration enumerationKeys2 = this.c1pvtY.keys();
        while (enumerationKeys2.hasMoreElements()) {
            Object objNextElement = enumerationKeys2.nextElement();
            St.VI3TfJlk vI3TfJlk = (St.VI3TfJlk) this.c1pvtY.get(objNextElement);
            vI3TfJlk.n84TFkA9(true);
            this.eszJ2B0a.fine(gA0EO, "restoreInflightMessages", "612", new Object[]{objNextElement});
            bsO5Vo(this.zDWsfFRp, vI3TfJlk);
        }
        Enumeration enumerationKeys3 = this.eImdmIyv.keys();
        while (enumerationKeys3.hasMoreElements()) {
            Object objNextElement2 = enumerationKeys3.nextElement();
            St.VI3TfJlk vI3TfJlk2 = (St.VI3TfJlk) this.eImdmIyv.get(objNextElement2);
            this.eszJ2B0a.fine(gA0EO, "restoreInflightMessages", "512", new Object[]{objNextElement2});
            bsO5Vo(this.zDWsfFRp, vI3TfJlk2);
        }
        this.ivfTYNl = jdF33N(this.ivfTYNl);
        this.zDWsfFRp = jdF33N(this.zDWsfFRp);
    }

    @Override // Jt.Lx1jI
    public void zDWsfFRp(int i10) {
        if (i10 > 0) {
            this.rJCQt16 = System.nanoTime();
        }
        this.eszJ2B0a.fine(gA0EO, "notifyReceivedBytes", "630", new Object[]{Integer.valueOf(i10)});
    }

    public void zPJpxWz() {
        this.eszJ2B0a.fine(gA0EO, "connected", "631");
        this.bsO5Vo = true;
        this.eTQUrp.start();
    }
}
