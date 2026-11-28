package androidx.room;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class ZnYtB8l implements Executor {
    public Runnable gmzPK;
    public final Executor njNibPNp;
    public final ArrayDeque vo5p9AUA;
    public final Object zYD7SXW6;

    public ZnYtB8l(Executor executor) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.njNibPNp = executor;
        this.vo5p9AUA = new ArrayDeque();
        this.zYD7SXW6 = new Object();
    }

    public static final void aXYSYCVY(Runnable runnable, ZnYtB8l znYtB8l) {
        try {
            runnable.run();
        } finally {
            znYtB8l.eLbhX59K();
        }
    }

    public final void eLbhX59K() {
        synchronized (this.zYD7SXW6) {
            try {
                Object objPoll = this.vo5p9AUA.poll();
                Runnable runnable = (Runnable) objPoll;
                this.gmzPK = runnable;
                if (objPoll != null) {
                    this.njNibPNp.execute(runnable);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(final Runnable command) {
        Intrinsics.checkNotNullParameter(command, "command");
        synchronized (this.zYD7SXW6) {
            try {
                this.vo5p9AUA.offer(new Runnable() { // from class: androidx.room.VX4rr
                    @Override // java.lang.Runnable
                    public final void run() {
                        ZnYtB8l.aXYSYCVY(command, this);
                    }
                });
                if (this.gmzPK == null) {
                    eLbhX59K();
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
