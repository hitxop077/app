package p248i2;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: i2.RFQ3AA8, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\b¨\u0006\u0018"}, d2 = {"Li2/RFQ3AA8;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "Li2/AAnYcst;", "versionConfigs", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Li2/RFQ3AA8;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getVersionConfigs", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class EventFluxVersionFilter implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("versionConfigs")
    private final List<EventFluxVersionConfigItem> versionConfigs;

    public EventFluxVersionFilter(List<EventFluxVersionConfigItem> versionConfigs) {
        Intrinsics.checkNotNullParameter(versionConfigs, "versionConfigs");
        this.versionConfigs = versionConfigs;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EventFluxVersionFilter copy$default(EventFluxVersionFilter eventFluxVersionFilter, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = eventFluxVersionFilter.versionConfigs;
        }
        return eventFluxVersionFilter.copy(list);
    }

    public final List<EventFluxVersionConfigItem> component1() {
        return this.versionConfigs;
    }

    public final EventFluxVersionFilter copy(List<EventFluxVersionConfigItem> versionConfigs) {
        Intrinsics.checkNotNullParameter(versionConfigs, "versionConfigs");
        return new EventFluxVersionFilter(versionConfigs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof EventFluxVersionFilter) && Intrinsics.areEqual(this.versionConfigs, ((EventFluxVersionFilter) other).versionConfigs);
    }

    public final List<EventFluxVersionConfigItem> getVersionConfigs() {
        return this.versionConfigs;
    }

    public int hashCode() {
        return this.versionConfigs.hashCode();
    }

    public String toString() {
        return "EventFluxVersionFilter(versionConfigs=" + this.versionConfigs + ")";
    }
}
