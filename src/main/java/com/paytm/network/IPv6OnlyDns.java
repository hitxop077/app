package com.paytm.network;

import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Dns;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0016J \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00072\u0006\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u0001H\u0007J)\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0000¢\u0006\u0002\b\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/paytm/network/IPv6OnlyDns;", "Lokhttp3/Dns;", "<init>", "()V", "PREFIX", "", "lookup", "", "Ljava/net/InetAddress;", "hostname", "lookupIpv6OrEmpty", "Ljava/net/Inet6Address;", "resolver", "filterToV6", "resolved", "filterToV6$networkmodule_release", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class IPv6OnlyDns implements Dns {
    public static final IPv6OnlyDns INSTANCE = new IPv6OnlyDns();
    private static final String PREFIX = "[IPv6OnlyDns]";

    private IPv6OnlyDns() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence filterToV6$lambda$0(Inet6Address it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        String hostAddress = it2.getHostAddress();
        return hostAddress != null ? hostAddress : "?";
    }

    @JvmStatic
    public static final List<Inet6Address> lookupIpv6OrEmpty(String hostname) {
        Intrinsics.checkNotNullParameter(hostname, "hostname");
        return lookupIpv6OrEmpty$default(hostname, null, 2, null);
    }

    public static /* synthetic */ List lookupIpv6OrEmpty$default(String str, Dns dns, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            dns = Dns.SYSTEM;
        }
        return lookupIpv6OrEmpty(str, dns);
    }

    public final List<InetAddress> filterToV6$networkmodule_release(String hostname, List<? extends InetAddress> resolved) throws UnknownHostException {
        Intrinsics.checkNotNullParameter(hostname, "hostname");
        Intrinsics.checkNotNullParameter(resolved, "resolved");
        ArrayList arrayList = new ArrayList();
        for (Object obj : resolved) {
            if (obj instanceof Inet6Address) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            arrayList.size();
            CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, new Function1() { // from class: com.paytm.network.JmXmcSi
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return IPv6OnlyDns.filterToV6$lambda$0((Inet6Address) obj2);
                }
            }, 31, null);
            return arrayList;
        }
        resolved.size();
        resolved.toString();
        throw new UnknownHostException("No IPv6 address available for " + hostname);
    }

    @Override // okhttp3.Dns
    public List<InetAddress> lookup(String hostname) {
        Intrinsics.checkNotNullParameter(hostname, "hostname");
        return filterToV6$networkmodule_release(hostname, Dns.SYSTEM.lookup(hostname));
    }

    @JvmStatic
    public static final List<Inet6Address> lookupIpv6OrEmpty(String hostname, Dns resolver) {
        Intrinsics.checkNotNullParameter(hostname, "hostname");
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        try {
            List<InetAddress> listLookup = resolver.lookup(hostname);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLookup) {
                if (obj instanceof Inet6Address) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        } catch (Throwable th2) {
            th2.getMessage();
            return CollectionsKt.emptyList();
        }
    }
}
