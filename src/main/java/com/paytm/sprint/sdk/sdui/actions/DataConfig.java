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
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u0000 >2\u00020\u0001:\u0002?>BU\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bBY\b\u0010\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u0010J'\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001bJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001bJ\u001c\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u001bJ`\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010\u001bJ\u0010\u0010%\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b)\u0010*R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010+\u0012\u0004\b-\u0010.\u001a\u0004\b,\u0010\u001bR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010+\u0012\u0004\b0\u0010.\u001a\u0004\b/\u0010\u001bR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010+\u0012\u0004\b2\u0010.\u001a\u0004\b1\u0010\u001bR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010+\u0012\u0004\b4\u0010.\u001a\u0004\b3\u0010\u001bR,\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u00105\u0012\u0004\b7\u0010.\u001a\u0004\b6\u0010 R\"\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010+\u0012\u0004\b9\u0010.\u001a\u0004\b8\u0010\u001bR\u0011\u0010=\u001a\u00020:8F¢\u0006\u0006\u001a\u0004\b;\u0010<¨\u0006@"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/DataConfig;", "", "", "dataUrl", "dataUrlTag", "dataType", "dataCacheTag", "", "metaCommands", "dataInline", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)V", "", "seen0", "LCb/FjjWA4N;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "write$Self$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/sdui/actions/DataConfig;LBb/LNd998w;LAb/XbU7b;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Ljava/util/Map;", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)Lcom/paytm/sprint/sdk/sdui/actions/DataConfig;", "toString", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getDataUrl", "getDataUrl$annotations", "()V", "getDataUrlTag", "getDataUrlTag$annotations", "getDataType", "getDataType$annotations", "getDataCacheTag", "getDataCacheTag$annotations", "Ljava/util/Map;", "getMetaCommands", "getMetaCommands$annotations", "getDataInline", "getDataInline$annotations", "Lcom/paytm/sprint/sdk/SprintDataType;", "getResolvedDataType", "()Lcom/paytm/sprint/sdk/SprintDataType;", "resolvedDataType", "Companion", "$serializer", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DataConfig {
    private final String dataCacheTag;
    private final String dataInline;
    private final String dataType;
    private final String dataUrl;
    private final String dataUrlTag;
    private final Map<String, Object> metaCommands;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/DataConfig$Companion;", "", "<init>", "()V", "Lyb/AAnYcst;", "Lcom/paytm/sprint/sdk/sdui/actions/DataConfig;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final p739yb.AAnYcst serializer() {
            return DataConfig$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ DataConfig(int i10, String str, String str2, String str3, String str4, Map map, FjjWA4N fjjWA4N) {
        if (1 != (i10 & 1)) {
            Q5YIo.eszJ2B0a(i10, 1, DataConfig$$serializer.INSTANCE.getDescriptor());
        }
        this.dataUrl = str;
        if ((i10 & 2) == 0) {
            this.dataUrlTag = null;
        } else {
            this.dataUrlTag = str2;
        }
        if ((i10 & 4) == 0) {
            this.dataType = null;
        } else {
            this.dataType = str3;
        }
        if ((i10 & 8) == 0) {
            this.dataCacheTag = null;
        } else {
            this.dataCacheTag = str4;
        }
        if ((i10 & 16) == 0) {
            this.metaCommands = MapsKt.emptyMap();
        } else {
            this.metaCommands = map;
        }
        this.dataInline = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DataConfig copy$default(DataConfig dataConfig, String str, String str2, String str3, String str4, Map map, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = dataConfig.dataUrl;
        }
        if ((i10 & 2) != 0) {
            str2 = dataConfig.dataUrlTag;
        }
        if ((i10 & 4) != 0) {
            str3 = dataConfig.dataType;
        }
        if ((i10 & 8) != 0) {
            str4 = dataConfig.dataCacheTag;
        }
        if ((i10 & 16) != 0) {
            map = dataConfig.metaCommands;
        }
        if ((i10 & 32) != 0) {
            str5 = dataConfig.dataInline;
        }
        Map map2 = map;
        String str6 = str5;
        return dataConfig.copy(str, str2, str3, str4, map2, str6);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$sprint_sdk_release(DataConfig self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
        output.c1pvtY(serialDesc, 0, self.dataUrl);
        if (output.rtsRj(serialDesc, 1) || self.dataUrlTag != null) {
            output.uTIfLNK0(serialDesc, 1, HUwff.eszJ2B0a, self.dataUrlTag);
        }
        if (output.rtsRj(serialDesc, 2) || self.dataType != null) {
            output.uTIfLNK0(serialDesc, 2, HUwff.eszJ2B0a, self.dataType);
        }
        if (output.rtsRj(serialDesc, 3) || self.dataCacheTag != null) {
            output.uTIfLNK0(serialDesc, 3, HUwff.eszJ2B0a, self.dataCacheTag);
        }
        if (!output.rtsRj(serialDesc, 4) && Intrinsics.areEqual(self.metaCommands, MapsKt.emptyMap())) {
            return;
        }
        output.wtGiK9b(serialDesc, 4, MetaCommandsSerializer.INSTANCE, self.metaCommands);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDataUrl() {
        return this.dataUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDataUrlTag() {
        return this.dataUrlTag;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDataType() {
        return this.dataType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDataCacheTag() {
        return this.dataCacheTag;
    }

    public final Map<String, Object> component5() {
        return this.metaCommands;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDataInline() {
        return this.dataInline;
    }

    public final DataConfig copy(String dataUrl, String dataUrlTag, String dataType, String dataCacheTag, Map<String, ? extends Object> metaCommands, String dataInline) {
        Intrinsics.checkNotNullParameter(dataUrl, "dataUrl");
        Intrinsics.checkNotNullParameter(metaCommands, "metaCommands");
        return new DataConfig(dataUrl, dataUrlTag, dataType, dataCacheTag, metaCommands, dataInline);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataConfig)) {
            return false;
        }
        DataConfig dataConfig = (DataConfig) other;
        return Intrinsics.areEqual(this.dataUrl, dataConfig.dataUrl) && Intrinsics.areEqual(this.dataUrlTag, dataConfig.dataUrlTag) && Intrinsics.areEqual(this.dataType, dataConfig.dataType) && Intrinsics.areEqual(this.dataCacheTag, dataConfig.dataCacheTag) && Intrinsics.areEqual(this.metaCommands, dataConfig.metaCommands) && Intrinsics.areEqual(this.dataInline, dataConfig.dataInline);
    }

    public final String getDataCacheTag() {
        return this.dataCacheTag;
    }

    public final String getDataInline() {
        return this.dataInline;
    }

    public final String getDataType() {
        return this.dataType;
    }

    public final String getDataUrl() {
        return this.dataUrl;
    }

    public final String getDataUrlTag() {
        return this.dataUrlTag;
    }

    public final Map<String, Object> getMetaCommands() {
        return this.metaCommands;
    }

    public final SprintDataType getResolvedDataType() {
        SprintDataType sprintDataTypeFromString;
        if (this.dataInline != null) {
            return SprintDataType.INLINE;
        }
        String str = this.dataType;
        return (str == null || (sprintDataTypeFromString = SprintDataType.INSTANCE.fromString(str)) == null) ? SprintDataType.INSTANCE.detect(this.dataUrl) : sprintDataTypeFromString;
    }

    public int hashCode() {
        int iHashCode = this.dataUrl.hashCode() * 31;
        String str = this.dataUrlTag;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.dataType;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.dataCacheTag;
        int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.metaCommands.hashCode()) * 31;
        String str4 = this.dataInline;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "DataConfig(dataUrl=" + this.dataUrl + ", dataUrlTag=" + this.dataUrlTag + ", dataType=" + this.dataType + ", dataCacheTag=" + this.dataCacheTag + ", metaCommands=" + this.metaCommands + ", dataInline=" + this.dataInline + ")";
    }

    public DataConfig(String dataUrl, String str, String str2, String str3, Map<String, ? extends Object> metaCommands, String str4) {
        Intrinsics.checkNotNullParameter(dataUrl, "dataUrl");
        Intrinsics.checkNotNullParameter(metaCommands, "metaCommands");
        this.dataUrl = dataUrl;
        this.dataUrlTag = str;
        this.dataType = str2;
        this.dataCacheTag = str3;
        this.metaCommands = metaCommands;
        this.dataInline = str4;
    }

    public /* synthetic */ DataConfig(String str, String str2, String str3, String str4, Map map, String str5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? MapsKt.emptyMap() : map, (i10 & 32) != 0 ? null : str5);
    }

    public static /* synthetic */ void getDataCacheTag$annotations() {
    }

    public static /* synthetic */ void getDataInline$annotations() {
    }

    public static /* synthetic */ void getDataType$annotations() {
    }

    public static /* synthetic */ void getDataUrl$annotations() {
    }

    public static /* synthetic */ void getDataUrlTag$annotations() {
    }

    @p739yb.SFMiYa(with = MetaCommandsSerializer.class)
    public static /* synthetic */ void getMetaCommands$annotations() {
    }
}
