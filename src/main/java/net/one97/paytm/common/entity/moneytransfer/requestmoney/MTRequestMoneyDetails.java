package net.one97.paytm.common.entity.moneytransfer.requestmoney;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b)\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\tHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010-\u001a\u00020\tHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jy\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u00101\u001a\u00020\t2\b\u00102\u001a\u0004\u0018\u000103HÖ\u0003J\t\u00104\u001a\u000205HÖ\u0001J\t\u00106\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R\u001e\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0011\"\u0004\b\u001b\u0010\u0013R\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR \u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0011\"\u0004\b \u0010\u0013R\u001e\u0010\u000b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u001c\"\u0004\b!\u0010\u001eR \u0010\f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0011\"\u0004\b#\u0010\u0013R \u0010\r\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0011\"\u0004\b%\u0010\u0013¨\u00067"}, d2 = {"Lnet/one97/paytm/common/entity/moneytransfer/requestmoney/MTRequestMoneyDetails;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "payerName", "", SFMiYa.KEY_CAMEL_CASE_CUSTOMER_ID, "mobileNumber", SDKConstants.PAYER_VPA, "amount", "isAmountEditable", "", "comment", "isCommentEditable", "themeID", "imageURL", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "getPayerName", "()Ljava/lang/String;", "setPayerName", "(Ljava/lang/String;)V", "getCustomerId", "setCustomerId", "getMobileNumber", "setMobileNumber", "getPayerVpa", "setPayerVpa", "getAmount", "setAmount", "()Z", "setAmountEditable", "(Z)V", "getComment", "setComment", "setCommentEditable", "getThemeID", "setThemeID", "getImageURL", "setImageURL", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MTRequestMoneyDetails implements IJRDataModel {

    @SerializedName("amount")
    private String amount;

    @SerializedName("comment")
    private String comment;

    @SerializedName(SFMiYa.KEY_CAMEL_CASE_CUSTOMER_ID)
    private String customerId;

    @SerializedName("imageURL")
    private String imageURL;

    @SerializedName("isAmountEditable")
    private boolean isAmountEditable;

    @SerializedName("isCommentEditable")
    private boolean isCommentEditable;

    @SerializedName("mobileNumber")
    private String mobileNumber;

    @SerializedName("payerName")
    private String payerName;

    @SerializedName(SDKConstants.PAYER_VPA)
    private String payerVpa;

    @SerializedName("themeID")
    private String themeID;

    public MTRequestMoneyDetails(String payerName, String str, String str2, String str3, String amount, boolean z10, String str4, boolean z11, String str5, String str6) {
        Intrinsics.checkNotNullParameter(payerName, "payerName");
        Intrinsics.checkNotNullParameter(amount, "amount");
        this.payerName = payerName;
        this.customerId = str;
        this.mobileNumber = str2;
        this.payerVpa = str3;
        this.amount = amount;
        this.isAmountEditable = z10;
        this.comment = str4;
        this.isCommentEditable = z11;
        this.themeID = str5;
        this.imageURL = str6;
    }

    public static /* synthetic */ MTRequestMoneyDetails copy$default(MTRequestMoneyDetails mTRequestMoneyDetails, String str, String str2, String str3, String str4, String str5, boolean z10, String str6, boolean z11, String str7, String str8, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = mTRequestMoneyDetails.payerName;
        }
        if ((i10 & 2) != 0) {
            str2 = mTRequestMoneyDetails.customerId;
        }
        if ((i10 & 4) != 0) {
            str3 = mTRequestMoneyDetails.mobileNumber;
        }
        if ((i10 & 8) != 0) {
            str4 = mTRequestMoneyDetails.payerVpa;
        }
        if ((i10 & 16) != 0) {
            str5 = mTRequestMoneyDetails.amount;
        }
        if ((i10 & 32) != 0) {
            z10 = mTRequestMoneyDetails.isAmountEditable;
        }
        if ((i10 & 64) != 0) {
            str6 = mTRequestMoneyDetails.comment;
        }
        if ((i10 & 128) != 0) {
            z11 = mTRequestMoneyDetails.isCommentEditable;
        }
        if ((i10 & 256) != 0) {
            str7 = mTRequestMoneyDetails.themeID;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            str8 = mTRequestMoneyDetails.imageURL;
        }
        String str9 = str7;
        String str10 = str8;
        String str11 = str6;
        boolean z12 = z11;
        String str12 = str5;
        boolean z13 = z10;
        return mTRequestMoneyDetails.copy(str, str2, str3, str4, str12, z13, str11, z12, str9, str10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPayerName() {
        return this.payerName;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getImageURL() {
        return this.imageURL;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCustomerId() {
        return this.customerId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMobileNumber() {
        return this.mobileNumber;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPayerVpa() {
        return this.payerVpa;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsAmountEditable() {
        return this.isAmountEditable;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getComment() {
        return this.comment;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsCommentEditable() {
        return this.isCommentEditable;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getThemeID() {
        return this.themeID;
    }

    public final MTRequestMoneyDetails copy(String payerName, String customerId, String mobileNumber, String payerVpa, String amount, boolean isAmountEditable, String comment, boolean isCommentEditable, String themeID, String imageURL) {
        Intrinsics.checkNotNullParameter(payerName, "payerName");
        Intrinsics.checkNotNullParameter(amount, "amount");
        return new MTRequestMoneyDetails(payerName, customerId, mobileNumber, payerVpa, amount, isAmountEditable, comment, isCommentEditable, themeID, imageURL);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MTRequestMoneyDetails)) {
            return false;
        }
        MTRequestMoneyDetails mTRequestMoneyDetails = (MTRequestMoneyDetails) other;
        return Intrinsics.areEqual(this.payerName, mTRequestMoneyDetails.payerName) && Intrinsics.areEqual(this.customerId, mTRequestMoneyDetails.customerId) && Intrinsics.areEqual(this.mobileNumber, mTRequestMoneyDetails.mobileNumber) && Intrinsics.areEqual(this.payerVpa, mTRequestMoneyDetails.payerVpa) && Intrinsics.areEqual(this.amount, mTRequestMoneyDetails.amount) && this.isAmountEditable == mTRequestMoneyDetails.isAmountEditable && Intrinsics.areEqual(this.comment, mTRequestMoneyDetails.comment) && this.isCommentEditable == mTRequestMoneyDetails.isCommentEditable && Intrinsics.areEqual(this.themeID, mTRequestMoneyDetails.themeID) && Intrinsics.areEqual(this.imageURL, mTRequestMoneyDetails.imageURL);
    }

    public final String getAmount() {
        return this.amount;
    }

    public final String getComment() {
        return this.comment;
    }

    public final String getCustomerId() {
        return this.customerId;
    }

    public final String getImageURL() {
        return this.imageURL;
    }

    public final String getMobileNumber() {
        return this.mobileNumber;
    }

    public final String getPayerName() {
        return this.payerName;
    }

    public final String getPayerVpa() {
        return this.payerVpa;
    }

    public final String getThemeID() {
        return this.themeID;
    }

    public int hashCode() {
        int iHashCode = this.payerName.hashCode() * 31;
        String str = this.customerId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.mobileNumber;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.payerVpa;
        int iHashCode4 = (((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.amount.hashCode()) * 31) + Boolean.hashCode(this.isAmountEditable)) * 31;
        String str4 = this.comment;
        int iHashCode5 = (((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + Boolean.hashCode(this.isCommentEditable)) * 31;
        String str5 = this.themeID;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.imageURL;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public final boolean isAmountEditable() {
        return this.isAmountEditable;
    }

    public final boolean isCommentEditable() {
        return this.isCommentEditable;
    }

    public final void setAmount(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.amount = str;
    }

    public final void setAmountEditable(boolean z10) {
        this.isAmountEditable = z10;
    }

    public final void setComment(String str) {
        this.comment = str;
    }

    public final void setCommentEditable(boolean z10) {
        this.isCommentEditable = z10;
    }

    public final void setCustomerId(String str) {
        this.customerId = str;
    }

    public final void setImageURL(String str) {
        this.imageURL = str;
    }

    public final void setMobileNumber(String str) {
        this.mobileNumber = str;
    }

    public final void setPayerName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.payerName = str;
    }

    public final void setPayerVpa(String str) {
        this.payerVpa = str;
    }

    public final void setThemeID(String str) {
        this.themeID = str;
    }

    public String toString() {
        return "MTRequestMoneyDetails(payerName=" + this.payerName + ", customerId=" + this.customerId + ", mobileNumber=" + this.mobileNumber + ", payerVpa=" + this.payerVpa + ", amount=" + this.amount + ", isAmountEditable=" + this.isAmountEditable + ", comment=" + this.comment + ", isCommentEditable=" + this.isCommentEditable + ", themeID=" + this.themeID + ", imageURL=" + this.imageURL + ")";
    }

    public /* synthetic */ MTRequestMoneyDetails(String str, String str2, String str3, String str4, String str5, boolean z10, String str6, boolean z11, String str7, String str8, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, (i10 & 32) != 0 ? true : z10, str6, (i10 & 128) != 0 ? true : z11, str7, str8);
    }
}
