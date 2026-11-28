package net.one97.paytm.moneytransfer.postpayment.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import p524r4.HicDZW;
import q202qs6s.PH.pJAFbdR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0087\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001aJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u001cR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010$\u001a\u0004\b'\u0010\u001cR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b(\u0010$\u001a\u0004\b)\u0010\u001cR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b*\u0010$\u001a\u0004\b+\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b,\u0010$\u001a\u0004\b-\u0010\u001cR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b.\u0010$\u001a\u0004\b/\u0010\u001cR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b0\u0010$\u001a\u0004\b1\u0010\u001cR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b2\u0010$\u001a\u0004\b3\u0010\u001cR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b8\u0010$\u001a\u0004\b9\u0010\u001cR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b:\u0010$\u001a\u0004\b;\u0010\u001cR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b<\u0010$\u001a\u0004\b=\u0010\u001c¨\u0006>"}, d2 = {"Lnet/one97/paytm/moneytransfer/postpayment/model/PPSMandateDataModel;", "Landroid/os/Parcelable;", "", HicDZW.KEY_ACC_REF_ID, "txnId", "mPayeeAddress", "mandateSubType", TxnTagBottomSheetV3.EVENT_CATEGORY, "eventLabelPaymentType", "subTitle", "receiverProfileImage", "Lcom/paytm/network/model/IJRPaytmDataModel;", "data", "pspName", "profileBgColor", "profileTextColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/paytm/network/model/IJRPaytmDataModel;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "njNibPNp", "Ljava/lang/String;", "eszJ2B0a", "vo5p9AUA", "qLLw0g", "gmzPK", "getMPayeeAddress", "zYD7SXW6", "ivfTYNl", "xINpNt2d", "eLbhX59K", "fdmP9GD", "zDWsfFRp", "vskcqLTQ", "zPJpxWz", "pz7TsV", "rjljd6i", "dNE3s", "Lcom/paytm/network/model/IJRPaytmDataModel;", "aXYSYCVY", "()Lcom/paytm/network/model/IJRPaytmDataModel;", "i2VlO", "oZ7qYn", "zigsCJW", "osx7Pl0E", "ca3iT", "dUI84", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PPSMandateDataModel implements Parcelable {
    public static final Parcelable.Creator<PPSMandateDataModel> CREATOR = new MY3jR();
    public static final int bBHqyf = 8;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final String profileTextColor;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final IJRPaytmDataModel data;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final String eventLabelPaymentType;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final String mPayeeAddress;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final String pspName;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final String accRefId;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final String receiverProfileImage;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final String txnId;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final String subTitle;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final String eventCategory;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final String mandateSubType;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final String profileBgColor;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final PPSMandateDataModel[] newArray(int i10) {
            return new PPSMandateDataModel[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final PPSMandateDataModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PPSMandateDataModel(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), (IJRPaytmDataModel) parcel.readSerializable(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    }

    public PPSMandateDataModel(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, IJRPaytmDataModel iJRPaytmDataModel, String str9, String str10, String str11) {
        this.accRefId = str;
        this.txnId = str2;
        this.mPayeeAddress = str3;
        this.mandateSubType = str4;
        this.eventCategory = str5;
        this.eventLabelPaymentType = str6;
        this.subTitle = str7;
        this.receiverProfileImage = str8;
        this.data = iJRPaytmDataModel;
        this.pspName = str9;
        this.profileBgColor = str10;
        this.profileTextColor = str11;
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final IJRPaytmDataModel getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: dUI84, reason: from getter */
    public final String getProfileTextColor() {
        return this.profileTextColor;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final String getEventCategory() {
        return this.eventCategory;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PPSMandateDataModel)) {
            return false;
        }
        PPSMandateDataModel pPSMandateDataModel = (PPSMandateDataModel) other;
        return Intrinsics.areEqual(this.accRefId, pPSMandateDataModel.accRefId) && Intrinsics.areEqual(this.txnId, pPSMandateDataModel.txnId) && Intrinsics.areEqual(this.mPayeeAddress, pPSMandateDataModel.mPayeeAddress) && Intrinsics.areEqual(this.mandateSubType, pPSMandateDataModel.mandateSubType) && Intrinsics.areEqual(this.eventCategory, pPSMandateDataModel.eventCategory) && Intrinsics.areEqual(this.eventLabelPaymentType, pPSMandateDataModel.eventLabelPaymentType) && Intrinsics.areEqual(this.subTitle, pPSMandateDataModel.subTitle) && Intrinsics.areEqual(this.receiverProfileImage, pPSMandateDataModel.receiverProfileImage) && Intrinsics.areEqual(this.data, pPSMandateDataModel.data) && Intrinsics.areEqual(this.pspName, pPSMandateDataModel.pspName) && Intrinsics.areEqual(this.profileBgColor, pPSMandateDataModel.profileBgColor) && Intrinsics.areEqual(this.profileTextColor, pPSMandateDataModel.profileTextColor);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final String getAccRefId() {
        return this.accRefId;
    }

    public int hashCode() {
        String str = this.accRefId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.txnId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.mPayeeAddress;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.mandateSubType;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.eventCategory;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.eventLabelPaymentType;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.subTitle;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.receiverProfileImage;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        IJRPaytmDataModel iJRPaytmDataModel = this.data;
        int iHashCode9 = (iHashCode8 + (iJRPaytmDataModel == null ? 0 : iJRPaytmDataModel.hashCode())) * 31;
        String str9 = this.pspName;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.profileBgColor;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.profileTextColor;
        return iHashCode11 + (str11 != null ? str11.hashCode() : 0);
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final String getMandateSubType() {
        return this.mandateSubType;
    }

    /* JADX INFO: renamed from: oZ7qYn, reason: from getter */
    public final String getPspName() {
        return this.pspName;
    }

    /* JADX INFO: renamed from: osx7Pl0E, reason: from getter */
    public final String getProfileBgColor() {
        return this.profileBgColor;
    }

    /* JADX INFO: renamed from: qLLw0g, reason: from getter */
    public final String getTxnId() {
        return this.txnId;
    }

    /* JADX INFO: renamed from: rjljd6i, reason: from getter */
    public final String getReceiverProfileImage() {
        return this.receiverProfileImage;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.accRefId);
        dest.writeString(this.txnId);
        dest.writeString(this.mPayeeAddress);
        dest.writeString(this.mandateSubType);
        dest.writeString(this.eventCategory);
        dest.writeString(this.eventLabelPaymentType);
        dest.writeString(this.subTitle);
        dest.writeString(this.receiverProfileImage);
        dest.writeSerializable(this.data);
        dest.writeString(this.pspName);
        dest.writeString(this.profileBgColor);
        dest.writeString(this.profileTextColor);
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final String getEventLabelPaymentType() {
        return this.eventLabelPaymentType;
    }

    /* JADX INFO: renamed from: zPJpxWz, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    public String toString() {
        return "PPSMandateDataModel(accRefId=" + this.accRefId + ", txnId=" + this.txnId + ", mPayeeAddress=" + this.mPayeeAddress + ", mandateSubType=" + this.mandateSubType + ", eventCategory=" + this.eventCategory + ", eventLabelPaymentType=" + this.eventLabelPaymentType + ", subTitle=" + this.subTitle + pJAFbdR.BnWFCfpovu + this.receiverProfileImage + ", data=" + this.data + ", pspName=" + this.pspName + ", profileBgColor=" + this.profileBgColor + ", profileTextColor=" + this.profileTextColor + ")";
    }
}
