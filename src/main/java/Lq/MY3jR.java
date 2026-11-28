package Lq;

import Jk.lHPv.dmEsJK;
import java.io.IOException;
import java.net.Socket;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Connection;
import okhttp3.EventListener;
import okhttp3.Handshake;
import okhttp3.HttpUrl;
import okhttp3.Protocol;
import okhttp3.Route;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class MY3jR implements W7Cnq5 {
    public final XbU7b aXYSYCVY;
    public final Mq.GU39Hcg eLbhX59K;
    public final SFMiYa eszJ2B0a;

    public MY3jR(SFMiYa call, XbU7b poolConnectionListener, Mq.GU39Hcg chain) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(poolConnectionListener, "poolConnectionListener");
        Intrinsics.checkNotNullParameter(chain, "chain");
        this.eszJ2B0a = call;
        this.aXYSYCVY = poolConnectionListener;
        this.eLbhX59K = chain;
    }

    @Override // Lq.W7Cnq5
    public void bsO5Vo(N1vNRFSd connectPlan) {
        Intrinsics.checkNotNullParameter(connectPlan, "connectPlan");
        this.eszJ2B0a.jAM6dcNA().remove(connectPlan);
    }

    public final EventListener c1pvtY() {
        return this.eszJ2B0a.uTIfLNK0();
    }

    @Override // Lq.W7Cnq5
    public void dUI84(Connection connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        c1pvtY().connectionReleased(this.eszJ2B0a, connection);
    }

    @Override // Lq.W7Cnq5
    public void eLbhX59K(Route route, Protocol protocol) {
        Intrinsics.checkNotNullParameter(route, "route");
        c1pvtY().connectEnd(this.eszJ2B0a, route.socketAddress(), route.proxy(), protocol);
    }

    @Override // Lq.W7Cnq5
    public void eszJ2B0a(N1vNRFSd connectPlan) {
        Intrinsics.checkNotNullParameter(connectPlan, "connectPlan");
        this.eszJ2B0a.jAM6dcNA().add(connectPlan);
    }

    @Override // Lq.W7Cnq5
    public boolean isCanceled() {
        return this.eszJ2B0a.isCanceled();
    }

    @Override // Lq.W7Cnq5
    public void ivfTYNl(HttpUrl url) {
        Intrinsics.checkNotNullParameter(url, "url");
        c1pvtY().proxySelectStart(this.eszJ2B0a, url);
    }

    @Override // Lq.W7Cnq5
    public void jAM6dcNA(U080F connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        connection.rjljd6i().dUI84(connection, this.eszJ2B0a);
    }

    @Override // Lq.W7Cnq5
    public void mTWLV(Connection connection, Route route) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        Intrinsics.checkNotNullParameter(route, "route");
        this.aXYSYCVY.aXYSYCVY(connection, route, this.eszJ2B0a);
    }

    @Override // Lq.W7Cnq5
    public void n84TFkA9(Route route) {
        Intrinsics.checkNotNullParameter(route, "route");
        this.eszJ2B0a.rjljd6i().getRouteDatabase().eszJ2B0a(route);
    }

    @Override // Lq.W7Cnq5
    public void oZ7qYn(U080F connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        connection.rjljd6i().osx7Pl0E(connection);
    }

    @Override // Lq.W7Cnq5
    public void osx7Pl0E(HttpUrl url, List proxies) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(proxies, "proxies");
        c1pvtY().proxySelectEnd(this.eszJ2B0a, url, proxies);
    }

    @Override // Lq.W7Cnq5
    public Socket oyaOvpOs() {
        return this.eszJ2B0a.eImdmIyv();
    }

    @Override // Lq.W7Cnq5
    public U080F q1ORKN() {
        return this.eszJ2B0a.zPJpxWz();
    }

    @Override // Lq.W7Cnq5
    public void qLLw0g() {
        c1pvtY().secureConnectStart(this.eszJ2B0a);
    }

    @Override // Lq.W7Cnq5
    public void rJCQt16(String socketHost) {
        Intrinsics.checkNotNullParameter(socketHost, "socketHost");
        c1pvtY().dnsStart(this.eszJ2B0a, socketHost);
    }

    @Override // Lq.W7Cnq5
    public boolean rjljd6i() {
        return !Intrinsics.areEqual(this.eLbhX59K.dUI84().method(), "GET");
    }

    @Override // Lq.W7Cnq5
    public void rtsRj(Handshake handshake) {
        c1pvtY().secureConnectEnd(this.eszJ2B0a, handshake);
    }

    @Override // Lq.W7Cnq5
    public void sMxPLer(Route route) {
        Intrinsics.checkNotNullParameter(route, "route");
        c1pvtY().connectStart(this.eszJ2B0a, route.socketAddress(), route.proxy());
        this.aXYSYCVY.zDWsfFRp(route, this.eszJ2B0a);
    }

    @Override // Lq.W7Cnq5
    public void uTIfLNK0(Connection connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        c1pvtY().connectionAcquired(this.eszJ2B0a, connection);
    }

    @Override // Lq.W7Cnq5
    public void uYRSwDm(Route route, Protocol protocol, IOException e10) {
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(e10, "e");
        c1pvtY().connectFailed(this.eszJ2B0a, route.socketAddress(), route.proxy(), null, e10);
        this.aXYSYCVY.eLbhX59K(route, this.eszJ2B0a, e10);
    }

    @Override // Lq.W7Cnq5
    public void yxejkub(String socketHost, List result) {
        Intrinsics.checkNotNullParameter(socketHost, "socketHost");
        Intrinsics.checkNotNullParameter(result, "result");
        c1pvtY().dnsEnd(this.eszJ2B0a, socketHost, result);
    }

    @Override // Lq.W7Cnq5
    public void zDWsfFRp(U080F connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        connection.rjljd6i().ivfTYNl(connection, this.eszJ2B0a);
    }

    @Override // Lq.W7Cnq5
    public void zPJpxWz(U080F connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        this.eszJ2B0a.eLbhX59K(connection);
    }

    @Override // Lq.W7Cnq5
    public void aXYSYCVY(U080F u080f) {
        Intrinsics.checkNotNullParameter(u080f, dmEsJK.GbKgFnbuwaxmDP);
        u080f.rjljd6i().oZ7qYn(u080f);
    }
}
