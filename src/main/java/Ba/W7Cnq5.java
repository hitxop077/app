package Ba;

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import p269io.netty.util.Gyx10a;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public enum W7Cnq5 {
    IPv4(Inet4Address.class, 1),
    IPv6(Inet6Address.class, 2);

    private final int addressNumber;
    private final Class<? extends InetAddress> addressType;

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[W7Cnq5.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[W7Cnq5.IPv4.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[W7Cnq5.IPv6.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    W7Cnq5(Class cls, int i10) {
        this.addressType = cls;
        this.addressNumber = i10;
    }

    public static W7Cnq5 of(InetAddress inetAddress) {
        if (inetAddress instanceof Inet4Address) {
            return IPv4;
        }
        if (inetAddress instanceof Inet6Address) {
            return IPv6;
        }
        throw new IllegalArgumentException("address " + inetAddress + " not supported");
    }

    public int addressNumber() {
        return this.addressNumber;
    }

    public Class<? extends InetAddress> addressType() {
        return this.addressType;
    }

    public InetAddress localhost() {
        int i10 = MY3jR.eszJ2B0a[ordinal()];
        if (i10 == 1) {
            return Gyx10a.eszJ2B0a;
        }
        if (i10 == 2) {
            return Gyx10a.aXYSYCVY;
        }
        throw new IllegalStateException("Unsupported family " + this);
    }
}
