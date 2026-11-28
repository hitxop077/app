package net.one97.paytm.postpaymentsdk.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b)\b\u0087\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0013¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0019J\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u001b\"\u0004\b%\u0010&R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010#\u001a\u0004\b(\u0010\u001b\"\u0004\b)\u0010&R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010#\u001a\u0004\b+\u0010\u001b\"\u0004\b,\u0010&R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010#\u001a\u0004\b.\u0010\u001b\"\u0004\b/\u0010&R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010#\u001a\u0004\b1\u0010\u001b\"\u0004\b2\u0010&R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010#\u001a\u0004\b4\u0010\u001b\"\u0004\b5\u0010&R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010#\u001a\u0004\b7\u0010\u001b\"\u0004\b8\u0010&R$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010#\u001a\u0004\b:\u0010\u001b\"\u0004\b;\u0010&R$\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010#\u001a\u0004\b=\u0010\u001b\"\u0004\b>\u0010&R$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010#\u001a\u0004\b@\u0010\u001b\"\u0004\bA\u0010&R$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010#\u001a\u0004\bC\u0010\u001b\"\u0004\bD\u0010&R$\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010#\u001a\u0004\bF\u0010\u001b\"\u0004\bG\u0010&¨\u0006H"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/model/PostPaymentAnalyticsDataModel;", "Landroid/os/Parcelable;", "", "labelPaymentMode", "labelTxnCategory", "labelTxnStatus", "labelTxnType", "labelErrorCode", TxnTagBottomSheetV3.EVENT_CATEGORY, "label4AsPassed", "label5AsPassed", "label6AsPassed", "label7AsPassed", "labelBankType", "labelSourcePosition", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "njNibPNp", "Ljava/lang/String;", "oZ7qYn", "setLabelPaymentMode", "(Ljava/lang/String;)V", "vo5p9AUA", "zPJpxWz", "setLabelTxnCategory", "gmzPK", "getLabelTxnStatus", "setLabelTxnStatus", "zYD7SXW6", "qLLw0g", "setLabelTxnType", "xINpNt2d", "dUI84", "setLabelErrorCode", "fdmP9GD", "eszJ2B0a", "setEventCategory", "vskcqLTQ", "aXYSYCVY", "setLabel4AsPassed", "pz7TsV", "eLbhX59K", "setLabel5AsPassed", "dNE3s", "zDWsfFRp", "setLabel6AsPassed", "i2VlO", "ivfTYNl", "setLabel7AsPassed", "zigsCJW", "osx7Pl0E", "setLabelBankType", "ca3iT", "rjljd6i", "setLabelSourcePosition", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PostPaymentAnalyticsDataModel implements Parcelable {
    public static final Parcelable.Creator<PostPaymentAnalyticsDataModel> CREATOR = new MY3jR();
    public static final int bBHqyf = 8;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata and from toString */
    public String labelSourcePosition;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata and from toString */
    public String label6AsPassed;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata and from toString */
    public String eventCategory;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata and from toString */
    public String labelTxnStatus;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata and from toString */
    public String label7AsPassed;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata and from toString */
    public String labelPaymentMode;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata and from toString */
    public String label5AsPassed;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata and from toString */
    public String labelTxnCategory;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata and from toString */
    public String label4AsPassed;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata and from toString */
    public String labelErrorCode;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata and from toString */
    public String labelTxnType;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata and from toString */
    public String labelBankType;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final PostPaymentAnalyticsDataModel[] newArray(int i10) {
            return new PostPaymentAnalyticsDataModel[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final PostPaymentAnalyticsDataModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PostPaymentAnalyticsDataModel(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    }

    public PostPaymentAnalyticsDataModel(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
        this.labelPaymentMode = str;
        this.labelTxnCategory = str2;
        this.labelTxnStatus = str3;
        this.labelTxnType = str4;
        this.labelErrorCode = str5;
        this.eventCategory = str6;
        this.label4AsPassed = str7;
        this.label5AsPassed = str8;
        this.label6AsPassed = str9;
        this.label7AsPassed = str10;
        this.labelBankType = str11;
        this.labelSourcePosition = str12;
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final String getLabel4AsPassed() {
        return this.label4AsPassed;
    }

    /* JADX INFO: renamed from: dUI84, reason: from getter */
    public final String getLabelErrorCode() {
        return this.labelErrorCode;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final String getLabel5AsPassed() {
        return this.label5AsPassed;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PostPaymentAnalyticsDataModel)) {
            return false;
        }
        PostPaymentAnalyticsDataModel postPaymentAnalyticsDataModel = (PostPaymentAnalyticsDataModel) other;
        return Intrinsics.areEqual(this.labelPaymentMode, postPaymentAnalyticsDataModel.labelPaymentMode) && Intrinsics.areEqual(this.labelTxnCategory, postPaymentAnalyticsDataModel.labelTxnCategory) && Intrinsics.areEqual(this.labelTxnStatus, postPaymentAnalyticsDataModel.labelTxnStatus) && Intrinsics.areEqual(this.labelTxnType, postPaymentAnalyticsDataModel.labelTxnType) && Intrinsics.areEqual(this.labelErrorCode, postPaymentAnalyticsDataModel.labelErrorCode) && Intrinsics.areEqual(this.eventCategory, postPaymentAnalyticsDataModel.eventCategory) && Intrinsics.areEqual(this.label4AsPassed, postPaymentAnalyticsDataModel.label4AsPassed) && Intrinsics.areEqual(this.label5AsPassed, postPaymentAnalyticsDataModel.label5AsPassed) && Intrinsics.areEqual(this.label6AsPassed, postPaymentAnalyticsDataModel.label6AsPassed) && Intrinsics.areEqual(this.label7AsPassed, postPaymentAnalyticsDataModel.label7AsPassed) && Intrinsics.areEqual(this.labelBankType, postPaymentAnalyticsDataModel.labelBankType) && Intrinsics.areEqual(this.labelSourcePosition, postPaymentAnalyticsDataModel.labelSourcePosition);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final String getEventCategory() {
        return this.eventCategory;
    }

    public int hashCode() {
        String str = this.labelPaymentMode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.labelTxnCategory;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.labelTxnStatus;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.labelTxnType;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.labelErrorCode;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.eventCategory;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.label4AsPassed;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.label5AsPassed;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.label6AsPassed;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.label7AsPassed;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.labelBankType;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.labelSourcePosition;
        return iHashCode11 + (str12 != null ? str12.hashCode() : 0);
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final String getLabel7AsPassed() {
        return this.label7AsPassed;
    }

    /* JADX INFO: renamed from: oZ7qYn, reason: from getter */
    public final String getLabelPaymentMode() {
        return this.labelPaymentMode;
    }

    /* JADX INFO: renamed from: osx7Pl0E, reason: from getter */
    public final String getLabelBankType() {
        return this.labelBankType;
    }

    /* JADX INFO: renamed from: qLLw0g, reason: from getter */
    public final String getLabelTxnType() {
        return this.labelTxnType;
    }

    /* JADX INFO: renamed from: rjljd6i, reason: from getter */
    public final String getLabelSourcePosition() {
        return this.labelSourcePosition;
    }

    public String toString() {
        return "PostPaymentAnalyticsDataModel(labelPaymentMode=" + this.labelPaymentMode + ", labelTxnCategory=" + this.labelTxnCategory + ", labelTxnStatus=" + this.labelTxnStatus + ", labelTxnType=" + this.labelTxnType + ", labelErrorCode=" + this.labelErrorCode + ", eventCategory=" + this.eventCategory + ", label4AsPassed=" + this.label4AsPassed + ", label5AsPassed=" + this.label5AsPassed + ", label6AsPassed=" + this.label6AsPassed + ", label7AsPassed=" + this.label7AsPassed + ", labelBankType=" + this.labelBankType + ", labelSourcePosition=" + this.labelSourcePosition + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.labelPaymentMode);
        dest.writeString(this.labelTxnCategory);
        dest.writeString(this.labelTxnStatus);
        dest.writeString(this.labelTxnType);
        dest.writeString(this.labelErrorCode);
        dest.writeString(this.eventCategory);
        dest.writeString(this.label4AsPassed);
        dest.writeString(this.label5AsPassed);
        dest.writeString(this.label6AsPassed);
        dest.writeString(this.label7AsPassed);
        dest.writeString(this.labelBankType);
        dest.writeString(this.labelSourcePosition);
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final String getLabel6AsPassed() {
        return this.label6AsPassed;
    }

    /* JADX INFO: renamed from: zPJpxWz, reason: from getter */
    public final String getLabelTxnCategory() {
        return this.labelTxnCategory;
    }

    public /* synthetic */ PostPaymentAnalyticsDataModel(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : str8, (i10 & 256) != 0 ? null : str9, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str10, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str11, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str12);
    }
}
