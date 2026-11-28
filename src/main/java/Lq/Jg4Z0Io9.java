package Lq;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Address;
import okhttp3.HttpUrl;
import okhttp3.Route;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Jg4Z0Io9 {
    public static final MY3jR rjljd6i = new MY3jR(null);
    public final AXWzg4r aXYSYCVY;
    public List dUI84;
    public final W7Cnq5 eLbhX59K;
    public final Address eszJ2B0a;
    public List ivfTYNl;
    public final List oZ7qYn;
    public int osx7Pl0E;
    public final boolean zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public int aXYSYCVY;
        public final List eszJ2B0a;

        public AAnYcst(List routes) {
            Intrinsics.checkNotNullParameter(routes, "routes");
            this.eszJ2B0a = routes;
        }

        public final boolean aXYSYCVY() {
            return this.aXYSYCVY < this.eszJ2B0a.size();
        }

        public final Route eLbhX59K() {
            if (!aXYSYCVY()) {
                throw new NoSuchElementException();
            }
            List list = this.eszJ2B0a;
            int i10 = this.aXYSYCVY;
            this.aXYSYCVY = i10 + 1;
            return (Route) list.get(i10);
        }

        public final List eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String eszJ2B0a(InetSocketAddress inetSocketAddress) {
            Intrinsics.checkNotNullParameter(inetSocketAddress, "<this>");
            InetAddress address = inetSocketAddress.getAddress();
            if (address == null) {
                String hostName = inetSocketAddress.getHostName();
                Intrinsics.checkNotNullExpressionValue(hostName, "getHostName(...)");
                return hostName;
            }
            String hostAddress = address.getHostAddress();
            Intrinsics.checkNotNullExpressionValue(hostAddress, "getHostAddress(...)");
            return hostAddress;
        }

        public MY3jR() {
        }
    }

    public Jg4Z0Io9(Address address, AXWzg4r routeDatabase, W7Cnq5 connectionUser, boolean z10) {
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(routeDatabase, "routeDatabase");
        Intrinsics.checkNotNullParameter(connectionUser, "connectionUser");
        this.eszJ2B0a = address;
        this.aXYSYCVY = routeDatabase;
        this.eLbhX59K = connectionUser;
        this.zDWsfFRp = z10;
        this.ivfTYNl = CollectionsKt.emptyList();
        this.dUI84 = CollectionsKt.emptyList();
        this.oZ7qYn = new ArrayList();
        osx7Pl0E(address.url(), address.proxy());
    }

    public static final List dUI84(Proxy proxy, HttpUrl httpUrl, Jg4Z0Io9 jg4Z0Io9) {
        if (proxy != null) {
            return CollectionsKt.listOf(proxy);
        }
        URI uri = httpUrl.uri();
        if (uri.getHost() == null) {
            return Hq.Lx1jI.uTIfLNK0(Proxy.NO_PROXY);
        }
        List<Proxy> listSelect = jg4Z0Io9.eszJ2B0a.proxySelector().select(uri);
        List<Proxy> list = listSelect;
        return (list == null || list.isEmpty()) ? Hq.Lx1jI.uTIfLNK0(Proxy.NO_PROXY) : Hq.Lx1jI.eTQUrp(listSelect);
    }

    public final boolean aXYSYCVY() {
        return this.osx7Pl0E < this.ivfTYNl.size();
    }

    public final AAnYcst eLbhX59K() {
        if (!eszJ2B0a()) {
            throw new NoSuchElementException();
        }
        ArrayList arrayList = new ArrayList();
        while (aXYSYCVY()) {
            Proxy proxyZDWsfFRp = zDWsfFRp();
            Iterator it2 = this.dUI84.iterator();
            while (it2.hasNext()) {
                Route route = new Route(this.eszJ2B0a, proxyZDWsfFRp, (InetSocketAddress) it2.next());
                if (this.aXYSYCVY.eLbhX59K(route)) {
                    this.oZ7qYn.add(route);
                } else {
                    arrayList.add(route);
                }
            }
            if (!arrayList.isEmpty()) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            CollectionsKt.addAll(arrayList, this.oZ7qYn);
            this.oZ7qYn.clear();
        }
        return new AAnYcst(arrayList);
    }

    public final boolean eszJ2B0a() {
        return aXYSYCVY() || !this.oZ7qYn.isEmpty();
    }

    public final void ivfTYNl(Proxy proxy) throws SocketException, UnknownHostException {
        String strHost;
        int iPort;
        List<InetAddress> listLookup;
        ArrayList arrayList = new ArrayList();
        this.dUI84 = arrayList;
        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
            strHost = this.eszJ2B0a.url().host();
            iPort = this.eszJ2B0a.url().port();
        } else {
            SocketAddress socketAddressAddress = proxy.address();
            if (!(socketAddressAddress instanceof InetSocketAddress)) {
                throw new IllegalArgumentException(("Proxy.address() is not an InetSocketAddress: " + socketAddressAddress.getClass()).toString());
            }
            InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
            strHost = rjljd6i.eszJ2B0a(inetSocketAddress);
            iPort = inetSocketAddress.getPort();
        }
        if (1 > iPort || iPort >= 65536) {
            throw new SocketException("No route to " + strHost + ':' + iPort + "; port is out of range");
        }
        if (proxy.type() == Proxy.Type.SOCKS) {
            arrayList.add(InetSocketAddress.createUnresolved(strHost, iPort));
            return;
        }
        if (Hq.XbU7b.eszJ2B0a(strHost)) {
            listLookup = CollectionsKt.listOf(InetAddress.getByName(strHost));
        } else {
            this.eLbhX59K.rJCQt16(strHost);
            listLookup = this.eszJ2B0a.dns().lookup(strHost);
            if (listLookup.isEmpty()) {
                throw new UnknownHostException(this.eszJ2B0a.dns() + " returned no addresses for " + strHost);
            }
            this.eLbhX59K.yxejkub(strHost, listLookup);
        }
        if (this.zDWsfFRp) {
            listLookup = VVpVRy.eszJ2B0a(listLookup);
        }
        Iterator<InetAddress> it2 = listLookup.iterator();
        while (it2.hasNext()) {
            arrayList.add(new InetSocketAddress(it2.next(), iPort));
        }
    }

    public final void osx7Pl0E(HttpUrl httpUrl, Proxy proxy) {
        this.eLbhX59K.ivfTYNl(httpUrl);
        List listDUI84 = dUI84(proxy, httpUrl, this);
        this.ivfTYNl = listDUI84;
        this.osx7Pl0E = 0;
        this.eLbhX59K.osx7Pl0E(httpUrl, listDUI84);
    }

    public final Proxy zDWsfFRp() throws SocketException, UnknownHostException {
        if (aXYSYCVY()) {
            List list = this.ivfTYNl;
            int i10 = this.osx7Pl0E;
            this.osx7Pl0E = i10 + 1;
            Proxy proxy = (Proxy) list.get(i10);
            ivfTYNl(proxy);
            return proxy;
        }
        throw new SocketException("No route to " + this.eszJ2B0a.url().host() + "; exhausted proxy configurations: " + this.ivfTYNl);
    }
}
