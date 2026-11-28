package bmb3rm89;

import f5zilcb.VVpVRy;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class AAnYcst implements ThreadFactory {
    public final String njNibPNp;
    public final ThreadFactory vo5p9AUA = Executors.defaultThreadFactory();

    public AAnYcst(String str) {
        VVpVRy.uYRSwDm(str, "Name must not be null");
        this.njNibPNp = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.vo5p9AUA.newThread(new LNd998w(runnable, 0));
        threadNewThread.setName(this.njNibPNp);
        return threadNewThread;
    }
}
