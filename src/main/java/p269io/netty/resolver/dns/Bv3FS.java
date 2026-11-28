package p269io.netty.resolver.dns;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.Hashtable;
import java.util.List;
import javax.naming.directory.InitialDirContext;
import p269io.netty.util.internal.XR9Xco;
import p269io.netty.util.internal.logging.LNd998w;
import p269io.netty.util.internal.logging.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class Bv3FS {
    public static final LNd998w eszJ2B0a = N1vNRFSd.aXYSYCVY(Bv3FS.class);

    public static void eszJ2B0a(List list, int i10) {
        Hashtable hashtable = new Hashtable();
        hashtable.put("java.naming.factory.initial", "com.sun.jndi.dns.DnsContextFactory");
        hashtable.put("java.naming.provider.url", "dns://");
        try {
            String str = (String) new InitialDirContext(hashtable).getEnvironment().get("java.naming.provider.url");
            if (str == null || str.isEmpty()) {
                return;
            }
            for (String str2 : str.split(" ")) {
                try {
                    URI uri = new URI(str2);
                    String host = uri.getHost();
                    if (host == null || host.isEmpty()) {
                        eszJ2B0a.debug("Skipping a nameserver URI as host portion could not be extracted: {}", str2);
                    } else {
                        int port = uri.getPort();
                        String host2 = uri.getHost();
                        if (port == -1) {
                            port = i10;
                        }
                        list.add(XR9Xco.dUI84(host2, port));
                    }
                } catch (URISyntaxException e10) {
                    eszJ2B0a.debug("Skipping a malformed nameserver URI: {}", str2, e10);
                }
            }
        } catch (Exception e11) {
            eszJ2B0a.debug("Unable to obtain nameservers via InitialDirContext", (Throwable) e11);
        }
    }
}
