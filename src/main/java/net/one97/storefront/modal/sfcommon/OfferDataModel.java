package net.one97.storefront.modal.sfcommon;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.ItemViewHolderFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lnet/one97/storefront/modal/sfcommon/OfferDataModel;", "Ljava/io/Serializable;", "mIcon", "", "mtype", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getMIcon", "()Ljava/lang/String;", "getMtype", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OfferDataModel implements Serializable {
    public static final int $stable = 0;

    @SerializedName(ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON)
    private final String mIcon;

    @SerializedName("type")
    private final String mtype;

    public OfferDataModel(String mIcon, String mtype) {
        Intrinsics.checkNotNullParameter(mIcon, "mIcon");
        Intrinsics.checkNotNullParameter(mtype, "mtype");
        this.mIcon = mIcon;
        this.mtype = mtype;
    }

    public static /* synthetic */ OfferDataModel copy$default(OfferDataModel offerDataModel, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = offerDataModel.mIcon;
        }
        if ((i10 & 2) != 0) {
            str2 = offerDataModel.mtype;
        }
        return offerDataModel.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMIcon() {
        return this.mIcon;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMtype() {
        return this.mtype;
    }

    public final OfferDataModel copy(String mIcon, String mtype) {
        Intrinsics.checkNotNullParameter(mIcon, "mIcon");
        Intrinsics.checkNotNullParameter(mtype, "mtype");
        return new OfferDataModel(mIcon, mtype);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OfferDataModel)) {
            return false;
        }
        OfferDataModel offerDataModel = (OfferDataModel) other;
        return Intrinsics.areEqual(this.mIcon, offerDataModel.mIcon) && Intrinsics.areEqual(this.mtype, offerDataModel.mtype);
    }

    public final String getMIcon() {
        return this.mIcon;
    }

    public final String getMtype() {
        return this.mtype;
    }

    public int hashCode() {
        return (this.mIcon.hashCode() * 31) + this.mtype.hashCode();
    }

    public String toString() {
        return "OfferDataModel(mIcon=" + this.mIcon + ", mtype=" + this.mtype + ")";
    }
}
