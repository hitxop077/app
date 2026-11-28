package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b$\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u009d\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f\u0012\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u00100\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\fHÆ\u0003J\u0015\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000eHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00104\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0002\u0010'J¨\u0001\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÆ\u0001¢\u0006\u0002\u00106J\u0013\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010:\u001a\u00020\u0013HÖ\u0001J\t\u0010;\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u001d\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0017R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\n\n\u0002\u0010(\u001a\u0004\b&\u0010'¨\u0006<"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/DataProviderSourceConfig;", "", "key", "", "method", "datasourceType", "apiTemplate", "api", "Lcom/paytm/sprint/sdk/sdui/engine/ApiRequestConfig;", "input", "source", "sourceTemplates", "", "args", "", Ac.RFQ3AA8.GTM_KEY_PDP_MORE_SELLER_ACTION_TYPE_FILTER_VALUE, "Lcom/paytm/sprint/sdk/sdui/engine/DataProviderFilter;", "filterTemplate", "position", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/ApiRequestConfig;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Lcom/paytm/sprint/sdk/sdui/engine/DataProviderFilter;Ljava/lang/String;Ljava/lang/Integer;)V", "getKey", "()Ljava/lang/String;", "getMethod", "getDatasourceType", "getApiTemplate", "getApi", "()Lcom/paytm/sprint/sdk/sdui/engine/ApiRequestConfig;", "getInput", "getSource", "getSourceTemplates", "()Ljava/util/List;", "getArgs", "()Ljava/util/Map;", "getFilter", "()Lcom/paytm/sprint/sdk/sdui/engine/DataProviderFilter;", "getFilterTemplate", "getPosition", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/ApiRequestConfig;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Lcom/paytm/sprint/sdk/sdui/engine/DataProviderFilter;Ljava/lang/String;Ljava/lang/Integer;)Lcom/paytm/sprint/sdk/sdui/engine/DataProviderSourceConfig;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DataProviderSourceConfig {
    public static final int $stable = 8;
    private final ApiRequestConfig api;
    private final String apiTemplate;
    private final Map<String, String> args;
    private final String datasourceType;
    private final DataProviderFilter filter;
    private final String filterTemplate;
    private final String input;
    private final String key;
    private final String method;
    private final Integer position;
    private final String source;
    private final List<String> sourceTemplates;

    public DataProviderSourceConfig(String key, String method, String datasourceType, String str, ApiRequestConfig apiRequestConfig, String str2, String str3, List<String> list, Map<String, String> args, DataProviderFilter dataProviderFilter, String str4, Integer num) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(datasourceType, "datasourceType");
        Intrinsics.checkNotNullParameter(args, "args");
        this.key = key;
        this.method = method;
        this.datasourceType = datasourceType;
        this.apiTemplate = str;
        this.api = apiRequestConfig;
        this.input = str2;
        this.source = str3;
        this.sourceTemplates = list;
        this.args = args;
        this.filter = dataProviderFilter;
        this.filterTemplate = str4;
        this.position = num;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DataProviderSourceConfig copy$default(DataProviderSourceConfig dataProviderSourceConfig, String str, String str2, String str3, String str4, ApiRequestConfig apiRequestConfig, String str5, String str6, List list, Map map, DataProviderFilter dataProviderFilter, String str7, Integer num, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = dataProviderSourceConfig.key;
        }
        if ((i10 & 2) != 0) {
            str2 = dataProviderSourceConfig.method;
        }
        if ((i10 & 4) != 0) {
            str3 = dataProviderSourceConfig.datasourceType;
        }
        if ((i10 & 8) != 0) {
            str4 = dataProviderSourceConfig.apiTemplate;
        }
        if ((i10 & 16) != 0) {
            apiRequestConfig = dataProviderSourceConfig.api;
        }
        if ((i10 & 32) != 0) {
            str5 = dataProviderSourceConfig.input;
        }
        if ((i10 & 64) != 0) {
            str6 = dataProviderSourceConfig.source;
        }
        if ((i10 & 128) != 0) {
            list = dataProviderSourceConfig.sourceTemplates;
        }
        if ((i10 & 256) != 0) {
            map = dataProviderSourceConfig.args;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            dataProviderFilter = dataProviderSourceConfig.filter;
        }
        if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            str7 = dataProviderSourceConfig.filterTemplate;
        }
        if ((i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
            num = dataProviderSourceConfig.position;
        }
        String str8 = str7;
        Integer num2 = num;
        Map map2 = map;
        DataProviderFilter dataProviderFilter2 = dataProviderFilter;
        String str9 = str6;
        List list2 = list;
        ApiRequestConfig apiRequestConfig2 = apiRequestConfig;
        String str10 = str5;
        return dataProviderSourceConfig.copy(str, str2, str3, str4, apiRequestConfig2, str10, str9, list2, map2, dataProviderFilter2, str8, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final DataProviderFilter getFilter() {
        return this.filter;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getFilterTemplate() {
        return this.filterTemplate;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Integer getPosition() {
        return this.position;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMethod() {
        return this.method;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDatasourceType() {
        return this.datasourceType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getApiTemplate() {
        return this.apiTemplate;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ApiRequestConfig getApi() {
        return this.api;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getInput() {
        return this.input;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    public final List<String> component8() {
        return this.sourceTemplates;
    }

    public final Map<String, String> component9() {
        return this.args;
    }

    public final DataProviderSourceConfig copy(String key, String method, String datasourceType, String apiTemplate, ApiRequestConfig api, String input, String source, List<String> sourceTemplates, Map<String, String> args, DataProviderFilter filter, String filterTemplate, Integer position) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(datasourceType, "datasourceType");
        Intrinsics.checkNotNullParameter(args, "args");
        return new DataProviderSourceConfig(key, method, datasourceType, apiTemplate, api, input, source, sourceTemplates, args, filter, filterTemplate, position);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataProviderSourceConfig)) {
            return false;
        }
        DataProviderSourceConfig dataProviderSourceConfig = (DataProviderSourceConfig) other;
        return Intrinsics.areEqual(this.key, dataProviderSourceConfig.key) && Intrinsics.areEqual(this.method, dataProviderSourceConfig.method) && Intrinsics.areEqual(this.datasourceType, dataProviderSourceConfig.datasourceType) && Intrinsics.areEqual(this.apiTemplate, dataProviderSourceConfig.apiTemplate) && Intrinsics.areEqual(this.api, dataProviderSourceConfig.api) && Intrinsics.areEqual(this.input, dataProviderSourceConfig.input) && Intrinsics.areEqual(this.source, dataProviderSourceConfig.source) && Intrinsics.areEqual(this.sourceTemplates, dataProviderSourceConfig.sourceTemplates) && Intrinsics.areEqual(this.args, dataProviderSourceConfig.args) && Intrinsics.areEqual(this.filter, dataProviderSourceConfig.filter) && Intrinsics.areEqual(this.filterTemplate, dataProviderSourceConfig.filterTemplate) && Intrinsics.areEqual(this.position, dataProviderSourceConfig.position);
    }

    public final ApiRequestConfig getApi() {
        return this.api;
    }

    public final String getApiTemplate() {
        return this.apiTemplate;
    }

    public final Map<String, String> getArgs() {
        return this.args;
    }

    public final String getDatasourceType() {
        return this.datasourceType;
    }

    public final DataProviderFilter getFilter() {
        return this.filter;
    }

    public final String getFilterTemplate() {
        return this.filterTemplate;
    }

    public final String getInput() {
        return this.input;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getMethod() {
        return this.method;
    }

    public final Integer getPosition() {
        return this.position;
    }

    public final String getSource() {
        return this.source;
    }

    public final List<String> getSourceTemplates() {
        return this.sourceTemplates;
    }

    public int hashCode() {
        int iHashCode = ((((this.key.hashCode() * 31) + this.method.hashCode()) * 31) + this.datasourceType.hashCode()) * 31;
        String str = this.apiTemplate;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ApiRequestConfig apiRequestConfig = this.api;
        int iHashCode3 = (iHashCode2 + (apiRequestConfig == null ? 0 : apiRequestConfig.hashCode())) * 31;
        String str2 = this.input;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.source;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<String> list = this.sourceTemplates;
        int iHashCode6 = (((iHashCode5 + (list == null ? 0 : list.hashCode())) * 31) + this.args.hashCode()) * 31;
        DataProviderFilter dataProviderFilter = this.filter;
        int iHashCode7 = (iHashCode6 + (dataProviderFilter == null ? 0 : dataProviderFilter.hashCode())) * 31;
        String str4 = this.filterTemplate;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.position;
        return iHashCode8 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "DataProviderSourceConfig(key=" + this.key + ", method=" + this.method + ", datasourceType=" + this.datasourceType + ", apiTemplate=" + this.apiTemplate + ", api=" + this.api + ", input=" + this.input + ", source=" + this.source + ", sourceTemplates=" + this.sourceTemplates + ", args=" + this.args + ", filter=" + this.filter + ", filterTemplate=" + this.filterTemplate + ", position=" + this.position + ")";
    }

    public /* synthetic */ DataProviderSourceConfig(String str, String str2, String str3, String str4, ApiRequestConfig apiRequestConfig, String str5, String str6, List list, Map map, DataProviderFilter dataProviderFilter, String str7, Integer num, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i10 & 4) != 0 ? DataProviderConfigKt.DATASOURCE_TYPE_GLOBAL : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : apiRequestConfig, (i10 & 32) != 0 ? null : str5, (i10 & 64) != 0 ? null : str6, (i10 & 128) != 0 ? null : list, (i10 & 256) != 0 ? MapsKt.emptyMap() : map, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : dataProviderFilter, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str7, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : num);
    }
}
