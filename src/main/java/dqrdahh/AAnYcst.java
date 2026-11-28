package dqrdahh;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst implements Executor {
    public static volatile AAnYcst njNibPNp;

    public static Executor eszJ2B0a() {
        if (njNibPNp != null) {
            return njNibPNp;
        }
        synchronized (AAnYcst.class) {
            try {
                if (njNibPNp == null) {
                    njNibPNp = new AAnYcst();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return njNibPNp;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        runnable.run();
    }
}
