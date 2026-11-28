package p519r;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class RkdvoZ {

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR implements Executor {
        INSTANCE;

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            runnable.run();
        }
    }

    public static Executor aXYSYCVY(Executor executor) {
        return new IMpOqqn(executor);
    }

    public static Executor eszJ2B0a() {
        return MY3jR.INSTANCE;
    }
}
