package com.paytm.sprint.sdk.sdui.actions;

import Cb.FjjWA4N;
import Cb.HUwff;
import Cb.Q5YIo;
import com.paytm.sprint.sdk.SprintDataType;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@p739yb.SFMiYa
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u0000 :2\u00020\u0001:\u0002;:BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0004\b\t\u0010\nBY\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001aJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001aJ\u001c\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJT\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0007HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u001aJ\u0010\u0010#\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b'\u0010(R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010)\u0012\u0004\b+\u0010,\u001a\u0004\b*\u0010\u001aR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010)\u0012\u0004\b.\u0010,\u001a\u0004\b-\u0010\u001aR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010)\u0012\u0004\b0\u0010,\u001a\u0004\b/\u0010\u001aR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010)\u0012\u0004\b2\u0010,\u001a\u0004\b1\u0010\u001aR,\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u00103\u0012\u0004\b5\u0010,\u001a\u0004\b4\u0010\u001fR\u0011\u00109\u001a\u0002068F¢\u0006\u0006\u001a\u0004\b7\u00108¨\u0006<"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/LayoutConfig;", "", "", "layoutUrl", "layoutUrlTag", p497q7.SFMiYa.EXTRA_LAYOUT_TYPE, "layoutCacheTag", "", "metaCommands", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "", "seen0", "LCb/FjjWA4N;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "write$Self$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/sdui/actions/LayoutConfig;LBb/LNd998w;LAb/XbU7b;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Ljava/util/Map;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Lcom/paytm/sprint/sdk/sdui/actions/LayoutConfig;", "toString", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getLayoutUrl", "getLayoutUrl$annotations", "()V", "getLayoutUrlTag", "getLayoutUrlTag$annotations", "getLayoutType", "getLayoutType$annotations", "getLayoutCacheTag", "getLayoutCacheTag$annotations", "Ljava/util/Map;", "getMetaCommands", "getMetaCommands$annotations", "Lcom/paytm/sprint/sdk/SprintDataType;", "getResolvedLayoutType", "()Lcom/paytm/sprint/sdk/SprintDataType;", "resolvedLayoutType", "Companion", "$serializer", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LayoutConfig {
    private final String layoutCacheTag;
    private final String layoutType;
    private final String layoutUrl;
    private final String layoutUrlTag;
    private final Map<String, Object> metaCommands;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/LayoutConfig$Companion;", "", "<init>", "()V", "Lyb/AAnYcst;", "Lcom/paytm/sprint/sdk/sdui/actions/LayoutConfig;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final p739yb.AAnYcst serializer() {
            return LayoutConfig$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ LayoutConfig(int i10, String str, String str2, String str3, String str4, Map map, FjjWA4N fjjWA4N) {
        if (1 != (i10 & 1)) {
            Q5YIo.eszJ2B0a(i10, 1, LayoutConfig$$serializer.INSTANCE.getDescriptor());
        }
        this.layoutUrl = str;
        if ((i10 & 2) == 0) {
            this.layoutUrlTag = null;
        } else {
            this.layoutUrlTag = str2;
        }
        if ((i10 & 4) == 0) {
            this.layoutType = null;
        } else {
            this.layoutType = str3;
        }
        if ((i10 & 8) == 0) {
            this.layoutCacheTag = null;
        } else {
            this.layoutCacheTag = str4;
        }
        if ((i10 & 16) == 0) {
            this.metaCommands = MapsKt.emptyMap();
        } else {
            this.metaCommands = map;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LayoutConfig copy$default(LayoutConfig layoutConfig, String str, String str2, String str3, String str4, Map map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = layoutConfig.layoutUrl;
        }
        if ((i10 & 2) != 0) {
            str2 = layoutConfig.layoutUrlTag;
        }
        if ((i10 & 4) != 0) {
            str3 = layoutConfig.layoutType;
        }
        if ((i10 & 8) != 0) {
            str4 = layoutConfig.layoutCacheTag;
        }
        if ((i10 & 16) != 0) {
            map = layoutConfig.metaCommands;
        }
        Map map2 = map;
        String str5 = str3;
        return layoutConfig.copy(str, str2, str5, str4, map2);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$sprint_sdk_release(LayoutConfig self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
        output.c1pvtY(serialDesc, 0, self.layoutUrl);
        if (output.rtsRj(serialDesc, 1) || self.layoutUrlTag != null) {
            output.uTIfLNK0(serialDesc, 1, HUwff.eszJ2B0a, self.layoutUrlTag);
        }
        if (output.rtsRj(serialDesc, 2) || self.layoutType != null) {
            output.uTIfLNK0(serialDesc, 2, HUwff.eszJ2B0a, self.layoutType);
        }
        if (output.rtsRj(serialDesc, 3) || self.layoutCacheTag != null) {
            output.uTIfLNK0(serialDesc, 3, HUwff.eszJ2B0a, self.layoutCacheTag);
        }
        if (!output.rtsRj(serialDesc, 4) && Intrinsics.areEqual(self.metaCommands, MapsKt.emptyMap())) {
            return;
        }
        output.wtGiK9b(serialDesc, 4, MetaCommandsSerializer.INSTANCE, self.metaCommands);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLayoutUrl() {
        return this.layoutUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLayoutUrlTag() {
        return this.layoutUrlTag;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLayoutType() {
        return this.layoutType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLayoutCacheTag() {
        return this.layoutCacheTag;
    }

    public final Map<String, Object> component5() {
        return this.metaCommands;
    }

    public final LayoutConfig copy(String layoutUrl, String layoutUrlTag, String layoutType, String layoutCacheTag, Map<String, ? extends Object> metaCommands) {
        Intrinsics.checkNotNullParameter(layoutUrl, "layoutUrl");
        Intrinsics.checkNotNullParameter(metaCommands, "metaCommands");
        return new LayoutConfig(layoutUrl, layoutUrlTag, layoutType, layoutCacheTag, metaCommands);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LayoutConfig)) {
            return false;
        }
        LayoutConfig layoutConfig = (LayoutConfig) other;
        return Intrinsics.areEqual(this.layoutUrl, layoutConfig.layoutUrl) && Intrinsics.areEqual(this.layoutUrlTag, layoutConfig.layoutUrlTag) && Intrinsics.areEqual(this.layoutType, layoutConfig.layoutType) && Intrinsics.areEqual(this.layoutCacheTag, layoutConfig.layoutCacheTag) && Intrinsics.areEqual(this.metaCommands, layoutConfig.metaCommands);
    }

    public final String getLayoutCacheTag() {
        return this.layoutCacheTag;
    }

    public final String getLayoutType() {
        return this.layoutType;
    }

    public final String getLayoutUrl() {
        return this.layoutUrl;
    }

    public final String getLayoutUrlTag() {
        return this.layoutUrlTag;
    }

    public final Map<String, Object> getMetaCommands() {
        return this.metaCommands;
    }

    public final SprintDataType getResolvedLayoutType() {
        SprintDataType sprintDataTypeFromString;
        String str = this.layoutType;
        return (str == null || (sprintDataTypeFromString = SprintDataType.INSTANCE.fromString(str)) == null) ? SprintDataType.INSTANCE.detect(this.layoutUrl) : sprintDataTypeFromString;
    }

    public int hashCode() {
        int iHashCode = this.layoutUrl.hashCode() * 31;
        String str = this.layoutUrlTag;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.layoutType;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.layoutCacheTag;
        return ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.metaCommands.hashCode();
    }

    public String toString() {
        return "LayoutConfig(layoutUrl=" + this.layoutUrl + ", layoutUrlTag=" + this.layoutUrlTag + ", layoutType=" + this.layoutType + ", layoutCacheTag=" + this.layoutCacheTag + ", metaCommands=" + this.metaCommands + ")";
    }

    public LayoutConfig(String layoutUrl, String str, String str2, String str3, Map<String, ? extends Object> metaCommands) {
        Intrinsics.checkNotNullParameter(layoutUrl, "layoutUrl");
        Intrinsics.checkNotNullParameter(metaCommands, "metaCommands");
        this.layoutUrl = layoutUrl;
        this.layoutUrlTag = str;
        this.layoutType = str2;
        this.layoutCacheTag = str3;
        this.metaCommands = metaCommands;
    }

    public /* synthetic */ LayoutConfig(String str, String str2, String str3, String str4, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? MapsKt.emptyMap() : map);
    }

    public static /* synthetic */ void getLayoutCacheTag$annotations() {
    }

    public static /* synthetic */ void getLayoutType$annotations() {
    }

    public static /* synthetic */ void getLayoutUrl$annotations() {
    }

    public static /* synthetic */ void getLayoutUrlTag$annotations() {
    }

    @p739yb.SFMiYa(with = MetaCommandsSerializer.class)
    public static /* synthetic */ void getMetaCommands$annotations() {
    }
}
