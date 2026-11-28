package net.one97.paytm.upi.ppsmapper;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0013J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0015R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\u0015R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\"\u0010\u0015R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010\u001d\u001a\u0004\b$\u0010\u0015R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010\u001d\u001a\u0004\b&\u0010\u0015R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010\u001d\u001a\u0004\b(\u0010\u0015¨\u0006)"}, d2 = {"Lnet/one97/paytm/upi/ppsmapper/ContextualPaymentReqDetails;", "Landroid/os/Parcelable;", "", "ctxtCode", SDKConstants.OFFER_ID, "prodCode", "pmsReqIdForGetContext", "attribute", "userPreference", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "njNibPNp", "Ljava/lang/String;", "aXYSYCVY", "vo5p9AUA", "eLbhX59K", "gmzPK", "ivfTYNl", "zYD7SXW6", "zDWsfFRp", "xINpNt2d", "eszJ2B0a", "fdmP9GD", "osx7Pl0E", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ContextualPaymentReqDetails implements Parcelable {
    public static final Parcelable.Creator<ContextualPaymentReqDetails> CREATOR = new MY3jR();

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata and from toString */
    @SerializedName("userPreference")
    private final String userPreference;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata and from toString */
    @SerializedName("prodCode")
    private final String prodCode;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata and from toString */
    @SerializedName("ctxtCode")
    private final String ctxtCode;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata and from toString */
    @SerializedName(SDKConstants.OFFER_ID)
    private final String offerId;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata and from toString */
    @SerializedName("attribute")
    private final String attribute;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata and from toString */
    @SerializedName("pmsReqIdForGetContext")
    private final String pmsReqIdForGetContext;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final ContextualPaymentReqDetails[] newArray(int i10) {
            return new ContextualPaymentReqDetails[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final ContextualPaymentReqDetails createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ContextualPaymentReqDetails(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    }

    public ContextualPaymentReqDetails() {
        this(null, null, null, null, null, null, 63, null);
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final String getCtxtCode() {
        return this.ctxtCode;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final String getOfferId() {
        return this.offerId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContextualPaymentReqDetails)) {
            return false;
        }
        ContextualPaymentReqDetails contextualPaymentReqDetails = (ContextualPaymentReqDetails) other;
        return Intrinsics.areEqual(this.ctxtCode, contextualPaymentReqDetails.ctxtCode) && Intrinsics.areEqual(this.offerId, contextualPaymentReqDetails.offerId) && Intrinsics.areEqual(this.prodCode, contextualPaymentReqDetails.prodCode) && Intrinsics.areEqual(this.pmsReqIdForGetContext, contextualPaymentReqDetails.pmsReqIdForGetContext) && Intrinsics.areEqual(this.attribute, contextualPaymentReqDetails.attribute) && Intrinsics.areEqual(this.userPreference, contextualPaymentReqDetails.userPreference);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final String getAttribute() {
        return this.attribute;
    }

    public int hashCode() {
        String str = this.ctxtCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.offerId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.prodCode;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.pmsReqIdForGetContext;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.attribute;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.userPreference;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final String getProdCode() {
        return this.prodCode;
    }

    /* JADX INFO: renamed from: osx7Pl0E, reason: from getter */
    public final String getUserPreference() {
        return this.userPreference;
    }

    public String toString() {
        return "ContextualPaymentReqDetails(ctxtCode=" + this.ctxtCode + ", offerId=" + this.offerId + ", prodCode=" + this.prodCode + ", pmsReqIdForGetContext=" + this.pmsReqIdForGetContext + ", attribute=" + this.attribute + ", userPreference=" + this.userPreference + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.ctxtCode);
        dest.writeString(this.offerId);
        dest.writeString(this.prodCode);
        dest.writeString(this.pmsReqIdForGetContext);
        dest.writeString(this.attribute);
        dest.writeString(this.userPreference);
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final String getPmsReqIdForGetContext() {
        return this.pmsReqIdForGetContext;
    }

    public ContextualPaymentReqDetails(String str, String str2, String str3, String str4, String str5, String str6) {
        this.ctxtCode = str;
        this.offerId = str2;
        this.prodCode = str3;
        this.pmsReqIdForGetContext = str4;
        this.attribute = str5;
        this.userPreference = str6;
    }

    public /* synthetic */ ContextualPaymentReqDetails(String str, String str2, String str3, String str4, String str5, String str6, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6);
    }
}
