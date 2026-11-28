package Jt;

import St.JmXmcSi;
import St.O5Z56VT6;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class NUIvmoc {
    public static final String oyaOvpOs = "Jt.NUIvmoc";
    public String q1ORKN;
    public Kt.MY3jR eszJ2B0a = Kt.AAnYcst.eszJ2B0a("org.eclipse.paho.mqttv5.client.internal.nls.logcat", oyaOvpOs);
    public volatile boolean aXYSYCVY = false;
    public boolean eLbhX59K = false;
    public boolean zDWsfFRp = false;
    public final Object ivfTYNl = new Object();
    public final Object osx7Pl0E = new Object();
    public Rt.RFQ3AA8 dUI84 = null;
    public JmXmcSi oZ7qYn = null;
    public JmXmcSi rjljd6i = null;
    public Rt.AAnYcst zPJpxWz = null;
    public String[] qLLw0g = null;
    public It.W7Cnq5 uTIfLNK0 = null;
    public It.RFQ3AA8 uYRSwDm = null;
    public Object yxejkub = null;
    public int mTWLV = 0;
    public boolean rJCQt16 = false;
    public int[] jAM6dcNA = null;
    public boolean rtsRj = false;

    public NUIvmoc(String str) {
        this.eszJ2B0a.setResourceName(str);
    }

    public It.RFQ3AA8 aXYSYCVY() {
        return this.uYRSwDm;
    }

    public void bsO5Vo(int i10) {
        this.mTWLV = i10;
    }

    public void c1pvtY(JmXmcSi jmXmcSi) {
        this.rjljd6i = jmXmcSi;
    }

    public String[] dUI84() {
        return this.qLLw0g;
    }

    public void eImdmIyv(Object obj) {
        this.yxejkub = obj;
    }

    public It.W7Cnq5 eLbhX59K() {
        return this.uTIfLNK0;
    }

    public void eTQUrp(int[] iArr) {
        int[] iArr2 = this.jAM6dcNA;
        if (iArr2 == null) {
            this.jAM6dcNA = iArr;
            return;
        }
        int[] iArr3 = new int[iArr2.length + iArr.length];
        System.arraycopy(iArr2, 0, iArr3, 0, iArr2.length);
        System.arraycopy(iArr, 0, iArr3, this.jAM6dcNA.length, iArr.length);
        this.jAM6dcNA = iArr3;
    }

    public boolean eszJ2B0a() throws Rt.AAnYcst {
        if (zDWsfFRp() == null) {
            return true;
        }
        throw zDWsfFRp();
    }

    public String ivfTYNl() {
        return this.q1ORKN;
    }

    public void jAM6dcNA(It.W7Cnq5 w7Cnq5) {
        this.uTIfLNK0 = w7Cnq5;
    }

    public void jdF33N() {
        boolean z10;
        synchronized (this.osx7Pl0E) {
            try {
                synchronized (this.ivfTYNl) {
                    Rt.AAnYcst aAnYcst = this.zPJpxWz;
                    if (aAnYcst != null) {
                        throw aAnYcst;
                    }
                }
                while (true) {
                    z10 = this.zDWsfFRp;
                    if (z10) {
                        break;
                    }
                    try {
                        this.eszJ2B0a.fine(oyaOvpOs, "waitUntilSent", "409", new Object[]{ivfTYNl()});
                        this.osx7Pl0E.wait();
                    } catch (InterruptedException unused) {
                    }
                }
                if (!z10) {
                    Rt.AAnYcst aAnYcst2 = this.zPJpxWz;
                    if (aAnYcst2 != null) {
                        throw aAnYcst2;
                    }
                    throw GU39Hcg.eszJ2B0a(6);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void mK94T(JmXmcSi jmXmcSi, Rt.AAnYcst aAnYcst) {
        this.eszJ2B0a.fine(oyaOvpOs, "markComplete", "411", new Object[]{ivfTYNl(), jmXmcSi, aAnYcst});
        synchronized (this.ivfTYNl) {
            try {
                if ((jmXmcSi instanceof St.SFMiYa) && jmXmcSi.rJCQt16() != null) {
                    eTQUrp(jmXmcSi.rJCQt16());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void mTWLV() {
        this.eszJ2B0a.fine(oyaOvpOs, "notifySent", "403", new Object[]{ivfTYNl()});
        synchronized (this.ivfTYNl) {
            this.oZ7qYn = null;
            this.aXYSYCVY = false;
        }
        synchronized (this.osx7Pl0E) {
            this.zDWsfFRp = true;
            this.osx7Pl0E.notifyAll();
        }
    }

    public void n84TFkA9(String str) {
        this.q1ORKN = str;
    }

    public void nyeBEo(long j10) {
        JmXmcSi jmXmcSiWtGiK9b;
        this.eszJ2B0a.fine(oyaOvpOs, "waitForCompletion", "407", new Object[]{ivfTYNl(), Long.valueOf(j10), this});
        try {
            jmXmcSiWtGiK9b = wtGiK9b(j10);
        } catch (Rt.AAnYcst e10) {
            if (e10.getReasonCode() != 32102) {
                throw e10;
            }
            jmXmcSiWtGiK9b = null;
        }
        if (jmXmcSiWtGiK9b != null || this.aXYSYCVY) {
            eszJ2B0a();
            return;
        }
        this.eszJ2B0a.fine(oyaOvpOs, "waitForCompletion", "406", new Object[]{ivfTYNl(), this});
        Rt.AAnYcst aAnYcst = new Rt.AAnYcst(32000);
        this.zPJpxWz = aAnYcst;
        throw aAnYcst;
    }

    public Object oZ7qYn() {
        return this.yxejkub;
    }

    public JmXmcSi osx7Pl0E() {
        return this.oZ7qYn;
    }

    public void oyaOvpOs(Rt.AAnYcst aAnYcst) {
        synchronized (this.ivfTYNl) {
            this.zPJpxWz = aAnYcst;
        }
    }

    public boolean q1ORKN() {
        return this.rtsRj;
    }

    public boolean qLLw0g() {
        return this.eLbhX59K;
    }

    public void rJCQt16(It.RFQ3AA8 rfq3aa8) {
        this.uYRSwDm = rfq3aa8;
    }

    public JmXmcSi rjljd6i() {
        return this.oZ7qYn;
    }

    public void rtsRj(boolean z10) {
        this.rtsRj = z10;
    }

    public void sMxPLer(boolean z10) {
        this.rJCQt16 = z10;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("key=");
        stringBuffer.append(ivfTYNl());
        stringBuffer.append(" ,topics=");
        if (dUI84() != null) {
            for (int i10 = 0; i10 < dUI84().length; i10++) {
                stringBuffer.append(dUI84()[i10]);
                stringBuffer.append(", ");
            }
        }
        stringBuffer.append(" ,usercontext=");
        stringBuffer.append(oZ7qYn());
        stringBuffer.append(" ,isComplete=");
        stringBuffer.append(zPJpxWz());
        stringBuffer.append(" ,isNotified=");
        stringBuffer.append(uTIfLNK0());
        stringBuffer.append(" ,exception=");
        stringBuffer.append(zDWsfFRp());
        stringBuffer.append(" ,actioncallback=");
        stringBuffer.append(aXYSYCVY());
        return stringBuffer.toString();
    }

    public boolean uTIfLNK0() {
        return this.rJCQt16;
    }

    public void uYRSwDm(JmXmcSi jmXmcSi, Rt.AAnYcst aAnYcst) {
        this.eszJ2B0a.fine(oyaOvpOs, "markComplete", "404", new Object[]{ivfTYNl(), jmXmcSi, aAnYcst});
        synchronized (this.ivfTYNl) {
            try {
                if ((jmXmcSi instanceof St.Bv3FS) || (jmXmcSi instanceof St.VVpVRy) || (jmXmcSi instanceof St.SFMiYa) || (jmXmcSi instanceof St.U080F) || (jmXmcSi instanceof St.Gyx10a) || (jmXmcSi instanceof O5Z56VT6)) {
                    if (jmXmcSi.rJCQt16() != null) {
                        eTQUrp(jmXmcSi.rJCQt16());
                    }
                }
                if (jmXmcSi instanceof St.MY3jR) {
                    this.dUI84 = null;
                }
                this.eLbhX59K = true;
                this.oZ7qYn = jmXmcSi;
                this.zPJpxWz = aAnYcst;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    public JmXmcSi wtGiK9b(long j10) throws Throwable {
        synchronized (this.ivfTYNl) {
            try {
                try {
                    Kt.MY3jR mY3jR = this.eszJ2B0a;
                    String str = oyaOvpOs;
                    String strIvfTYNl = ivfTYNl();
                    Long lValueOf = Long.valueOf(j10);
                    Boolean boolValueOf = Boolean.valueOf(this.zDWsfFRp);
                    Boolean boolValueOf2 = Boolean.valueOf(this.aXYSYCVY);
                    Rt.AAnYcst aAnYcst = this.zPJpxWz;
                    mY3jR.fine(str, "waitForResponse", "400", new Object[]{strIvfTYNl, lValueOf, boolValueOf, boolValueOf2, aAnYcst == null ? SDKConstants.FALSE : "true", this.oZ7qYn, this}, aAnYcst);
                    while (!this.aXYSYCVY) {
                        if (this.zPJpxWz == null) {
                            try {
                                this.eszJ2B0a.fine(oyaOvpOs, "waitForResponse", "408", new Object[]{ivfTYNl(), Long.valueOf(j10)});
                                if (j10 <= 0) {
                                    this.ivfTYNl.wait();
                                } else {
                                    this.ivfTYNl.wait(j10);
                                }
                            } catch (InterruptedException e10) {
                                this.zPJpxWz = new Rt.AAnYcst(e10);
                            }
                        }
                        if (!this.aXYSYCVY) {
                            Rt.AAnYcst aAnYcst2 = this.zPJpxWz;
                            if (aAnYcst2 != null) {
                                this.eszJ2B0a.fine(oyaOvpOs, "waitForResponse", "401", null, aAnYcst2);
                                throw this.zPJpxWz;
                            }
                            if (j10 > 0) {
                                break;
                            }
                        }
                    }
                    this.eszJ2B0a.fine(oyaOvpOs, "waitForResponse", "402", new Object[]{ivfTYNl(), this.oZ7qYn});
                    return this.oZ7qYn;
                } catch (Throwable th2) {
                    th = th2;
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                throw th;
            }
        }
    }

    public void yxejkub() {
        this.eszJ2B0a.fine(oyaOvpOs, "notifyComplete", "404", new Object[]{ivfTYNl(), this.oZ7qYn, this.zPJpxWz});
        synchronized (this.ivfTYNl) {
            try {
                if (this.zPJpxWz == null && this.eLbhX59K) {
                    this.aXYSYCVY = true;
                    this.eLbhX59K = false;
                } else {
                    this.eLbhX59K = false;
                }
                this.ivfTYNl.notifyAll();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        synchronized (this.osx7Pl0E) {
            this.zDWsfFRp = true;
            this.osx7Pl0E.notifyAll();
        }
    }

    public Rt.AAnYcst zDWsfFRp() {
        return this.zPJpxWz;
    }

    public boolean zPJpxWz() {
        return this.aXYSYCVY;
    }
}
