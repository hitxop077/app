package com.paytm.sprint.sdk.analytics;

import Cb.FjjWA4N;
import Cb.HUwff;
import Cb.QChIE25g;
import Cb.RNKsLmd;
import Cb.YcaGN;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@p739yb.SFMiYa
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0087\b\u0018\u0000 C2\u00020\u0001:\u0002DCBe\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\r\u0010\u000eBm\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\r\u0010\u0012J'\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001dJ\u001c\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b%\u0010\u001dJ\u0012\u0010&\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b&\u0010\u001dJn\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b)\u0010\u001dJ\u0010\u0010*\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b*\u0010+J\u001a\u0010.\u001a\u00020-2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b.\u0010/R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u00100\u0012\u0004\b2\u00103\u001a\u0004\b1\u0010\u001dR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u00100\u0012\u0004\b5\u00103\u001a\u0004\b4\u0010\u001dR,\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u00106\u0012\u0004\b8\u00103\u001a\u0004\b7\u0010 R\"\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u00109\u0012\u0004\b;\u00103\u001a\u0004\b:\u0010\"R\"\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010<\u0012\u0004\b>\u00103\u001a\u0004\b=\u0010$R\"\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u00100\u0012\u0004\b@\u00103\u001a\u0004\b?\u0010\u001dR\"\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u00100\u0012\u0004\bB\u00103\u001a\u0004\bA\u0010\u001d¨\u0006E"}, d2 = {"Lcom/paytm/sprint/sdk/analytics/EventConfig;", "", "", "eventName", "condition", "", "properties", "", SFConstants.THRESHOLD, "", "debounceMs", "once", "customPayloadTag", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "LCb/FjjWA4N;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "write$Self$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/analytics/EventConfig;LBb/LNd998w;LAb/XbU7b;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/Map;", "component4", "()Ljava/lang/Integer;", "component5", "()Ljava/lang/Long;", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)Lcom/paytm/sprint/sdk/analytics/EventConfig;", "toString", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getEventName", "getEventName$annotations", "()V", "getCondition", "getCondition$annotations", "Ljava/util/Map;", "getProperties", "getProperties$annotations", "Ljava/lang/Integer;", "getThreshold", "getThreshold$annotations", "Ljava/lang/Long;", "getDebounceMs", "getDebounceMs$annotations", "getOnce", "getOnce$annotations", "getCustomPayloadTag", "getCustomPayloadTag$annotations", "Companion", "$serializer", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class EventConfig {
    private static final p739yb.AAnYcst[] $childSerializers;
    private final String condition;
    private final String customPayloadTag;
    private final Long debounceMs;
    private final String eventName;
    private final String once;
    private final Map<String, String> properties;
    private final Integer threshold;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/analytics/EventConfig$Companion;", "", "<init>", "()V", "Lyb/AAnYcst;", "Lcom/paytm/sprint/sdk/analytics/EventConfig;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final p739yb.AAnYcst serializer() {
            return EventConfig$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        HUwff hUwff = HUwff.eszJ2B0a;
        $childSerializers = new p739yb.AAnYcst[]{null, null, new QChIE25g(hUwff, hUwff), null, null, null, null};
    }

    public EventConfig() {
        this((String) null, (String) null, (Map) null, (Integer) null, (Long) null, (String) null, (String) null, 127, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EventConfig copy$default(EventConfig eventConfig, String str, String str2, Map map, Integer num, Long l10, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = eventConfig.eventName;
        }
        if ((i10 & 2) != 0) {
            str2 = eventConfig.condition;
        }
        if ((i10 & 4) != 0) {
            map = eventConfig.properties;
        }
        if ((i10 & 8) != 0) {
            num = eventConfig.threshold;
        }
        if ((i10 & 16) != 0) {
            l10 = eventConfig.debounceMs;
        }
        if ((i10 & 32) != 0) {
            str3 = eventConfig.once;
        }
        if ((i10 & 64) != 0) {
            str4 = eventConfig.customPayloadTag;
        }
        String str5 = str3;
        String str6 = str4;
        Long l11 = l10;
        Map map2 = map;
        return eventConfig.copy(str, str2, map2, num, l11, str5, str6);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$sprint_sdk_release(EventConfig self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
        p739yb.AAnYcst[] aAnYcstArr = $childSerializers;
        if (output.rtsRj(serialDesc, 0) || self.eventName != null) {
            output.uTIfLNK0(serialDesc, 0, HUwff.eszJ2B0a, self.eventName);
        }
        if (output.rtsRj(serialDesc, 1) || self.condition != null) {
            output.uTIfLNK0(serialDesc, 1, HUwff.eszJ2B0a, self.condition);
        }
        if (output.rtsRj(serialDesc, 2) || !Intrinsics.areEqual(self.properties, MapsKt.emptyMap())) {
            output.wtGiK9b(serialDesc, 2, aAnYcstArr[2], self.properties);
        }
        if (output.rtsRj(serialDesc, 3) || self.threshold != null) {
            output.uTIfLNK0(serialDesc, 3, RNKsLmd.eszJ2B0a, self.threshold);
        }
        if (output.rtsRj(serialDesc, 4) || self.debounceMs != null) {
            output.uTIfLNK0(serialDesc, 4, YcaGN.eszJ2B0a, self.debounceMs);
        }
        if (output.rtsRj(serialDesc, 5) || self.once != null) {
            output.uTIfLNK0(serialDesc, 5, HUwff.eszJ2B0a, self.once);
        }
        if (!output.rtsRj(serialDesc, 6) && self.customPayloadTag == null) {
            return;
        }
        output.uTIfLNK0(serialDesc, 6, HUwff.eszJ2B0a, self.customPayloadTag);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEventName() {
        return this.eventName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCondition() {
        return this.condition;
    }

    public final Map<String, String> component3() {
        return this.properties;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getThreshold() {
        return this.threshold;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getDebounceMs() {
        return this.debounceMs;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getOnce() {
        return this.once;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCustomPayloadTag() {
        return this.customPayloadTag;
    }

    public final EventConfig copy(String eventName, String condition, Map<String, String> properties, Integer threshold, Long debounceMs, String once, String customPayloadTag) {
        Intrinsics.checkNotNullParameter(properties, "properties");
        return new EventConfig(eventName, condition, properties, threshold, debounceMs, once, customPayloadTag);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventConfig)) {
            return false;
        }
        EventConfig eventConfig = (EventConfig) other;
        return Intrinsics.areEqual(this.eventName, eventConfig.eventName) && Intrinsics.areEqual(this.condition, eventConfig.condition) && Intrinsics.areEqual(this.properties, eventConfig.properties) && Intrinsics.areEqual(this.threshold, eventConfig.threshold) && Intrinsics.areEqual(this.debounceMs, eventConfig.debounceMs) && Intrinsics.areEqual(this.once, eventConfig.once) && Intrinsics.areEqual(this.customPayloadTag, eventConfig.customPayloadTag);
    }

    public final String getCondition() {
        return this.condition;
    }

    public final String getCustomPayloadTag() {
        return this.customPayloadTag;
    }

    public final Long getDebounceMs() {
        return this.debounceMs;
    }

    public final String getEventName() {
        return this.eventName;
    }

    public final String getOnce() {
        return this.once;
    }

    public final Map<String, String> getProperties() {
        return this.properties;
    }

    public final Integer getThreshold() {
        return this.threshold;
    }

    public int hashCode() {
        String str = this.eventName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.condition;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.properties.hashCode()) * 31;
        Integer num = this.threshold;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Long l10 = this.debounceMs;
        int iHashCode4 = (iHashCode3 + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str3 = this.once;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.customPayloadTag;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "EventConfig(eventName=" + this.eventName + ", condition=" + this.condition + ", properties=" + this.properties + ", threshold=" + this.threshold + ", debounceMs=" + this.debounceMs + ", once=" + this.once + ", customPayloadTag=" + this.customPayloadTag + ")";
    }

    public /* synthetic */ EventConfig(int i10, String str, String str2, Map map, Integer num, Long l10, String str3, String str4, FjjWA4N fjjWA4N) {
        if ((i10 & 1) == 0) {
            this.eventName = null;
        } else {
            this.eventName = str;
        }
        if ((i10 & 2) == 0) {
            this.condition = null;
        } else {
            this.condition = str2;
        }
        if ((i10 & 4) == 0) {
            this.properties = MapsKt.emptyMap();
        } else {
            this.properties = map;
        }
        if ((i10 & 8) == 0) {
            this.threshold = null;
        } else {
            this.threshold = num;
        }
        if ((i10 & 16) == 0) {
            this.debounceMs = null;
        } else {
            this.debounceMs = l10;
        }
        if ((i10 & 32) == 0) {
            this.once = null;
        } else {
            this.once = str3;
        }
        if ((i10 & 64) == 0) {
            this.customPayloadTag = null;
        } else {
            this.customPayloadTag = str4;
        }
    }

    public EventConfig(String str, String str2, Map<String, String> properties, Integer num, Long l10, String str3, String str4) {
        Intrinsics.checkNotNullParameter(properties, "properties");
        this.eventName = str;
        this.condition = str2;
        this.properties = properties;
        this.threshold = num;
        this.debounceMs = l10;
        this.once = str3;
        this.customPayloadTag = str4;
    }

    public /* synthetic */ EventConfig(String str, String str2, Map map, Integer num, Long l10, String str3, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? MapsKt.emptyMap() : map, (i10 & 8) != 0 ? null : num, (i10 & 16) != 0 ? null : l10, (i10 & 32) != 0 ? null : str3, (i10 & 64) != 0 ? null : str4);
    }

    public static /* synthetic */ void getCondition$annotations() {
    }

    public static /* synthetic */ void getCustomPayloadTag$annotations() {
    }

    public static /* synthetic */ void getDebounceMs$annotations() {
    }

    public static /* synthetic */ void getEventName$annotations() {
    }

    public static /* synthetic */ void getOnce$annotations() {
    }

    public static /* synthetic */ void getProperties$annotations() {
    }

    public static /* synthetic */ void getThreshold$annotations() {
    }
}
