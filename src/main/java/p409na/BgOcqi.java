package p409na;

import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import p499qa.Bv3FS;
import p499qa.ItX6BnZf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class BgOcqi implements Serializable {
    public static final MY3jR Companion = new MY3jR(null);
    private static final BgOcqi HTTP;
    private static final BgOcqi HTTPS;
    private static final BgOcqi SOCKS;
    private static final BgOcqi WS;
    private static final BgOcqi WSS;
    private static final Map<String, BgOcqi> byName;
    private final int defaultPort;
    private final String name;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Map aXYSYCVY() {
            return BgOcqi.byName;
        }

        public final BgOcqi eLbhX59K() {
            return BgOcqi.HTTP;
        }

        public final BgOcqi eszJ2B0a(String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            String strELbhX59K = ItX6BnZf.eLbhX59K(name);
            BgOcqi bgOcqi = (BgOcqi) BgOcqi.Companion.aXYSYCVY().get(strELbhX59K);
            return bgOcqi == null ? new BgOcqi(strELbhX59K, 0) : bgOcqi;
        }

        public MY3jR() {
        }
    }

    static {
        BgOcqi bgOcqi = new BgOcqi("http", 80);
        HTTP = bgOcqi;
        BgOcqi bgOcqi2 = new BgOcqi("https", 443);
        HTTPS = bgOcqi2;
        BgOcqi bgOcqi3 = new BgOcqi("ws", 80);
        WS = bgOcqi3;
        BgOcqi bgOcqi4 = new BgOcqi("wss", 443);
        WSS = bgOcqi4;
        BgOcqi bgOcqi5 = new BgOcqi("socks", 1080);
        SOCKS = bgOcqi5;
        List listListOf = CollectionsKt.listOf((Object[]) new BgOcqi[]{bgOcqi, bgOcqi2, bgOcqi3, bgOcqi4, bgOcqi5});
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listListOf, 10)), 16));
        for (Object obj : listListOf) {
            linkedHashMap.put(((BgOcqi) obj).name, obj);
        }
        byName = linkedHashMap;
    }

    public BgOcqi(String name, int i10) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.defaultPort = i10;
        for (int i11 = 0; i11 < name.length(); i11++) {
            if (!Bv3FS.eszJ2B0a(name.charAt(i11))) {
                throw new IllegalArgumentException("All characters should be lower case");
            }
        }
    }

    public static /* synthetic */ BgOcqi copy$default(BgOcqi bgOcqi, String str, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = bgOcqi.name;
        }
        if ((i11 & 2) != 0) {
            i10 = bgOcqi.defaultPort;
        }
        return bgOcqi.copy(str, i10);
    }

    public final String component1() {
        return this.name;
    }

    public final int component2() {
        return this.defaultPort;
    }

    public final BgOcqi copy(String name, int i10) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new BgOcqi(name, i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BgOcqi)) {
            return false;
        }
        BgOcqi bgOcqi = (BgOcqi) obj;
        return Intrinsics.areEqual(this.name, bgOcqi.name) && this.defaultPort == bgOcqi.defaultPort;
    }

    public final int getDefaultPort() {
        return this.defaultPort;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return (this.name.hashCode() * 31) + Integer.hashCode(this.defaultPort);
    }

    public String toString() {
        return "URLProtocol(name=" + this.name + ", defaultPort=" + this.defaultPort + ')';
    }
}
