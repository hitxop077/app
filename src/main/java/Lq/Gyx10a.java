package Lq;

import java.io.IOException;
import java.net.Socket;
import java.net.UnknownServiceException;
import java.util.List;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Address;
import okhttp3.ConnectionSpec;
import okhttp3.HttpUrl;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.Route;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Gyx10a implements JmXmcSi {
    public final VI3TfJlk aXYSYCVY;
    public final int dUI84;
    public final int eLbhX59K;
    public final Kq.LNd998w eszJ2B0a;
    public final int ivfTYNl;
    public final ArrayDeque mTWLV;
    public final boolean oZ7qYn;
    public final int osx7Pl0E;
    public final W7Cnq5 q1ORKN;
    public final AXWzg4r qLLw0g;
    public final boolean rjljd6i;
    public Jg4Z0Io9.AAnYcst uTIfLNK0;
    public Jg4Z0Io9 uYRSwDm;
    public Route yxejkub;
    public final int zDWsfFRp;
    public final Address zPJpxWz;

    public Gyx10a(Kq.LNd998w taskRunner, VI3TfJlk connectionPool, int i10, int i11, int i12, int i13, int i14, boolean z10, boolean z11, Address address, AXWzg4r routeDatabase, W7Cnq5 connectionUser) {
        Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
        Intrinsics.checkNotNullParameter(connectionPool, "connectionPool");
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(routeDatabase, "routeDatabase");
        Intrinsics.checkNotNullParameter(connectionUser, "connectionUser");
        this.eszJ2B0a = taskRunner;
        this.aXYSYCVY = connectionPool;
        this.eLbhX59K = i10;
        this.zDWsfFRp = i11;
        this.ivfTYNl = i12;
        this.osx7Pl0E = i13;
        this.dUI84 = i14;
        this.oZ7qYn = z10;
        this.rjljd6i = z11;
        this.zPJpxWz = address;
        this.qLLw0g = routeDatabase;
        this.q1ORKN = connectionUser;
        this.mTWLV = new ArrayDeque();
    }

    public static /* synthetic */ O5Z56VT6 uTIfLNK0(Gyx10a gyx10a, N1vNRFSd n1vNRFSd, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            n1vNRFSd = null;
        }
        if ((i10 & 2) != 0) {
            list = null;
        }
        return gyx10a.q1ORKN(n1vNRFSd, list);
    }

    public static /* synthetic */ N1vNRFSd zPJpxWz(Gyx10a gyx10a, Route route, List list, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            list = null;
        }
        return gyx10a.rjljd6i(route, list);
    }

    @Override // Lq.JmXmcSi
    public ArrayDeque aXYSYCVY() {
        return this.mTWLV;
    }

    public final Request dUI84(Route route) throws IOException {
        Request requestBuild = new Request.Builder().url(route.address().url()).method("CONNECT", null).header("Host", Hq.Lx1jI.eImdmIyv(route.address().url(), true)).header("Proxy-Connection", "Keep-Alive").header("User-Agent", "okhttp/5.0.0").build();
        Request requestAuthenticate = route.address().proxyAuthenticator().authenticate(route, new Response.Builder().request(requestBuild).protocol(Protocol.HTTP_1_1).code(407).message("Preemptive Authenticate").sentRequestAtMillis(-1L).receivedResponseAtMillis(-1L).header("Proxy-Authenticate", "OkHttp-Preemptive").build());
        return requestAuthenticate == null ? requestBuild : requestAuthenticate;
    }

    @Override // Lq.JmXmcSi
    public boolean eLbhX59K(HttpUrl url) {
        Intrinsics.checkNotNullParameter(url, "url");
        HttpUrl httpUrlUrl = zDWsfFRp().url();
        return url.port() == httpUrlUrl.port() && Intrinsics.areEqual(url.host(), httpUrlUrl.host());
    }

    @Override // Lq.JmXmcSi
    public boolean eszJ2B0a(U080F u080f) {
        Jg4Z0Io9 jg4Z0Io9;
        Route routeUYRSwDm;
        if (!aXYSYCVY().isEmpty() || this.yxejkub != null) {
            return true;
        }
        if (u080f != null && (routeUYRSwDm = uYRSwDm(u080f)) != null) {
            this.yxejkub = routeUYRSwDm;
            return true;
        }
        Jg4Z0Io9.AAnYcst aAnYcst = this.uTIfLNK0;
        if ((aAnYcst == null || !aAnYcst.aXYSYCVY()) && (jg4Z0Io9 = this.uYRSwDm) != null) {
            return jg4Z0Io9.eszJ2B0a();
        }
        return true;
    }

    @Override // Lq.JmXmcSi
    public boolean isCanceled() {
        return this.q1ORKN.isCanceled();
    }

    public final N1vNRFSd oZ7qYn() throws IOException {
        Route route = this.yxejkub;
        if (route != null) {
            this.yxejkub = null;
            return zPJpxWz(this, route, null, 2, null);
        }
        Jg4Z0Io9.AAnYcst aAnYcst = this.uTIfLNK0;
        if (aAnYcst != null && aAnYcst.aXYSYCVY()) {
            return zPJpxWz(this, aAnYcst.eLbhX59K(), null, 2, null);
        }
        Jg4Z0Io9 jg4Z0Io9 = this.uYRSwDm;
        if (jg4Z0Io9 == null) {
            jg4Z0Io9 = new Jg4Z0Io9(zDWsfFRp(), this.qLLw0g, this.q1ORKN, this.rjljd6i);
            this.uYRSwDm = jg4Z0Io9;
        }
        if (!jg4Z0Io9.eszJ2B0a()) {
            throw new IOException("exhausted all routes");
        }
        Jg4Z0Io9.AAnYcst aAnYcstELbhX59K = jg4Z0Io9.eLbhX59K();
        this.uTIfLNK0 = aAnYcstELbhX59K;
        if (isCanceled()) {
            throw new IOException("Canceled");
        }
        return rjljd6i(aAnYcstELbhX59K.eLbhX59K(), aAnYcstELbhX59K.eszJ2B0a());
    }

    @Override // Lq.JmXmcSi
    public JmXmcSi.AAnYcst osx7Pl0E() throws IOException {
        O5Z56VT6 o5z56vt6QLLw0g = qLLw0g();
        if (o5z56vt6QLLw0g != null) {
            return o5z56vt6QLLw0g;
        }
        O5Z56VT6 o5z56vt6UTIfLNK0 = uTIfLNK0(this, null, null, 3, null);
        if (o5z56vt6UTIfLNK0 != null) {
            return o5z56vt6UTIfLNK0;
        }
        if (!aXYSYCVY().isEmpty()) {
            return (JmXmcSi.AAnYcst) aXYSYCVY().removeFirst();
        }
        N1vNRFSd n1vNRFSdOZ7qYn = oZ7qYn();
        O5Z56VT6 o5z56vt6Q1ORKN = q1ORKN(n1vNRFSdOZ7qYn, n1vNRFSdOZ7qYn.rtsRj());
        return o5z56vt6Q1ORKN != null ? o5z56vt6Q1ORKN : n1vNRFSdOZ7qYn;
    }

    public final O5Z56VT6 q1ORKN(N1vNRFSd n1vNRFSd, List list) {
        U080F u080fEszJ2B0a = this.aXYSYCVY.eszJ2B0a(this.q1ORKN.rjljd6i(), zDWsfFRp(), this.q1ORKN, list, n1vNRFSd != null && n1vNRFSd.eszJ2B0a());
        if (u080fEszJ2B0a == null) {
            return null;
        }
        if (n1vNRFSd != null) {
            this.yxejkub = n1vNRFSd.osx7Pl0E();
            n1vNRFSd.zPJpxWz();
        }
        this.q1ORKN.uTIfLNK0(u080fEszJ2B0a);
        this.q1ORKN.zDWsfFRp(u080fEszJ2B0a);
        return new O5Z56VT6(u080fEszJ2B0a);
    }

    public final O5Z56VT6 qLLw0g() {
        Socket socketOyaOvpOs;
        boolean z10;
        U080F u080fQ1ORKN = this.q1ORKN.q1ORKN();
        if (u080fQ1ORKN == null) {
            return null;
        }
        boolean zYxejkub = u080fQ1ORKN.yxejkub(this.q1ORKN.rjljd6i());
        synchronized (u080fQ1ORKN) {
            try {
                if (!zYxejkub) {
                    z10 = !u080fQ1ORKN.qLLw0g();
                    u080fQ1ORKN.bsO5Vo(true);
                    socketOyaOvpOs = this.q1ORKN.oyaOvpOs();
                } else if (u080fQ1ORKN.qLLw0g() || !eLbhX59K(u080fQ1ORKN.route().address().url())) {
                    socketOyaOvpOs = this.q1ORKN.oyaOvpOs();
                    z10 = false;
                } else {
                    z10 = false;
                    socketOyaOvpOs = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (this.q1ORKN.q1ORKN() != null) {
            if (socketOyaOvpOs == null) {
                return new O5Z56VT6(u080fQ1ORKN);
            }
            throw new IllegalStateException("Check failed.");
        }
        if (socketOyaOvpOs != null) {
            Hq.Lx1jI.rjljd6i(socketOyaOvpOs);
        }
        this.q1ORKN.dUI84(u080fQ1ORKN);
        this.q1ORKN.jAM6dcNA(u080fQ1ORKN);
        if (socketOyaOvpOs != null) {
            this.q1ORKN.oZ7qYn(u080fQ1ORKN);
        } else if (z10) {
            this.q1ORKN.aXYSYCVY(u080fQ1ORKN);
        }
        return null;
    }

    public final N1vNRFSd rjljd6i(Route route, List list) throws UnknownServiceException {
        Intrinsics.checkNotNullParameter(route, "route");
        if (route.address().sslSocketFactory() == null) {
            if (!route.address().connectionSpecs().contains(ConnectionSpec.CLEARTEXT)) {
                throw new UnknownServiceException("CLEARTEXT communication not enabled for client");
            }
            String strHost = route.address().url().host();
            if (!okhttp3.internal.platform.RFQ3AA8.eszJ2B0a.ivfTYNl().qLLw0g(strHost)) {
                throw new UnknownServiceException("CLEARTEXT communication to " + strHost + " not permitted by network security policy");
            }
        } else if (route.address().protocols().contains(Protocol.H2_PRIOR_KNOWLEDGE)) {
            throw new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS");
        }
        return new N1vNRFSd(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, this.dUI84, this.oZ7qYn, this.q1ORKN, this, route, list, 0, route.requiresTunnel() ? dUI84(route) : null, -1, false);
    }

    public final Route uYRSwDm(U080F u080f) {
        Route route;
        synchronized (u080f) {
            route = null;
            if (u080f.q1ORKN() == 0 && u080f.qLLw0g() && Hq.Lx1jI.osx7Pl0E(u080f.route().address().url(), zDWsfFRp().url())) {
                route = u080f.route();
            }
        }
        return route;
    }

    @Override // Lq.JmXmcSi
    public Address zDWsfFRp() {
        return this.zPJpxWz;
    }
}
