package hd07qwtb;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class SFMiYa implements Executor {
    public final Executor njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements Runnable {
        public final Runnable njNibPNp;

        public MY3jR(Runnable runnable) {
            this.njNibPNp = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.njNibPNp.run();
            } catch (Exception e10) {
                ofx4z1.MY3jR.zDWsfFRp("Executor", "Background execution failure.", e10);
            }
        }
    }

    public SFMiYa(Executor executor) {
        this.njNibPNp = executor;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.njNibPNp.execute(new MY3jR(runnable));
    }
}
