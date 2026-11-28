package net.one97.paytm.pluginupi.common.model;

import Mj.UpiRespDetails;
import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: net.one97.paytm.pluginupi.common.model.RkdvoZ, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b¨\u0006\u001b"}, d2 = {"Lnet/one97/paytm/pluginupi/common/model/RkdvoZ;", "Lnet/one97/paytm/pluginupi/common/model/H8UuVVi;", "", "requestId", "LMj/O5Z56VT6;", "respDetails", "<init>", "(Ljava/lang/String;LMj/O5Z56VT6;)V", "component1", "()Ljava/lang/String;", "component2", "()LMj/O5Z56VT6;", "copy", "(Ljava/lang/String;LMj/O5Z56VT6;)Lnet/one97/paytm/pluginupi/common/model/RkdvoZ;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getRequestId", "LMj/O5Z56VT6;", "getRespDetails", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpiPluginSetPrimaryBankAccountDataModel extends H8UuVVi {
    public static final int $stable = 8;

    @SerializedName("requestId")
    private final String requestId;

    @SerializedName("respDetails")
    private final UpiRespDetails respDetails;

    public UpiPluginSetPrimaryBankAccountDataModel() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ UpiPluginSetPrimaryBankAccountDataModel copy$default(UpiPluginSetPrimaryBankAccountDataModel upiPluginSetPrimaryBankAccountDataModel, String str, UpiRespDetails upiRespDetails, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = upiPluginSetPrimaryBankAccountDataModel.requestId;
        }
        if ((i10 & 2) != 0) {
            upiRespDetails = upiPluginSetPrimaryBankAccountDataModel.respDetails;
        }
        return upiPluginSetPrimaryBankAccountDataModel.copy(str, upiRespDetails);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final UpiRespDetails getRespDetails() {
        return this.respDetails;
    }

    public final UpiPluginSetPrimaryBankAccountDataModel copy(String requestId, UpiRespDetails respDetails) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        return new UpiPluginSetPrimaryBankAccountDataModel(requestId, respDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpiPluginSetPrimaryBankAccountDataModel)) {
            return false;
        }
        UpiPluginSetPrimaryBankAccountDataModel upiPluginSetPrimaryBankAccountDataModel = (UpiPluginSetPrimaryBankAccountDataModel) other;
        return Intrinsics.areEqual(this.requestId, upiPluginSetPrimaryBankAccountDataModel.requestId) && Intrinsics.areEqual(this.respDetails, upiPluginSetPrimaryBankAccountDataModel.respDetails);
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final UpiRespDetails getRespDetails() {
        return this.respDetails;
    }

    public int hashCode() {
        int iHashCode = this.requestId.hashCode() * 31;
        UpiRespDetails upiRespDetails = this.respDetails;
        return iHashCode + (upiRespDetails == null ? 0 : upiRespDetails.hashCode());
    }

    public String toString() {
        return "UpiPluginSetPrimaryBankAccountDataModel(requestId=" + this.requestId + ", respDetails=" + this.respDetails + ")";
    }

    public /* synthetic */ UpiPluginSetPrimaryBankAccountDataModel(String str, UpiRespDetails upiRespDetails, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? null : upiRespDetails);
    }

    public UpiPluginSetPrimaryBankAccountDataModel(String requestId, UpiRespDetails upiRespDetails) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        this.requestId = requestId;
        this.respDetails = upiRespDetails;
    }
}
