package p217h2;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: h2.HicDZW, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012JF\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00042\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\rJ\u001a\u0010\u001a\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\rR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\u001f\u0010\u000fR\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b \u0010\u000fR\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010!\u001a\u0004\b\"\u0010\u0012¨\u0006#"}, d2 = {"Lh2/HicDZW;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "applyFilter", "", "", "excludedCustomTypes", "filterPayStatus", "", "enableNewPayLogic", "<init>", "(ILjava/util/List;Ljava/util/List;Z)V", "component1", "()I", "component2", "()Ljava/util/List;", "component3", "component4", "()Z", "copy", "(ILjava/util/List;Ljava/util/List;Z)Lh2/HicDZW;", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "I", "getApplyFilter", "Ljava/util/List;", "getExcludedCustomTypes", "getFilterPayStatus", "Z", "getEnableNewPayLogic", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ChannelPayStatusFilter implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("applyFilter")
    private final int applyFilter;

    @SerializedName("enableNewPayLogic")
    private final boolean enableNewPayLogic;

    @SerializedName("excludedCustomTypes")
    private final List<String> excludedCustomTypes;

    @SerializedName("filterPayStatus")
    private final List<Integer> filterPayStatus;

    public ChannelPayStatusFilter(int i10, List<String> excludedCustomTypes, List<Integer> list, boolean z10) {
        Intrinsics.checkNotNullParameter(excludedCustomTypes, "excludedCustomTypes");
        this.applyFilter = i10;
        this.excludedCustomTypes = excludedCustomTypes;
        this.filterPayStatus = list;
        this.enableNewPayLogic = z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ChannelPayStatusFilter copy$default(ChannelPayStatusFilter channelPayStatusFilter, int i10, List list, List list2, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = channelPayStatusFilter.applyFilter;
        }
        if ((i11 & 2) != 0) {
            list = channelPayStatusFilter.excludedCustomTypes;
        }
        if ((i11 & 4) != 0) {
            list2 = channelPayStatusFilter.filterPayStatus;
        }
        if ((i11 & 8) != 0) {
            z10 = channelPayStatusFilter.enableNewPayLogic;
        }
        return channelPayStatusFilter.copy(i10, list, list2, z10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getApplyFilter() {
        return this.applyFilter;
    }

    public final List<String> component2() {
        return this.excludedCustomTypes;
    }

    public final List<Integer> component3() {
        return this.filterPayStatus;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getEnableNewPayLogic() {
        return this.enableNewPayLogic;
    }

    public final ChannelPayStatusFilter copy(int applyFilter, List<String> excludedCustomTypes, List<Integer> filterPayStatus, boolean enableNewPayLogic) {
        Intrinsics.checkNotNullParameter(excludedCustomTypes, "excludedCustomTypes");
        return new ChannelPayStatusFilter(applyFilter, excludedCustomTypes, filterPayStatus, enableNewPayLogic);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChannelPayStatusFilter)) {
            return false;
        }
        ChannelPayStatusFilter channelPayStatusFilter = (ChannelPayStatusFilter) other;
        return this.applyFilter == channelPayStatusFilter.applyFilter && Intrinsics.areEqual(this.excludedCustomTypes, channelPayStatusFilter.excludedCustomTypes) && Intrinsics.areEqual(this.filterPayStatus, channelPayStatusFilter.filterPayStatus) && this.enableNewPayLogic == channelPayStatusFilter.enableNewPayLogic;
    }

    public final int getApplyFilter() {
        return this.applyFilter;
    }

    public final boolean getEnableNewPayLogic() {
        return this.enableNewPayLogic;
    }

    public final List<String> getExcludedCustomTypes() {
        return this.excludedCustomTypes;
    }

    public final List<Integer> getFilterPayStatus() {
        return this.filterPayStatus;
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.applyFilter) * 31) + this.excludedCustomTypes.hashCode()) * 31;
        List<Integer> list = this.filterPayStatus;
        return ((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + Boolean.hashCode(this.enableNewPayLogic);
    }

    public String toString() {
        return "ChannelPayStatusFilter(applyFilter=" + this.applyFilter + ", excludedCustomTypes=" + this.excludedCustomTypes + ", filterPayStatus=" + this.filterPayStatus + ", enableNewPayLogic=" + this.enableNewPayLogic + ")";
    }
}
