package Lq;

import Oq.IMpOqqn;
import Oq.RkdvoZ;
import java.io.IOException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import okhttp3.Address;
import okhttp3.CertificatePinner;
import okhttp3.Connection;
import okhttp3.Handshake;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Route;
import p090cr.ECK8f;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class U080F extends Oq.U080F.RFQ3AA8 implements Connection, Mq.LNd998w.MY3jR {
    public static final MY3jR sMxPLer = new MY3jR(null);
    public long bsO5Vo;
    public final Socket dUI84;
    public final Kq.LNd998w eLbhX59K;
    public final Route ivfTYNl;
    public int jAM6dcNA;
    public boolean mTWLV;
    public final List n84TFkA9;
    public final Handshake oZ7qYn;
    public final Socket osx7Pl0E;
    public int oyaOvpOs;
    public final int q1ORKN;
    public final p090cr.XbU7b qLLw0g;
    public int rJCQt16;
    public final Protocol rjljd6i;
    public int rtsRj;
    public final XbU7b uTIfLNK0;
    public Oq.U080F uYRSwDm;
    public boolean yxejkub;
    public final VI3TfJlk zDWsfFRp;
    public final p090cr.W7Cnq5 zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class AAnYcst extends Xq.GU39Hcg.LNd998w {
        public final /* synthetic */ GU39Hcg zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(GU39Hcg gU39Hcg, p090cr.W7Cnq5 w7Cnq5, p090cr.XbU7b xbU7b) {
            super(true, w7Cnq5, xbU7b);
            this.zYD7SXW6 = gU39Hcg;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.zYD7SXW6.aXYSYCVY(-1L, true, true, null);
        }

        @Override // Xq.GU39Hcg.LNd998w
        public void eszJ2B0a() {
            this.zYD7SXW6.zDWsfFRp();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public U080F(Kq.LNd998w taskRunner, VI3TfJlk connectionPool, Route route, Socket rawSocket, Socket socket, Handshake handshake, Protocol protocol, p090cr.W7Cnq5 source, p090cr.XbU7b sink, int i10, XbU7b connectionListener) {
        Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
        Intrinsics.checkNotNullParameter(connectionPool, "connectionPool");
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(rawSocket, "rawSocket");
        Intrinsics.checkNotNullParameter(socket, "socket");
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(sink, "sink");
        Intrinsics.checkNotNullParameter(connectionListener, "connectionListener");
        this.eLbhX59K = taskRunner;
        this.zDWsfFRp = connectionPool;
        this.ivfTYNl = route;
        this.osx7Pl0E = rawSocket;
        this.dUI84 = socket;
        this.oZ7qYn = handshake;
        this.rjljd6i = protocol;
        this.zPJpxWz = source;
        this.qLLw0g = sink;
        this.q1ORKN = i10;
        this.uTIfLNK0 = connectionListener;
        this.oyaOvpOs = 1;
        this.n84TFkA9 = new ArrayList();
        this.bsO5Vo = LongCompanionObject.MAX_VALUE;
    }

    @Override // Oq.U080F.RFQ3AA8
    public void aXYSYCVY(Oq.Jg4Z0Io9 stream) {
        Intrinsics.checkNotNullParameter(stream, "stream");
        stream.ivfTYNl(Oq.AAnYcst.REFUSED_STREAM, null);
    }

    public final void bsO5Vo(boolean z10) {
        this.yxejkub = z10;
    }

    public final void c1pvtY() throws SocketException {
        this.dUI84.setSoTimeout(0);
        Object obj = this.uTIfLNK0;
        Oq.RFQ3AA8 rfq3aa8 = obj instanceof Oq.RFQ3AA8 ? (Oq.RFQ3AA8) obj : null;
        if (rfq3aa8 == null) {
            rfq3aa8 = Oq.RFQ3AA8.MY3jR.eszJ2B0a;
        }
        Oq.U080F u080fEszJ2B0a = new Oq.U080F.MY3jR(true, this.eLbhX59K).rtsRj(this.dUI84, osx7Pl0E().address().url().host(), this.zPJpxWz, this.qLLw0g).uTIfLNK0(this).uYRSwDm(this.q1ORKN).aXYSYCVY(rfq3aa8).eszJ2B0a();
        this.uYRSwDm = u080fEszJ2B0a;
        this.oyaOvpOs = Oq.U080F.hPPIn.eszJ2B0a().zDWsfFRp();
        Oq.U080F.jAMNa31d(u080fEszJ2B0a, false, 1, null);
    }

    @Override // Mq.LNd998w.MY3jR
    public void cancel() {
        Hq.Lx1jI.rjljd6i(this.osx7Pl0E);
    }

    public final void dUI84(OkHttpClient client, Route failedRoute, IOException failure) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(failedRoute, "failedRoute");
        Intrinsics.checkNotNullParameter(failure, "failure");
        if (failedRoute.proxy().type() != Proxy.Type.DIRECT) {
            Address address = failedRoute.address();
            address.proxySelector().connectFailed(address.url().uri(), failedRoute.proxy().address(), failure);
        }
        client.getRouteDatabase().aXYSYCVY(failedRoute);
    }

    public final boolean eImdmIyv(HttpUrl httpUrl) {
        Handshake handshake;
        if (!Hq.Lx1jI.aXYSYCVY || Thread.holdsLock(this)) {
            HttpUrl httpUrlUrl = osx7Pl0E().address().url();
            if (httpUrl.port() != httpUrlUrl.port()) {
                return false;
            }
            if (Intrinsics.areEqual(httpUrl.host(), httpUrlUrl.host())) {
                return true;
            }
            return (this.mTWLV || (handshake = this.oZ7qYn) == null || !ivfTYNl(httpUrl, handshake)) ? false : true;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
    }

    @Override // Mq.LNd998w.MY3jR
    public void eLbhX59K(SFMiYa call, IOException iOException) {
        boolean z10;
        Intrinsics.checkNotNullParameter(call, "call");
        synchronized (this) {
            try {
                z10 = false;
                if (iOException instanceof IMpOqqn) {
                    if (((IMpOqqn) iOException).errorCode == Oq.AAnYcst.REFUSED_STREAM) {
                        int i10 = this.rtsRj + 1;
                        this.rtsRj = i10;
                        if (i10 > 1) {
                            z10 = !this.yxejkub;
                            this.yxejkub = true;
                            this.rJCQt16++;
                        }
                    } else if (((IMpOqqn) iOException).errorCode != Oq.AAnYcst.CANCEL || !call.isCanceled()) {
                        z10 = !this.yxejkub;
                        this.yxejkub = true;
                        this.rJCQt16++;
                    }
                } else if (!mTWLV() || (iOException instanceof Oq.MY3jR)) {
                    z10 = !this.yxejkub;
                    this.yxejkub = true;
                    if (this.jAM6dcNA == 0) {
                        if (iOException != null) {
                            dUI84(call.rjljd6i(), osx7Pl0E(), iOException);
                        }
                        this.rJCQt16++;
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z10) {
            this.uTIfLNK0.oZ7qYn(this);
        }
    }

    @Override // Oq.U080F.RFQ3AA8
    public void eszJ2B0a(Oq.U080F connection, RkdvoZ settings) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        Intrinsics.checkNotNullParameter(settings, "settings");
        synchronized (this) {
            try {
                int i10 = this.oyaOvpOs;
                int iZDWsfFRp = settings.zDWsfFRp();
                this.oyaOvpOs = iZDWsfFRp;
                if (iZDWsfFRp < i10) {
                    this.zDWsfFRp.uTIfLNK0(osx7Pl0E().address());
                } else if (iZDWsfFRp > i10) {
                    this.zDWsfFRp.qLLw0g();
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // okhttp3.Connection
    public Handshake handshake() {
        return this.oZ7qYn;
    }

    public final boolean ivfTYNl(HttpUrl httpUrl, Handshake handshake) {
        List<Certificate> listPeerCertificates = handshake.peerCertificates();
        if (!listPeerCertificates.isEmpty()) {
            Vq.LNd998w lNd998w = Vq.LNd998w.eszJ2B0a;
            String strHost = httpUrl.host();
            Certificate certificate = listPeerCertificates.get(0);
            Intrinsics.checkNotNull(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            if (lNd998w.ivfTYNl(strHost, (X509Certificate) certificate)) {
                return true;
            }
        }
        return false;
    }

    public final Xq.GU39Hcg.LNd998w jAM6dcNA(GU39Hcg exchange) throws SocketException {
        Intrinsics.checkNotNullParameter(exchange, "exchange");
        this.dUI84.setSoTimeout(0);
        zDWsfFRp();
        return new AAnYcst(exchange, this.zPJpxWz, this.qLLw0g);
    }

    public final boolean mTWLV() {
        return this.uYRSwDm != null;
    }

    public final void n84TFkA9(long j10) {
        this.bsO5Vo = j10;
    }

    public final List oZ7qYn() {
        return this.n84TFkA9;
    }

    @Override // Mq.LNd998w.MY3jR
    public Route osx7Pl0E() {
        return this.ivfTYNl;
    }

    public final boolean oyaOvpOs(List list) {
        List<Route> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        for (Route route : list2) {
            Proxy.Type type = route.proxy().type();
            Proxy.Type type2 = Proxy.Type.DIRECT;
            if (type == type2 && osx7Pl0E().proxy().type() == type2 && Intrinsics.areEqual(osx7Pl0E().socketAddress(), route.socketAddress())) {
                return true;
            }
        }
        return false;
    }

    @Override // okhttp3.Connection
    public Protocol protocol() {
        return this.rjljd6i;
    }

    public final int q1ORKN() {
        return this.rJCQt16;
    }

    public final boolean qLLw0g() {
        return this.yxejkub;
    }

    public final Mq.LNd998w rJCQt16(OkHttpClient client, Mq.GU39Hcg chain) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(chain, "chain");
        Socket socket = this.dUI84;
        p090cr.W7Cnq5 w7Cnq5 = this.zPJpxWz;
        p090cr.XbU7b xbU7b = this.qLLw0g;
        Oq.U080F u080f = this.uYRSwDm;
        if (u080f != null) {
            return new Oq.AXWzg4r(client, this, chain, u080f);
        }
        socket.setSoTimeout(chain.readTimeoutMillis());
        ECK8f eCK8fTimeout = w7Cnq5.timeout();
        long jOsx7Pl0E = chain.osx7Pl0E();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        eCK8fTimeout.oZ7qYn(jOsx7Pl0E, timeUnit);
        xbU7b.timeout().oZ7qYn(chain.oZ7qYn(), timeUnit);
        return new Nq.AAnYcst(client, this, w7Cnq5, xbU7b);
    }

    public final XbU7b rjljd6i() {
        return this.uTIfLNK0;
    }

    @Override // okhttp3.Connection
    public Route route() {
        return osx7Pl0E();
    }

    public final void rtsRj() {
        synchronized (this) {
            this.mTWLV = true;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void sMxPLer() throws SocketException {
        this.bsO5Vo = System.nanoTime();
        Protocol protocol = this.rjljd6i;
        if (protocol == Protocol.HTTP_2 || protocol == Protocol.H2_PRIOR_KNOWLEDGE) {
            c1pvtY();
        }
    }

    @Override // okhttp3.Connection
    public Socket socket() {
        return this.dUI84;
    }

    public String toString() {
        Object objCipherSuite;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Connection{");
        sb2.append(osx7Pl0E().address().url().host());
        sb2.append(':');
        sb2.append(osx7Pl0E().address().url().port());
        sb2.append(", proxy=");
        sb2.append(osx7Pl0E().proxy());
        sb2.append(" hostAddress=");
        sb2.append(osx7Pl0E().socketAddress());
        sb2.append(" cipherSuite=");
        Handshake handshake = this.oZ7qYn;
        if (handshake == null || (objCipherSuite = handshake.cipherSuite()) == null) {
            objCipherSuite = "none";
        }
        sb2.append(objCipherSuite);
        sb2.append(" protocol=");
        sb2.append(this.rjljd6i);
        sb2.append('}');
        return sb2.toString();
    }

    public final void uTIfLNK0() {
        synchronized (this) {
            this.jAM6dcNA++;
        }
    }

    public final boolean uYRSwDm(Address address, List list) {
        Intrinsics.checkNotNullParameter(address, "address");
        if (Hq.Lx1jI.aXYSYCVY && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        if (this.n84TFkA9.size() >= this.oyaOvpOs || this.yxejkub || !osx7Pl0E().address().equalsNonHost$okhttp(address)) {
            return false;
        }
        if (Intrinsics.areEqual(address.url().host(), route().address().url().host())) {
            return true;
        }
        if (this.uYRSwDm == null || list == null || !oyaOvpOs(list) || address.hostnameVerifier() != Vq.LNd998w.eszJ2B0a || !eImdmIyv(address.url())) {
            return false;
        }
        try {
            CertificatePinner certificatePinner = address.certificatePinner();
            Intrinsics.checkNotNull(certificatePinner);
            String strHost = address.url().host();
            Handshake handshake = handshake();
            Intrinsics.checkNotNull(handshake);
            certificatePinner.check(strHost, handshake.peerCertificates());
            return true;
        } catch (SSLPeerUnverifiedException unused) {
            return false;
        }
    }

    public final boolean yxejkub(boolean z10) {
        long j10;
        if (Hq.Lx1jI.aXYSYCVY && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        long jNanoTime = System.nanoTime();
        if (this.osx7Pl0E.isClosed() || this.dUI84.isClosed() || this.dUI84.isInputShutdown() || this.dUI84.isOutputShutdown()) {
            return false;
        }
        Oq.U080F u080f = this.uYRSwDm;
        if (u080f != null) {
            return u080f.aB0u11(jNanoTime);
        }
        synchronized (this) {
            j10 = jNanoTime - this.bsO5Vo;
        }
        if (j10 < 10000000000L || !z10) {
            return true;
        }
        return Hq.Lx1jI.uYRSwDm(this.dUI84, this.zPJpxWz);
    }

    @Override // Mq.LNd998w.MY3jR
    public void zDWsfFRp() {
        synchronized (this) {
            this.yxejkub = true;
            Unit unit = Unit.INSTANCE;
        }
        this.uTIfLNK0.oZ7qYn(this);
    }

    public final long zPJpxWz() {
        return this.bsO5Vo;
    }
}
