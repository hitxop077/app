package Ga;

import java.net.InetAddress;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import p269io.netty.util.internal.LksRT6;
import p269io.netty.util.internal.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class N1vNRFSd implements GU39Hcg {
    public static final p269io.netty.util.internal.logging.LNd998w dUI84;
    public static final long oZ7qYn;
    public final long aXYSYCVY;
    public final AtomicLong eLbhX59K;
    public volatile Map ivfTYNl;
    public volatile Map osx7Pl0E;
    public final W7Cnq5.MY3jR zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Bv3FS.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[Bv3FS.IPV4_ONLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[Bv3FS.IPV6_ONLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[Bv3FS.IPV4_PREFERRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[Bv3FS.IPV6_PREFERRED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        p269io.netty.util.internal.logging.LNd998w lNd998wAXYSYCVY = p269io.netty.util.internal.logging.N1vNRFSd.aXYSYCVY(N1vNRFSd.class);
        dUI84 = lNd998wAXYSYCVY;
        long jOsx7Pl0E = LksRT6.osx7Pl0E("io.netty.hostsFileRefreshInterval", 0L);
        oZ7qYn = jOsx7Pl0E;
        if (lNd998wAXYSYCVY.isDebugEnabled()) {
            lNd998wAXYSYCVY.debug("-Dio.netty.hostsFileRefreshInterval: {}", Long.valueOf(jOsx7Pl0E));
        }
    }

    public N1vNRFSd() {
        this(W7Cnq5.eLbhX59K(), oZ7qYn);
    }

    public static W7Cnq5 dUI84(W7Cnq5.MY3jR mY3jR) {
        return U080F.pXVfQS() ? mY3jR.eszJ2B0a(Charset.defaultCharset(), p269io.netty.util.HicDZW.eszJ2B0a, p269io.netty.util.HicDZW.zDWsfFRp) : mY3jR.aXYSYCVY();
    }

    public static List eLbhX59K(List list, List list2) {
        ArrayList arrayList = new ArrayList(list.size() + (list2 == null ? 0 : list2.size()));
        arrayList.addAll(list);
        if (list2 != null) {
            arrayList.addAll(list2);
        }
        return arrayList;
    }

    public static InetAddress ivfTYNl(List list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (InetAddress) list.get(0);
    }

    public List aXYSYCVY(String str, Bv3FS bv3FS) {
        String strOsx7Pl0E = osx7Pl0E(str);
        zDWsfFRp();
        int i10 = MY3jR.eszJ2B0a[bv3FS.ordinal()];
        if (i10 == 1) {
            return (List) this.ivfTYNl.get(strOsx7Pl0E);
        }
        if (i10 == 2) {
            return (List) this.osx7Pl0E.get(strOsx7Pl0E);
        }
        if (i10 == 3) {
            List list = (List) this.ivfTYNl.get(strOsx7Pl0E);
            return list != null ? eLbhX59K(list, (List) this.osx7Pl0E.get(strOsx7Pl0E)) : (List) this.osx7Pl0E.get(strOsx7Pl0E);
        }
        if (i10 == 4) {
            List list2 = (List) this.osx7Pl0E.get(strOsx7Pl0E);
            return list2 != null ? eLbhX59K(list2, (List) this.ivfTYNl.get(strOsx7Pl0E)) : (List) this.ivfTYNl.get(strOsx7Pl0E);
        }
        throw new IllegalArgumentException("Unknown ResolvedAddressTypes " + bv3FS);
    }

    @Override // Ga.GU39Hcg
    public InetAddress eszJ2B0a(String str, Bv3FS bv3FS) {
        return ivfTYNl(aXYSYCVY(str, bv3FS));
    }

    public String osx7Pl0E(String str) {
        return str.toLowerCase(Locale.ENGLISH);
    }

    public final void zDWsfFRp() {
        long j10 = this.aXYSYCVY;
        if (j10 == 0) {
            return;
        }
        long j11 = this.eLbhX59K.get();
        long jNanoTime = System.nanoTime();
        if (jNanoTime - j11 <= j10 || !this.eLbhX59K.compareAndSet(j11, jNanoTime)) {
            return;
        }
        W7Cnq5 w7Cnq5DUI84 = dUI84(this.zDWsfFRp);
        this.ivfTYNl = w7Cnq5DUI84.eszJ2B0a();
        this.osx7Pl0E = w7Cnq5DUI84.aXYSYCVY();
    }

    public N1vNRFSd(W7Cnq5.MY3jR mY3jR, long j10) {
        this.eLbhX59K = new AtomicLong(System.nanoTime());
        this.zDWsfFRp = mY3jR;
        this.aXYSYCVY = p269io.netty.util.internal.VVpVRy.rjljd6i(j10, "refreshInterval");
        W7Cnq5 w7Cnq5DUI84 = dUI84(mY3jR);
        this.ivfTYNl = w7Cnq5DUI84.eszJ2B0a();
        this.osx7Pl0E = w7Cnq5DUI84.aXYSYCVY();
    }
}
