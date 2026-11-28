package d14g6x;

import android.os.Process;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR {
    public final Executor aXYSYCVY;
    public final Map eLbhX59K;
    public final boolean eszJ2B0a;
    public VI3TfJlk.MY3jR ivfTYNl;
    public volatile boolean osx7Pl0E;
    public final ReferenceQueue zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements Runnable {
        public AAnYcst() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MY3jR.this.aXYSYCVY();
        }
    }

    /* JADX INFO: renamed from: d14g6x.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class ThreadFactoryC1311MY3jR implements ThreadFactory {

        /* JADX INFO: renamed from: d14g6x.MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class RunnableC1312MY3jR implements Runnable {
            public final /* synthetic */ Runnable njNibPNp;

            public RunnableC1312MY3jR(Runnable runnable) {
                this.njNibPNp = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                Process.setThreadPriority(10);
                this.njNibPNp.run();
            }
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(new RunnableC1312MY3jR(runnable), "glide-active-resources");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends WeakReference {
        public final boolean aXYSYCVY;
        public Jg4Z0Io9 eLbhX59K;
        public final wtq3v5k.XbU7b eszJ2B0a;

        public RFQ3AA8(wtq3v5k.XbU7b xbU7b, VI3TfJlk vI3TfJlk, ReferenceQueue referenceQueue, boolean z10) {
            super(vI3TfJlk, referenceQueue);
            this.eszJ2B0a = (wtq3v5k.XbU7b) wjvz9nzo.Lx1jI.zDWsfFRp(xbU7b);
            this.eLbhX59K = (vI3TfJlk.osx7Pl0E() && z10) ? (Jg4Z0Io9) wjvz9nzo.Lx1jI.zDWsfFRp(vI3TfJlk.ivfTYNl()) : null;
            this.aXYSYCVY = vI3TfJlk.osx7Pl0E();
        }

        public void eszJ2B0a() {
            this.eLbhX59K = null;
            clear();
        }
    }

    public MY3jR(boolean z10) {
        this(z10, Executors.newSingleThreadExecutor(new ThreadFactoryC1311MY3jR()));
    }

    public void aXYSYCVY() {
        while (!this.osx7Pl0E) {
            try {
                eLbhX59K((RFQ3AA8) this.zDWsfFRp.remove());
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public void eLbhX59K(RFQ3AA8 rfq3aa8) {
        Jg4Z0Io9 jg4Z0Io9;
        synchronized (this) {
            this.eLbhX59K.remove(rfq3aa8.eszJ2B0a);
            if (rfq3aa8.aXYSYCVY && (jg4Z0Io9 = rfq3aa8.eLbhX59K) != null) {
                this.ivfTYNl.zDWsfFRp(rfq3aa8.eszJ2B0a, new VI3TfJlk(jg4Z0Io9, true, false, rfq3aa8.eszJ2B0a, this.ivfTYNl));
            }
        }
    }

    public synchronized void eszJ2B0a(wtq3v5k.XbU7b xbU7b, VI3TfJlk vI3TfJlk) {
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.eLbhX59K.put(xbU7b, new RFQ3AA8(xbU7b, vI3TfJlk, this.zDWsfFRp, this.eszJ2B0a));
        if (rfq3aa8 != null) {
            rfq3aa8.eszJ2B0a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public synchronized VI3TfJlk ivfTYNl(wtq3v5k.XbU7b xbU7b) {
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.eLbhX59K.get(xbU7b);
        if (rfq3aa8 == null) {
            return null;
        }
        VI3TfJlk vI3TfJlk = (VI3TfJlk) rfq3aa8.get();
        if (vI3TfJlk == null) {
            eLbhX59K(rfq3aa8);
        }
        return vI3TfJlk;
    }

    public void osx7Pl0E(VI3TfJlk.MY3jR mY3jR) {
        synchronized (mY3jR) {
            synchronized (this) {
                this.ivfTYNl = mY3jR;
            }
        }
    }

    public synchronized void zDWsfFRp(wtq3v5k.XbU7b xbU7b) {
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.eLbhX59K.remove(xbU7b);
        if (rfq3aa8 != null) {
            rfq3aa8.eszJ2B0a();
        }
    }

    public MY3jR(boolean z10, Executor executor) {
        this.eLbhX59K = new HashMap();
        this.zDWsfFRp = new ReferenceQueue();
        this.eszJ2B0a = z10;
        this.aXYSYCVY = executor;
        executor.execute(new AAnYcst());
    }
}
