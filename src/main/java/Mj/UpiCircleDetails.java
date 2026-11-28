package Mj;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Mj.LNd998w, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J8\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u00022\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\f\"\u0004\b\u001f\u0010 R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010!\u001a\u0004\b\"\u0010\u000e\"\u0004\b#\u0010$R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010%\u001a\u0004\b&\u0010\u0010\"\u0004\b'\u0010(¨\u0006)"}, d2 = {"LMj/LNd998w;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "primaryUser", "", "LMj/XbU7b;", "secondaryAccountDetails", "LMj/N1vNRFSd;", "metaDetails", "<init>", "(Ljava/lang/Boolean;Ljava/util/List;LMj/N1vNRFSd;)V", "component1", "()Ljava/lang/Boolean;", "component2", "()Ljava/util/List;", "component3", "()LMj/N1vNRFSd;", "copy", "(Ljava/lang/Boolean;Ljava/util/List;LMj/N1vNRFSd;)LMj/LNd998w;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/Boolean;", "getPrimaryUser", "setPrimaryUser", "(Ljava/lang/Boolean;)V", "Ljava/util/List;", "getSecondaryAccountDetails", "setSecondaryAccountDetails", "(Ljava/util/List;)V", "LMj/N1vNRFSd;", "getMetaDetails", "setMetaDetails", "(LMj/N1vNRFSd;)V", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpiCircleDetails extends net.one97.paytm.pluginupi.common.model.SFMiYa {
    public static final int $stable = 8;

    @SerializedName("metaDetails")
    private UpiCircleMetaDetails metaDetails;

    @SerializedName("primaryUser")
    private Boolean primaryUser;

    @SerializedName("secondaryAccountDetails")
    private List<UpiCircleSecondaryAccountDetail> secondaryAccountDetails;

    public UpiCircleDetails() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UpiCircleDetails copy$default(UpiCircleDetails upiCircleDetails, Boolean bool, List list, UpiCircleMetaDetails upiCircleMetaDetails, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = upiCircleDetails.primaryUser;
        }
        if ((i10 & 2) != 0) {
            list = upiCircleDetails.secondaryAccountDetails;
        }
        if ((i10 & 4) != 0) {
            upiCircleMetaDetails = upiCircleDetails.metaDetails;
        }
        return upiCircleDetails.copy(bool, list, upiCircleMetaDetails);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getPrimaryUser() {
        return this.primaryUser;
    }

    public final List<UpiCircleSecondaryAccountDetail> component2() {
        return this.secondaryAccountDetails;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final UpiCircleMetaDetails getMetaDetails() {
        return this.metaDetails;
    }

    public final UpiCircleDetails copy(Boolean primaryUser, List<UpiCircleSecondaryAccountDetail> secondaryAccountDetails, UpiCircleMetaDetails metaDetails) {
        Intrinsics.checkNotNullParameter(secondaryAccountDetails, "secondaryAccountDetails");
        return new UpiCircleDetails(primaryUser, secondaryAccountDetails, metaDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpiCircleDetails)) {
            return false;
        }
        UpiCircleDetails upiCircleDetails = (UpiCircleDetails) other;
        return Intrinsics.areEqual(this.primaryUser, upiCircleDetails.primaryUser) && Intrinsics.areEqual(this.secondaryAccountDetails, upiCircleDetails.secondaryAccountDetails) && Intrinsics.areEqual(this.metaDetails, upiCircleDetails.metaDetails);
    }

    public final UpiCircleMetaDetails getMetaDetails() {
        return this.metaDetails;
    }

    public final Boolean getPrimaryUser() {
        return this.primaryUser;
    }

    public final List<UpiCircleSecondaryAccountDetail> getSecondaryAccountDetails() {
        return this.secondaryAccountDetails;
    }

    public int hashCode() {
        Boolean bool = this.primaryUser;
        int iHashCode = (((bool == null ? 0 : bool.hashCode()) * 31) + this.secondaryAccountDetails.hashCode()) * 31;
        UpiCircleMetaDetails upiCircleMetaDetails = this.metaDetails;
        return iHashCode + (upiCircleMetaDetails != null ? upiCircleMetaDetails.hashCode() : 0);
    }

    public final void setMetaDetails(UpiCircleMetaDetails upiCircleMetaDetails) {
        this.metaDetails = upiCircleMetaDetails;
    }

    public final void setPrimaryUser(Boolean bool) {
        this.primaryUser = bool;
    }

    public final void setSecondaryAccountDetails(List<UpiCircleSecondaryAccountDetail> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.secondaryAccountDetails = list;
    }

    public String toString() {
        return "UpiCircleDetails(primaryUser=" + this.primaryUser + ", secondaryAccountDetails=" + this.secondaryAccountDetails + ", metaDetails=" + this.metaDetails + ")";
    }

    public /* synthetic */ UpiCircleDetails(Boolean bool, List list, UpiCircleMetaDetails upiCircleMetaDetails, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : bool, (i10 & 2) != 0 ? CollectionsKt.emptyList() : list, (i10 & 4) != 0 ? null : upiCircleMetaDetails);
    }

    public UpiCircleDetails(Boolean bool, List<UpiCircleSecondaryAccountDetail> secondaryAccountDetails, UpiCircleMetaDetails upiCircleMetaDetails) {
        Intrinsics.checkNotNullParameter(secondaryAccountDetails, "secondaryAccountDetails");
        this.primaryUser = bool;
        this.secondaryAccountDetails = secondaryAccountDetails;
        this.metaDetails = upiCircleMetaDetails;
    }
}
