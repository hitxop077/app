package Ia;

import java.util.concurrent.Executor;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class UjGBKKw implements Executor {
    public final ThreadFactory njNibPNp;

    public UjGBKKw(ThreadFactory threadFactory) {
        this.njNibPNp = (ThreadFactory) p269io.netty.util.internal.VVpVRy.eLbhX59K(threadFactory, "threadFactory");
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.njNibPNp.newThread(runnable).start();
    }
}
