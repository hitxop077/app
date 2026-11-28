package O;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class AAnYcst {
    public static final Executor eszJ2B0a = MY3jR.njNibPNp;

    public static ExecutorService aXYSYCVY() {
        return new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new bmb3rm89.AAnYcst("firebase-iid-executor"));
    }

    public static Executor eszJ2B0a() {
        return eszJ2B0a;
    }
}
