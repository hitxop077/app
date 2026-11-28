package net.one97.paytm.upi.transaction.common.models;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: net.one97.paytm.upi.transaction.common.models.Lx1jI, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\u0005¨\u0006\u0016"}, d2 = {"Lnet/one97/paytm/upi/transaction/common/models/Lx1jI;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "pillsCount", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lnet/one97/paytm/upi/transaction/common/models/Lx1jI;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPillsCount", "setPillsCount", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Meta extends IJRPaytmDataModel {

    @SerializedName("pillsCount")
    private String pillsCount;

    public Meta(String pillsCount) {
        Intrinsics.checkNotNullParameter(pillsCount, "pillsCount");
        this.pillsCount = pillsCount;
    }

    public static /* synthetic */ Meta copy$default(Meta meta, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = meta.pillsCount;
        }
        return meta.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPillsCount() {
        return this.pillsCount;
    }

    public final Meta copy(String pillsCount) {
        Intrinsics.checkNotNullParameter(pillsCount, "pillsCount");
        return new Meta(pillsCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Meta) && Intrinsics.areEqual(this.pillsCount, ((Meta) other).pillsCount);
    }

    public final String getPillsCount() {
        return this.pillsCount;
    }

    public int hashCode() {
        return this.pillsCount.hashCode();
    }

    public final void setPillsCount(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.pillsCount = str;
    }

    public String toString() {
        return "Meta(pillsCount=" + this.pillsCount + ")";
    }
}
