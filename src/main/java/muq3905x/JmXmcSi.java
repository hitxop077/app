package muq3905x;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JmXmcSi {
    public static final AtomicLong oZ7qYn = new AtomicLong();
    public final ay2txtgj.NUIvmoc aXYSYCVY;
    public final long dUI84;
    public final Uri eLbhX59K;
    public final long eszJ2B0a;
    public final long ivfTYNl;
    public final long osx7Pl0E;
    public final Map zDWsfFRp;

    public JmXmcSi(long j10, ay2txtgj.NUIvmoc nUIvmoc, long j11) {
        this(j10, nUIvmoc, nUIvmoc.eszJ2B0a, Collections.EMPTY_MAP, j11, 0L, 0L);
    }

    public static long eszJ2B0a() {
        return oZ7qYn.getAndIncrement();
    }

    public JmXmcSi(long j10, ay2txtgj.NUIvmoc nUIvmoc, Uri uri, Map map, long j11, long j12, long j13) {
        this.eszJ2B0a = j10;
        this.aXYSYCVY = nUIvmoc;
        this.eLbhX59K = uri;
        this.zDWsfFRp = map;
        this.ivfTYNl = j11;
        this.osx7Pl0E = j12;
        this.dUI84 = j13;
    }
}
