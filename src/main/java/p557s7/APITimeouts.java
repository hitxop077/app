package p557s7;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: s7.MY3jR, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0012\b\u0002\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJD\u0010\u000f\u001a\u00020\u00002\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0012\b\u0002\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002HÇ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011H×\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014H×\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H×\u0003¢\u0006\u0004\b\u001a\u0010\u001bR$\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001d\u0010\u000bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\u001f\u0010\rR$\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b \u0010\u000b¨\u0006!"}, d2 = {"Ls7/MY3jR;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "Ls7/AAnYcst;", "apiConfigs", "Lcom/google/gson/JsonObject;", "featureConfigs", "apiConfigPostApi", "<init>", "(Ljava/util/List;Lcom/google/gson/JsonObject;Ljava/util/List;)V", "component1", "()Ljava/util/List;", "component2", "()Lcom/google/gson/JsonObject;", "component3", "copy", "(Ljava/util/List;Lcom/google/gson/JsonObject;Ljava/util/List;)Ls7/MY3jR;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getApiConfigs", "Lcom/google/gson/JsonObject;", "getFeatureConfigs", "getApiConfigPostApi", "android-module-utilityCommon_paytmRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class APITimeouts extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("api_config_post_api")
    private final List<EndPointTimeoutsItem> apiConfigPostApi;

    @SerializedName("api_config")
    private final List<EndPointTimeoutsItem> apiConfigs;

    @SerializedName("feature_config")
    private final JsonObject featureConfigs;

    public APITimeouts() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ APITimeouts copy$default(APITimeouts aPITimeouts, List list, JsonObject jsonObject, List list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = aPITimeouts.apiConfigs;
        }
        if ((i10 & 2) != 0) {
            jsonObject = aPITimeouts.featureConfigs;
        }
        if ((i10 & 4) != 0) {
            list2 = aPITimeouts.apiConfigPostApi;
        }
        return aPITimeouts.copy(list, jsonObject, list2);
    }

    public final List<EndPointTimeoutsItem> component1() {
        return this.apiConfigs;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final JsonObject getFeatureConfigs() {
        return this.featureConfigs;
    }

    public final List<EndPointTimeoutsItem> component3() {
        return this.apiConfigPostApi;
    }

    public final APITimeouts copy(List<EndPointTimeoutsItem> apiConfigs, JsonObject featureConfigs, List<EndPointTimeoutsItem> apiConfigPostApi) {
        return new APITimeouts(apiConfigs, featureConfigs, apiConfigPostApi);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof APITimeouts)) {
            return false;
        }
        APITimeouts aPITimeouts = (APITimeouts) other;
        return Intrinsics.areEqual(this.apiConfigs, aPITimeouts.apiConfigs) && Intrinsics.areEqual(this.featureConfigs, aPITimeouts.featureConfigs) && Intrinsics.areEqual(this.apiConfigPostApi, aPITimeouts.apiConfigPostApi);
    }

    public final List<EndPointTimeoutsItem> getApiConfigPostApi() {
        return this.apiConfigPostApi;
    }

    public final List<EndPointTimeoutsItem> getApiConfigs() {
        return this.apiConfigs;
    }

    public final JsonObject getFeatureConfigs() {
        return this.featureConfigs;
    }

    public int hashCode() {
        List<EndPointTimeoutsItem> list = this.apiConfigs;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        JsonObject jsonObject = this.featureConfigs;
        int iHashCode2 = (iHashCode + (jsonObject == null ? 0 : jsonObject.hashCode())) * 31;
        List<EndPointTimeoutsItem> list2 = this.apiConfigPostApi;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        return "APITimeouts(apiConfigs=" + this.apiConfigs + ", featureConfigs=" + this.featureConfigs + ", apiConfigPostApi=" + this.apiConfigPostApi + ")";
    }

    public /* synthetic */ APITimeouts(List list, JsonObject jsonObject, List list2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : list, (i10 & 2) != 0 ? null : jsonObject, (i10 & 4) != 0 ? null : list2);
    }

    public APITimeouts(List<EndPointTimeoutsItem> list, JsonObject jsonObject, List<EndPointTimeoutsItem> list2) {
        this.apiConfigs = list;
        this.featureConfigs = jsonObject;
        this.apiConfigPostApi = list2;
    }
}
