package bmb3rm89;

import f5zilcb.VVpVRy;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class RFQ3AA8 implements ThreadFactory {
    public final String njNibPNp;
    public final AtomicInteger vo5p9AUA = new AtomicInteger();
    public final ThreadFactory gmzPK = Executors.defaultThreadFactory();

    public RFQ3AA8(String str) {
        VVpVRy.uYRSwDm(str, "Name must not be null");
        this.njNibPNp = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.gmzPK.newThread(new LNd998w(runnable, 0));
        int andIncrement = this.vo5p9AUA.getAndIncrement();
        int length = String.valueOf(andIncrement).length();
        String str = this.njNibPNp;
        StringBuilder sb2 = new StringBuilder(str.length() + 1 + length + 1);
        sb2.append(str);
        sb2.append("[");
        sb2.append(andIncrement);
        sb2.append("]");
        threadNewThread.setName(sb2.toString());
        return threadNewThread;
    }
}
