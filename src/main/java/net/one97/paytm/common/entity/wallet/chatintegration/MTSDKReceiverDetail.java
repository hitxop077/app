package net.one97.paytm.common.entity.wallet.chatintegration;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b%\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u008d\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010!\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010#\u001a\u00020\u0006HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010&\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u000b\u0010'\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u000b\u0010)\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010,\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u009a\u0001\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010.J\u0013\u0010/\u001a\u00020\u000b2\b\u00100\u001a\u0004\u0018\u000101HÖ\u0003J\t\u00102\u001a\u000203HÖ\u0001J\t\u00104\u001a\u00020\u0006HÖ\u0001R\u0016\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u001a\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\n\u0010\u001bR\u0018\u0010\f\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u001a\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\r\u0010\u001bR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u0010\u0010\u001bR\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u0011\u0010\u001b¨\u00065"}, d2 = {"Lnet/one97/paytm/common/entity/wallet/chatintegration/MTSDKReceiverDetail;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "transferDetail", "Lnet/one97/paytm/common/entity/wallet/chatintegration/MTSDKTransferDetail;", "bankingName", "", "displayName", "logo", "amount", "isAmountEditable", "", "comment", "isCommentEditable", "paymentOption", "contactBookName", "isMobileNumberMasked", "isVpaEntered", "<init>", "(Lnet/one97/paytm/common/entity/wallet/chatintegration/MTSDKTransferDetail;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Lnet/one97/paytm/common/entity/IJRDataModel;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getTransferDetail", "()Lnet/one97/paytm/common/entity/wallet/chatintegration/MTSDKTransferDetail;", "getBankingName", "()Ljava/lang/String;", "getDisplayName", "getLogo", "getAmount", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getComment", "getPaymentOption", "()Lnet/one97/paytm/common/entity/IJRDataModel;", "getContactBookName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Lnet/one97/paytm/common/entity/wallet/chatintegration/MTSDKTransferDetail;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Lnet/one97/paytm/common/entity/IJRDataModel;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lnet/one97/paytm/common/entity/wallet/chatintegration/MTSDKReceiverDetail;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MTSDKReceiverDetail extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("amount")
    private final String amount;

    @SerializedName("bankingName")
    private final String bankingName;

    @SerializedName("comment")
    private final String comment;

    @SerializedName("contactBookName")
    private final String contactBookName;

    @SerializedName("displayName")
    private final String displayName;

    @SerializedName("isAmountEditable")
    private final Boolean isAmountEditable;

    @SerializedName("isCommentEditable")
    private final Boolean isCommentEditable;

    @SerializedName("isMobileNumberMasked")
    private final Boolean isMobileNumberMasked;

    @SerializedName("isVpaEntered")
    private final Boolean isVpaEntered;

    @SerializedName("logo")
    private final String logo;

    @SerializedName("paymentOption")
    private final IJRDataModel paymentOption;

    @SerializedName("transferDetail")
    private final MTSDKTransferDetail transferDetail;

    public /* synthetic */ MTSDKReceiverDetail(MTSDKTransferDetail mTSDKTransferDetail, String str, String str2, String str3, String str4, Boolean bool, String str5, Boolean bool2, IJRDataModel iJRDataModel, String str6, Boolean bool3, Boolean bool4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(mTSDKTransferDetail, str, str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? Boolean.FALSE : bool, (i10 & 64) != 0 ? null : str5, (i10 & 128) != 0 ? null : bool2, (i10 & 256) != 0 ? null : iJRDataModel, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str6, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? Boolean.FALSE : bool3, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? Boolean.FALSE : bool4);
    }

    public static /* synthetic */ MTSDKReceiverDetail copy$default(MTSDKReceiverDetail mTSDKReceiverDetail, MTSDKTransferDetail mTSDKTransferDetail, String str, String str2, String str3, String str4, Boolean bool, String str5, Boolean bool2, IJRDataModel iJRDataModel, String str6, Boolean bool3, Boolean bool4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            mTSDKTransferDetail = mTSDKReceiverDetail.transferDetail;
        }
        if ((i10 & 2) != 0) {
            str = mTSDKReceiverDetail.bankingName;
        }
        if ((i10 & 4) != 0) {
            str2 = mTSDKReceiverDetail.displayName;
        }
        if ((i10 & 8) != 0) {
            str3 = mTSDKReceiverDetail.logo;
        }
        if ((i10 & 16) != 0) {
            str4 = mTSDKReceiverDetail.amount;
        }
        if ((i10 & 32) != 0) {
            bool = mTSDKReceiverDetail.isAmountEditable;
        }
        if ((i10 & 64) != 0) {
            str5 = mTSDKReceiverDetail.comment;
        }
        if ((i10 & 128) != 0) {
            bool2 = mTSDKReceiverDetail.isCommentEditable;
        }
        if ((i10 & 256) != 0) {
            iJRDataModel = mTSDKReceiverDetail.paymentOption;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            str6 = mTSDKReceiverDetail.contactBookName;
        }
        if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            bool3 = mTSDKReceiverDetail.isMobileNumberMasked;
        }
        if ((i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
            bool4 = mTSDKReceiverDetail.isVpaEntered;
        }
        Boolean bool5 = bool3;
        Boolean bool6 = bool4;
        IJRDataModel iJRDataModel2 = iJRDataModel;
        String str7 = str6;
        String str8 = str5;
        Boolean bool7 = bool2;
        String str9 = str4;
        Boolean bool8 = bool;
        return mTSDKReceiverDetail.copy(mTSDKTransferDetail, str, str2, str3, str9, bool8, str8, bool7, iJRDataModel2, str7, bool5, bool6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MTSDKTransferDetail getTransferDetail() {
        return this.transferDetail;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getContactBookName() {
        return this.contactBookName;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Boolean getIsMobileNumberMasked() {
        return this.isMobileNumberMasked;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Boolean getIsVpaEntered() {
        return this.isVpaEntered;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBankingName() {
        return this.bankingName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLogo() {
        return this.logo;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getIsAmountEditable() {
        return this.isAmountEditable;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getComment() {
        return this.comment;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getIsCommentEditable() {
        return this.isCommentEditable;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final IJRDataModel getPaymentOption() {
        return this.paymentOption;
    }

    public final MTSDKReceiverDetail copy(MTSDKTransferDetail transferDetail, String bankingName, String displayName, String logo, String amount, Boolean isAmountEditable, String comment, Boolean isCommentEditable, IJRDataModel paymentOption, String contactBookName, Boolean isMobileNumberMasked, Boolean isVpaEntered) {
        Intrinsics.checkNotNullParameter(transferDetail, "transferDetail");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        return new MTSDKReceiverDetail(transferDetail, bankingName, displayName, logo, amount, isAmountEditable, comment, isCommentEditable, paymentOption, contactBookName, isMobileNumberMasked, isVpaEntered);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MTSDKReceiverDetail)) {
            return false;
        }
        MTSDKReceiverDetail mTSDKReceiverDetail = (MTSDKReceiverDetail) other;
        return Intrinsics.areEqual(this.transferDetail, mTSDKReceiverDetail.transferDetail) && Intrinsics.areEqual(this.bankingName, mTSDKReceiverDetail.bankingName) && Intrinsics.areEqual(this.displayName, mTSDKReceiverDetail.displayName) && Intrinsics.areEqual(this.logo, mTSDKReceiverDetail.logo) && Intrinsics.areEqual(this.amount, mTSDKReceiverDetail.amount) && Intrinsics.areEqual(this.isAmountEditable, mTSDKReceiverDetail.isAmountEditable) && Intrinsics.areEqual(this.comment, mTSDKReceiverDetail.comment) && Intrinsics.areEqual(this.isCommentEditable, mTSDKReceiverDetail.isCommentEditable) && Intrinsics.areEqual(this.paymentOption, mTSDKReceiverDetail.paymentOption) && Intrinsics.areEqual(this.contactBookName, mTSDKReceiverDetail.contactBookName) && Intrinsics.areEqual(this.isMobileNumberMasked, mTSDKReceiverDetail.isMobileNumberMasked) && Intrinsics.areEqual(this.isVpaEntered, mTSDKReceiverDetail.isVpaEntered);
    }

    public final String getAmount() {
        return this.amount;
    }

    public final String getBankingName() {
        return this.bankingName;
    }

    public final String getComment() {
        return this.comment;
    }

    public final String getContactBookName() {
        return this.contactBookName;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getLogo() {
        return this.logo;
    }

    public final IJRDataModel getPaymentOption() {
        return this.paymentOption;
    }

    public final MTSDKTransferDetail getTransferDetail() {
        return this.transferDetail;
    }

    public int hashCode() {
        int iHashCode = this.transferDetail.hashCode() * 31;
        String str = this.bankingName;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.displayName.hashCode()) * 31;
        String str2 = this.logo;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.amount;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.isAmountEditable;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str4 = this.comment;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool2 = this.isCommentEditable;
        int iHashCode7 = (iHashCode6 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        IJRDataModel iJRDataModel = this.paymentOption;
        int iHashCode8 = (iHashCode7 + (iJRDataModel == null ? 0 : iJRDataModel.hashCode())) * 31;
        String str5 = this.contactBookName;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool3 = this.isMobileNumberMasked;
        int iHashCode10 = (iHashCode9 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.isVpaEntered;
        return iHashCode10 + (bool4 != null ? bool4.hashCode() : 0);
    }

    public final Boolean isAmountEditable() {
        return this.isAmountEditable;
    }

    public final Boolean isCommentEditable() {
        return this.isCommentEditable;
    }

    public final Boolean isMobileNumberMasked() {
        return this.isMobileNumberMasked;
    }

    public final Boolean isVpaEntered() {
        return this.isVpaEntered;
    }

    public String toString() {
        return "MTSDKReceiverDetail(transferDetail=" + this.transferDetail + ", bankingName=" + this.bankingName + ", displayName=" + this.displayName + ", logo=" + this.logo + ", amount=" + this.amount + ", isAmountEditable=" + this.isAmountEditable + ", comment=" + this.comment + ", isCommentEditable=" + this.isCommentEditable + ", paymentOption=" + this.paymentOption + ", contactBookName=" + this.contactBookName + ", isMobileNumberMasked=" + this.isMobileNumberMasked + ", isVpaEntered=" + this.isVpaEntered + ")";
    }

    public MTSDKReceiverDetail(MTSDKTransferDetail transferDetail, String str, String displayName, String str2, String str3, Boolean bool, String str4, Boolean bool2, IJRDataModel iJRDataModel, String str5, Boolean bool3, Boolean bool4) {
        Intrinsics.checkNotNullParameter(transferDetail, "transferDetail");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        this.transferDetail = transferDetail;
        this.bankingName = str;
        this.displayName = displayName;
        this.logo = str2;
        this.amount = str3;
        this.isAmountEditable = bool;
        this.comment = str4;
        this.isCommentEditable = bool2;
        this.paymentOption = iJRDataModel;
        this.contactBookName = str5;
        this.isMobileNumberMasked = bool3;
        this.isVpaEntered = bool4;
    }
}
