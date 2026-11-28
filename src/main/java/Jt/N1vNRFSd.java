package Jt;

import St.JmXmcSi;
import java.io.IOException;
import java.io.OutputStream;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class N1vNRFSd implements Runnable {
    public static final String ca3iT = "Jt.N1vNRFSd";
    public Qt.AAnYcst dNE3s;
    public String fdmP9GD;
    public MY3jR gmzPK;
    public Jt.MY3jR i2VlO;
    public Kt.MY3jR njNibPNp = Kt.AAnYcst.eszJ2B0a("org.eclipse.paho.mqttv5.client.internal.nls.logcat", ca3iT);
    public AAnYcst pz7TsV;
    public MY3jR vo5p9AUA;
    public Future vskcqLTQ;
    public Thread xINpNt2d;
    public final Object zYD7SXW6;
    public XbU7b zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        STOPPED,
        RUNNING,
        STARTING;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static MY3jR[] valuesCustom() {
            MY3jR[] mY3jRArrValuesCustom = values();
            int length = mY3jRArrValuesCustom.length;
            MY3jR[] mY3jRArr = new MY3jR[length];
            System.arraycopy(mY3jRArrValuesCustom, 0, mY3jRArr, 0, length);
            return mY3jRArr;
        }
    }

    public N1vNRFSd(Jt.MY3jR mY3jR, AAnYcst aAnYcst, XbU7b xbU7b, OutputStream outputStream) {
        MY3jR mY3jR2 = MY3jR.STOPPED;
        this.vo5p9AUA = mY3jR2;
        this.gmzPK = mY3jR2;
        this.zYD7SXW6 = new Object();
        this.xINpNt2d = null;
        this.pz7TsV = null;
        this.i2VlO = null;
        this.zigsCJW = null;
        this.dNE3s = new Qt.AAnYcst(aAnYcst, outputStream, mY3jR.rtsRj().getClientId());
        this.i2VlO = mY3jR;
        this.pz7TsV = aAnYcst;
        this.zigsCJW = xbU7b;
        this.njNibPNp.setResourceName(mY3jR.rtsRj().getClientId());
    }

    public boolean aXYSYCVY() {
        boolean z10;
        synchronized (this.zYD7SXW6) {
            try {
                MY3jR mY3jR = this.vo5p9AUA;
                MY3jR mY3jR2 = MY3jR.RUNNING;
                z10 = mY3jR == mY3jR2 && this.gmzPK == mY3jR2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    public void eLbhX59K(String str, ExecutorService executorService) {
        this.fdmP9GD = str;
        synchronized (this.zYD7SXW6) {
            try {
                MY3jR mY3jR = this.vo5p9AUA;
                MY3jR mY3jR2 = MY3jR.STOPPED;
                if (mY3jR == mY3jR2 && this.gmzPK == mY3jR2) {
                    this.gmzPK = MY3jR.RUNNING;
                    if (executorService == null) {
                        new Thread(this).start();
                    } else {
                        this.vskcqLTQ = executorService.submit(this);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        while (!aXYSYCVY()) {
            try {
                Thread.sleep(100L);
            } catch (Exception unused) {
            }
        }
    }

    public final void eszJ2B0a(JmXmcSi jmXmcSi, Exception exc) {
        this.njNibPNp.severe(ca3iT, "handleRunException", "804", null, exc);
        Rt.AAnYcst aAnYcst = !(exc instanceof Rt.AAnYcst) ? new Rt.AAnYcst(32109, exc) : (Rt.AAnYcst) exc;
        synchronized (this.zYD7SXW6) {
            this.gmzPK = MY3jR.STOPPED;
        }
        this.i2VlO.sgXstV(null, aAnYcst, null);
    }

    @Override // java.lang.Runnable
    public void run() {
        MY3jR mY3jR;
        MY3jR mY3jR2;
        Thread threadCurrentThread = Thread.currentThread();
        this.xINpNt2d = threadCurrentThread;
        threadCurrentThread.setName(this.fdmP9GD);
        synchronized (this.zYD7SXW6) {
            this.vo5p9AUA = MY3jR.RUNNING;
        }
        try {
            synchronized (this.zYD7SXW6) {
                mY3jR = this.gmzPK;
            }
            JmXmcSi jmXmcSiUTIfLNK0 = null;
            while (mY3jR == MY3jR.RUNNING && this.dNE3s != null) {
                try {
                    jmXmcSiUTIfLNK0 = this.pz7TsV.uTIfLNK0();
                    if (jmXmcSiUTIfLNK0 != null) {
                        this.njNibPNp.fine(ca3iT, "run", "802", new Object[]{jmXmcSiUTIfLNK0.q1ORKN(), jmXmcSiUTIfLNK0});
                        if (jmXmcSiUTIfLNK0 instanceof St.MY3jR) {
                            this.dNE3s.eszJ2B0a(jmXmcSiUTIfLNK0);
                            this.dNE3s.flush();
                        } else {
                            It.Bv3FS bv3FSIvfTYNl = this.zigsCJW.ivfTYNl(jmXmcSiUTIfLNK0);
                            if (bv3FSIvfTYNl != null) {
                                synchronized (bv3FSIvfTYNl) {
                                    this.dNE3s.eszJ2B0a(jmXmcSiUTIfLNK0);
                                    try {
                                        this.dNE3s.flush();
                                    } catch (IOException e10) {
                                        if (!(jmXmcSiUTIfLNK0 instanceof St.XbU7b)) {
                                            throw e10;
                                        }
                                    }
                                    this.pz7TsV.nyeBEo(jmXmcSiUTIfLNK0);
                                }
                            }
                        }
                    } else {
                        this.njNibPNp.fine(ca3iT, "run", "803");
                        synchronized (this.zYD7SXW6) {
                            this.gmzPK = MY3jR.STOPPED;
                        }
                    }
                } catch (Rt.AAnYcst e11) {
                    eszJ2B0a(jmXmcSiUTIfLNK0, e11);
                } catch (Exception e12) {
                    eszJ2B0a(jmXmcSiUTIfLNK0, e12);
                }
                synchronized (this.zYD7SXW6) {
                    mY3jR2 = this.gmzPK;
                }
                mY3jR = mY3jR2;
            }
            synchronized (this.zYD7SXW6) {
                this.vo5p9AUA = MY3jR.STOPPED;
                this.xINpNt2d = null;
            }
            this.njNibPNp.fine(ca3iT, "run", "805");
        } catch (Throwable th2) {
            synchronized (this.zYD7SXW6) {
                this.vo5p9AUA = MY3jR.STOPPED;
                this.xINpNt2d = null;
                throw th2;
            }
        }
    }

    public void zDWsfFRp() {
        if (aXYSYCVY()) {
            synchronized (this.zYD7SXW6) {
                try {
                    Future future = this.vskcqLTQ;
                    if (future != null) {
                        future.cancel(true);
                    }
                    this.njNibPNp.fine(ca3iT, "stop", "800");
                    if (aXYSYCVY()) {
                        this.gmzPK = MY3jR.STOPPED;
                        this.pz7TsV.c1pvtY();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            while (aXYSYCVY()) {
                try {
                    Thread.sleep(100L);
                } catch (Exception unused) {
                }
                this.pz7TsV.c1pvtY();
            }
            this.njNibPNp.fine(ca3iT, "stop", "801");
        }
    }
}
