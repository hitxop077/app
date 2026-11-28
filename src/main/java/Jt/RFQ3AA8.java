package Jt;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.concurrent.internal.IXFl.pdEt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public class RFQ3AA8 implements Runnable {
    public static final String nhkrxQ = "Jt.RFQ3AA8";
    public final Object bBHqyf;
    public String cOkM2;
    public MY3jR ca3iT;
    public ArrayList dNE3s;
    public HashMap fdmP9GD;
    public It.N1vNRFSd gmzPK;
    public ArrayList i2VlO;
    public boolean kEFka3;
    public final Object lw3QOa;
    public Jt.MY3jR pz7TsV;
    public AAnYcst qLTwSRg;
    public Future sRtu3PUY;
    public It.N1vNRFSd vo5p9AUA;
    public HashMap xINpNt2d;
    public Thread xnFvJEz;
    public final Object ytgMq;
    public HashMap zYD7SXW6;
    public MY3jR zigsCJW;
    public Kt.MY3jR njNibPNp = Kt.AAnYcst.eszJ2B0a("org.eclipse.paho.mqttv5.client.internal.nls.logcat", nhkrxQ);
    public AtomicInteger vskcqLTQ = new AtomicInteger(0);

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public enum MY3jR {
        STOPPED,
        RUNNING,
        QUIESCING;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static MY3jR[] valuesCustom() {
            MY3jR[] mY3jRArrValuesCustom = values();
            int length = mY3jRArrValuesCustom.length;
            MY3jR[] mY3jRArr = new MY3jR[length];
            System.arraycopy(mY3jRArrValuesCustom, 0, mY3jRArr, 0, length);
            return mY3jRArr;
        }
    }

    public RFQ3AA8(Jt.MY3jR mY3jR) {
        MY3jR mY3jR2 = MY3jR.STOPPED;
        this.zigsCJW = mY3jR2;
        this.ca3iT = mY3jR2;
        this.bBHqyf = new Object();
        this.ytgMq = new Object();
        this.lw3QOa = new Object();
        this.kEFka3 = false;
        this.pz7TsV = mY3jR;
        this.dNE3s = new ArrayList(10);
        this.i2VlO = new ArrayList(10);
        this.zYD7SXW6 = new HashMap();
        this.xINpNt2d = new HashMap();
        this.fdmP9GD = new HashMap();
        this.njNibPNp.setResourceName(mY3jR.rtsRj().getClientId());
    }

    public void aXYSYCVY(It.Bv3FS bv3FS) {
        if (q1ORKN()) {
            synchronized (this.ytgMq) {
                this.i2VlO.add(bv3FS);
                this.njNibPNp.fine(nhkrxQ, "asyncOperationComplete", "715", new Object[]{bv3FS.aXYSYCVY.ivfTYNl()});
                this.ytgMq.notifyAll();
            }
            return;
        }
        try {
            oZ7qYn(bv3FS);
        } catch (Rt.AAnYcst e10) {
            this.njNibPNp.fine(nhkrxQ, "asyncOperationComplete", "719", null, e10);
            this.pz7TsV.sgXstV(null, new Rt.AAnYcst(e10), null);
        }
    }

    public void bsO5Vo() {
        synchronized (this.bBHqyf) {
            try {
                Future future = this.sRtu3PUY;
                if (future != null) {
                    future.cancel(true);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (q1ORKN()) {
            Kt.MY3jR mY3jR = this.njNibPNp;
            String str = nhkrxQ;
            mY3jR.fine(str, "stop", p497q7.SFMiYa.NETWORK_ERROR_CODE);
            synchronized (this.bBHqyf) {
                this.ca3iT = MY3jR.STOPPED;
            }
            if (!Thread.currentThread().equals(this.xnFvJEz)) {
                synchronized (this.ytgMq) {
                    this.njNibPNp.fine(str, "stop", "701");
                    this.ytgMq.notifyAll();
                }
                while (q1ORKN()) {
                    try {
                        Thread.sleep(100L);
                    } catch (Exception unused) {
                    }
                    this.qLTwSRg.c1pvtY();
                }
            }
            this.xnFvJEz = null;
            this.njNibPNp.fine(nhkrxQ, "stop", "703");
        }
    }

    public Thread dUI84() {
        return this.xnFvJEz;
    }

    public void eLbhX59K(St.AAnYcst aAnYcst) {
        It.N1vNRFSd n1vNRFSd = this.vo5p9AUA;
        if (n1vNRFSd != null) {
            try {
                n1vNRFSd.osx7Pl0E(aAnYcst.eImdmIyv(), aAnYcst.mTWLV());
            } catch (Throwable th2) {
                this.njNibPNp.fine(nhkrxQ, "authMessageReceived", "727", new Object[]{th2});
            }
        }
    }

    public boolean eszJ2B0a() {
        boolean z10;
        synchronized (this.ytgMq) {
            try {
                z10 = this.i2VlO.isEmpty() && this.dNE3s.isEmpty();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    public boolean ivfTYNl(String str, int i10, Rt.RFQ3AA8 rfq3aa8) {
        if (rfq3aa8.eLbhX59K().zPJpxWz().isEmpty()) {
            for (Map.Entry entry : this.xINpNt2d.entrySet()) {
                if (Ut.MY3jR.eszJ2B0a((String) entry.getKey(), str)) {
                    rfq3aa8.dUI84(i10);
                    android.support.v4.media.MY3jR.eszJ2B0a(this.zYD7SXW6.get(entry.getValue()));
                    throw null;
                }
            }
        } else {
            for (Integer num : rfq3aa8.eLbhX59K().zPJpxWz()) {
                if (this.fdmP9GD.containsKey(num)) {
                    Integer num2 = (Integer) this.fdmP9GD.get(num);
                    rfq3aa8.dUI84(i10);
                    android.support.v4.media.MY3jR.eszJ2B0a(this.zYD7SXW6.get(num2));
                    throw null;
                }
            }
        }
        if (this.vo5p9AUA == null) {
            return false;
        }
        rfq3aa8.dUI84(i10);
        try {
            this.vo5p9AUA.rjljd6i(str, rfq3aa8);
            return true;
        } catch (Exception e10) {
            this.njNibPNp.fine(nhkrxQ, "deliverMessage", "725", new Object[]{e10});
            return true;
        }
    }

    public void jAM6dcNA(It.N1vNRFSd n1vNRFSd) {
        this.vo5p9AUA = n1vNRFSd;
    }

    public void mTWLV(String str) {
        Integer num = (Integer) this.xINpNt2d.get(str);
        this.zYD7SXW6.remove(num);
        this.xINpNt2d.remove(str);
        for (Map.Entry entry : this.fdmP9GD.entrySet()) {
            if (((Integer) entry.getValue()).equals(num)) {
                this.fdmP9GD.remove(entry.getKey());
            }
        }
    }

    public void n84TFkA9(String str, ExecutorService executorService) {
        this.cOkM2 = str;
        synchronized (this.bBHqyf) {
            try {
                if (this.zigsCJW == MY3jR.STOPPED) {
                    synchronized (this.ytgMq) {
                        this.dNE3s.clear();
                        this.i2VlO.clear();
                    }
                    this.ca3iT = MY3jR.RUNNING;
                    if (executorService == null) {
                        new Thread(this).start();
                    } else {
                        this.sRtu3PUY = executorService.submit(this);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        while (!q1ORKN()) {
            try {
                Thread.sleep(100L);
            } catch (Exception unused) {
            }
        }
    }

    public final void oZ7qYn(It.Bv3FS bv3FS) {
        synchronized (bv3FS) {
            try {
                this.njNibPNp.fine(nhkrxQ, "handleActionComplete", "705", new Object[]{bv3FS.aXYSYCVY.ivfTYNl()});
                if (bv3FS.dUI84()) {
                    this.qLTwSRg.sMxPLer(bv3FS);
                }
                bv3FS.aXYSYCVY.yxejkub();
                if (!bv3FS.aXYSYCVY.uTIfLNK0()) {
                    if (this.vo5p9AUA != null && bv3FS.aXYSYCVY.q1ORKN() && bv3FS.dUI84()) {
                        try {
                            this.vo5p9AUA.aXYSYCVY(bv3FS);
                        } catch (Throwable th2) {
                            this.njNibPNp.fine(nhkrxQ, "handleActionComplete", "726", new Object[]{th2});
                        }
                    }
                    osx7Pl0E(bv3FS);
                }
                if (bv3FS.dUI84() && (bv3FS.aXYSYCVY.q1ORKN() || bv3FS.zDWsfFRp() != null)) {
                    bv3FS.aXYSYCVY.sMxPLer(true);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public void osx7Pl0E(It.Bv3FS bv3FS) {
        It.RFQ3AA8 rfq3aa8ZDWsfFRp;
        if (bv3FS == null || (rfq3aa8ZDWsfFRp = bv3FS.zDWsfFRp()) == null) {
            return;
        }
        if (bv3FS.ivfTYNl() == null) {
            this.njNibPNp.fine(nhkrxQ, "fireActionEvent", "716", new Object[]{bv3FS.aXYSYCVY.ivfTYNl()});
            rfq3aa8ZDWsfFRp.aXYSYCVY(bv3FS);
        } else {
            this.njNibPNp.fine(nhkrxQ, "fireActionEvent", "716", new Object[]{bv3FS.aXYSYCVY.ivfTYNl()});
            rfq3aa8ZDWsfFRp.eszJ2B0a(bv3FS, bv3FS.ivfTYNl());
        }
    }

    public void oyaOvpOs(It.N1vNRFSd n1vNRFSd) {
        this.gmzPK = n1vNRFSd;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0016  */
    public boolean q1ORKN() {
        boolean z10;
        synchronized (this.bBHqyf) {
            try {
                MY3jR mY3jR = this.zigsCJW;
                MY3jR mY3jR2 = MY3jR.RUNNING;
                if (mY3jR != mY3jR2 && mY3jR != MY3jR.QUIESCING) {
                    z10 = false;
                } else if (this.ca3iT == mY3jR2) {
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

    public boolean qLLw0g() {
        boolean z10;
        synchronized (this.bBHqyf) {
            z10 = this.zigsCJW == MY3jR.QUIESCING;
        }
        return z10;
    }

    public void rJCQt16() {
        this.zYD7SXW6.clear();
        this.fdmP9GD.clear();
        this.xINpNt2d.clear();
    }

    public final void rjljd6i(St.VI3TfJlk vI3TfJlk) throws Rt.AAnYcst {
        String strMK94T = vI3TfJlk.mK94T();
        this.njNibPNp.fine(nhkrxQ, "handleMessage", "713", new Object[]{Integer.valueOf(vI3TfJlk.uTIfLNK0()), strMK94T});
        ivfTYNl(strMK94T, vI3TfJlk.uTIfLNK0(), vI3TfJlk.eImdmIyv());
        if (this.kEFka3 || vI3TfJlk.eImdmIyv().zDWsfFRp() != 1) {
            return;
        }
        this.pz7TsV.eImdmIyv(new St.Bv3FS(0, vI3TfJlk.uTIfLNK0(), new St.Lx1jI()), new It.Bv3FS(this.pz7TsV.rtsRj().getClientId()));
    }

    public void rtsRj(AAnYcst aAnYcst) {
        this.qLTwSRg = aAnYcst;
    }

    @Override // java.lang.Runnable
    public void run() {
        It.Bv3FS bv3FS;
        St.VI3TfJlk vI3TfJlk;
        Thread threadCurrentThread = Thread.currentThread();
        this.xnFvJEz = threadCurrentThread;
        threadCurrentThread.setName(this.cOkM2);
        synchronized (this.bBHqyf) {
            this.zigsCJW = MY3jR.RUNNING;
        }
        while (q1ORKN()) {
            try {
                try {
                    synchronized (this.ytgMq) {
                        try {
                            if (q1ORKN() && this.dNE3s.isEmpty() && this.i2VlO.isEmpty()) {
                                this.njNibPNp.fine(nhkrxQ, "run", "704");
                                this.ytgMq.wait();
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        Kt.MY3jR mY3jR = this.njNibPNp;
                        String str = nhkrxQ;
                        mY3jR.fine(str, "run", "714", null, th3);
                        this.pz7TsV.sgXstV(null, new Rt.AAnYcst(th3), null);
                        synchronized (this.lw3QOa) {
                            this.njNibPNp.fine(str, "run", "706");
                            this.lw3QOa.notifyAll();
                        }
                    } catch (Throwable th4) {
                        synchronized (this.lw3QOa) {
                            this.njNibPNp.fine(nhkrxQ, "run", "706");
                            this.lw3QOa.notifyAll();
                            throw th4;
                        }
                    }
                }
            } catch (InterruptedException unused) {
            }
            if (q1ORKN()) {
                synchronized (this.ytgMq) {
                    try {
                        if (this.i2VlO.isEmpty()) {
                            bv3FS = null;
                        } else {
                            bv3FS = (It.Bv3FS) this.i2VlO.get(0);
                            this.i2VlO.remove(0);
                        }
                    } catch (Throwable th5) {
                        throw th5;
                    }
                }
                if (bv3FS != null) {
                    oZ7qYn(bv3FS);
                }
                synchronized (this.ytgMq) {
                    try {
                        if (this.dNE3s.isEmpty()) {
                            vI3TfJlk = null;
                        } else {
                            vI3TfJlk = (St.VI3TfJlk) this.dNE3s.get(0);
                            this.dNE3s.remove(0);
                        }
                    } catch (Throwable th6) {
                        throw th6;
                    }
                }
                if (vI3TfJlk != null) {
                    rjljd6i(vI3TfJlk);
                }
            }
            if (qLLw0g()) {
                this.qLTwSRg.osx7Pl0E();
            }
            synchronized (this.lw3QOa) {
                this.njNibPNp.fine(nhkrxQ, "run", "706");
                this.lw3QOa.notifyAll();
            }
        }
        synchronized (this.bBHqyf) {
            this.zigsCJW = MY3jR.STOPPED;
        }
        this.xnFvJEz = null;
    }

    public void uTIfLNK0(St.VI3TfJlk vI3TfJlk) {
        if (this.vo5p9AUA != null || this.zYD7SXW6.size() > 0) {
            synchronized (this.lw3QOa) {
                while (q1ORKN() && !qLLw0g() && this.dNE3s.size() >= 10) {
                    try {
                        this.njNibPNp.fine(nhkrxQ, "messageArrived", "709");
                        this.lw3QOa.wait(200L);
                    } catch (InterruptedException unused) {
                    }
                }
            }
            if (qLLw0g()) {
                return;
            }
            synchronized (this.ytgMq) {
                this.dNE3s.add(vI3TfJlk);
                this.njNibPNp.fine(nhkrxQ, "messageArrived", "710");
                this.ytgMq.notifyAll();
            }
        }
    }

    public void uYRSwDm(Rt.AAnYcst aAnYcst) {
        this.njNibPNp.warning(nhkrxQ, "mqttErrorOccurred", "721", new Object[]{aAnYcst.getMessage()});
        It.N1vNRFSd n1vNRFSd = this.vo5p9AUA;
        if (n1vNRFSd != null) {
            try {
                n1vNRFSd.oZ7qYn(aAnYcst);
            } catch (Exception e10) {
                this.njNibPNp.fine(nhkrxQ, "mqttErrorOccurred", "724", new Object[]{e10});
            }
        }
    }

    public void zDWsfFRp(Rt.AAnYcst aAnYcst, St.XbU7b xbU7b) {
        try {
            It.N1vNRFSd n1vNRFSd = this.vo5p9AUA;
            if (n1vNRFSd != null && xbU7b != null) {
                this.njNibPNp.fine(nhkrxQ, "connectionLost", "722", new Object[]{xbU7b.toString()});
                this.vo5p9AUA.ivfTYNl(new It.JQAVH(xbU7b.eImdmIyv(), xbU7b.mTWLV().osx7Pl0E(), (ArrayList) xbU7b.mTWLV().uTIfLNK0(), xbU7b.mTWLV().rjljd6i()));
            } else if (n1vNRFSd != null && aAnYcst != null) {
                this.njNibPNp.fine(nhkrxQ, "connectionLost", "708", new Object[]{aAnYcst});
                this.vo5p9AUA.ivfTYNl(new It.JQAVH(aAnYcst));
            }
            if (this.gmzPK == null || aAnYcst == null) {
                return;
            }
            this.gmzPK.ivfTYNl(new It.JQAVH(aAnYcst));
        } catch (Throwable th2) {
            this.njNibPNp.fine(nhkrxQ, "connectionLost", "720", new Object[]{th2});
        }
    }

    public boolean zPJpxWz() {
        return qLLw0g() && eszJ2B0a();
    }

    public void yxejkub() {
        synchronized (this.bBHqyf) {
            try {
                if (this.zigsCJW == MY3jR.RUNNING) {
                    this.zigsCJW = MY3jR.QUIESCING;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        synchronized (this.lw3QOa) {
            this.njNibPNp.fine(nhkrxQ, "quiesce", pdEt.oxpgiJNKso);
            this.lw3QOa.notifyAll();
        }
    }
}
