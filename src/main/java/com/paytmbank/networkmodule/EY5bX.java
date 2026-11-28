package com.paytmbank.networkmodule;

import java.net.InetSocketAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Dns;
import p269io.netty.channel.socket.nio.NioDatagramChannel;
import p269io.netty.resolver.dns.DnsNameResolver;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class EY5bX implements Dns {
    public static final Logger aXYSYCVY = Logger.getLogger(EY5bX.class.getName());
    public final DnsNameResolver eszJ2B0a;

    public EY5bX(p269io.netty.channel.nio.LNd998w group, Ga.Bv3FS bv3FS, List dnsServers) {
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(dnsServers, "dnsServers");
        p269io.netty.resolver.dns.O5Z56VT6 o5z56vt6UTIfLNK0 = new p269io.netty.resolver.dns.O5Z56VT6(group.next()).aXYSYCVY(NioDatagramChannel.class).qLLw0g(false).oZ7qYn(3).uTIfLNK0(true);
        if (aXYSYCVY.isLoggable(Level.FINEST)) {
            o5z56vt6UTIfLNK0.yxejkub(true);
        }
        if (dnsServers.size() == 1) {
            o5z56vt6UTIfLNK0.rjljd6i(new p269io.netty.resolver.dns.CWlPQz9u((InetSocketAddress) dnsServers.get(0)));
        } else {
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(dnsServers, 10));
            Iterator it2 = dnsServers.iterator();
            while (it2.hasNext()) {
                arrayList.add(new p269io.netty.resolver.dns.CWlPQz9u((InetSocketAddress) it2.next()));
            }
            o5z56vt6UTIfLNK0.rjljd6i(new p269io.netty.resolver.dns.AfGFIA(arrayList));
        }
        if (bv3FS != null) {
            o5z56vt6UTIfLNK0.uYRSwDm(bv3FS);
        }
        this.eszJ2B0a = o5z56vt6UTIfLNK0.eszJ2B0a();
    }

    @Override // okhttp3.Dns
    public final List lookup(String hostname) throws UnknownHostException {
        Intrinsics.checkNotNullParameter(hostname, "hostname");
        try {
            List list = (List) this.eszJ2B0a.resolveAll(hostname).get();
            Logger logger = aXYSYCVY;
            Intrinsics.checkNotNull(list);
            logger.fine("Dns (" + hostname + "): " + CollectionsKt.joinToString$default(list, ", ", null, null, 0, null, null, 62, null));
            return list;
        } catch (InterruptedException e10) {
            throw new UnknownHostException(e10.toString());
        } catch (ExecutionException e11) {
            Throwable cause = e11.getCause();
            Throwable thInitCause = new UnknownHostException(cause != null ? cause.getMessage() : null).initCause(e11.getCause());
            Intrinsics.checkNotNull(thInitCause, "null cannot be cast to non-null type java.net.UnknownHostException");
            throw ((UnknownHostException) thInitCause);
        }
    }
}
