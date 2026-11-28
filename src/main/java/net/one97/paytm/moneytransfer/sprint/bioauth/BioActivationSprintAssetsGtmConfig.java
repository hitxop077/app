package net.one97.paytm.moneytransfer.sprint.bioauth;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: net.one97.paytm.moneytransfer.sprint.bioauth.XR9Xco, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\rR&\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, d2 = {"Lnet/one97/paytm/moneytransfer/sprint/bioauth/XR9Xco;", "", "", "version", "", "", "Lnet/one97/paytm/moneytransfer/sprint/bioauth/RkdvoZ;", "flows", "<init>", "(ILjava/util/Map;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "eszJ2B0a", "I", "getVersion", "aXYSYCVY", "Ljava/util/Map;", "()Ljava/util/Map;", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BioActivationSprintAssetsGtmConfig {

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata and from toString */
    @SerializedName("flows")
    private final Map<String, BioActivationSprintFlowGtmConfig> flows;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
    @SerializedName("version")
    private final int version;

    public BioActivationSprintAssetsGtmConfig() {
        this(0, null, 3, 0 == true ? 1 : 0);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BioActivationSprintAssetsGtmConfig)) {
            return false;
        }
        BioActivationSprintAssetsGtmConfig bioActivationSprintAssetsGtmConfig = (BioActivationSprintAssetsGtmConfig) other;
        return this.version == bioActivationSprintAssetsGtmConfig.version && Intrinsics.areEqual(this.flows, bioActivationSprintAssetsGtmConfig.flows);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final Map getFlows() {
        return this.flows;
    }

    public int hashCode() {
        return (Integer.hashCode(this.version) * 31) + this.flows.hashCode();
    }

    public String toString() {
        return "BioActivationSprintAssetsGtmConfig(version=" + this.version + ", flows=" + this.flows + ")";
    }

    public BioActivationSprintAssetsGtmConfig(int i10, Map flows) {
        Intrinsics.checkNotNullParameter(flows, "flows");
        this.version = i10;
        this.flows = flows;
    }

    public /* synthetic */ BioActivationSprintAssetsGtmConfig(int i10, Map map, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 1 : i10, (i11 & 2) != 0 ? MapsKt.emptyMap() : map);
    }
}
