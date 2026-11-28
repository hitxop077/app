package p269io.netty.resolver.dns;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import p269io.netty.util.internal.U080F;
import p269io.netty.util.internal.logging.LNd998w;
import p269io.netty.util.internal.logging.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class GMtmhHQ {
    public static final Constructor aXYSYCVY;
    public static final LNd998w eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public static final long eszJ2B0a = TimeUnit.MINUTES.toNanos(5);
        public static final ItX6BnZf aXYSYCVY = new MY3jR();

        /* JADX INFO: compiled from: Obfuscated */
        public static class MY3jR implements ItX6BnZf {
            public volatile ItX6BnZf eszJ2B0a = aXYSYCVY();
            public final AtomicLong aXYSYCVY = new AtomicLong(System.nanoTime());

            public final ItX6BnZf aXYSYCVY() {
                return U080F.pXVfQS() ? JQAVH.aXYSYCVY : ZTkvew3.zPJpxWz();
            }

            @Override // p269io.netty.resolver.dns.ItX6BnZf
            public AliKj1I eszJ2B0a(String str) {
                long j10 = this.aXYSYCVY.get();
                ItX6BnZf itX6BnZfAXYSYCVY = this.eszJ2B0a;
                if (System.nanoTime() - j10 > AAnYcst.eszJ2B0a && this.aXYSYCVY.compareAndSet(j10, System.nanoTime())) {
                    itX6BnZfAXYSYCVY = aXYSYCVY();
                    this.eszJ2B0a = itX6BnZfAXYSYCVY;
                }
                return itX6BnZfAXYSYCVY.eszJ2B0a(str);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements PrivilegedAction {
        @Override // java.security.PrivilegedAction
        public Object run() {
            try {
                return Class.forName("io.netty.resolver.dns.macos.MacOSDnsServerAddressStreamProvider", true, GMtmhHQ.class.getClassLoader());
            } catch (Throwable th2) {
                return th2;
            }
        }
    }

    static {
        LNd998w lNd998wAXYSYCVY = N1vNRFSd.aXYSYCVY(GMtmhHQ.class);
        eszJ2B0a = lNd998wAXYSYCVY;
        Constructor constructor = null;
        if (U080F.akPTh9t()) {
            try {
                try {
                    Object objDoPrivileged = AccessController.doPrivileged(new MY3jR());
                    if (!(objDoPrivileged instanceof Class)) {
                        throw ((Throwable) objDoPrivileged);
                    }
                    Constructor constructor2 = ((Class) objDoPrivileged).getConstructor(null);
                    try {
                        constructor2.newInstance(null);
                        lNd998wAXYSYCVY.debug("{}: available", "io.netty.resolver.dns.macos.MacOSDnsServerAddressStreamProvider");
                        constructor = constructor2;
                    } catch (ClassNotFoundException unused) {
                        constructor = constructor2;
                        eszJ2B0a.warn("Can not find {} in the classpath, fallback to system defaults. This may result in incorrect DNS resolutions on MacOS. Check whether you have a dependency on 'io.netty:netty-resolver-dns-native-macos'", "io.netty.resolver.dns.macos.MacOSDnsServerAddressStreamProvider");
                    }
                } catch (Throwable th2) {
                    th = th2;
                    LNd998w lNd998w = eszJ2B0a;
                    if (lNd998w.isDebugEnabled()) {
                        lNd998w.error("Unable to load {}, fallback to system defaults. This may result in incorrect DNS resolutions on MacOS. Check whether you have a dependency on 'io.netty:netty-resolver-dns-native-macos'", "io.netty.resolver.dns.macos.MacOSDnsServerAddressStreamProvider", th);
                    } else {
                        if (th.getCause() != null) {
                            th = th.getCause();
                        }
                        lNd998w.error("Unable to load {}, fallback to system defaults. This may result in incorrect DNS resolutions on MacOS. Check whether you have a dependency on 'io.netty:netty-resolver-dns-native-macos'. Use DEBUG level to see the full stack: {}", "io.netty.resolver.dns.macos.MacOSDnsServerAddressStreamProvider", th.toString());
                    }
                }
            } catch (ClassNotFoundException unused2) {
            }
        }
        aXYSYCVY = constructor;
    }

    public static ItX6BnZf aXYSYCVY() {
        return AAnYcst.aXYSYCVY;
    }

    public static ItX6BnZf eszJ2B0a() {
        Constructor constructor = aXYSYCVY;
        if (constructor != null) {
            try {
                return (ItX6BnZf) constructor.newInstance(null);
            } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            }
        }
        return aXYSYCVY();
    }
}
