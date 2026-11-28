package com.paytm.sprint.sdk;

import com.paytm.sprint.sdk.cache.CacheType;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytm.sprint.sdk.sdui.actions.DataConfig;
import com.paytm.sprint.sdk.sdui.actions.LayoutConfig;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.viewmodel.pHS.gVZkz;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 82\u00020\u0001:\u00018Bs\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0015\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\tHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u00100\u001a\u00020\u0010HÆ\u0003Jy\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001J\u0013\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00105\u001a\u000206HÖ\u0001J\t\u00107\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\"\u001a\u00020#8F¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0011\u0010&\u001a\u00020#8F¢\u0006\u0006\u001a\u0004\b'\u0010%¨\u00069"}, d2 = {"Lcom/paytm/sprint/sdk/SprintModel;", "", "layout", "Lcom/paytm/sprint/sdk/sdui/actions/LayoutConfig;", "data", "Lcom/paytm/sprint/sdk/sdui/actions/DataConfig;", "title", "", p497q7.SFMiYa.EXTRAS, "", "layoutCacheType", "Lcom/paytm/sprint/sdk/cache/CacheType;", "dataCacheType", "mode", "presentationStyle", "refPolicy", "Lcom/paytm/sprint/sdk/RefreshPolicy;", "<init>", "(Lcom/paytm/sprint/sdk/sdui/actions/LayoutConfig;Lcom/paytm/sprint/sdk/sdui/actions/DataConfig;Ljava/lang/String;Ljava/util/Map;Lcom/paytm/sprint/sdk/cache/CacheType;Lcom/paytm/sprint/sdk/cache/CacheType;Ljava/lang/String;Ljava/lang/String;Lcom/paytm/sprint/sdk/RefreshPolicy;)V", "getLayout", "()Lcom/paytm/sprint/sdk/sdui/actions/LayoutConfig;", "getData", "()Lcom/paytm/sprint/sdk/sdui/actions/DataConfig;", "getTitle", "()Ljava/lang/String;", "getExtras", "()Ljava/util/Map;", "getLayoutCacheType", "()Lcom/paytm/sprint/sdk/cache/CacheType;", "getDataCacheType", "getMode", "getPresentationStyle", "getRefPolicy", "()Lcom/paytm/sprint/sdk/RefreshPolicy;", "resolvedLayoutType", "Lcom/paytm/sprint/sdk/SprintDataType;", "getResolvedLayoutType", "()Lcom/paytm/sprint/sdk/SprintDataType;", "resolvedDataType", "getResolvedDataType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "Companion", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SprintModel {
    private final DataConfig data;
    private final CacheType dataCacheType;
    private final Map<String, String> extras;
    private final LayoutConfig layout;
    private final CacheType layoutCacheType;
    private final String mode;
    private final String presentationStyle;
    private final RefreshPolicy refPolicy;
    private final String title;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J8\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u000bJP\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007¨\u0006\u0011"}, d2 = {"Lcom/paytm/sprint/sdk/SprintModel$Companion;", "", "<init>", "()V", "fromLocalJson", "Lcom/paytm/sprint/sdk/SprintModel;", "layoutFile", "", "dataFile", "title", p497q7.SFMiYa.EXTRAS, "", "fromNetwork", "layoutUrl", "dataUrl", "layoutCacheTag", "dataCacheTag", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SprintModel fromLocalJson$default(Companion companion, String str, String str2, String str3, Map map, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                str3 = null;
            }
            if ((i10 & 8) != 0) {
                map = MapsKt.emptyMap();
            }
            return companion.fromLocalJson(str, str2, str3, map);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SprintModel fromNetwork$default(Companion companion, String str, String str2, String str3, Map map, String str4, String str5, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                str3 = null;
            }
            if ((i10 & 8) != 0) {
                map = MapsKt.emptyMap();
            }
            if ((i10 & 16) != 0) {
                str4 = null;
            }
            if ((i10 & 32) != 0) {
                str5 = null;
            }
            return companion.fromNetwork(str, str2, str3, map, str4, str5);
        }

        public final SprintModel fromLocalJson(String layoutFile, String dataFile, String title, Map<String, String> extras) {
            Intrinsics.checkNotNullParameter(layoutFile, "layoutFile");
            Intrinsics.checkNotNullParameter(dataFile, "dataFile");
            Intrinsics.checkNotNullParameter(extras, "extras");
            String str = null;
            String str2 = null;
            LayoutConfig layoutConfig = new LayoutConfig(layoutFile, str, "localjson", str2, MapsKt.emptyMap(), 2, (DefaultConstructorMarker) null);
            String str3 = "localjson";
            String str4 = null;
            CacheType cacheType = null;
            String str5 = null;
            RefreshPolicy refreshPolicy = null;
            byte b10 = 0 == true ? 1 : 0;
            return new SprintModel(layoutConfig, new DataConfig(dataFile, str, str3, str2, MapsKt.emptyMap(), str4, 34, null), title, extras, cacheType, 0 == true ? 1 : 0, str5, b10, refreshPolicy, 496, null);
        }

        public final SprintModel fromNetwork(String layoutUrl, String dataUrl, String title, Map<String, String> extras, String layoutCacheTag, String dataCacheTag) {
            Intrinsics.checkNotNullParameter(layoutUrl, "layoutUrl");
            Intrinsics.checkNotNullParameter(dataUrl, "dataUrl");
            Intrinsics.checkNotNullParameter(extras, "extras");
            String str = null;
            LayoutConfig layoutConfig = new LayoutConfig(layoutUrl, str, "network", layoutCacheTag, MapsKt.emptyMap(), 2, (DefaultConstructorMarker) null);
            String str2 = "network";
            String str3 = null;
            CacheType cacheType = null;
            String str4 = null;
            RefreshPolicy refreshPolicy = null;
            byte b10 = 0 == true ? 1 : 0;
            return new SprintModel(layoutConfig, new DataConfig(dataUrl, str, str2, dataCacheTag, MapsKt.emptyMap(), str3, 34, null), title, extras, cacheType, 0 == true ? 1 : 0, str4, b10, refreshPolicy, 496, null);
        }

        private Companion() {
        }
    }

    public SprintModel(LayoutConfig layout, DataConfig data, String str, Map<String, String> extras, CacheType cacheType, CacheType cacheType2, String str2, String str3, RefreshPolicy refPolicy) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(extras, "extras");
        Intrinsics.checkNotNullParameter(refPolicy, "refPolicy");
        this.layout = layout;
        this.data = data;
        this.title = str;
        this.extras = extras;
        this.layoutCacheType = cacheType;
        this.dataCacheType = cacheType2;
        this.mode = str2;
        this.presentationStyle = str3;
        this.refPolicy = refPolicy;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SprintModel copy$default(SprintModel sprintModel, LayoutConfig layoutConfig, DataConfig dataConfig, String str, Map map, CacheType cacheType, CacheType cacheType2, String str2, String str3, RefreshPolicy refreshPolicy, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            layoutConfig = sprintModel.layout;
        }
        if ((i10 & 2) != 0) {
            dataConfig = sprintModel.data;
        }
        if ((i10 & 4) != 0) {
            str = sprintModel.title;
        }
        if ((i10 & 8) != 0) {
            map = sprintModel.extras;
        }
        if ((i10 & 16) != 0) {
            cacheType = sprintModel.layoutCacheType;
        }
        if ((i10 & 32) != 0) {
            cacheType2 = sprintModel.dataCacheType;
        }
        if ((i10 & 64) != 0) {
            str2 = sprintModel.mode;
        }
        if ((i10 & 128) != 0) {
            str3 = sprintModel.presentationStyle;
        }
        if ((i10 & 256) != 0) {
            refreshPolicy = sprintModel.refPolicy;
        }
        String str4 = str3;
        RefreshPolicy refreshPolicy2 = refreshPolicy;
        CacheType cacheType3 = cacheType2;
        String str5 = str2;
        CacheType cacheType4 = cacheType;
        String str6 = str;
        return sprintModel.copy(layoutConfig, dataConfig, str6, map, cacheType4, cacheType3, str5, str4, refreshPolicy2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LayoutConfig getLayout() {
        return this.layout;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DataConfig getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final Map<String, String> component4() {
        return this.extras;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CacheType getLayoutCacheType() {
        return this.layoutCacheType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CacheType getDataCacheType() {
        return this.dataCacheType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getMode() {
        return this.mode;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPresentationStyle() {
        return this.presentationStyle;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final RefreshPolicy getRefPolicy() {
        return this.refPolicy;
    }

    public final SprintModel copy(LayoutConfig layout, DataConfig data, String title, Map<String, String> extras, CacheType layoutCacheType, CacheType dataCacheType, String mode, String presentationStyle, RefreshPolicy refPolicy) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(extras, "extras");
        Intrinsics.checkNotNullParameter(refPolicy, "refPolicy");
        return new SprintModel(layout, data, title, extras, layoutCacheType, dataCacheType, mode, presentationStyle, refPolicy);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SprintModel)) {
            return false;
        }
        SprintModel sprintModel = (SprintModel) other;
        return Intrinsics.areEqual(this.layout, sprintModel.layout) && Intrinsics.areEqual(this.data, sprintModel.data) && Intrinsics.areEqual(this.title, sprintModel.title) && Intrinsics.areEqual(this.extras, sprintModel.extras) && this.layoutCacheType == sprintModel.layoutCacheType && this.dataCacheType == sprintModel.dataCacheType && Intrinsics.areEqual(this.mode, sprintModel.mode) && Intrinsics.areEqual(this.presentationStyle, sprintModel.presentationStyle) && this.refPolicy == sprintModel.refPolicy;
    }

    public final DataConfig getData() {
        return this.data;
    }

    public final CacheType getDataCacheType() {
        return this.dataCacheType;
    }

    public final Map<String, String> getExtras() {
        return this.extras;
    }

    public final LayoutConfig getLayout() {
        return this.layout;
    }

    public final CacheType getLayoutCacheType() {
        return this.layoutCacheType;
    }

    public final String getMode() {
        return this.mode;
    }

    public final String getPresentationStyle() {
        return this.presentationStyle;
    }

    public final RefreshPolicy getRefPolicy() {
        return this.refPolicy;
    }

    public final SprintDataType getResolvedDataType() {
        return this.data.getResolvedDataType();
    }

    public final SprintDataType getResolvedLayoutType() {
        return this.layout.getResolvedLayoutType();
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = ((this.layout.hashCode() * 31) + this.data.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.extras.hashCode()) * 31;
        CacheType cacheType = this.layoutCacheType;
        int iHashCode3 = (iHashCode2 + (cacheType == null ? 0 : cacheType.hashCode())) * 31;
        CacheType cacheType2 = this.dataCacheType;
        int iHashCode4 = (iHashCode3 + (cacheType2 == null ? 0 : cacheType2.hashCode())) * 31;
        String str2 = this.mode;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.presentationStyle;
        return ((iHashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.refPolicy.hashCode();
    }

    public String toString() {
        return "SprintModel(layout=" + this.layout + ", data=" + this.data + ", title=" + this.title + ", extras=" + this.extras + ", layoutCacheType=" + this.layoutCacheType + ", dataCacheType=" + this.dataCacheType + gVZkz.LZRZTvIjbZhMo + this.mode + ", presentationStyle=" + this.presentationStyle + ", refPolicy=" + this.refPolicy + ")";
    }

    public /* synthetic */ SprintModel(LayoutConfig layoutConfig, DataConfig dataConfig, String str, Map map, CacheType cacheType, CacheType cacheType2, String str2, String str3, RefreshPolicy refreshPolicy, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(layoutConfig, dataConfig, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? MapsKt.emptyMap() : map, (i10 & 16) != 0 ? null : cacheType, (i10 & 32) != 0 ? null : cacheType2, (i10 & 64) != 0 ? null : str2, (i10 & 128) != 0 ? null : str3, (i10 & 256) != 0 ? RefreshPolicy.DEFAULT : refreshPolicy);
    }
}
