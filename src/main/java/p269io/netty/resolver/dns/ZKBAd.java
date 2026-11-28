package p269io.netty.resolver.dns;

import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p269io.netty.util.internal.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class ZKBAd {

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends Lx1jI {
        public MY3jR(String str, List list) {
            super(str, list);
        }

        @Override // p269io.netty.resolver.dns.ZKBAd
        public AliKj1I dUI84() {
            return new YcaGN(this.eszJ2B0a, 0);
        }
    }

    public static ZKBAd aXYSYCVY(List list) {
        return list.size() == 1 ? osx7Pl0E((InetSocketAddress) list.get(0)) : new QLaNltKD(list);
    }

    public static List eLbhX59K(Iterable iterable) {
        InetSocketAddress inetSocketAddress;
        VVpVRy.eLbhX59K(iterable, "addresses");
        ArrayList arrayList = iterable instanceof Collection ? new ArrayList(((Collection) iterable).size()) : new ArrayList(4);
        Iterator it2 = iterable.iterator();
        while (it2.hasNext() && (inetSocketAddress = (InetSocketAddress) it2.next()) != null) {
            if (inetSocketAddress.isUnresolved()) {
                throw new IllegalArgumentException("cannot use an unresolved DNS server address: " + inetSocketAddress);
            }
            arrayList.add(inetSocketAddress);
        }
        return (List) VVpVRy.aXYSYCVY(arrayList, "list");
    }

    public static ZKBAd eszJ2B0a(Iterable iterable) {
        return aXYSYCVY(eLbhX59K(iterable));
    }

    public static ZKBAd ivfTYNl(List list) {
        return list.size() == 1 ? osx7Pl0E((InetSocketAddress) list.get(0)) : new MY3jR("sequential", list);
    }

    public static ZKBAd osx7Pl0E(InetSocketAddress inetSocketAddress) {
        VVpVRy.eLbhX59K(inetSocketAddress, "address");
        if (!inetSocketAddress.isUnresolved()) {
            return new BgOcqi(inetSocketAddress);
        }
        throw new IllegalArgumentException("cannot use an unresolved DNS server address: " + inetSocketAddress);
    }

    public static ZKBAd zDWsfFRp(Iterable iterable) {
        return ivfTYNl(eLbhX59K(iterable));
    }

    public abstract AliKj1I dUI84();
}
