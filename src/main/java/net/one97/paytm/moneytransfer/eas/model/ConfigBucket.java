package net.one97.paytm.moneytransfer.eas.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: net.one97.paytm.moneytransfer.eas.model.RFQ3AA8, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J>\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0010J\u0010\u0010\u0015\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000eJ\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010\u0010R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b!\u0010\u0010¨\u0006\""}, d2 = {"Lnet/one97/paytm/moneytransfer/eas/model/RFQ3AA8;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "", "flow", "", "rolloutValue", "configBucket1", "configBucket2", "<init>", "(Ljava/util/List;ILjava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/util/List;", "component2", "()I", "component3", "()Ljava/lang/String;", "component4", "copy", "(Ljava/util/List;ILjava/lang/String;Ljava/lang/String;)Lnet/one97/paytm/moneytransfer/eas/model/RFQ3AA8;", "toString", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getFlow", "I", "getRolloutValue", "Ljava/lang/String;", "getConfigBucket1", "getConfigBucket2", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ConfigBucket extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("rolloutConfig1")
    private final String configBucket1;

    @SerializedName("rolloutConfig2")
    private final String configBucket2;

    @SerializedName("flow")
    private final List<String> flow;

    @SerializedName("rolloutValue")
    private final int rolloutValue;

    public ConfigBucket(List<String> flow, int i10, String configBucket1, String configBucket2) {
        Intrinsics.checkNotNullParameter(flow, "flow");
        Intrinsics.checkNotNullParameter(configBucket1, "configBucket1");
        Intrinsics.checkNotNullParameter(configBucket2, "configBucket2");
        this.flow = flow;
        this.rolloutValue = i10;
        this.configBucket1 = configBucket1;
        this.configBucket2 = configBucket2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ConfigBucket copy$default(ConfigBucket configBucket, List list, int i10, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = configBucket.flow;
        }
        if ((i11 & 2) != 0) {
            i10 = configBucket.rolloutValue;
        }
        if ((i11 & 4) != 0) {
            str = configBucket.configBucket1;
        }
        if ((i11 & 8) != 0) {
            str2 = configBucket.configBucket2;
        }
        return configBucket.copy(list, i10, str, str2);
    }

    public final List<String> component1() {
        return this.flow;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getRolloutValue() {
        return this.rolloutValue;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getConfigBucket1() {
        return this.configBucket1;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getConfigBucket2() {
        return this.configBucket2;
    }

    public final ConfigBucket copy(List<String> flow, int rolloutValue, String configBucket1, String configBucket2) {
        Intrinsics.checkNotNullParameter(flow, "flow");
        Intrinsics.checkNotNullParameter(configBucket1, "configBucket1");
        Intrinsics.checkNotNullParameter(configBucket2, "configBucket2");
        return new ConfigBucket(flow, rolloutValue, configBucket1, configBucket2);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConfigBucket)) {
            return false;
        }
        ConfigBucket configBucket = (ConfigBucket) other;
        return Intrinsics.areEqual(this.flow, configBucket.flow) && this.rolloutValue == configBucket.rolloutValue && Intrinsics.areEqual(this.configBucket1, configBucket.configBucket1) && Intrinsics.areEqual(this.configBucket2, configBucket.configBucket2);
    }

    public final String getConfigBucket1() {
        return this.configBucket1;
    }

    public final String getConfigBucket2() {
        return this.configBucket2;
    }

    public final List<String> getFlow() {
        return this.flow;
    }

    public final int getRolloutValue() {
        return this.rolloutValue;
    }

    public int hashCode() {
        return (((((this.flow.hashCode() * 31) + Integer.hashCode(this.rolloutValue)) * 31) + this.configBucket1.hashCode()) * 31) + this.configBucket2.hashCode();
    }

    public String toString() {
        return "ConfigBucket(flow=" + this.flow + ", rolloutValue=" + this.rolloutValue + ", configBucket1=" + this.configBucket1 + ", configBucket2=" + this.configBucket2 + ")";
    }
}
