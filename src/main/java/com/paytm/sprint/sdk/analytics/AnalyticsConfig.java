package com.paytm.sprint.sdk.analytics;

import Cb.FjjWA4N;
import Cb.HUwff;
import Cb.QChIE25g;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@p739yb.SFMiYa
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u0000 22\u00020\u0001:\u000232B9\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007¢\u0006\u0004\b\t\u0010\nBK\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u001c\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJB\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b!\u0010\u001aJ\u0010\u0010\"\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b&\u0010'R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010(\u0012\u0004\b*\u0010+\u001a\u0004\b)\u0010\u001aR,\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010,\u0012\u0004\b.\u0010+\u001a\u0004\b-\u0010\u001cR&\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010/\u0012\u0004\b1\u0010+\u001a\u0004\b0\u0010\u001e¨\u00064"}, d2 = {"Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "", "", "dataPath", "", "Lcom/paytm/sprint/sdk/analytics/EventConfig;", "events", "", "emitKey", "<init>", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/List;)V", "", "seen0", "LCb/FjjWA4N;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/util/Map;Ljava/util/List;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "write$Self$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;LBb/LNd998w;LAb/XbU7b;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/Map;", "component3", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/List;)Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "toString", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getDataPath", "getDataPath$annotations", "()V", "Ljava/util/Map;", "getEvents", "getEvents$annotations", "Ljava/util/List;", "getEmitKey", "getEmitKey$annotations", "Companion", "$serializer", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AnalyticsConfig {
    private static final p739yb.AAnYcst[] $childSerializers;
    private final String dataPath;
    private final List<String> emitKey;
    private final Map<String, EventConfig> events;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig$Companion;", "", "<init>", "()V", "Lyb/AAnYcst;", "Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final p739yb.AAnYcst serializer() {
            return AnalyticsConfig$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        HUwff hUwff = HUwff.eszJ2B0a;
        $childSerializers = new p739yb.AAnYcst[]{null, new QChIE25g(hUwff, EventConfig$$serializer.INSTANCE), new Cb.N1vNRFSd(hUwff)};
    }

    public AnalyticsConfig() {
        this((String) null, (Map) null, (List) null, 7, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AnalyticsConfig copy$default(AnalyticsConfig analyticsConfig, String str, Map map, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = analyticsConfig.dataPath;
        }
        if ((i10 & 2) != 0) {
            map = analyticsConfig.events;
        }
        if ((i10 & 4) != 0) {
            list = analyticsConfig.emitKey;
        }
        return analyticsConfig.copy(str, map, list);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$sprint_sdk_release(AnalyticsConfig self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
        p739yb.AAnYcst[] aAnYcstArr = $childSerializers;
        if (output.rtsRj(serialDesc, 0) || self.dataPath != null) {
            output.uTIfLNK0(serialDesc, 0, HUwff.eszJ2B0a, self.dataPath);
        }
        if (output.rtsRj(serialDesc, 1) || !Intrinsics.areEqual(self.events, MapsKt.emptyMap())) {
            output.wtGiK9b(serialDesc, 1, aAnYcstArr[1], self.events);
        }
        if (!output.rtsRj(serialDesc, 2) && Intrinsics.areEqual(self.emitKey, CollectionsKt.emptyList())) {
            return;
        }
        output.wtGiK9b(serialDesc, 2, aAnYcstArr[2], self.emitKey);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDataPath() {
        return this.dataPath;
    }

    public final Map<String, EventConfig> component2() {
        return this.events;
    }

    public final List<String> component3() {
        return this.emitKey;
    }

    public final AnalyticsConfig copy(String dataPath, Map<String, EventConfig> events, List<String> emitKey) {
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(emitKey, "emitKey");
        return new AnalyticsConfig(dataPath, events, emitKey);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnalyticsConfig)) {
            return false;
        }
        AnalyticsConfig analyticsConfig = (AnalyticsConfig) other;
        return Intrinsics.areEqual(this.dataPath, analyticsConfig.dataPath) && Intrinsics.areEqual(this.events, analyticsConfig.events) && Intrinsics.areEqual(this.emitKey, analyticsConfig.emitKey);
    }

    public final String getDataPath() {
        return this.dataPath;
    }

    public final List<String> getEmitKey() {
        return this.emitKey;
    }

    public final Map<String, EventConfig> getEvents() {
        return this.events;
    }

    public int hashCode() {
        String str = this.dataPath;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.events.hashCode()) * 31) + this.emitKey.hashCode();
    }

    public String toString() {
        return "AnalyticsConfig(dataPath=" + this.dataPath + ", events=" + this.events + ", emitKey=" + this.emitKey + ")";
    }

    public /* synthetic */ AnalyticsConfig(int i10, String str, Map map, List list, FjjWA4N fjjWA4N) {
        this.dataPath = (i10 & 1) == 0 ? null : str;
        if ((i10 & 2) == 0) {
            this.events = MapsKt.emptyMap();
        } else {
            this.events = map;
        }
        if ((i10 & 4) == 0) {
            this.emitKey = CollectionsKt.emptyList();
        } else {
            this.emitKey = list;
        }
    }

    public AnalyticsConfig(String str, Map<String, EventConfig> events, List<String> emitKey) {
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(emitKey, "emitKey");
        this.dataPath = str;
        this.events = events;
        this.emitKey = emitKey;
    }

    public /* synthetic */ AnalyticsConfig(String str, Map map, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? MapsKt.emptyMap() : map, (i10 & 4) != 0 ? CollectionsKt.emptyList() : list);
    }

    public static /* synthetic */ void getDataPath$annotations() {
    }

    public static /* synthetic */ void getEmitKey$annotations() {
    }

    public static /* synthetic */ void getEvents$annotations() {
    }
}
