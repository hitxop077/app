package com.paytm.network.sse;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0017B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\n\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u0006J\u001c\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u000e2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\bJ\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u0006J\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u000e2\u0006\u0010\u000f\u001a\u00020\u0006R6\u0010\u0004\u001a*\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005j\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007`\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/paytm/network/sse/SseSubscribeRegistry;", "", "<init>", "()V", "live", "Ljava/util/HashMap;", "", "", "Lcom/paytm/network/sse/SseSubscribeRegistry$Entry;", "Lkotlin/collections/HashMap;", "keyFor", p497q7.SFMiYa.SUBSCRIPTION_ID, "url", "register", "", "key", "entry", "unregister", "", "connId", "liveCount", "", "entries", "Entry", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SseSubscribeRegistry {
    public static final SseSubscribeRegistry INSTANCE = new SseSubscribeRegistry();
    private static final HashMap<String, List<Entry>> live = new HashMap<>();

    private SseSubscribeRegistry() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean unregister$lambda$1(String str, Entry it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Intrinsics.areEqual(it2.getConnId(), str);
    }

    public final synchronized List<Entry> entries(String key) {
        List<Entry> list;
        Intrinsics.checkNotNullParameter(key, "key");
        List<Entry> list2 = live.get(key);
        return (list2 == null || (list = CollectionsKt.toList(list2)) == null) ? CollectionsKt.emptyList() : list;
    }

    public final String keyFor(String subscriptionId, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (subscriptionId == null || StringsKt.isBlank(subscriptionId)) {
            return "url:" + url;
        }
        return "sub:" + subscriptionId;
    }

    public final synchronized int liveCount(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        List<Entry> list = live.get(key);
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public final synchronized List<Entry> register(String key, Entry entry) {
        List<Entry> listEmptyList;
        try {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(entry, "entry");
            HashMap<String, List<Entry>> map = live;
            List<Entry> list = map.get(key);
            if (list == null || (listEmptyList = CollectionsKt.toList(list)) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            List<Entry> arrayList = map.get(key);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                map.put(key, arrayList);
            }
            arrayList.add(entry);
        } catch (Throwable th2) {
            throw th2;
        }
        return listEmptyList;
    }

    public final synchronized void unregister(String key, final String connId) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(connId, "connId");
        HashMap<String, List<Entry>> map = live;
        List<Entry> list = map.get(key);
        if (list != null) {
            CollectionsKt.removeAll((List) list, new Function1() { // from class: com.paytm.network.sse.RkdvoZ
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(SseSubscribeRegistry.unregister$lambda$1(connId, (SseSubscribeRegistry.Entry) obj));
                }
            });
            if (list.isEmpty()) {
                map.remove(key);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003JC\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lcom/paytm/network/sse/SseSubscribeRegistry$Entry;", "", "connId", "", "openedAtMs", "", "url", "openedBy", "connRef", "Ljava/lang/ref/WeakReference;", "Lcom/paytm/network/sse/PaytmSseConnection;", "<init>", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/ref/WeakReference;)V", "getConnId", "()Ljava/lang/String;", "getOpenedAtMs", "()J", "getUrl", "getOpenedBy", "getConnRef", "()Ljava/lang/ref/WeakReference;", "component1", "component2", "component3", "component4", "component5", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Entry {
        private final String connId;
        private final WeakReference<PaytmSseConnection> connRef;
        private final long openedAtMs;
        private final String openedBy;
        private final String url;

        public Entry(String connId, long j10, String url, String openedBy, WeakReference<PaytmSseConnection> weakReference) {
            Intrinsics.checkNotNullParameter(connId, "connId");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(openedBy, "openedBy");
            this.connId = connId;
            this.openedAtMs = j10;
            this.url = url;
            this.openedBy = openedBy;
            this.connRef = weakReference;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Entry copy$default(Entry entry, String str, long j10, String str2, String str3, WeakReference weakReference, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = entry.connId;
            }
            if ((i10 & 2) != 0) {
                j10 = entry.openedAtMs;
            }
            if ((i10 & 4) != 0) {
                str2 = entry.url;
            }
            if ((i10 & 8) != 0) {
                str3 = entry.openedBy;
            }
            if ((i10 & 16) != 0) {
                weakReference = entry.connRef;
            }
            WeakReference weakReference2 = weakReference;
            String str4 = str2;
            return entry.copy(str, j10, str4, str3, weakReference2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getConnId() {
            return this.connId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getOpenedAtMs() {
            return this.openedAtMs;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getOpenedBy() {
            return this.openedBy;
        }

        public final WeakReference<PaytmSseConnection> component5() {
            return this.connRef;
        }

        public final Entry copy(String connId, long openedAtMs, String url, String openedBy, WeakReference<PaytmSseConnection> connRef) {
            Intrinsics.checkNotNullParameter(connId, "connId");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(openedBy, "openedBy");
            return new Entry(connId, openedAtMs, url, openedBy, connRef);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Entry)) {
                return false;
            }
            Entry entry = (Entry) other;
            return Intrinsics.areEqual(this.connId, entry.connId) && this.openedAtMs == entry.openedAtMs && Intrinsics.areEqual(this.url, entry.url) && Intrinsics.areEqual(this.openedBy, entry.openedBy) && Intrinsics.areEqual(this.connRef, entry.connRef);
        }

        public final String getConnId() {
            return this.connId;
        }

        public final WeakReference<PaytmSseConnection> getConnRef() {
            return this.connRef;
        }

        public final long getOpenedAtMs() {
            return this.openedAtMs;
        }

        public final String getOpenedBy() {
            return this.openedBy;
        }

        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            int iHashCode = (this.openedBy.hashCode() + ((this.url.hashCode() + ((Long.hashCode(this.openedAtMs) + (this.connId.hashCode() * 31)) * 31)) * 31)) * 31;
            WeakReference<PaytmSseConnection> weakReference = this.connRef;
            return iHashCode + (weakReference == null ? 0 : weakReference.hashCode());
        }

        public String toString() {
            return "Entry(connId=" + this.connId + ", openedAtMs=" + this.openedAtMs + ", url=" + this.url + ", openedBy=" + this.openedBy + ", connRef=" + this.connRef + ")";
        }

        public /* synthetic */ Entry(String str, long j10, String str2, String str3, WeakReference weakReference, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, j10, str2, (i10 & 8) != 0 ? "?" : str3, (i10 & 16) != 0 ? null : weakReference);
        }
    }
}
