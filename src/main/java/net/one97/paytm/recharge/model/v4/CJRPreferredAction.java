package net.one97.paytm.recharge.model.v4;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRPreferredAction;", "Lcom/paytm/network/model/IJRPaytmDataModel;", Item.KEY_TAG, "", "actionName", "imageId", "", "otherInfo", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)V", "getTag", "()Ljava/lang/String;", "getActionName", "getImageId", "()I", "getOtherInfo", "()Ljava/lang/Object;", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CJRPreferredAction extends IJRPaytmDataModel {

    @SerializedName("actionName")
    private final String actionName;

    @SerializedName("imageId")
    private final int imageId;

    @SerializedName("otherInfo")
    private final Object otherInfo;

    @SerializedName(Item.KEY_TAG)
    private final String tag;

    public /* synthetic */ CJRPreferredAction(String str, String str2, int i10, Object obj, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, i10, (i11 & 8) != 0 ? null : obj);
    }

    public static /* synthetic */ CJRPreferredAction copy$default(CJRPreferredAction cJRPreferredAction, String str, String str2, int i10, Object obj, int i11, Object obj2) {
        if ((i11 & 1) != 0) {
            str = cJRPreferredAction.tag;
        }
        if ((i11 & 2) != 0) {
            str2 = cJRPreferredAction.actionName;
        }
        if ((i11 & 4) != 0) {
            i10 = cJRPreferredAction.imageId;
        }
        if ((i11 & 8) != 0) {
            obj = cJRPreferredAction.otherInfo;
        }
        return cJRPreferredAction.copy(str, str2, i10, obj);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTag() {
        return this.tag;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getActionName() {
        return this.actionName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getImageId() {
        return this.imageId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Object getOtherInfo() {
        return this.otherInfo;
    }

    public final CJRPreferredAction copy(String tag, String actionName, int imageId, Object otherInfo) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        return new CJRPreferredAction(tag, actionName, imageId, otherInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CJRPreferredAction)) {
            return false;
        }
        CJRPreferredAction cJRPreferredAction = (CJRPreferredAction) other;
        return Intrinsics.areEqual(this.tag, cJRPreferredAction.tag) && Intrinsics.areEqual(this.actionName, cJRPreferredAction.actionName) && this.imageId == cJRPreferredAction.imageId && Intrinsics.areEqual(this.otherInfo, cJRPreferredAction.otherInfo);
    }

    public final String getActionName() {
        return this.actionName;
    }

    public final int getImageId() {
        return this.imageId;
    }

    public final Object getOtherInfo() {
        return this.otherInfo;
    }

    public final String getTag() {
        return this.tag;
    }

    public int hashCode() {
        int iHashCode = ((((this.tag.hashCode() * 31) + this.actionName.hashCode()) * 31) + Integer.hashCode(this.imageId)) * 31;
        Object obj = this.otherInfo;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public String toString() {
        return "CJRPreferredAction(tag=" + this.tag + ", actionName=" + this.actionName + ", imageId=" + this.imageId + ", otherInfo=" + this.otherInfo + ")";
    }

    public CJRPreferredAction(String tag, String actionName, int i10, Object obj) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        this.tag = tag;
        this.actionName = actionName;
        this.imageId = i10;
        this.otherInfo = obj;
    }
}
