package com.paytm.sprint.sdk.analytics;

import Cb.FjjWA4N;
import Cb.HUwff;
import Cb.Q5YIo;
import Cb.QChIE25g;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@p739yb.SFMiYa
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0087\b\u0018\u0000 J2\u00020\u0001:\u0002KJBM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010Bk\b\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u000f\u0010\u0015J'\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b!\u0010 J\u0010\u0010\"\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b&\u0010'J\u001c\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000bHÆ\u0003¢\u0006\u0004\b(\u0010)J\u0012\u0010*\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b*\u0010+Jd\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b.\u0010 J\u0010\u0010/\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b/\u00100J\u001a\u00103\u001a\u0002022\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b3\u00104R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u00105\u0012\u0004\b7\u00108\u001a\u0004\b6\u0010 R \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u00105\u0012\u0004\b:\u00108\u001a\u0004\b9\u0010 R \u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010;\u0012\u0004\b=\u00108\u001a\u0004\b<\u0010#R \u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010>\u0012\u0004\b@\u00108\u001a\u0004\b?\u0010%R \u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010A\u0012\u0004\bC\u00108\u001a\u0004\bB\u0010'R,\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u0010D\u0012\u0004\bF\u00108\u001a\u0004\bE\u0010)R\"\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000e\u0010G\u0012\u0004\bI\u00108\u001a\u0004\bH\u0010+¨\u0006L"}, d2 = {"Lcom/paytm/sprint/sdk/analytics/AnalyticsPayload;", "", "", "eventName", "eventType", "", "timestamp", "Lcom/paytm/sprint/sdk/analytics/ComponentInfo;", "component", "Lcom/paytm/sprint/sdk/analytics/InteractionInfo;", "interaction", "", "properties", "Lkotlinx/serialization/json/JsonElement;", "data", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLcom/paytm/sprint/sdk/analytics/ComponentInfo;Lcom/paytm/sprint/sdk/analytics/InteractionInfo;Ljava/util/Map;Lkotlinx/serialization/json/JsonElement;)V", "", "seen0", "LCb/FjjWA4N;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;JLcom/paytm/sprint/sdk/analytics/ComponentInfo;Lcom/paytm/sprint/sdk/analytics/InteractionInfo;Ljava/util/Map;Lkotlinx/serialization/json/JsonElement;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "write$Self$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/analytics/AnalyticsPayload;LBb/LNd998w;LAb/XbU7b;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "()J", "component4", "()Lcom/paytm/sprint/sdk/analytics/ComponentInfo;", "component5", "()Lcom/paytm/sprint/sdk/analytics/InteractionInfo;", "component6", "()Ljava/util/Map;", "component7", "()Lkotlinx/serialization/json/JsonElement;", "copy", "(Ljava/lang/String;Ljava/lang/String;JLcom/paytm/sprint/sdk/analytics/ComponentInfo;Lcom/paytm/sprint/sdk/analytics/InteractionInfo;Ljava/util/Map;Lkotlinx/serialization/json/JsonElement;)Lcom/paytm/sprint/sdk/analytics/AnalyticsPayload;", "toString", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getEventName", "getEventName$annotations", "()V", "getEventType", "getEventType$annotations", "J", "getTimestamp", "getTimestamp$annotations", "Lcom/paytm/sprint/sdk/analytics/ComponentInfo;", "getComponent", "getComponent$annotations", "Lcom/paytm/sprint/sdk/analytics/InteractionInfo;", "getInteraction", "getInteraction$annotations", "Ljava/util/Map;", "getProperties", "getProperties$annotations", "Lkotlinx/serialization/json/JsonElement;", "getData", "getData$annotations", "Companion", "$serializer", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AnalyticsPayload {
    private static final p739yb.AAnYcst[] $childSerializers;
    private final ComponentInfo component;
    private final JsonElement data;
    private final String eventName;
    private final String eventType;
    private final InteractionInfo interaction;
    private final Map<String, String> properties;
    private final long timestamp;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/analytics/AnalyticsPayload$Companion;", "", "<init>", "()V", "Lyb/AAnYcst;", "Lcom/paytm/sprint/sdk/analytics/AnalyticsPayload;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final p739yb.AAnYcst serializer() {
            return AnalyticsPayload$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        p739yb.AAnYcst aAnYcstSerializer = InteractionInfo.INSTANCE.serializer();
        HUwff hUwff = HUwff.eszJ2B0a;
        $childSerializers = new p739yb.AAnYcst[]{null, null, null, null, aAnYcstSerializer, new QChIE25g(hUwff, hUwff), null};
    }

    public /* synthetic */ AnalyticsPayload(int i10, String str, String str2, long j10, ComponentInfo componentInfo, InteractionInfo interactionInfo, Map map, JsonElement jsonElement, FjjWA4N fjjWA4N) {
        if (127 != (i10 & 127)) {
            Q5YIo.eszJ2B0a(i10, 127, AnalyticsPayload$$serializer.INSTANCE.getDescriptor());
        }
        this.eventName = str;
        this.eventType = str2;
        this.timestamp = j10;
        this.component = componentInfo;
        this.interaction = interactionInfo;
        this.properties = map;
        this.data = jsonElement;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AnalyticsPayload copy$default(AnalyticsPayload analyticsPayload, String str, String str2, long j10, ComponentInfo componentInfo, InteractionInfo interactionInfo, Map map, JsonElement jsonElement, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = analyticsPayload.eventName;
        }
        if ((i10 & 2) != 0) {
            str2 = analyticsPayload.eventType;
        }
        if ((i10 & 4) != 0) {
            j10 = analyticsPayload.timestamp;
        }
        if ((i10 & 8) != 0) {
            componentInfo = analyticsPayload.component;
        }
        if ((i10 & 16) != 0) {
            interactionInfo = analyticsPayload.interaction;
        }
        if ((i10 & 32) != 0) {
            map = analyticsPayload.properties;
        }
        if ((i10 & 64) != 0) {
            jsonElement = analyticsPayload.data;
        }
        long j11 = j10;
        return analyticsPayload.copy(str, str2, j11, componentInfo, interactionInfo, map, jsonElement);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$sprint_sdk_release(AnalyticsPayload self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
        p739yb.AAnYcst[] aAnYcstArr = $childSerializers;
        output.c1pvtY(serialDesc, 0, self.eventName);
        output.c1pvtY(serialDesc, 1, self.eventType);
        output.jdF33N(serialDesc, 2, self.timestamp);
        output.wtGiK9b(serialDesc, 3, ComponentInfo$$serializer.INSTANCE, self.component);
        output.wtGiK9b(serialDesc, 4, aAnYcstArr[4], self.interaction);
        output.wtGiK9b(serialDesc, 5, aAnYcstArr[5], self.properties);
        output.uTIfLNK0(serialDesc, 6, Db.Gyx10a.eszJ2B0a, self.data);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEventName() {
        return this.eventName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEventType() {
        return this.eventType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ComponentInfo getComponent() {
        return this.component;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final InteractionInfo getInteraction() {
        return this.interaction;
    }

    public final Map<String, String> component6() {
        return this.properties;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final JsonElement getData() {
        return this.data;
    }

    public final AnalyticsPayload copy(String eventName, String eventType, long timestamp, ComponentInfo component, InteractionInfo interaction, Map<String, String> properties, JsonElement data) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        Intrinsics.checkNotNullParameter(properties, "properties");
        return new AnalyticsPayload(eventName, eventType, timestamp, component, interaction, properties, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnalyticsPayload)) {
            return false;
        }
        AnalyticsPayload analyticsPayload = (AnalyticsPayload) other;
        return Intrinsics.areEqual(this.eventName, analyticsPayload.eventName) && Intrinsics.areEqual(this.eventType, analyticsPayload.eventType) && this.timestamp == analyticsPayload.timestamp && Intrinsics.areEqual(this.component, analyticsPayload.component) && Intrinsics.areEqual(this.interaction, analyticsPayload.interaction) && Intrinsics.areEqual(this.properties, analyticsPayload.properties) && Intrinsics.areEqual(this.data, analyticsPayload.data);
    }

    public final ComponentInfo getComponent() {
        return this.component;
    }

    public final JsonElement getData() {
        return this.data;
    }

    public final String getEventName() {
        return this.eventName;
    }

    public final String getEventType() {
        return this.eventType;
    }

    public final InteractionInfo getInteraction() {
        return this.interaction;
    }

    public final Map<String, String> getProperties() {
        return this.properties;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.eventName.hashCode() * 31) + this.eventType.hashCode()) * 31) + Long.hashCode(this.timestamp)) * 31) + this.component.hashCode()) * 31) + this.interaction.hashCode()) * 31) + this.properties.hashCode()) * 31;
        JsonElement jsonElement = this.data;
        return iHashCode + (jsonElement == null ? 0 : jsonElement.hashCode());
    }

    public String toString() {
        return "AnalyticsPayload(eventName=" + this.eventName + ", eventType=" + this.eventType + ", timestamp=" + this.timestamp + ", component=" + this.component + ", interaction=" + this.interaction + ", properties=" + this.properties + ", data=" + this.data + ")";
    }

    public AnalyticsPayload(String eventName, String eventType, long j10, ComponentInfo component, InteractionInfo interaction, Map<String, String> properties, JsonElement jsonElement) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        Intrinsics.checkNotNullParameter(properties, "properties");
        this.eventName = eventName;
        this.eventType = eventType;
        this.timestamp = j10;
        this.component = component;
        this.interaction = interaction;
        this.properties = properties;
        this.data = jsonElement;
    }

    public static /* synthetic */ void getComponent$annotations() {
    }

    public static /* synthetic */ void getData$annotations() {
    }

    public static /* synthetic */ void getEventName$annotations() {
    }

    public static /* synthetic */ void getEventType$annotations() {
    }

    public static /* synthetic */ void getInteraction$annotations() {
    }

    public static /* synthetic */ void getProperties$annotations() {
    }

    public static /* synthetic */ void getTimestamp$annotations() {
    }
}
