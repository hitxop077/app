package p269io.netty.resolver.dns;

import Ba.W7Cnq5;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.Comparator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class UvR31Td implements Comparator {
    public final Class njNibPNp;
    public static final UvR31Td vo5p9AUA = new UvR31Td(Inet4Address.class);
    public static final UvR31Td gmzPK = new UvR31Td(Inet6Address.class);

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

    public UvR31Td(Class cls) {
        this.njNibPNp = cls;
    }

    public static UvR31Td eszJ2B0a(W7Cnq5 w7Cnq5) {
        int i10 = MY3jR.eszJ2B0a[w7Cnq5.ordinal()];
        if (i10 == 1) {
            return vo5p9AUA;
        }
        if (i10 == 2) {
            return gmzPK;
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public int compare(InetAddress inetAddress, InetAddress inetAddress2) {
        if (inetAddress.getClass() == inetAddress2.getClass()) {
            return 0;
        }
        return this.njNibPNp.isAssignableFrom(inetAddress.getClass()) ? -1 : 1;
    }
}
