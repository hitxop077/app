package bcbyb2;

import android.os.Process;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class IxACKa extends Thread {
    public boolean gmzPK = false;
    public final Object njNibPNp;
    public final BlockingQueue vo5p9AUA;
    public final /* synthetic */ DbVfpSJ zYD7SXW6;

    public IxACKa(DbVfpSJ dbVfpSJ, String str, BlockingQueue blockingQueue) {
        this.zYD7SXW6 = dbVfpSJ;
        f5zilcb.VVpVRy.uTIfLNK0(str);
        f5zilcb.VVpVRy.uTIfLNK0(blockingQueue);
        this.njNibPNp = new Object();
        this.vo5p9AUA = blockingQueue;
        setName(str);
    }

    public final void aXYSYCVY(InterruptedException interruptedException) {
        this.zYD7SXW6.dUI84().d3penA().aXYSYCVY(getName() + " was interrupted", interruptedException);
    }

    public final void eLbhX59K() {
        synchronized (this.zYD7SXW6.rjljd6i) {
            try {
                if (!this.gmzPK) {
                    this.zYD7SXW6.zPJpxWz.release();
                    this.zYD7SXW6.rjljd6i.notifyAll();
                    if (this == this.zYD7SXW6.eLbhX59K) {
                        this.zYD7SXW6.eLbhX59K = null;
                    } else if (this == this.zYD7SXW6.zDWsfFRp) {
                        this.zYD7SXW6.zDWsfFRp = null;
                    } else {
                        this.zYD7SXW6.dUI84().gA0EO().eszJ2B0a("Current scheduler thread is neither worker nor network");
                    }
                    this.gmzPK = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void eszJ2B0a() {
        synchronized (this.njNibPNp) {
            this.njNibPNp.notifyAll();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z10 = false;
        while (!z10) {
            try {
                this.zYD7SXW6.zPJpxWz.acquire();
                z10 = true;
            } catch (InterruptedException e10) {
                aXYSYCVY(e10);
            }
        }
        try {
            int threadPriority = Process.getThreadPriority(Process.myTid());
            while (true) {
                B56B0 b56b0 = (B56B0) this.vo5p9AUA.poll();
                if (b56b0 != null) {
                    Process.setThreadPriority(b56b0.vo5p9AUA ? threadPriority : 10);
                    b56b0.run();
                } else {
                    synchronized (this.njNibPNp) {
                        if (this.vo5p9AUA.peek() == null && !this.zYD7SXW6.qLLw0g) {
                            try {
                                this.njNibPNp.wait(30000L);
                            } catch (InterruptedException e11) {
                                aXYSYCVY(e11);
                            }
                        }
                    }
                    synchronized (this.zYD7SXW6.rjljd6i) {
                        if (this.vo5p9AUA.peek() == null) {
                            eLbhX59K();
                            eLbhX59K();
                            return;
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            eLbhX59K();
            throw th2;
        }
    }
}
