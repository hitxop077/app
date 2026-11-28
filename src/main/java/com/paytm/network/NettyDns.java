package com.paytm.network;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import okhttp3.Dns;
import p269io.netty.channel.YcaGN;
import p269io.netty.channel.socket.nio.NioDatagramChannel;
import p269io.netty.resolver.dns.AfGFIA;
import p269io.netty.resolver.dns.CWlPQz9u;
import p269io.netty.resolver.dns.DnsNameResolver;
import p269io.netty.resolver.dns.ItX6BnZf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\b\u0003\u0018\u0000 '2\u00020\u0001:\u0001'B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000e\u001a\u00020\r2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001f\u001a\u00020\u001cH\u0001¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010 R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010!R\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001c\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010&¨\u0006("}, d2 = {"Lcom/paytm/network/NettyDns;", "Lokhttp3/Dns;", "Lio/netty/channel/YcaGN;", "group", "LGa/Bv3FS;", "addressTypes", "", "Ljava/net/InetSocketAddress;", "dnsServers", "", "queryTimeoutMillis", "<init>", "(Lio/netty/channel/YcaGN;LGa/Bv3FS;Ljava/util/List;J)V", "Lio/netty/resolver/dns/ItX6BnZf;", "multiProvider", "(Ljava/util/List;)Lio/netty/resolver/dns/ItX6BnZf;", "address", "Lio/netty/resolver/dns/CWlPQz9u;", "singleProvider", "(Ljava/net/InetSocketAddress;)Lio/netty/resolver/dns/CWlPQz9u;", "", "hostname", "Ljava/net/InetAddress;", "lookup", "(Ljava/lang/String;)Ljava/util/List;", "", "shutdown", "()V", "", "isEventLoopShuttingDown$networkmodule_release", "()Z", "isEventLoopShuttingDown", "Lio/netty/channel/YcaGN;", "J", "Lio/netty/resolver/dns/DnsNameResolver;", "r", "Lio/netty/resolver/dns/DnsNameResolver;", "", "Ljava/lang/Iterable;", "Companion", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NettyDns implements Dns {
    public static final long LOOKUP_GRACE_MS = 500;
    private static final long MIN_QUERY_TIMEOUT_MS = 500;
    private static final long QUERY_ROUNDS_PER_LOOKUP = 3;
    private final Iterable<InetSocketAddress> dnsServers;
    private final YcaGN group;
    private final long queryTimeoutMillis;
    private final DnsNameResolver r;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Logger logger = Logger.getLogger(NettyDns.class.getName());

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0016\u001a\u00020\u000f¢\u0006\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001c\u001a\n \u001b*\u0004\u0018\u00010\u001a0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u000f8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010\u001fR\u0014\u0010!\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\u001f¨\u0006\""}, d2 = {"Lcom/paytm/network/NettyDns$Companion;", "", "<init>", "()V", "", "dnsServers", "", "Ljava/net/InetSocketAddress;", "getDnsServers", "(Ljava/lang/String;)Ljava/util/List;", "Lcom/paytm/network/IPvMode;", "ipMode", "LGa/Bv3FS;", "getInternetProtocolFamilies", "(Lcom/paytm/network/IPvMode;)LGa/Bv3FS;", "", "budgetMs", "subdividedQueryTimeout$networkmodule_release", "(J)J", "subdividedQueryTimeout", "Lio/netty/channel/YcaGN;", "eventLoopGroup", "queryTimeoutMillis", "Lokhttp3/Dns;", "byName", "(Lcom/paytm/network/IPvMode;Lio/netty/channel/YcaGN;Ljava/lang/String;J)Lokhttp3/Dns;", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "logger", "Ljava/util/logging/Logger;", "LOOKUP_GRACE_MS", "J", "QUERY_ROUNDS_PER_LOOKUP", "MIN_QUERY_TIMEOUT_MS", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[IPvMode.values().length];
                try {
                    iArr[IPvMode.IPV6_FIRST.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[IPvMode.IPV4_FIRST.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[IPvMode.IPV6_ONLY.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[IPvMode.IPV4_ONLY.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Dns byName$default(Companion companion, IPvMode iPvMode, YcaGN ycaGN, String str, long j10, int i10, Object obj) {
            if ((i10 & 8) != 0) {
                j10 = 0;
            }
            return companion.byName(iPvMode, ycaGN, str, j10);
        }

        private final List<InetSocketAddress> getDnsServers(String dnsServers) {
            if (dnsServers == null) {
                List<InetSocketAddress> listAXYSYCVY = p269io.netty.resolver.dns.JQAVH.aXYSYCVY();
                Intrinsics.checkNotNullExpressionValue(listAXYSYCVY, "defaultAddressList(...)");
                return listAXYSYCVY;
            }
            if (Intrinsics.areEqual(dnsServers, "8.8.8.8")) {
                return CollectionsKt.listOf((Object[]) new InetSocketAddress[]{new InetSocketAddress("8.8.8.8", 53), new InetSocketAddress("8.8.4.4", 53)});
            }
            if (Intrinsics.areEqual(dnsServers, "1.1.1.1")) {
                return CollectionsKt.listOf((Object[]) new InetSocketAddress[]{new InetSocketAddress("1.1.1.1", 53), new InetSocketAddress("1.0.0.1", 53)});
            }
            List listSplit$default = StringsKt.split$default((CharSequence) dnsServers, new String[]{","}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it2 = listSplit$default.iterator();
            while (it2.hasNext()) {
                arrayList.add(new InetSocketAddress((String) it2.next(), 53));
            }
            return arrayList;
        }

        private final Ga.Bv3FS getInternetProtocolFamilies(IPvMode ipMode) {
            int i10 = WhenMappings.$EnumSwitchMapping$0[ipMode.ordinal()];
            if (i10 == 1) {
                return Ga.Bv3FS.IPV6_PREFERRED;
            }
            if (i10 == 2) {
                return Ga.Bv3FS.IPV4_PREFERRED;
            }
            if (i10 == 3) {
                return Ga.Bv3FS.IPV6_ONLY;
            }
            if (i10 != 4) {
                return null;
            }
            return Ga.Bv3FS.IPV4_ONLY;
        }

        public final Dns byName(IPvMode ipMode, YcaGN eventLoopGroup, String dnsServers, long queryTimeoutMillis) {
            Intrinsics.checkNotNullParameter(ipMode, "ipMode");
            Intrinsics.checkNotNullParameter(eventLoopGroup, "eventLoopGroup");
            Intrinsics.checkNotNullParameter(dnsServers, "dnsServers");
            return new NettyDns(eventLoopGroup, getInternetProtocolFamilies(ipMode), getDnsServers(dnsServers), queryTimeoutMillis);
        }

        public final long subdividedQueryTimeout$networkmodule_release(long budgetMs) {
            return RangesKt.coerceAtMost(RangesKt.coerceAtLeast(budgetMs / NettyDns.QUERY_ROUNDS_PER_LOOKUP, 500L), budgetMs);
        }

        private Companion() {
        }
    }

    public NettyDns(YcaGN group, Ga.Bv3FS bv3FS, List<? extends InetSocketAddress> dnsServers, long j10) {
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(dnsServers, "dnsServers");
        this.group = group;
        this.queryTimeoutMillis = j10;
        this.dnsServers = dnsServers;
        p269io.netty.resolver.dns.O5Z56VT6 o5z56vt6UTIfLNK0 = new p269io.netty.resolver.dns.O5Z56VT6(group.next()).aXYSYCVY(NioDatagramChannel.class).qLLw0g(false).oZ7qYn(8).uTIfLNK0(true);
        if (j10 > 0) {
            o5z56vt6UTIfLNK0.q1ORKN(INSTANCE.subdividedQueryTimeout$networkmodule_release(j10));
        }
        if (logger.isLoggable(Level.FINEST)) {
            o5z56vt6UTIfLNK0.yxejkub(true);
        }
        if (dnsServers.size() == 1) {
            o5z56vt6UTIfLNK0.rjljd6i(singleProvider(dnsServers.get(0)));
        } else {
            o5z56vt6UTIfLNK0.rjljd6i(multiProvider(dnsServers));
        }
        if (bv3FS != null) {
            o5z56vt6UTIfLNK0.uYRSwDm(bv3FS);
        }
        this.r = o5z56vt6UTIfLNK0.eszJ2B0a();
    }

    private final ItX6BnZf multiProvider(List<? extends InetSocketAddress> dnsServers) {
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(dnsServers, 10));
        Iterator<T> it2 = dnsServers.iterator();
        while (it2.hasNext()) {
            arrayList.add(singleProvider((InetSocketAddress) it2.next()));
        }
        return new AfGFIA(arrayList);
    }

    private final CWlPQz9u singleProvider(InetSocketAddress address) {
        return new CWlPQz9u(address);
    }

    public final boolean isEventLoopShuttingDown$networkmodule_release() {
        return this.group.jwHWK();
    }

    @Override // okhttp3.Dns
    public List<InetAddress> lookup(String hostname) throws UnknownHostException {
        Intrinsics.checkNotNullParameter(hostname, "hostname");
        Ia.AXWzg4r aXWzg4rResolveAll = this.r.resolveAll(hostname);
        try {
            long j10 = this.queryTimeoutMillis;
            List<InetAddress> list = j10 > 0 ? (List) aXWzg4rResolveAll.get(j10 + 500, TimeUnit.MILLISECONDS) : (List) aXWzg4rResolveAll.get();
            Logger logger2 = logger;
            Intrinsics.checkNotNull(list);
            logger2.fine("Dns (" + hostname + "): " + CollectionsKt.joinToString$default(list, ", ", null, null, 0, null, null, 62, null));
            return list;
        } catch (InterruptedException e10) {
            aXWzg4rResolveAll.cancel(true);
            Thread.currentThread().interrupt();
            throw new UnknownHostException(e10.toString());
        } catch (ExecutionException e11) {
            Throwable cause = e11.getCause();
            Throwable thInitCause = new UnknownHostException(cause != null ? cause.getMessage() : null).initCause(e11.getCause());
            Intrinsics.checkNotNull(thInitCause, "null cannot be cast to non-null type java.net.UnknownHostException");
            throw ((UnknownHostException) thInitCause);
        } catch (TimeoutException e12) {
            aXWzg4rResolveAll.cancel(true);
            Throwable thInitCause2 = new UnknownHostException("DNS lookup for " + hostname + " did not complete within " + (this.queryTimeoutMillis + 500) + "ms").initCause(e12);
            Intrinsics.checkNotNull(thInitCause2, "null cannot be cast to non-null type java.net.UnknownHostException");
            throw ((UnknownHostException) thInitCause2);
        }
    }

    public final void shutdown() {
        this.group.rGuJugJ(0L, 0L, TimeUnit.MILLISECONDS);
    }

    public /* synthetic */ NettyDns(YcaGN ycaGN, Ga.Bv3FS bv3FS, List list, long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(ycaGN, bv3FS, list, (i10 & 8) != 0 ? 0L : j10);
    }
}
