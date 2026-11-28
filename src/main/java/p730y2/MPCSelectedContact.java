package p730y2;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: y2.AAnYcst, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ4\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u0005\u0010\fR$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u0006\u0010\f\"\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Ly2/AAnYcst;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Ly2/MY3jR;", "sendContactBean", "", "isSelect", "isForward", "<init>", "(Ly2/MY3jR;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "component1", "()Ly2/MY3jR;", "component2", "()Ljava/lang/Boolean;", "component3", "copy", "(Ly2/MY3jR;Ljava/lang/Boolean;Ljava/lang/Boolean;)Ly2/AAnYcst;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ly2/MY3jR;", "getSendContactBean", "Ljava/lang/Boolean;", "setForward", "(Ljava/lang/Boolean;)V", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MPCSelectedContact implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("isForward")
    private Boolean isForward;

    @SerializedName("isSelect")
    private final Boolean isSelect;

    @SerializedName("sendContactBean")
    private final MPCContactItem sendContactBean;

    public MPCSelectedContact() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ MPCSelectedContact copy$default(MPCSelectedContact mPCSelectedContact, MPCContactItem mPCContactItem, Boolean bool, Boolean bool2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            mPCContactItem = mPCSelectedContact.sendContactBean;
        }
        if ((i10 & 2) != 0) {
            bool = mPCSelectedContact.isSelect;
        }
        if ((i10 & 4) != 0) {
            bool2 = mPCSelectedContact.isForward;
        }
        return mPCSelectedContact.copy(mPCContactItem, bool, bool2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MPCContactItem getSendContactBean() {
        return this.sendContactBean;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getIsSelect() {
        return this.isSelect;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getIsForward() {
        return this.isForward;
    }

    public final MPCSelectedContact copy(MPCContactItem sendContactBean, Boolean isSelect, Boolean isForward) {
        return new MPCSelectedContact(sendContactBean, isSelect, isForward);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MPCSelectedContact)) {
            return false;
        }
        MPCSelectedContact mPCSelectedContact = (MPCSelectedContact) other;
        return Intrinsics.areEqual(this.sendContactBean, mPCSelectedContact.sendContactBean) && Intrinsics.areEqual(this.isSelect, mPCSelectedContact.isSelect) && Intrinsics.areEqual(this.isForward, mPCSelectedContact.isForward);
    }

    public final MPCContactItem getSendContactBean() {
        return this.sendContactBean;
    }

    public int hashCode() {
        MPCContactItem mPCContactItem = this.sendContactBean;
        int iHashCode = (mPCContactItem == null ? 0 : mPCContactItem.hashCode()) * 31;
        Boolean bool = this.isSelect;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isForward;
        return iHashCode2 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final Boolean isForward() {
        return this.isForward;
    }

    public final Boolean isSelect() {
        return this.isSelect;
    }

    public final void setForward(Boolean bool) {
        this.isForward = bool;
    }

    public String toString() {
        return "MPCSelectedContact(sendContactBean=" + this.sendContactBean + ", isSelect=" + this.isSelect + ", isForward=" + this.isForward + ")";
    }

    public MPCSelectedContact(MPCContactItem mPCContactItem, Boolean bool, Boolean bool2) {
        this.sendContactBean = mPCContactItem;
        this.isSelect = bool;
        this.isForward = bool2;
    }

    public /* synthetic */ MPCSelectedContact(MPCContactItem mPCContactItem, Boolean bool, Boolean bool2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : mPCContactItem, (i10 & 2) != 0 ? Boolean.FALSE : bool, (i10 & 4) != 0 ? Boolean.FALSE : bool2);
    }
}
