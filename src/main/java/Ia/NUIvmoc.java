package Ia;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class NUIvmoc implements Runnable {
    public final Runnable njNibPNp;

    public NUIvmoc(Runnable runnable) {
        this.njNibPNp = (Runnable) p269io.netty.util.internal.VVpVRy.eLbhX59K(runnable, "runnable");
    }

    public static Runnable eszJ2B0a(Runnable runnable) {
        return runnable instanceof NUIvmoc ? runnable : new NUIvmoc(runnable);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.njNibPNp.run();
        } finally {
            Gyx10a.rjljd6i();
        }
    }
}
