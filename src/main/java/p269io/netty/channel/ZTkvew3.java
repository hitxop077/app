package p269io.netty.channel;

import Ia.Bv3FS;
import Ia.LksRT6;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadFactory;
import p269io.netty.util.O5Z56VT6;
import p269io.netty.util.internal.logging.LNd998w;
import p269io.netty.util.internal.logging.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class ZTkvew3 extends LksRT6 implements YcaGN {
    public static final LNd998w fdmP9GD;
    public static final int vskcqLTQ;

    static {
        LNd998w lNd998wAXYSYCVY = N1vNRFSd.aXYSYCVY(ZTkvew3.class);
        fdmP9GD = lNd998wAXYSYCVY;
        int iMax = Math.max(1, p269io.netty.util.internal.LksRT6.ivfTYNl("io.netty.eventLoopThreads", O5Z56VT6.eszJ2B0a() * 2));
        vskcqLTQ = iMax;
        if (lNd998wAXYSYCVY.isDebugEnabled()) {
            lNd998wAXYSYCVY.debug("-Dio.netty.eventLoopThreads: {}", Integer.valueOf(iMax));
        }
    }

    public ZTkvew3(int i10, Executor executor, Object... objArr) {
        super(i10 == 0 ? vskcqLTQ : i10, executor, objArr);
    }

    @Override // p269io.netty.channel.YcaGN
    public HicDZW eGN7m5(N1vNRFSd n1vNRFSd) {
        return next().eGN7m5(n1vNRFSd);
    }

    @Override // Ia.LksRT6
    public ThreadFactory yxejkub() {
        return new Bv3FS(getClass(), 10);
    }

    @Override // Ia.LksRT6, Ia.U080F
    public QLaNltKD next() {
        return (QLaNltKD) super.next();
    }
}
