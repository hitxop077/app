package net.one97.paytm.moneytransfer.eas.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: net.one97.paytm.moneytransfer.eas.model.N1vNRFSd, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u001c\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J@\u0010\u0013\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b \u0010\u000eR&\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b\"\u0010\u0010R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010#\u001a\u0004\b$\u0010\u0012¨\u0006%"}, d2 = {"Lnet/one97/paytm/moneytransfer/eas/model/N1vNRFSd;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "Lnet/one97/paytm/moneytransfer/eas/model/RFQ3AA8;", "configData", "", "", "Lnet/one97/paytm/moneytransfer/eas/model/MY3jR;", "combinationApiConfig", "Lnet/one97/paytm/moneytransfer/eas/model/W7Cnq5;", "metaData", "<init>", "(Ljava/util/List;Ljava/util/Map;Lnet/one97/paytm/moneytransfer/eas/model/W7Cnq5;)V", "component1", "()Ljava/util/List;", "component2", "()Ljava/util/Map;", "component3", "()Lnet/one97/paytm/moneytransfer/eas/model/W7Cnq5;", "copy", "(Ljava/util/List;Ljava/util/Map;Lnet/one97/paytm/moneytransfer/eas/model/W7Cnq5;)Lnet/one97/paytm/moneytransfer/eas/model/N1vNRFSd;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getConfigData", "Ljava/util/Map;", "getCombinationApiConfig", "Lnet/one97/paytm/moneytransfer/eas/model/W7Cnq5;", "getMetaData", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class EASCombinationConfig extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("combinationApiConfig")
    private final Map<String, MY3jR> combinationApiConfig;

    @SerializedName("configBuckets")
    private final List<ConfigBucket> configData;

    @SerializedName("metaData")
    private final EasConfigMetaData metaData;

    public EASCombinationConfig(List<ConfigBucket> configData, Map<String, MY3jR> combinationApiConfig, EasConfigMetaData metaData) {
        Intrinsics.checkNotNullParameter(configData, "configData");
        Intrinsics.checkNotNullParameter(combinationApiConfig, "combinationApiConfig");
        Intrinsics.checkNotNullParameter(metaData, "metaData");
        this.configData = configData;
        this.combinationApiConfig = combinationApiConfig;
        this.metaData = metaData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EASCombinationConfig copy$default(EASCombinationConfig eASCombinationConfig, List list, Map map, EasConfigMetaData easConfigMetaData, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = eASCombinationConfig.configData;
        }
        if ((i10 & 2) != 0) {
            map = eASCombinationConfig.combinationApiConfig;
        }
        if ((i10 & 4) != 0) {
            easConfigMetaData = eASCombinationConfig.metaData;
        }
        return eASCombinationConfig.copy(list, map, easConfigMetaData);
    }

    public final List<ConfigBucket> component1() {
        return this.configData;
    }

    public final Map<String, MY3jR> component2() {
        return this.combinationApiConfig;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final EasConfigMetaData getMetaData() {
        return this.metaData;
    }

    public final EASCombinationConfig copy(List<ConfigBucket> configData, Map<String, MY3jR> combinationApiConfig, EasConfigMetaData metaData) {
        Intrinsics.checkNotNullParameter(configData, "configData");
        Intrinsics.checkNotNullParameter(combinationApiConfig, "combinationApiConfig");
        Intrinsics.checkNotNullParameter(metaData, "metaData");
        return new EASCombinationConfig(configData, combinationApiConfig, metaData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EASCombinationConfig)) {
            return false;
        }
        EASCombinationConfig eASCombinationConfig = (EASCombinationConfig) other;
        return Intrinsics.areEqual(this.configData, eASCombinationConfig.configData) && Intrinsics.areEqual(this.combinationApiConfig, eASCombinationConfig.combinationApiConfig) && Intrinsics.areEqual(this.metaData, eASCombinationConfig.metaData);
    }

    public final Map<String, MY3jR> getCombinationApiConfig() {
        return this.combinationApiConfig;
    }

    public final List<ConfigBucket> getConfigData() {
        return this.configData;
    }

    public final EasConfigMetaData getMetaData() {
        return this.metaData;
    }

    public int hashCode() {
        return (((this.configData.hashCode() * 31) + this.combinationApiConfig.hashCode()) * 31) + this.metaData.hashCode();
    }

    public String toString() {
        return "EASCombinationConfig(configData=" + this.configData + ", combinationApiConfig=" + this.combinationApiConfig + ", metaData=" + this.metaData + ")";
    }
}
