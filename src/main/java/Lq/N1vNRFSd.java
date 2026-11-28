package Lq;

import java.io.IOException;
import java.net.ConnectException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.UnknownServiceException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Address;
import okhttp3.CertificatePinner;
import okhttp3.ConnectionSpec;
import okhttp3.Handshake;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.Route;
import p090cr.ECK8f;
import p090cr.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class N1vNRFSd implements JmXmcSi.AAnYcst, Mq.LNd998w.MY3jR {
    public static final MY3jR eImdmIyv = new MY3jR(null);
    public final VI3TfJlk aXYSYCVY;
    public p090cr.W7Cnq5 bsO5Vo;
    public U080F c1pvtY;
    public final int dUI84;
    public final int eLbhX59K;
    public final Kq.LNd998w eszJ2B0a;
    public final int ivfTYNl;
    public Socket jAM6dcNA;
    public final boolean mTWLV;
    public Protocol n84TFkA9;
    public final boolean oZ7qYn;
    public final int osx7Pl0E;
    public Handshake oyaOvpOs;
    public final List q1ORKN;
    public final Route qLLw0g;
    public volatile boolean rJCQt16;
    public final W7Cnq5 rjljd6i;
    public Socket rtsRj;
    public p090cr.XbU7b sMxPLer;
    public final int uTIfLNK0;
    public final Request uYRSwDm;
    public final int yxejkub;
    public final int zDWsfFRp;
    public final Gyx10a zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Proxy.Type.values().length];
            try {
                iArr[Proxy.Type.DIRECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Proxy.Type.HTTP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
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

    public N1vNRFSd(Kq.LNd998w taskRunner, VI3TfJlk connectionPool, int i10, int i11, int i12, int i13, int i14, boolean z10, W7Cnq5 user, Gyx10a routePlanner, Route route, List list, int i15, Request request, int i16, boolean z11) {
        Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
        Intrinsics.checkNotNullParameter(connectionPool, "connectionPool");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(routePlanner, "routePlanner");
        Intrinsics.checkNotNullParameter(route, "route");
        this.eszJ2B0a = taskRunner;
        this.aXYSYCVY = connectionPool;
        this.eLbhX59K = i10;
        this.zDWsfFRp = i11;
        this.ivfTYNl = i12;
        this.osx7Pl0E = i13;
        this.dUI84 = i14;
        this.oZ7qYn = z10;
        this.rjljd6i = user;
        this.zPJpxWz = routePlanner;
        this.qLLw0g = route;
        this.q1ORKN = list;
        this.uTIfLNK0 = i15;
        this.uYRSwDm = request;
        this.yxejkub = i16;
        this.mTWLV = z11;
    }

    public static /* synthetic */ N1vNRFSd rJCQt16(N1vNRFSd n1vNRFSd, int i10, Request request, int i11, boolean z10, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = n1vNRFSd.uTIfLNK0;
        }
        if ((i12 & 2) != 0) {
            request = n1vNRFSd.uYRSwDm;
        }
        if ((i12 & 4) != 0) {
            i11 = n1vNRFSd.yxejkub;
        }
        if ((i12 & 8) != 0) {
            z10 = n1vNRFSd.mTWLV;
        }
        return n1vNRFSd.mTWLV(i10, request, i11, z10);
    }

    public static final List uTIfLNK0(CertificatePinner certificatePinner, Handshake handshake, Address address) {
        Vq.RFQ3AA8 certificateChainCleaner = certificatePinner.getCertificateChainCleaner();
        Intrinsics.checkNotNull(certificateChainCleaner);
        return certificateChainCleaner.eszJ2B0a(handshake.peerCertificates(), address.url().host());
    }

    public static final List uYRSwDm(Handshake handshake) {
        List<Certificate> listPeerCertificates = handshake.peerCertificates();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listPeerCertificates, 10));
        for (Certificate certificate : listPeerCertificates) {
            Intrinsics.checkNotNull(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            arrayList.add((X509Certificate) certificate);
        }
        return arrayList;
    }

    @Override // Lq.JmXmcSi.AAnYcst
    public U080F aXYSYCVY() {
        this.rjljd6i.n84TFkA9(osx7Pl0E());
        U080F u080f = this.c1pvtY;
        Intrinsics.checkNotNull(u080f);
        this.rjljd6i.mTWLV(u080f, osx7Pl0E());
        O5Z56VT6 o5z56vt6Q1ORKN = this.zPJpxWz.q1ORKN(this, this.q1ORKN);
        if (o5z56vt6Q1ORKN != null) {
            return o5z56vt6Q1ORKN.oZ7qYn();
        }
        synchronized (u080f) {
            this.aXYSYCVY.zPJpxWz(u080f);
            this.rjljd6i.zPJpxWz(u080f);
            Unit unit = Unit.INSTANCE;
        }
        this.rjljd6i.uTIfLNK0(u080f);
        this.rjljd6i.zDWsfFRp(u080f);
        return u080f;
    }

    @Override // Lq.JmXmcSi.AAnYcst
    public void cancel() {
        this.rJCQt16 = true;
        Socket socket = this.jAM6dcNA;
        if (socket != null) {
            Hq.Lx1jI.rjljd6i(socket);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a7  */
    @Override // Lq.JmXmcSi.AAnYcst
    public JmXmcSi.MY3jR dUI84() throws Throwable {
        N1vNRFSd n1vNRFSd;
        Socket socket;
        Socket socket2;
        if (this.jAM6dcNA != null) {
            throw new IllegalStateException("TCP already connected");
        }
        this.rjljd6i.eszJ2B0a(this);
        boolean z10 = false;
        try {
            this.rjljd6i.sMxPLer(osx7Pl0E());
            qLLw0g();
            z10 = true;
            n1vNRFSd = this;
            try {
                try {
                    JmXmcSi.MY3jR mY3jR = new JmXmcSi.MY3jR(n1vNRFSd, null, null, 6, null);
                    n1vNRFSd.rjljd6i.bsO5Vo(this);
                    return mY3jR;
                } catch (Throwable th2) {
                    th = th2;
                    n1vNRFSd.rjljd6i.bsO5Vo(this);
                    if (!z10 && (socket = n1vNRFSd.jAM6dcNA) != null) {
                        Hq.Lx1jI.rjljd6i(socket);
                    }
                    throw th;
                }
            } catch (IOException e10) {
                e = e10;
                IOException iOException = e;
                if (osx7Pl0E().address().proxy() == null && osx7Pl0E().proxy().type() != Proxy.Type.DIRECT) {
                    osx7Pl0E().address().proxySelector().connectFailed(osx7Pl0E().address().url().uri(), osx7Pl0E().proxy().address(), iOException);
                }
                n1vNRFSd.rjljd6i.uYRSwDm(osx7Pl0E(), null, iOException);
                N1vNRFSd n1vNRFSd2 = n1vNRFSd;
                try {
                    JmXmcSi.MY3jR mY3jR2 = new JmXmcSi.MY3jR(n1vNRFSd2, null, iOException, 2, null);
                    n1vNRFSd.rjljd6i.bsO5Vo(this);
                    if (!z10 && (socket2 = n1vNRFSd.jAM6dcNA) != null) {
                        Hq.Lx1jI.rjljd6i(socket2);
                    }
                    return mY3jR2;
                } catch (Throwable th3) {
                    th = th3;
                    n1vNRFSd = n1vNRFSd2;
                    n1vNRFSd.rjljd6i.bsO5Vo(this);
                    if (!z10) {
                        Hq.Lx1jI.rjljd6i(socket);
                    }
                    throw th;
                }
            }
        } catch (IOException e11) {
            e = e11;
            n1vNRFSd = this;
        } catch (Throwable th4) {
            th = th4;
            n1vNRFSd = this;
            n1vNRFSd.rjljd6i.bsO5Vo(this);
            if (!z10) {
                Hq.Lx1jI.rjljd6i(socket);
            }
            throw th;
        }
    }

    @Override // Mq.LNd998w.MY3jR
    public void eLbhX59K(SFMiYa call, IOException iOException) {
        Intrinsics.checkNotNullParameter(call, "call");
    }

    @Override // Lq.JmXmcSi.AAnYcst
    public boolean eszJ2B0a() {
        return this.n84TFkA9 != null;
    }

    /* JADX WARN: Code duplicated, block: B:75:0x0195  */
    /* JADX WARN: Code duplicated, block: B:77:0x0199  */
    @Override // Lq.JmXmcSi.AAnYcst
    public JmXmcSi.MY3jR ivfTYNl() throws Throwable {
        N1vNRFSd n1vNRFSdOyaOvpOs;
        Socket socket;
        N1vNRFSd n1vNRFSd;
        p090cr.W7Cnq5 w7Cnq5;
        Socket socket2 = this.jAM6dcNA;
        if (socket2 == null) {
            throw new IllegalArgumentException("TCP not connected");
        }
        if (eszJ2B0a()) {
            throw new IllegalStateException("already connected");
        }
        List<ConnectionSpec> listConnectionSpecs = osx7Pl0E().address().connectionSpecs();
        this.rjljd6i.eszJ2B0a(this);
        N1vNRFSd n1vNRFSd2 = null;
        boolean z10 = false;
        try {
            try {
                if (this.uYRSwDm != null) {
                    JmXmcSi.MY3jR mY3jRYxejkub = yxejkub();
                    if (mY3jRYxejkub.eLbhX59K() != null || mY3jRYxejkub.ivfTYNl() != null) {
                        this.rjljd6i.bsO5Vo(this);
                        Socket socket3 = this.rtsRj;
                        if (socket3 != null) {
                            Hq.Lx1jI.rjljd6i(socket3);
                        }
                        Hq.Lx1jI.rjljd6i(socket2);
                        return mY3jRYxejkub;
                    }
                }
                if (osx7Pl0E().address().sslSocketFactory() != null) {
                    p090cr.W7Cnq5 w7Cnq6 = this.bsO5Vo;
                    if (w7Cnq6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("source");
                        w7Cnq6 = null;
                    }
                    if (w7Cnq6.zDWsfFRp().d3penA()) {
                        p090cr.XbU7b xbU7b = this.sMxPLer;
                        if (xbU7b == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("sink");
                            xbU7b = null;
                        }
                        if (xbU7b.zDWsfFRp().d3penA()) {
                            this.rjljd6i.qLLw0g();
                            Socket socketCreateSocket = osx7Pl0E().address().sslSocketFactory().createSocket(socket2, osx7Pl0E().address().url().host(), osx7Pl0E().address().url().port(), true);
                            Intrinsics.checkNotNull(socketCreateSocket, "null cannot be cast to non-null type javax.net.ssl.SSLSocket");
                            SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
                            N1vNRFSd n1vNRFSdN84TFkA9 = n84TFkA9(listConnectionSpecs, sSLSocket);
                            ConnectionSpec connectionSpec = listConnectionSpecs.get(n1vNRFSdN84TFkA9.yxejkub);
                            n1vNRFSdOyaOvpOs = n1vNRFSdN84TFkA9.oyaOvpOs(listConnectionSpecs, sSLSocket);
                            try {
                                connectionSpec.apply$okhttp(sSLSocket, n1vNRFSdN84TFkA9.mTWLV);
                                q1ORKN(sSLSocket, connectionSpec);
                                this.rjljd6i.rtsRj(this.oyaOvpOs);
                                n1vNRFSd = n1vNRFSdOyaOvpOs;
                            } catch (IOException e10) {
                                e = e10;
                                this.rjljd6i.uYRSwDm(osx7Pl0E(), null, e);
                                if (this.oZ7qYn && NUIvmoc.eszJ2B0a(e)) {
                                    n1vNRFSd2 = n1vNRFSdOyaOvpOs;
                                }
                                JmXmcSi.MY3jR mY3jR = new JmXmcSi.MY3jR(this, n1vNRFSd2, e);
                                this.rjljd6i.bsO5Vo(this);
                                if (!z10) {
                                    socket = this.rtsRj;
                                    if (socket != null) {
                                        Hq.Lx1jI.rjljd6i(socket);
                                    }
                                    Hq.Lx1jI.rjljd6i(socket2);
                                }
                                return mY3jR;
                            }
                        }
                    }
                    throw new IOException("TLS tunnel buffered too many bytes!");
                }
                this.rtsRj = socket2;
                List<Protocol> listProtocols = osx7Pl0E().address().protocols();
                Protocol protocol = Protocol.H2_PRIOR_KNOWLEDGE;
                if (!listProtocols.contains(protocol)) {
                    protocol = Protocol.HTTP_1_1;
                }
                this.n84TFkA9 = protocol;
                n1vNRFSd = null;
                try {
                    Kq.LNd998w lNd998w = this.eszJ2B0a;
                    VI3TfJlk vI3TfJlk = this.aXYSYCVY;
                    Route routeOsx7Pl0E = osx7Pl0E();
                    Socket socket4 = this.rtsRj;
                    Intrinsics.checkNotNull(socket4);
                    Handshake handshake = this.oyaOvpOs;
                    Protocol protocol2 = this.n84TFkA9;
                    Intrinsics.checkNotNull(protocol2);
                    p090cr.W7Cnq5 w7Cnq7 = this.bsO5Vo;
                    if (w7Cnq7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("source");
                        w7Cnq5 = null;
                    } else {
                        w7Cnq5 = w7Cnq7;
                    }
                    p090cr.XbU7b xbU7b2 = this.sMxPLer;
                    if (xbU7b2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("sink");
                        xbU7b2 = null;
                    }
                    U080F u080f = new U080F(lNd998w, vI3TfJlk, routeOsx7Pl0E, socket2, socket4, handshake, protocol2, w7Cnq5, xbU7b2, this.dUI84, this.aXYSYCVY.osx7Pl0E());
                    this.c1pvtY = u080f;
                    u080f.sMxPLer();
                    this.rjljd6i.eLbhX59K(osx7Pl0E(), this.n84TFkA9);
                    try {
                        JmXmcSi.MY3jR mY3jR2 = new JmXmcSi.MY3jR(this, null, null, 6, null);
                        this.rjljd6i.bsO5Vo(this);
                        return mY3jR2;
                    } catch (IOException e11) {
                        e = e11;
                        n1vNRFSdOyaOvpOs = n1vNRFSd;
                        z10 = true;
                        this.rjljd6i.uYRSwDm(osx7Pl0E(), null, e);
                        if (this.oZ7qYn) {
                            n1vNRFSd2 = n1vNRFSdOyaOvpOs;
                        }
                        JmXmcSi.MY3jR mY3jR3 = new JmXmcSi.MY3jR(this, n1vNRFSd2, e);
                        this.rjljd6i.bsO5Vo(this);
                        if (!z10) {
                            socket = this.rtsRj;
                            if (socket != null) {
                                Hq.Lx1jI.rjljd6i(socket);
                            }
                            Hq.Lx1jI.rjljd6i(socket2);
                        }
                        return mY3jR3;
                    } catch (Throwable th2) {
                        th = th2;
                        z10 = true;
                        this.rjljd6i.bsO5Vo(this);
                        if (!z10) {
                            Socket socket5 = this.rtsRj;
                            if (socket5 != null) {
                                Hq.Lx1jI.rjljd6i(socket5);
                            }
                            Hq.Lx1jI.rjljd6i(socket2);
                        }
                        throw th;
                    }
                } catch (IOException e12) {
                    e = e12;
                    n1vNRFSdOyaOvpOs = n1vNRFSd;
                }
            } catch (IOException e13) {
                e = e13;
                n1vNRFSdOyaOvpOs = null;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final Request jAM6dcNA() throws IOException {
        Request request = this.uYRSwDm;
        Intrinsics.checkNotNull(request);
        String str = "CONNECT " + Hq.Lx1jI.eImdmIyv(osx7Pl0E().address().url(), true) + " HTTP/1.1";
        while (true) {
            p090cr.W7Cnq5 w7Cnq5 = this.bsO5Vo;
            if (w7Cnq5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("source");
                w7Cnq5 = null;
            }
            p090cr.XbU7b xbU7b = this.sMxPLer;
            if (xbU7b == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sink");
                xbU7b = null;
            }
            Nq.AAnYcst aAnYcst = new Nq.AAnYcst(null, this, w7Cnq5, xbU7b);
            p090cr.W7Cnq5 w7Cnq6 = this.bsO5Vo;
            if (w7Cnq6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("source");
                w7Cnq6 = null;
            }
            ECK8f timeout = w7Cnq6.getTimeout();
            long j10 = this.eLbhX59K;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            timeout.oZ7qYn(j10, timeUnit);
            p090cr.XbU7b xbU7b2 = this.sMxPLer;
            if (xbU7b2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sink");
                xbU7b2 = null;
            }
            xbU7b2.timeout().oZ7qYn(this.zDWsfFRp, timeUnit);
            aAnYcst.wtGiK9b(request.headers(), str);
            aAnYcst.zDWsfFRp();
            Response.Builder builderOZ7qYn = aAnYcst.oZ7qYn(false);
            Intrinsics.checkNotNull(builderOZ7qYn);
            Response responseBuild = builderOZ7qYn.request(request).build();
            aAnYcst.nyeBEo(responseBuild);
            int iCode = responseBuild.code();
            if (iCode == 200) {
                return null;
            }
            if (iCode != 407) {
                throw new IOException("Unexpected response code for CONNECT: " + responseBuild.code());
            }
            Request requestAuthenticate = osx7Pl0E().address().proxyAuthenticator().authenticate(osx7Pl0E(), responseBuild);
            if (requestAuthenticate == null) {
                throw new IOException("Failed to authenticate with proxy");
            }
            if (StringsKt.equals(p497q7.SFMiYa.CLOSE_ACTION, Response.header$default(responseBuild, "Connection", null, 2, null), true)) {
                return requestAuthenticate;
            }
            request = requestAuthenticate;
        }
    }

    public final N1vNRFSd mTWLV(int i10, Request request, int i11, boolean z10) {
        return new N1vNRFSd(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, this.dUI84, this.oZ7qYn, this.rjljd6i, this.zPJpxWz, osx7Pl0E(), this.q1ORKN, i10, request, i11, z10);
    }

    public final N1vNRFSd n84TFkA9(List connectionSpecs, SSLSocket sslSocket) throws UnknownServiceException {
        Intrinsics.checkNotNullParameter(connectionSpecs, "connectionSpecs");
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        if (this.yxejkub != -1) {
            return this;
        }
        N1vNRFSd n1vNRFSdOyaOvpOs = oyaOvpOs(connectionSpecs, sslSocket);
        if (n1vNRFSdOyaOvpOs != null) {
            return n1vNRFSdOyaOvpOs;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Unable to find acceptable protocols. isFallback=");
        sb2.append(this.mTWLV);
        sb2.append(", modes=");
        sb2.append(connectionSpecs);
        sb2.append(", supported protocols=");
        String[] enabledProtocols = sslSocket.getEnabledProtocols();
        Intrinsics.checkNotNull(enabledProtocols);
        String string = Arrays.toString(enabledProtocols);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        sb2.append(string);
        throw new UnknownServiceException(sb2.toString());
    }

    @Override // Mq.LNd998w.MY3jR
    public Route osx7Pl0E() {
        return this.qLLw0g;
    }

    public final N1vNRFSd oyaOvpOs(List connectionSpecs, SSLSocket sslSocket) {
        Intrinsics.checkNotNullParameter(connectionSpecs, "connectionSpecs");
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        int i10 = this.yxejkub + 1;
        int size = connectionSpecs.size();
        for (int i11 = i10; i11 < size; i11++) {
            if (((ConnectionSpec) connectionSpecs.get(i11)).isCompatible(sslSocket)) {
                return rJCQt16(this, 0, null, i11, this.yxejkub != -1, 3, null);
            }
        }
        return null;
    }

    public final void q1ORKN(SSLSocket sSLSocket, ConnectionSpec connectionSpec) {
        final Address address = osx7Pl0E().address();
        try {
            if (connectionSpec.supportsTlsExtensions()) {
                okhttp3.internal.platform.RFQ3AA8.eszJ2B0a.ivfTYNl().osx7Pl0E(sSLSocket, address.url().host(), address.protocols());
            }
            sSLSocket.startHandshake();
            SSLSession session = sSLSocket.getSession();
            Handshake.Companion companion = Handshake.INSTANCE;
            Intrinsics.checkNotNull(session);
            final Handshake handshake = companion.get(session);
            HostnameVerifier hostnameVerifier = address.hostnameVerifier();
            Intrinsics.checkNotNull(hostnameVerifier);
            if (hostnameVerifier.verify(address.url().host(), session)) {
                final CertificatePinner certificatePinner = address.certificatePinner();
                Intrinsics.checkNotNull(certificatePinner);
                final Handshake handshake2 = new Handshake(handshake.tlsVersion(), handshake.cipherSuite(), handshake.localCertificates(), new Function0() { // from class: Lq.RFQ3AA8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return N1vNRFSd.uTIfLNK0(certificatePinner, handshake, address);
                    }
                });
                this.oyaOvpOs = handshake2;
                certificatePinner.check$okhttp(address.url().host(), new Function0() { // from class: Lq.LNd998w
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return N1vNRFSd.uYRSwDm(handshake2);
                    }
                });
                String strRjljd6i = connectionSpec.supportsTlsExtensions() ? okhttp3.internal.platform.RFQ3AA8.eszJ2B0a.ivfTYNl().rjljd6i(sSLSocket) : null;
                this.rtsRj = sSLSocket;
                this.bsO5Vo = ZKBAd.eLbhX59K(ZKBAd.qLLw0g(sSLSocket));
                this.sMxPLer = ZKBAd.aXYSYCVY(ZKBAd.dUI84(sSLSocket));
                this.n84TFkA9 = strRjljd6i != null ? Protocol.INSTANCE.get(strRjljd6i) : Protocol.HTTP_1_1;
                okhttp3.internal.platform.RFQ3AA8.eszJ2B0a.ivfTYNl().eLbhX59K(sSLSocket);
                return;
            }
            List<Certificate> listPeerCertificates = handshake.peerCertificates();
            if (listPeerCertificates.isEmpty()) {
                throw new SSLPeerUnverifiedException("Hostname " + address.url().host() + " not verified (no certificates)");
            }
            Certificate certificate = listPeerCertificates.get(0);
            Intrinsics.checkNotNull(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            X509Certificate x509Certificate = (X509Certificate) certificate;
            throw new SSLPeerUnverifiedException(StringsKt.trimMargin$default("\n            |Hostname " + address.url().host() + " not verified:\n            |    certificate: " + CertificatePinner.INSTANCE.pin(x509Certificate) + "\n            |    DN: " + x509Certificate.getSubjectDN().getName() + "\n            |    subjectAltNames: " + Vq.LNd998w.eszJ2B0a.eszJ2B0a(x509Certificate) + "\n            ", null, 1, null));
        } catch (Throwable th2) {
            okhttp3.internal.platform.RFQ3AA8.eszJ2B0a.ivfTYNl().eLbhX59K(sSLSocket);
            Hq.Lx1jI.rjljd6i(sSLSocket);
            throw th2;
        }
    }

    public final void qLLw0g() throws IOException {
        Socket socketCreateSocket;
        Proxy.Type type = osx7Pl0E().proxy().type();
        int i10 = type == null ? -1 : AAnYcst.eszJ2B0a[type.ordinal()];
        if (i10 == 1 || i10 == 2) {
            socketCreateSocket = osx7Pl0E().address().socketFactory().createSocket();
            Intrinsics.checkNotNull(socketCreateSocket);
        } else {
            socketCreateSocket = new Socket(osx7Pl0E().proxy());
        }
        this.jAM6dcNA = socketCreateSocket;
        if (this.rJCQt16) {
            throw new IOException("canceled");
        }
        socketCreateSocket.setSoTimeout(this.osx7Pl0E);
        try {
            okhttp3.internal.platform.RFQ3AA8.eszJ2B0a.ivfTYNl().dUI84(socketCreateSocket, osx7Pl0E().socketAddress(), this.ivfTYNl);
            try {
                this.bsO5Vo = ZKBAd.eLbhX59K(ZKBAd.qLLw0g(socketCreateSocket));
                this.sMxPLer = ZKBAd.aXYSYCVY(ZKBAd.dUI84(socketCreateSocket));
            } catch (NullPointerException e10) {
                if (Intrinsics.areEqual(e10.getMessage(), "throw with null exception")) {
                    throw new IOException(e10);
                }
            }
        } catch (ConnectException e11) {
            ConnectException connectException = new ConnectException("Failed to connect to " + osx7Pl0E().socketAddress());
            connectException.initCause(e11);
            throw connectException;
        }
    }

    @Override // Lq.JmXmcSi.AAnYcst
    public JmXmcSi.AAnYcst retry() {
        return new N1vNRFSd(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, this.dUI84, this.oZ7qYn, this.rjljd6i, this.zPJpxWz, osx7Pl0E(), this.q1ORKN, this.uTIfLNK0, this.uYRSwDm, this.yxejkub, this.mTWLV);
    }

    public final List rtsRj() {
        return this.q1ORKN;
    }

    public final JmXmcSi.MY3jR yxejkub() throws IOException {
        Request requestJAM6dcNA = jAM6dcNA();
        if (requestJAM6dcNA == null) {
            return new JmXmcSi.MY3jR(this, null, null, 6, null);
        }
        Socket socket = this.jAM6dcNA;
        if (socket != null) {
            Hq.Lx1jI.rjljd6i(socket);
        }
        int i10 = this.uTIfLNK0 + 1;
        if (i10 < 21) {
            this.rjljd6i.eLbhX59K(osx7Pl0E(), null);
            return new JmXmcSi.MY3jR(this, rJCQt16(this, i10, requestJAM6dcNA, 0, false, 12, null), null, 4, null);
        }
        ProtocolException protocolException = new ProtocolException("Too many tunnel connections attempted: 21");
        this.rjljd6i.uYRSwDm(osx7Pl0E(), null, protocolException);
        return new JmXmcSi.MY3jR(this, null, protocolException, 2, null);
    }

    public final void zPJpxWz() {
        Socket socket = this.rtsRj;
        if (socket != null) {
            Hq.Lx1jI.rjljd6i(socket);
        }
    }

    @Override // Mq.LNd998w.MY3jR
    public void zDWsfFRp() {
    }
}
