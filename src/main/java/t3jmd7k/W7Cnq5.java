package t3jmd7k;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class W7Cnq5 {
    public boolean aXYSYCVY;
    public final LNd998w eszJ2B0a;

    public W7Cnq5() {
        this(LNd998w.eszJ2B0a);
    }

    public synchronized void aXYSYCVY() {
        boolean z10 = false;
        while (!this.aXYSYCVY) {
            try {
                wait();
            } catch (InterruptedException unused) {
                z10 = true;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
    }

    public synchronized boolean eLbhX59K() {
        boolean z10;
        z10 = this.aXYSYCVY;
        this.aXYSYCVY = false;
        return z10;
    }

    public synchronized void eszJ2B0a() {
        while (!this.aXYSYCVY) {
            wait();
        }
    }

    public synchronized boolean ivfTYNl() {
        if (this.aXYSYCVY) {
            return false;
        }
        this.aXYSYCVY = true;
        notifyAll();
        return true;
    }

    public synchronized boolean zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public W7Cnq5(LNd998w lNd998w) {
        this.eszJ2B0a = lNd998w;
    }
}
