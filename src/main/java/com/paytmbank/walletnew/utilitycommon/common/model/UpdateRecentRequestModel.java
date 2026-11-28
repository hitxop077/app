package com.paytmbank.walletnew.utilitycommon.common.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R(\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\u0013"}, d2 = {"Lcom/paytmbank/walletnew/utilitycommon/common/model/UpdateRecentRequestModel;", "", "updateRecentRequestModel", "", "Lcom/paytmbank/walletnew/utilitycommon/common/model/UpdateRecentRequestModelItem;", "<init>", "(Ljava/util/List;)V", "getUpdateRecentRequestModel", "()Ljava/util/List;", "setUpdateRecentRequestModel", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpdateRecentRequestModel {

    @SerializedName("UpdateRecentRequestModel")
    private List<UpdateRecentRequestModelItem> updateRecentRequestModel;

    public UpdateRecentRequestModel() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UpdateRecentRequestModel copy$default(UpdateRecentRequestModel updateRecentRequestModel, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = updateRecentRequestModel.updateRecentRequestModel;
        }
        return updateRecentRequestModel.copy(list);
    }

    public final List<UpdateRecentRequestModelItem> component1() {
        return this.updateRecentRequestModel;
    }

    public final UpdateRecentRequestModel copy(List<UpdateRecentRequestModelItem> updateRecentRequestModel) {
        return new UpdateRecentRequestModel(updateRecentRequestModel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof UpdateRecentRequestModel) && Intrinsics.areEqual(this.updateRecentRequestModel, ((UpdateRecentRequestModel) other).updateRecentRequestModel);
    }

    public final List<UpdateRecentRequestModelItem> getUpdateRecentRequestModel() {
        return this.updateRecentRequestModel;
    }

    public int hashCode() {
        List<UpdateRecentRequestModelItem> list = this.updateRecentRequestModel;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final void setUpdateRecentRequestModel(List<UpdateRecentRequestModelItem> list) {
        this.updateRecentRequestModel = list;
    }

    public String toString() {
        return "UpdateRecentRequestModel(updateRecentRequestModel=" + this.updateRecentRequestModel + ")";
    }

    public UpdateRecentRequestModel(List<UpdateRecentRequestModelItem> list) {
        this.updateRecentRequestModel = list;
    }

    public /* synthetic */ UpdateRecentRequestModel(List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : list);
    }
}
