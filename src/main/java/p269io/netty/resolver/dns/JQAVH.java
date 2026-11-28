package p269io.netty.resolver.dns;

import java.net.Inet6Address;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p269io.netty.util.Gyx10a;
import p269io.netty.util.internal.LksRT6;
import p269io.netty.util.internal.U080F;
import p269io.netty.util.internal.XR9Xco;
import p269io.netty.util.internal.logging.LNd998w;
import p269io.netty.util.internal.logging.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class JQAVH implements ItX6BnZf {
    public static final List eLbhX59K;
    public static final ZKBAd zDWsfFRp;
    public static final LNd998w eszJ2B0a = N1vNRFSd.aXYSYCVY(JQAVH.class);
    public static final JQAVH aXYSYCVY = new JQAVH();

    static {
        ArrayList arrayList = new ArrayList(2);
        if (!U080F.yiLiUsMh()) {
            if (U080F.pXVfQS()) {
                Bv3FS.eszJ2B0a(arrayList, 53);
            } else {
                try {
                    arrayList.addAll(O0DWnU.zDWsfFRp().eLbhX59K());
                } catch (IllegalStateException e10) {
                    LNd998w lNd998w = eszJ2B0a;
                    if (lNd998w.isDebugEnabled()) {
                        lNd998w.info("Failed to get name servers from /etc/resolv.conf; will fall back to JNDI", e10);
                    } else {
                        lNd998w.info("Failed to get name servers from /etc/resolv.conf; will fall back to JNDI");
                    }
                    Bv3FS.eszJ2B0a(arrayList, 53);
                }
            }
        }
        if (U080F.gbFHS2() < 9 && arrayList.isEmpty()) {
            try {
                Class<?> cls = Class.forName("sun.net.dns.ResolverConfiguration");
                for (String str : (List) cls.getMethod("nameservers", null).invoke(cls.getMethod("open", null).invoke(null, null), null)) {
                    if (str != null) {
                        arrayList.add(new InetSocketAddress(XR9Xco.eszJ2B0a(str), 53));
                    }
                }
            } catch (Exception unused) {
            }
        }
        if (arrayList.isEmpty()) {
            String strELbhX59K = LksRT6.eLbhX59K("io.netty.resolver.dns.defaultNameServerFallback", null);
            if (strELbhX59K != null) {
                for (String str2 : strELbhX59K.split(",")) {
                    String strTrim = str2.trim();
                    if (!Gyx10a.mTWLV(strTrim) && !Gyx10a.n84TFkA9(strTrim)) {
                        throw new ExceptionInInitializerError("io.netty.resolver.dns.defaultNameServerFallback doesn't contain a valid list of NameServers: " + strELbhX59K);
                    }
                    arrayList.add(XR9Xco.dUI84(str2.trim(), 53));
                }
                if (arrayList.isEmpty()) {
                    throw new ExceptionInInitializerError("io.netty.resolver.dns.defaultNameServerFallback doesn't contain a valid list of NameServers: " + strELbhX59K);
                }
                LNd998w lNd998w2 = eszJ2B0a;
                if (lNd998w2.isWarnEnabled()) {
                    lNd998w2.warn("Default DNS servers: {} (Configured by {} system property)", arrayList, "io.netty.resolver.dns.defaultNameServerFallback");
                }
            } else {
                if (Gyx10a.rjljd6i() || ((Gyx10a.eLbhX59K instanceof Inet6Address) && !Gyx10a.oZ7qYn())) {
                    Collections.addAll(arrayList, XR9Xco.dUI84("2001:4860:4860::8888", 53), XR9Xco.dUI84("2001:4860:4860::8844", 53));
                } else {
                    Collections.addAll(arrayList, XR9Xco.dUI84("8.8.8.8", 53), XR9Xco.dUI84("8.8.4.4", 53));
                }
                LNd998w lNd998w3 = eszJ2B0a;
                if (lNd998w3.isWarnEnabled()) {
                    lNd998w3.warn("Default DNS servers: {} (Google Public DNS as a fallback)", arrayList);
                }
            }
        } else {
            LNd998w lNd998w4 = eszJ2B0a;
            if (lNd998w4.isDebugEnabled()) {
                lNd998w4.debug("Default DNS servers: {} (sun.net.dns.ResolverConfiguration)", arrayList);
            }
        }
        List listUnmodifiableList = Collections.unmodifiableList(arrayList);
        eLbhX59K = listUnmodifiableList;
        zDWsfFRp = ZKBAd.zDWsfFRp(listUnmodifiableList);
    }

    public static List aXYSYCVY() {
        return eLbhX59K;
    }

    @Override // p269io.netty.resolver.dns.ItX6BnZf
    public AliKj1I eszJ2B0a(String str) {
        return zDWsfFRp.dUI84();
    }
}
