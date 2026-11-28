package com.paytm.network;

import com.android.volley.Request;
import com.paytm.network.utils.NetworkModule;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.net.InetAddress;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import okhttp3.Dns;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002NOB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0005H\u0007J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u0005H\u0007J \u0010\u001c\u001a\u00020\u001b2\n\u0010\u001d\u001a\u0006\u0012\u0002\b\u00030\u001e2\n\u0010\u001f\u001a\u00060 j\u0002`!H\u0007J\u0010\u0010$\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u0005H\u0007J\b\u0010&\u001a\u00020\u0018H\u0007J\u0010\u00102\u001a\u00020\u00182\u0006\u00103\u001a\u00020\u0005H\u0002J\u0010\u00104\u001a\u00020\u00182\u0006\u00103\u001a\u00020\u0005H\u0002J\u0010\u00105\u001a\u00020\u001b2\u0006\u00103\u001a\u00020\u0005H\u0002J\r\u00106\u001a\u00020\u0018H\u0001¢\u0006\u0002\b7J<\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020\u00052\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00050<2\u0006\u0010=\u001a\u00020*2\u0014\b\u0002\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0?H\u0007J4\u0010C\u001a\u0002092\u0006\u0010:\u001a\u00020\u00052\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00050<2\u0006\u0010=\u001a\u00020*2\f\u0010D\u001a\b\u0012\u0004\u0012\u0002090EH\u0007J\u0012\u0010G\u001a\u0004\u0018\u00010\u00052\u0006\u0010:\u001a\u00020\u0005H\u0007J\u0018\u0010H\u001a\u00020\u00182\u0006\u0010:\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0005H\u0007J\u0010\u0010I\u001a\u00020\u00182\u0006\u0010:\u001a\u00020\u0005H\u0007J\b\u0010J\u001a\u00020\u0018H\u0007J\u0019\u0010K\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050LH\u0001¢\u0006\u0002\bMR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R$\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0007\u0010\u0003\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\u0003\u001a\u0004\b\u0010\u0010\u0011R\"\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00138\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0014\u0010\u0003\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082T¢\u0006\u0002\n\u0000R$\u0010)\u001a\u00020*8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b+\u0010\u0003\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001a\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002010#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020*X\u0082T¢\u0006\u0002\n\u0000R \u0010A\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u0002090B0#X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010F\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050#X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006P"}, d2 = {"Lcom/paytm/network/CustomDnsResolver;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "dnsResolver", "getDnsResolver$annotations", "getDnsResolver", "()Ljava/lang/String;", "setDnsResolver", "(Ljava/lang/String;)V", "nettyDns", "Lkotlin/Lazy;", "Lokhttp3/Dns;", "getNettyDns$annotations", "getNettyDns", "()Lkotlin/Lazy;", "hostNameForCustomDns", "", "getHostNameForCustomDns$networkmodule_release$annotations", "getHostNameForCustomDns$networkmodule_release", "()Ljava/util/List;", "addHostNameInMap", "", "url", "resolveUsingCustomDns", "", "shouldTryCustomDns", "request", "Lcom/android/volley/Request;", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "nettyDnsCache", "Ljava/util/concurrent/ConcurrentHashMap;", "getNettyDnsFor", "resolver", "clearNettyDnsCache", "DEMOTION_CONSECUTIVE_FAILURES", "", "demotionCooldownMs", "", "getDemotionCooldownMs$networkmodule_release$annotations", "getDemotionCooldownMs$networkmodule_release", "()J", "setDemotionCooldownMs$networkmodule_release", "(J)V", "resolverHealthByServer", "Lcom/paytm/network/CustomDnsResolver$ResolverHealth;", "recordResolverFailure", "server", "recordResolverSuccess", "isDemoted", "clearResolverHealth", "clearResolverHealth$networkmodule_release", "resolveViaCustomDns", "Lcom/paytm/network/CustomDnsResolver$ResolveResult;", "host", "resolvers", "", "timeoutMs", "dnsFactory", "Lkotlin/Function1;", "SINGLE_FLIGHT_WAIT_MARGIN_MS", "inFlightResolves", "Ljava/util/concurrent/CompletableFuture;", "resolveSingleFlight", "resolve", "Lkotlin/Function0;", "stickyResolverByHost", "getStickyResolver", "setStickyResolver", "removeStickyResolver", "clearStickyHosts", "stickyResolverSnapshot", "", "stickyResolverSnapshot$networkmodule_release", "ResolverHealth", "ResolveResult", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CustomDnsResolver {
    private static final int DEMOTION_CONSECUTIVE_FAILURES = 2;
    private static final long SINGLE_FLIGHT_WAIT_MARGIN_MS = 2000;
    private static final String TAG = "CustomResolver";
    public static final CustomDnsResolver INSTANCE = new CustomDnsResolver();
    private static String dnsResolver = "1.1.1.1";
    private static final Lazy<Dns> nettyDns = LazyKt.lazy(new Function0() { // from class: com.paytm.network.AXWzg4r
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CustomDnsResolver.nettyDns$lambda$0();
        }
    });
    private static final List<String> hostNameForCustomDns = new ArrayList();
    private static final ConcurrentHashMap<String, Dns> nettyDnsCache = new ConcurrentHashMap<>();
    private static long demotionCooldownMs = 30000;
    private static final ConcurrentHashMap<String, ResolverHealth> resolverHealthByServer = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, CompletableFuture<ResolveResult>> inFlightResolves = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, String> stickyResolverByHost = new ConcurrentHashMap<>();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\t\u0010\u001c\u001a\u00020\nHÆ\u0003J9\u0010\u001d\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u00162\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\bHÖ\u0001J\t\u0010!\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\""}, d2 = {"Lcom/paytm/network/CustomDnsResolver$ResolveResult;", "", "addresses", "", "Ljava/net/InetAddress;", "winningResolver", "", "attemptIndex", "", "latencyMs", "", "<init>", "(Ljava/util/List;Ljava/lang/String;IJ)V", "getAddresses", "()Ljava/util/List;", "getWinningResolver", "()Ljava/lang/String;", "getAttemptIndex", "()I", "getLatencyMs", "()J", "succeeded", "", "getSucceeded", "()Z", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ResolveResult {
        private final List<InetAddress> addresses;
        private final int attemptIndex;
        private final long latencyMs;
        private final String winningResolver;

        /* JADX WARN: Multi-variable type inference failed */
        public ResolveResult(List<? extends InetAddress> addresses, String str, int i10, long j10) {
            Intrinsics.checkNotNullParameter(addresses, "addresses");
            this.addresses = addresses;
            this.winningResolver = str;
            this.attemptIndex = i10;
            this.latencyMs = j10;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ResolveResult copy$default(ResolveResult resolveResult, List list, String str, int i10, long j10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                list = resolveResult.addresses;
            }
            if ((i11 & 2) != 0) {
                str = resolveResult.winningResolver;
            }
            if ((i11 & 4) != 0) {
                i10 = resolveResult.attemptIndex;
            }
            if ((i11 & 8) != 0) {
                j10 = resolveResult.latencyMs;
            }
            int i12 = i10;
            return resolveResult.copy(list, str, i12, j10);
        }

        public final List<InetAddress> component1() {
            return this.addresses;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getWinningResolver() {
            return this.winningResolver;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getAttemptIndex() {
            return this.attemptIndex;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getLatencyMs() {
            return this.latencyMs;
        }

        public final ResolveResult copy(List<? extends InetAddress> addresses, String winningResolver, int attemptIndex, long latencyMs) {
            Intrinsics.checkNotNullParameter(addresses, "addresses");
            return new ResolveResult(addresses, winningResolver, attemptIndex, latencyMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ResolveResult)) {
                return false;
            }
            ResolveResult resolveResult = (ResolveResult) other;
            return Intrinsics.areEqual(this.addresses, resolveResult.addresses) && Intrinsics.areEqual(this.winningResolver, resolveResult.winningResolver) && this.attemptIndex == resolveResult.attemptIndex && this.latencyMs == resolveResult.latencyMs;
        }

        public final List<InetAddress> getAddresses() {
            return this.addresses;
        }

        public final int getAttemptIndex() {
            return this.attemptIndex;
        }

        public final long getLatencyMs() {
            return this.latencyMs;
        }

        public final boolean getSucceeded() {
            return !this.addresses.isEmpty();
        }

        public final String getWinningResolver() {
            return this.winningResolver;
        }

        public int hashCode() {
            int iHashCode = this.addresses.hashCode() * 31;
            String str = this.winningResolver;
            return Long.hashCode(this.latencyMs) + ((Integer.hashCode(this.attemptIndex) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31);
        }

        public String toString() {
            return "ResolveResult(addresses=" + this.addresses + ", winningResolver=" + this.winningResolver + ", attemptIndex=" + this.attemptIndex + ", latencyMs=" + this.latencyMs + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/paytm/network/CustomDnsResolver$ResolverHealth;", "", "<init>", "()V", "consecutiveFailures", "", "getConsecutiveFailures", "()I", "setConsecutiveFailures", "(I)V", "lastFailureAtMs", "", "getLastFailureAtMs", "()J", "setLastFailureAtMs", "(J)V", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ResolverHealth {
        private int consecutiveFailures;
        private long lastFailureAtMs;

        public final int getConsecutiveFailures() {
            return this.consecutiveFailures;
        }

        public final long getLastFailureAtMs() {
            return this.lastFailureAtMs;
        }

        public final void setConsecutiveFailures(int i10) {
            this.consecutiveFailures = i10;
        }

        public final void setLastFailureAtMs(long j10) {
            this.lastFailureAtMs = j10;
        }
    }

    /* JADX INFO: renamed from: com.paytm.network.CustomDnsResolver$resolveViaCustomDns$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<String, Dns> {
        public AnonymousClass1(Object obj) {
            super(1, obj, CustomDnsResolver.class, "getNettyDnsFor", "getNettyDnsFor(Ljava/lang/String;)Lokhttp3/Dns;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Dns invoke(String p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            return CustomDnsResolver.getNettyDnsFor(p10);
        }
    }

    private CustomDnsResolver() {
    }

    @JvmStatic
    public static final void clearNettyDnsCache() {
        Set<String> setKeySet = nettyDnsCache.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        Iterator it2 = CollectionsKt.toList(setKeySet).iterator();
        while (it2.hasNext()) {
            Dns dnsRemove = nettyDnsCache.remove((String) it2.next());
            if (dnsRemove instanceof NettyDns) {
                try {
                    ((NettyDns) dnsRemove).shutdown();
                } catch (Exception e10) {
                    e10.getMessage();
                }
            }
        }
    }

    @JvmStatic
    public static final void clearStickyHosts() {
        ConcurrentHashMap<String, String> concurrentHashMap = stickyResolverByHost;
        if (!concurrentHashMap.isEmpty()) {
            concurrentHashMap.size();
            new HashMap(concurrentHashMap).toString();
        }
        concurrentHashMap.clear();
    }

    @JvmStatic
    public static final Dns getNettyDnsFor(String resolver) {
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        ConcurrentHashMap<String, Dns> concurrentHashMap = nettyDnsCache;
        final Function1 function1 = new Function1() { // from class: com.paytm.network.NUIvmoc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CustomDnsResolver.getNettyDnsFor$lambda$1((String) obj);
            }
        };
        Dns dnsComputeIfAbsent = concurrentHashMap.computeIfAbsent(resolver, new Function() { // from class: com.paytm.network.O5Z56VT6
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return CustomDnsResolver.getNettyDnsFor$lambda$2(function1, obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(dnsComputeIfAbsent, "computeIfAbsent(...)");
        return dnsComputeIfAbsent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Dns getNettyDnsFor$lambda$1(String server) {
        Intrinsics.checkNotNullParameter(server, "server");
        return NettyDns.INSTANCE.byName(IPvMode.SYSTEM, new p269io.netty.channel.nio.LNd998w(), server, NetworkModule.getCustomResolverTimeoutMs());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Dns getNettyDnsFor$lambda$2(Function1 function1, Object obj) {
        return (Dns) function1.invoke(obj);
    }

    @JvmStatic
    public static final String getStickyResolver(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        return stickyResolverByHost.get(host);
    }

    private final boolean isDemoted(String server) {
        ResolverHealth resolverHealth = resolverHealthByServer.get(server);
        boolean z10 = false;
        if (resolverHealth == null) {
            return false;
        }
        synchronized (resolverHealth) {
            if (resolverHealth.getConsecutiveFailures() >= 2 && System.currentTimeMillis() - resolverHealth.getLastFailureAtMs() < demotionCooldownMs) {
                z10 = true;
            }
        }
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Dns nettyDns$lambda$0() {
        return NettyDns.Companion.byName$default(NettyDns.INSTANCE, IPvMode.SYSTEM, new p269io.netty.channel.nio.LNd998w(), dnsResolver, 0L, 8, null);
    }

    private final void recordResolverFailure(String server) {
        ConcurrentHashMap<String, ResolverHealth> concurrentHashMap = resolverHealthByServer;
        final Function1 function1 = new Function1() { // from class: com.paytm.network.VI3TfJlk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CustomDnsResolver.recordResolverFailure$lambda$4((String) obj);
            }
        };
        ResolverHealth resolverHealthComputeIfAbsent = concurrentHashMap.computeIfAbsent(server, new Function() { // from class: com.paytm.network.Gyx10a
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return CustomDnsResolver.recordResolverFailure$lambda$5(function1, obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(resolverHealthComputeIfAbsent, "computeIfAbsent(...)");
        ResolverHealth resolverHealth = resolverHealthComputeIfAbsent;
        synchronized (resolverHealth) {
            try {
                resolverHealth.setConsecutiveFailures(resolverHealth.getConsecutiveFailures() + 1);
                resolverHealth.setLastFailureAtMs(System.currentTimeMillis());
                if (resolverHealth.getConsecutiveFailures() == 2) {
                    resolverHealth.getConsecutiveFailures();
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ResolverHealth recordResolverFailure$lambda$4(String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return new ResolverHealth();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ResolverHealth recordResolverFailure$lambda$5(Function1 function1, Object obj) {
        return (ResolverHealth) function1.invoke(obj);
    }

    private final void recordResolverSuccess(String server) {
        ResolverHealth resolverHealthRemove = resolverHealthByServer.remove(server);
        if (resolverHealthRemove == null || resolverHealthRemove.getConsecutiveFailures() < 2) {
            return;
        }
        resolverHealthRemove.getConsecutiveFailures();
    }

    @JvmStatic
    public static final void removeStickyResolver(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        stickyResolverByHost.remove(host);
    }

    @JvmStatic
    public static final ResolveResult resolveSingleFlight(String host, List<String> resolvers, long timeoutMs, Function0<ResolveResult> resolve) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(resolvers, "resolvers");
        Intrinsics.checkNotNullParameter(resolve, "resolve");
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        ConcurrentHashMap<String, CompletableFuture<ResolveResult>> concurrentHashMap = inFlightResolves;
        final Function1 function1 = new Function1() { // from class: com.paytm.network.SFMiYa
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CustomDnsResolver.resolveSingleFlight$lambda$14(booleanRef, (String) obj);
            }
        };
        CompletableFuture<ResolveResult> completableFutureComputeIfAbsent = concurrentHashMap.computeIfAbsent(host, new Function() { // from class: com.paytm.network.U080F
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return CustomDnsResolver.resolveSingleFlight$lambda$15(function1, obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableFutureComputeIfAbsent, "computeIfAbsent(...)");
        CompletableFuture<ResolveResult> completableFuture = completableFutureComputeIfAbsent;
        if (!booleanRef.element) {
            try {
                ResolveResult resolveResult = completableFuture.get(((NetworkModule.getCustomResolverBackoffDelayMs() + timeoutMs + 500) * ((long) resolvers.size())) + NetworkModule.getCustomResolverInitialDelayMs() + 2000, TimeUnit.MILLISECONDS);
                Intrinsics.checkNotNull(resolveResult);
                return resolveResult;
            } catch (Exception e10) {
                e10.getMessage();
                return new ResolveResult(CollectionsKt.emptyList(), null, -1, 0L);
            }
        }
        try {
            ResolveResult resolveResultInvoke = resolve.invoke();
            completableFuture.complete(resolveResultInvoke);
            concurrentHashMap.remove(host, completableFuture);
            return resolveResultInvoke;
        } catch (Throwable th2) {
            try {
                completableFuture.completeExceptionally(th2);
                throw th2;
            } catch (Throwable th3) {
                inFlightResolves.remove(host, completableFuture);
                throw th3;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CompletableFuture resolveSingleFlight$lambda$14(Ref.BooleanRef booleanRef, String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        booleanRef.element = true;
        return new CompletableFuture();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CompletableFuture resolveSingleFlight$lambda$15(Function1 function1, Object obj) {
        return (CompletableFuture) function1.invoke(obj);
    }

    @JvmStatic
    public static final ResolveResult resolveViaCustomDns(String host, List<String> resolvers, long j10) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(resolvers, "resolvers");
        return resolveViaCustomDns$default(host, resolvers, j10, null, 8, null);
    }

    public static /* synthetic */ ResolveResult resolveViaCustomDns$default(String str, List list, long j10, Function1 function1, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            function1 = new AnonymousClass1(INSTANCE);
        }
        return resolveViaCustomDns(str, list, j10, function1);
    }

    @JvmStatic
    public static final void setStickyResolver(String host, String resolver) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        String strPut = stickyResolverByHost.put(host, resolver);
        if (Intrinsics.areEqual(strPut, resolver) || strPut == null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(" (was ");
        sb2.append(strPut);
        sb2.append(")");
    }

    @Deprecated(message = "Use setStickyResolver(host, resolver) -- removed in CA-281543", replaceWith = @ReplaceWith(expression = "setStickyResolver(URI(url).host, NetworkModule.getFallbackResolvers().first())", imports = {}))
    public final void addHostNameInMap(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            String host = new URI(url).getHost();
            List<String> list = hostNameForCustomDns;
            Intrinsics.checkNotNull(host);
            list.add(host);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void clearResolverHealth$networkmodule_release() {
        resolverHealthByServer.clear();
    }

    public final long getDemotionCooldownMs$networkmodule_release() {
        return demotionCooldownMs;
    }

    public final String getDnsResolver() {
        return dnsResolver;
    }

    public final List<String> getHostNameForCustomDns$networkmodule_release() {
        return hostNameForCustomDns;
    }

    public final Lazy<Dns> getNettyDns() {
        return nettyDns;
    }

    @Deprecated(message = "Use getStickyResolver(host) != null -- removed in CA-281543", replaceWith = @ReplaceWith(expression = "getStickyResolver(URI(url).host) != null", imports = {}))
    public final boolean resolveUsingCustomDns(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            return hostNameForCustomDns.contains(new URI(url).getHost());
        } catch (Exception e10) {
            e10.getMessage();
            return false;
        }
    }

    public final void setDemotionCooldownMs$networkmodule_release(long j10) {
        demotionCooldownMs = j10;
    }

    public final void setDnsResolver(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        dnsResolver = str;
    }

    @Deprecated(message = "Replaced by the index-tracked fallback loop in CJRBasicNetwork -- removed in CA-281543")
    public final boolean shouldTryCustomDns(Request<?> request, Exception e10) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(e10, "e");
        if (NetworkModule.isCustomResolver() && (e10 instanceof UnknownHostException) && (request instanceof CJRCommonNetworkRequest)) {
            CJRCommonNetworkRequest cJRCommonNetworkRequest = (CJRCommonNetworkRequest) request;
            if (!cJRCommonNetworkRequest.isCustomDNSEnabled) {
                cJRCommonNetworkRequest.isCustomDNSEnabled = true;
                return true;
            }
        }
        if (NetworkModule.isCustomResolver() && (e10 instanceof UnknownHostException) && (request instanceof CJRCommonNetworkRequest)) {
            boolean z10 = ((CJRCommonNetworkRequest) request).isCustomDNSEnabled;
        }
        return false;
    }

    public final Map<String, String> stickyResolverSnapshot$networkmodule_release() {
        return new HashMap(stickyResolverByHost);
    }

    @JvmStatic
    public static final ResolveResult resolveViaCustomDns(String host, List<String> resolvers, long timeoutMs, Function1<? super String, ? extends Dns> dnsFactory) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(resolvers, "resolvers");
        Intrinsics.checkNotNullParameter(dnsFactory, "dnsFactory");
        long customResolverInitialDelayMs = NetworkModule.getCustomResolverInitialDelayMs();
        long customResolverBackoffDelayMs = NetworkModule.getCustomResolverBackoffDelayMs();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (resolvers.isEmpty()) {
            return new ResolveResult(CollectionsKt.emptyList(), null, -1, 0L);
        }
        Iterable iterableWithIndex = CollectionsKt.withIndex(resolvers);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : iterableWithIndex) {
            if (INSTANCE.isDemoted((String) ((IndexedValue) obj).getValue())) {
                arrayList2.add(obj);
            } else {
                arrayList.add(obj);
            }
        }
        Pair pair = new Pair(arrayList, arrayList2);
        List listPlus = CollectionsKt.plus((Collection) pair.component1(), (Iterable) pair.component2());
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listPlus, 10));
        Iterator it2 = listPlus.iterator();
        while (it2.hasNext()) {
            arrayList3.add(Integer.valueOf(((IndexedValue) it2.next()).getIndex()));
        }
        if (!Intrinsics.areEqual(arrayList3, CollectionsKt.toList(CollectionsKt.getIndices(resolvers)))) {
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listPlus, 10));
            Iterator it3 = listPlus.iterator();
            while (it3.hasNext()) {
                arrayList4.add((String) ((IndexedValue) it3.next()).getValue());
            }
            arrayList4.toString();
        }
        int i10 = 0;
        for (Object obj2 : listPlus) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            IndexedValue indexedValue = (IndexedValue) obj2;
            int index = indexedValue.getIndex();
            String str = (String) indexedValue.component2();
            long j10 = i10 == 0 ? customResolverInitialDelayMs : customResolverBackoffDelayMs;
            if (j10 > 0) {
                try {
                    Thread.sleep(j10);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    return new ResolveResult(CollectionsKt.emptyList(), null, -1, System.currentTimeMillis() - jCurrentTimeMillis);
                }
            }
            try {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                List<InetAddress> listLookup = dnsFactory.invoke(str).lookup(host);
                if (System.currentTimeMillis() - jCurrentTimeMillis2 > timeoutMs) {
                    listLookup.size();
                }
                if (!listLookup.isEmpty()) {
                    INSTANCE.recordResolverSuccess(str);
                    ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listLookup, 10));
                    Iterator<T> it4 = listLookup.iterator();
                    while (it4.hasNext()) {
                        arrayList5.add(((InetAddress) it4.next()).getHostAddress());
                    }
                    arrayList5.toString();
                    return new ResolveResult(listLookup, str, index, System.currentTimeMillis() - jCurrentTimeMillis);
                }
                INSTANCE.recordResolverFailure(str);
            } catch (Exception e10) {
                INSTANCE.recordResolverFailure(str);
                e10.getMessage();
            }
            i10 = i11;
        }
        return new ResolveResult(CollectionsKt.emptyList(), null, -1, System.currentTimeMillis() - jCurrentTimeMillis);
    }

    public static /* synthetic */ void getDemotionCooldownMs$networkmodule_release$annotations() {
    }

    @Deprecated(message = "Use NetworkModule.getFallbackResolvers() + getNettyDnsFor(resolver) -- removed in CA-281543", replaceWith = @ReplaceWith(expression = "NetworkModule.getFallbackResolvers().first()", imports = {}))
    public static /* synthetic */ void getDnsResolver$annotations() {
    }

    @Deprecated(message = "Use stickyResolverByHost via getStickyResolver/setStickyResolver -- removed in CA-281543")
    public static /* synthetic */ void getHostNameForCustomDns$networkmodule_release$annotations() {
    }

    @Deprecated(message = "Use getNettyDnsFor(resolver) -- removed in CA-281543", replaceWith = @ReplaceWith(expression = "getNettyDnsFor(NetworkModule.getFallbackResolvers().first())", imports = {}))
    public static /* synthetic */ void getNettyDns$annotations() {
    }
}
