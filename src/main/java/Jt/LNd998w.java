package Jt;

import St.JmXmcSi;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class LNd998w implements Runnable {
    public static final String ca3iT = "Jt.LNd998w";
    public Qt.MY3jR dNE3s;
    public Future fdmP9GD;
    public MY3jR gmzPK;
    public XbU7b i2VlO;
    public Kt.MY3jR njNibPNp = Kt.AAnYcst.eszJ2B0a("org.eclipse.paho.mqttv5.client.internal.nls.logcat", ca3iT);
    public Jt.MY3jR pz7TsV;
    public MY3jR vo5p9AUA;
    public AAnYcst vskcqLTQ;
    public String xINpNt2d;
    public final Object zYD7SXW6;
    public Thread zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        STOPPED,
        RUNNING,
        STARTING,
        RECEIVING;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static MY3jR[] valuesCustom() {
            MY3jR[] mY3jRArrValuesCustom = values();
            int length = mY3jRArrValuesCustom.length;
            MY3jR[] mY3jRArr = new MY3jR[length];
            System.arraycopy(mY3jRArrValuesCustom, 0, mY3jRArr, 0, length);
            return mY3jRArr;
        }
    }

    public LNd998w(Jt.MY3jR mY3jR, AAnYcst aAnYcst, XbU7b xbU7b, InputStream inputStream) {
        MY3jR mY3jR2 = MY3jR.STOPPED;
        this.vo5p9AUA = mY3jR2;
        this.gmzPK = mY3jR2;
        this.zYD7SXW6 = new Object();
        this.vskcqLTQ = null;
        this.pz7TsV = null;
        this.i2VlO = null;
        this.zigsCJW = null;
        this.dNE3s = new Qt.MY3jR(aAnYcst, inputStream, mY3jR.rtsRj().getClientId());
        this.pz7TsV = mY3jR;
        this.vskcqLTQ = aAnYcst;
        this.i2VlO = xbU7b;
        this.njNibPNp.setResourceName(mY3jR.rtsRj().getClientId());
    }

    public void aXYSYCVY(String str, ExecutorService executorService) {
        this.xINpNt2d = str;
        this.njNibPNp.fine(ca3iT, "start", "855");
        synchronized (this.zYD7SXW6) {
            try {
                MY3jR mY3jR = this.vo5p9AUA;
                MY3jR mY3jR2 = MY3jR.STOPPED;
                if (mY3jR == mY3jR2 && this.gmzPK == mY3jR2) {
                    this.gmzPK = MY3jR.RUNNING;
                    if (executorService == null) {
                        new Thread(this).start();
                    } else {
                        this.fdmP9GD = executorService.submit(this);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        while (!eszJ2B0a()) {
            try {
                Thread.sleep(100L);
            } catch (Exception unused) {
            }
        }
    }

    public void eLbhX59K() {
        synchronized (this.zYD7SXW6) {
            try {
                Future future = this.fdmP9GD;
                if (future != null) {
                    future.cancel(true);
                }
                this.njNibPNp.fine(ca3iT, "stop", "850");
                if (eszJ2B0a()) {
                    this.gmzPK = MY3jR.STOPPED;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        while (eszJ2B0a()) {
            try {
                Thread.sleep(100L);
            } catch (Exception unused) {
            }
        }
        this.njNibPNp.fine(ca3iT, "stop", "851");
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0016  */
    public boolean eszJ2B0a() {
        boolean z10;
        synchronized (this.zYD7SXW6) {
            try {
                MY3jR mY3jR = this.vo5p9AUA;
                MY3jR mY3jR2 = MY3jR.RUNNING;
                if (mY3jR != mY3jR2 && mY3jR != MY3jR.RECEIVING) {
                    z10 = false;
                } else if (this.gmzPK == mY3jR2) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    @Override // java.lang.Runnable
    public void run() {
        MY3jR mY3jR;
        Thread threadCurrentThread = Thread.currentThread();
        this.zigsCJW = threadCurrentThread;
        threadCurrentThread.setName(this.xINpNt2d);
        synchronized (this.zYD7SXW6) {
            this.vo5p9AUA = MY3jR.RUNNING;
        }
        try {
            synchronized (this.zYD7SXW6) {
                mY3jR = this.gmzPK;
            }
            It.Bv3FS bv3FSIvfTYNl = null;
            while (true) {
                MY3jR mY3jR2 = MY3jR.RUNNING;
                if (mY3jR != mY3jR2 || this.dNE3s == null) {
                    break;
                }
                try {
                    try {
                        Kt.MY3jR mY3jR3 = this.njNibPNp;
                        String str = ca3iT;
                        mY3jR3.fine(str, "run", "852");
                        if (this.dNE3s.available() > 0) {
                            synchronized (this.zYD7SXW6) {
                                this.vo5p9AUA = MY3jR.RECEIVING;
                            }
                        }
                        JmXmcSi jmXmcSiIvfTYNl = this.dNE3s.ivfTYNl();
                        synchronized (this.zYD7SXW6) {
                            this.vo5p9AUA = mY3jR2;
                        }
                        if (jmXmcSiIvfTYNl instanceof St.MY3jR) {
                            bv3FSIvfTYNl = this.i2VlO.ivfTYNl(jmXmcSiIvfTYNl);
                            if (bv3FSIvfTYNl != null) {
                                synchronized (bv3FSIvfTYNl) {
                                    this.vskcqLTQ.eImdmIyv((St.MY3jR) jmXmcSiIvfTYNl);
                                }
                            } else {
                                this.njNibPNp.fine(str, "run", "857");
                                this.vskcqLTQ.n84TFkA9((St.MY3jR) jmXmcSiIvfTYNl);
                            }
                        } else if (jmXmcSiIvfTYNl != null && (jmXmcSiIvfTYNl instanceof St.XbU7b)) {
                            this.pz7TsV.sgXstV(null, new Rt.AAnYcst(32204, (St.XbU7b) jmXmcSiIvfTYNl), (St.XbU7b) jmXmcSiIvfTYNl);
                        } else if (jmXmcSiIvfTYNl != null) {
                            this.vskcqLTQ.mK94T(jmXmcSiIvfTYNl);
                        } else if (!this.pz7TsV.eTQUrp() && !this.pz7TsV.nyeBEo()) {
                            throw new IOException("Connection is lost.");
                        }
                        synchronized (this.zYD7SXW6) {
                            this.vo5p9AUA = mY3jR2;
                        }
                    } catch (Rt.AAnYcst e10) {
                        this.njNibPNp.fine(ca3iT, "run", "856", null, e10);
                        synchronized (this.zYD7SXW6) {
                            this.gmzPK = MY3jR.STOPPED;
                            this.pz7TsV.sgXstV(bv3FSIvfTYNl, e10, null);
                            synchronized (this.zYD7SXW6) {
                                this.vo5p9AUA = MY3jR.RUNNING;
                            }
                        }
                    } catch (IOException e11) {
                        this.njNibPNp.fine(ca3iT, "run", "853");
                        MY3jR mY3jR4 = this.gmzPK;
                        MY3jR mY3jR5 = MY3jR.STOPPED;
                        if (mY3jR4 != mY3jR5) {
                            synchronized (this.zYD7SXW6) {
                                this.gmzPK = mY3jR5;
                                if (!this.pz7TsV.jdF33N()) {
                                    this.pz7TsV.sgXstV(bv3FSIvfTYNl, new Rt.AAnYcst(32109, e11), null);
                                }
                            }
                        }
                        synchronized (this.zYD7SXW6) {
                            this.vo5p9AUA = MY3jR.RUNNING;
                        }
                    }
                    synchronized (this.zYD7SXW6) {
                        mY3jR = this.gmzPK;
                    }
                } catch (Throwable th2) {
                    synchronized (this.zYD7SXW6) {
                        this.vo5p9AUA = MY3jR.RUNNING;
                        throw th2;
                    }
                }
            }
            synchronized (this.zYD7SXW6) {
                this.vo5p9AUA = MY3jR.STOPPED;
            }
            this.zigsCJW = null;
            this.njNibPNp.fine(ca3iT, "run", "854");
        } catch (Throwable th3) {
            synchronized (this.zYD7SXW6) {
                this.vo5p9AUA = MY3jR.STOPPED;
                throw th3;
            }
        }
    }
}
