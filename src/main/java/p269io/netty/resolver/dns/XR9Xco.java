package p269io.netty.resolver.dns;

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Map;
import p269io.netty.util.Gyx10a;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class XR9Xco {
    public final Map eszJ2B0a = new HashMap();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final Ha.AAnYcst aXYSYCVY;
        public final H8UuVVi eszJ2B0a;

        public AAnYcst() {
            this.eszJ2B0a = new H8UuVVi();
            this.aXYSYCVY = new Ha.MY3jR();
        }

        public synchronized DnsQueryContext aXYSYCVY(int i10) {
            return (DnsQueryContext) this.aXYSYCVY.get(i10);
        }

        public synchronized DnsQueryContext eLbhX59K(int i10) {
            DnsQueryContext dnsQueryContext;
            dnsQueryContext = (DnsQueryContext) this.aXYSYCVY.remove(i10);
            if (dnsQueryContext != null) {
                this.eszJ2B0a.eLbhX59K(i10);
            }
            return dnsQueryContext;
        }

        public synchronized int eszJ2B0a(DnsQueryContext dnsQueryContext) {
            int iAXYSYCVY = this.eszJ2B0a.aXYSYCVY();
            if (iAXYSYCVY == -1) {
                return -1;
            }
            return iAXYSYCVY;
        }
    }

    public static Inet4Address dUI84(Inet6Address inet6Address) {
        byte[] address = inet6Address.getAddress();
        try {
            return (Inet4Address) InetAddress.getByAddress(new byte[]{address[12], address[13], address[14], address[15]});
        } catch (UnknownHostException e10) {
            throw new Error(e10);
        }
    }

    public static Inet6Address osx7Pl0E(Inet4Address inet4Address) {
        byte[] address = inet4Address.getAddress();
        try {
            return (Inet6Address) InetAddress.getByAddress(new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, address[0], address[1], address[2], address[3]});
        } catch (UnknownHostException e10) {
            throw new Error(e10);
        }
    }

    public DnsQueryContext aXYSYCVY(InetSocketAddress inetSocketAddress, int i10) {
        AAnYcst aAnYcstELbhX59K = eLbhX59K(inetSocketAddress);
        if (aAnYcstELbhX59K == null) {
            return null;
        }
        return aAnYcstELbhX59K.aXYSYCVY(i10);
    }

    public final AAnYcst eLbhX59K(InetSocketAddress inetSocketAddress) {
        AAnYcst aAnYcst;
        synchronized (this.eszJ2B0a) {
            aAnYcst = (AAnYcst) this.eszJ2B0a.get(inetSocketAddress);
        }
        return aAnYcst;
    }

    public int eszJ2B0a(InetSocketAddress inetSocketAddress, DnsQueryContext dnsQueryContext) {
        return zDWsfFRp(inetSocketAddress).eszJ2B0a(dnsQueryContext);
    }

    public DnsQueryContext ivfTYNl(InetSocketAddress inetSocketAddress, int i10) {
        AAnYcst aAnYcstELbhX59K = eLbhX59K(inetSocketAddress);
        if (aAnYcstELbhX59K == null) {
            return null;
        }
        return aAnYcstELbhX59K.eLbhX59K(i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [io.netty.resolver.dns.XR9Xco$MY3jR] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    public final AAnYcst zDWsfFRp(InetSocketAddress inetSocketAddress) {
        synchronized (this.eszJ2B0a) {
            try {
                AAnYcst aAnYcst = (AAnYcst) this.eszJ2B0a.get(inetSocketAddress);
                if (aAnYcst != null) {
                    return aAnYcst;
                }
                ?? inetSocketAddress2 = 0;
                inetSocketAddress2 = 0;
                AAnYcst aAnYcst2 = new AAnYcst();
                InetAddress address = inetSocketAddress.getAddress();
                int port = inetSocketAddress.getPort();
                if (address instanceof Inet4Address) {
                    Inet4Address inet4Address = (Inet4Address) address;
                    inetSocketAddress2 = inet4Address.isLoopbackAddress() ? new InetSocketAddress(Gyx10a.aXYSYCVY, port) : new InetSocketAddress(osx7Pl0E(inet4Address), port);
                } else if (address instanceof Inet6Address) {
                    Inet6Address inet6Address = (Inet6Address) address;
                    if (inet6Address.isLoopbackAddress()) {
                        inetSocketAddress2 = new InetSocketAddress(Gyx10a.eszJ2B0a, port);
                    } else if (inet6Address.isIPv4CompatibleAddress()) {
                        inetSocketAddress2 = new InetSocketAddress(dUI84(inet6Address), port);
                    }
                }
                if (inetSocketAddress2 != 0) {
                }
                return aAnYcst2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
