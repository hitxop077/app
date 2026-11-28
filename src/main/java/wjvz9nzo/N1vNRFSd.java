package wjvz9nzo;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class N1vNRFSd {
    public static final Executor eszJ2B0a = new MY3jR();
    public static final Executor aXYSYCVY = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements Executor {
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            runnable.run();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Executor {
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            Bv3FS.sMxPLer(runnable);
        }
    }

    public static Executor aXYSYCVY() {
        return eszJ2B0a;
    }

    public static Executor eszJ2B0a() {
        return aXYSYCVY;
    }
}
