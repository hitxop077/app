package net.one97.paytm.nativesdk.common.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J3\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0006\u0010\u0014\u001a\u00020\u0015J\u0013\u0010\u0016\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0015HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006 "}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/AppliedOfferDisplayItem;", "Landroid/os/Parcelable;", "offerText", "", "tncUrl", "isVoucherOffer", "", "hasItemWiseDetails", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZ)V", "getOfferText", "()Ljava/lang/String;", "getTncUrl", "()Z", "getHasItemWiseDetails", "component1", "component2", "component3", "component4", "copy", "describeContents", "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AppliedOfferDisplayItem implements Parcelable {
    private final boolean hasItemWiseDetails;
    private final boolean isVoucherOffer;
    private final String offerText;
    private final String tncUrl;
    public static final Parcelable.Creator<AppliedOfferDisplayItem> CREATOR = new Creator();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<AppliedOfferDisplayItem> {
        @Override // android.os.Parcelable.Creator
        public final AppliedOfferDisplayItem createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AppliedOfferDisplayItem(parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readInt() != 0);
        }

        @Override // android.os.Parcelable.Creator
        public final AppliedOfferDisplayItem[] newArray(int i10) {
            return new AppliedOfferDisplayItem[i10];
        }
    }

    public AppliedOfferDisplayItem(String offerText, String str, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(offerText, "offerText");
        this.offerText = offerText;
        this.tncUrl = str;
        this.isVoucherOffer = z10;
        this.hasItemWiseDetails = z11;
    }

    public static /* synthetic */ AppliedOfferDisplayItem copy$default(AppliedOfferDisplayItem appliedOfferDisplayItem, String str, String str2, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = appliedOfferDisplayItem.offerText;
        }
        if ((i10 & 2) != 0) {
            str2 = appliedOfferDisplayItem.tncUrl;
        }
        if ((i10 & 4) != 0) {
            z10 = appliedOfferDisplayItem.isVoucherOffer;
        }
        if ((i10 & 8) != 0) {
            z11 = appliedOfferDisplayItem.hasItemWiseDetails;
        }
        return appliedOfferDisplayItem.copy(str, str2, z10, z11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOfferText() {
        return this.offerText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTncUrl() {
        return this.tncUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsVoucherOffer() {
        return this.isVoucherOffer;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getHasItemWiseDetails() {
        return this.hasItemWiseDetails;
    }

    public final AppliedOfferDisplayItem copy(String offerText, String tncUrl, boolean isVoucherOffer, boolean hasItemWiseDetails) {
        Intrinsics.checkNotNullParameter(offerText, "offerText");
        return new AppliedOfferDisplayItem(offerText, tncUrl, isVoucherOffer, hasItemWiseDetails);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppliedOfferDisplayItem)) {
            return false;
        }
        AppliedOfferDisplayItem appliedOfferDisplayItem = (AppliedOfferDisplayItem) other;
        return Intrinsics.areEqual(this.offerText, appliedOfferDisplayItem.offerText) && Intrinsics.areEqual(this.tncUrl, appliedOfferDisplayItem.tncUrl) && this.isVoucherOffer == appliedOfferDisplayItem.isVoucherOffer && this.hasItemWiseDetails == appliedOfferDisplayItem.hasItemWiseDetails;
    }

    public final boolean getHasItemWiseDetails() {
        return this.hasItemWiseDetails;
    }

    public final String getOfferText() {
        return this.offerText;
    }

    public final String getTncUrl() {
        return this.tncUrl;
    }

    public int hashCode() {
        int iHashCode = this.offerText.hashCode() * 31;
        String str = this.tncUrl;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.isVoucherOffer)) * 31) + Boolean.hashCode(this.hasItemWiseDetails);
    }

    public final boolean isVoucherOffer() {
        return this.isVoucherOffer;
    }

    public String toString() {
        return "AppliedOfferDisplayItem(offerText=" + this.offerText + ", tncUrl=" + this.tncUrl + ", isVoucherOffer=" + this.isVoucherOffer + ", hasItemWiseDetails=" + this.hasItemWiseDetails + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.offerText);
        dest.writeString(this.tncUrl);
        dest.writeInt(this.isVoucherOffer ? 1 : 0);
        dest.writeInt(this.hasItemWiseDetails ? 1 : 0);
    }

    public /* synthetic */ AppliedOfferDisplayItem(String str, String str2, boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? false : z11);
    }
}
