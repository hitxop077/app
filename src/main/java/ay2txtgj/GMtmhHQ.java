package ay2txtgj;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import t3jmd7k.UvR31Td;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GMtmhHQ {
    public static final RFQ3AA8 dUI84;
    public static final RFQ3AA8 osx7Pl0E;
    public LNd998w aXYSYCVY;
    public IOException eLbhX59K;
    public final ExecutorService eszJ2B0a;
    public static final RFQ3AA8 zDWsfFRp = dUI84(false, -9223372036854775807L);
    public static final RFQ3AA8 ivfTYNl = dUI84(true, -9223372036854775807L);

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        RFQ3AA8 jAM6dcNA(N1vNRFSd n1vNRFSd, long j10, long j11, IOException iOException, int i10);

        void q1ORKN(N1vNRFSd n1vNRFSd, long j10, long j11);

        void zPJpxWz(N1vNRFSd n1vNRFSd, long j10, long j11, boolean z10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends IOException {
        public GU39Hcg(Throwable th2) {
            String simpleName = th2.getClass().getSimpleName();
            String message = th2.getMessage();
            StringBuilder sb2 = new StringBuilder(simpleName.length() + 13 + String.valueOf(message).length());
            sb2.append("Unexpected ");
            sb2.append(simpleName);
            sb2.append(": ");
            sb2.append(message);
            super(sb2.toString(), th2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class LNd998w extends Handler implements Runnable {
        public volatile boolean dNE3s;
        public int fdmP9GD;
        public final long gmzPK;
        public final int njNibPNp;
        public boolean pz7TsV;
        public final N1vNRFSd vo5p9AUA;
        public Thread vskcqLTQ;
        public IOException xINpNt2d;
        public AAnYcst zYD7SXW6;

        public LNd998w(Looper looper, N1vNRFSd n1vNRFSd, AAnYcst aAnYcst, int i10, long j10) {
            super(looper);
            this.vo5p9AUA = n1vNRFSd;
            this.zYD7SXW6 = aAnYcst;
            this.njNibPNp = i10;
            this.gmzPK = j10;
        }

        public final void aXYSYCVY() {
            this.xINpNt2d = null;
            GMtmhHQ.this.eszJ2B0a.execute((Runnable) t3jmd7k.MY3jR.ivfTYNl(GMtmhHQ.this.aXYSYCVY));
        }

        public final void eLbhX59K() {
            GMtmhHQ.this.aXYSYCVY = null;
        }

        public void eszJ2B0a(boolean z10) {
            this.dNE3s = z10;
            this.xINpNt2d = null;
            if (hasMessages(0)) {
                this.pz7TsV = true;
                removeMessages(0);
                if (!z10) {
                    sendEmptyMessage(1);
                }
            } else {
                synchronized (this) {
                    try {
                        this.pz7TsV = true;
                        this.vo5p9AUA.eLbhX59K();
                        Thread thread = this.vskcqLTQ;
                        if (thread != null) {
                            thread.interrupt();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            if (z10) {
                eLbhX59K();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                ((AAnYcst) t3jmd7k.MY3jR.ivfTYNl(this.zYD7SXW6)).zPJpxWz(this.vo5p9AUA, jElapsedRealtime, jElapsedRealtime - this.gmzPK, true);
                this.zYD7SXW6 = null;
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (this.dNE3s) {
                return;
            }
            int i10 = message.what;
            if (i10 == 0) {
                aXYSYCVY();
                return;
            }
            if (i10 == 3) {
                throw ((Error) message.obj);
            }
            eLbhX59K();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j10 = jElapsedRealtime - this.gmzPK;
            AAnYcst aAnYcst = (AAnYcst) t3jmd7k.MY3jR.ivfTYNl(this.zYD7SXW6);
            if (this.pz7TsV) {
                aAnYcst.zPJpxWz(this.vo5p9AUA, jElapsedRealtime, j10, false);
                return;
            }
            int i11 = message.what;
            if (i11 == 1) {
                try {
                    aAnYcst.q1ORKN(this.vo5p9AUA, jElapsedRealtime, j10);
                    return;
                } catch (RuntimeException e10) {
                    t3jmd7k.O5Z56VT6.zDWsfFRp("LoadTask", "Unexpected exception handling load completed", e10);
                    GMtmhHQ.this.eLbhX59K = new GU39Hcg(e10);
                    return;
                }
            }
            if (i11 != 2) {
                return;
            }
            IOException iOException = (IOException) message.obj;
            this.xINpNt2d = iOException;
            int i12 = this.fdmP9GD + 1;
            this.fdmP9GD = i12;
            RFQ3AA8 rfq3aa8JAM6dcNA = aAnYcst.jAM6dcNA(this.vo5p9AUA, jElapsedRealtime, j10, iOException, i12);
            if (rfq3aa8JAM6dcNA.eszJ2B0a == 3) {
                GMtmhHQ.this.eLbhX59K = this.xINpNt2d;
            } else if (rfq3aa8JAM6dcNA.eszJ2B0a != 2) {
                if (rfq3aa8JAM6dcNA.eszJ2B0a == 1) {
                    this.fdmP9GD = 1;
                }
                osx7Pl0E(rfq3aa8JAM6dcNA.aXYSYCVY != -9223372036854775807L ? rfq3aa8JAM6dcNA.aXYSYCVY : zDWsfFRp());
            }
        }

        public void ivfTYNl(int i10) throws IOException {
            IOException iOException = this.xINpNt2d;
            if (iOException != null && this.fdmP9GD > i10) {
                throw iOException;
            }
        }

        public void osx7Pl0E(long j10) {
            t3jmd7k.MY3jR.osx7Pl0E(GMtmhHQ.this.aXYSYCVY == null);
            GMtmhHQ.this.aXYSYCVY = this;
            if (j10 > 0) {
                sendEmptyMessageDelayed(0, j10);
            } else {
                aXYSYCVY();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z10;
            try {
                synchronized (this) {
                    z10 = this.pz7TsV;
                    this.vskcqLTQ = Thread.currentThread();
                }
                if (!z10) {
                    String simpleName = this.vo5p9AUA.getClass().getSimpleName();
                    UvR31Td.eszJ2B0a(simpleName.length() != 0 ? "load:".concat(simpleName) : new String("load:"));
                    try {
                        this.vo5p9AUA.eszJ2B0a();
                        UvR31Td.eLbhX59K();
                    } catch (Throwable th2) {
                        UvR31Td.eLbhX59K();
                        throw th2;
                    }
                }
                synchronized (this) {
                    this.vskcqLTQ = null;
                    Thread.interrupted();
                }
                if (this.dNE3s) {
                    return;
                }
                sendEmptyMessage(1);
            } catch (IOException e10) {
                if (this.dNE3s) {
                    return;
                }
                obtainMessage(2, e10).sendToTarget();
            } catch (Exception e11) {
                if (this.dNE3s) {
                    return;
                }
                t3jmd7k.O5Z56VT6.zDWsfFRp("LoadTask", "Unexpected exception loading stream", e11);
                obtainMessage(2, new GU39Hcg(e11)).sendToTarget();
            } catch (OutOfMemoryError e12) {
                if (this.dNE3s) {
                    return;
                }
                t3jmd7k.O5Z56VT6.zDWsfFRp("LoadTask", "OutOfMemory error loading stream", e12);
                obtainMessage(2, new GU39Hcg(e12)).sendToTarget();
            } catch (Error e13) {
                if (!this.dNE3s) {
                    t3jmd7k.O5Z56VT6.zDWsfFRp("LoadTask", "Unexpected error loading stream", e13);
                    obtainMessage(3, e13).sendToTarget();
                }
                throw e13;
            }
        }

        public final long zDWsfFRp() {
            return Math.min((this.fdmP9GD - 1) * 1000, 5000);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface N1vNRFSd {
        void eLbhX59K();

        void eszJ2B0a();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public final long aXYSYCVY;
        public final int eszJ2B0a;

        public boolean eLbhX59K() {
            int i10 = this.eszJ2B0a;
            return i10 == 0 || i10 == 1;
        }

        public RFQ3AA8(int i10, long j10) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = j10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements Runnable {
        public final XbU7b njNibPNp;

        public W7Cnq5(XbU7b xbU7b) {
            this.njNibPNp = xbU7b;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.njNibPNp.uTIfLNK0();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface XbU7b {
        void uTIfLNK0();
    }

    static {
        long j10 = -9223372036854775807L;
        osx7Pl0E = new RFQ3AA8(2, j10);
        dUI84 = new RFQ3AA8(3, j10);
    }

    public GMtmhHQ(String str) {
        String strValueOf = String.valueOf(str);
        this.eszJ2B0a = YcaGN.k1RnCK1W(strValueOf.length() != 0 ? "ExoPlayer:Loader:".concat(strValueOf) : new String("ExoPlayer:Loader:"));
    }

    public static RFQ3AA8 dUI84(boolean z10, long j10) {
        return new RFQ3AA8(z10 ? 1 : 0, j10);
    }

    public void ivfTYNl() {
        ((LNd998w) t3jmd7k.MY3jR.oZ7qYn(this.aXYSYCVY)).eszJ2B0a(false);
    }

    public boolean oZ7qYn() {
        return this.eLbhX59K != null;
    }

    public void osx7Pl0E() {
        this.eLbhX59K = null;
    }

    public void q1ORKN() {
        uTIfLNK0(null);
    }

    public void qLLw0g(int i10) throws IOException {
        IOException iOException = this.eLbhX59K;
        if (iOException != null) {
            throw iOException;
        }
        LNd998w lNd998w = this.aXYSYCVY;
        if (lNd998w != null) {
            if (i10 == Integer.MIN_VALUE) {
                i10 = lNd998w.njNibPNp;
            }
            lNd998w.ivfTYNl(i10);
        }
    }

    public boolean rjljd6i() {
        return this.aXYSYCVY != null;
    }

    public void uTIfLNK0(XbU7b xbU7b) {
        LNd998w lNd998w = this.aXYSYCVY;
        if (lNd998w != null) {
            lNd998w.eszJ2B0a(true);
        }
        if (xbU7b != null) {
            this.eszJ2B0a.execute(new W7Cnq5(xbU7b));
        }
        this.eszJ2B0a.shutdown();
    }

    public long uYRSwDm(N1vNRFSd n1vNRFSd, AAnYcst aAnYcst, int i10) {
        Looper looper = (Looper) t3jmd7k.MY3jR.oZ7qYn(Looper.myLooper());
        this.eLbhX59K = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        new LNd998w(looper, n1vNRFSd, aAnYcst, i10, jElapsedRealtime).osx7Pl0E(0L);
        return jElapsedRealtime;
    }

    public void zPJpxWz() throws IOException {
        qLLw0g(Integer.MIN_VALUE);
    }
}
