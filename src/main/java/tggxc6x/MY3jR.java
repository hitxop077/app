package tggxc6x;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MY3jR extends LNd998w {
    public static volatile MY3jR eLbhX59K;
    public LNd998w aXYSYCVY;
    public LNd998w eszJ2B0a;
    public static final Executor zDWsfFRp = new ExecutorC2264MY3jR();
    public static final Executor ivfTYNl = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements Executor {
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            MY3jR.osx7Pl0E().eszJ2B0a(runnable);
        }
    }

    /* JADX INFO: renamed from: tggxc6x.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class ExecutorC2264MY3jR implements Executor {
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            MY3jR.osx7Pl0E().zDWsfFRp(runnable);
        }
    }

    public MY3jR() {
        RFQ3AA8 rfq3aa8 = new RFQ3AA8();
        this.aXYSYCVY = rfq3aa8;
        this.eszJ2B0a = rfq3aa8;
    }

    public static Executor dUI84() {
        return zDWsfFRp;
    }

    public static Executor ivfTYNl() {
        return ivfTYNl;
    }

    public static MY3jR osx7Pl0E() {
        if (eLbhX59K != null) {
            return eLbhX59K;
        }
        synchronized (MY3jR.class) {
            try {
                if (eLbhX59K == null) {
                    eLbhX59K = new MY3jR();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return eLbhX59K;
    }

    @Override // tggxc6x.LNd998w
    public boolean eLbhX59K() {
        return this.eszJ2B0a.eLbhX59K();
    }

    @Override // tggxc6x.LNd998w
    public void eszJ2B0a(Runnable runnable) {
        this.eszJ2B0a.eszJ2B0a(runnable);
    }

    @Override // tggxc6x.LNd998w
    public void zDWsfFRp(Runnable runnable) {
        this.eszJ2B0a.zDWsfFRp(runnable);
    }
}
