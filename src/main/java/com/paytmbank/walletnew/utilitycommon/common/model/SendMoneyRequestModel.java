package com.paytmbank.walletnew.utilitycommon.common.model;

import com.google.android.gms.common.data.kSd.tqdchUKWAvwgVj;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import hby71.NwCF.cGjUweLtXwkulA;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b8\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u008f\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0005\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\n\u0010\u0012\u001a\u00060\u0013j\u0002`\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0005HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\t\u0010D\u001a\u00020\u0003HÆ\u0003J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\t\u0010F\u001a\u00020\u0005HÆ\u0003J\t\u0010G\u001a\u00020\u0003HÆ\u0003J\r\u0010H\u001a\u00060\u0013j\u0002`\u0014HÆ\u0003J«\u0001\u0010I\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00032\f\b\u0002\u0010\u0012\u001a\u00060\u0013j\u0002`\u0014HÆ\u0001J\u0013\u0010J\u001a\u00020\u00052\b\u0010K\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010L\u001a\u00020MHÖ\u0001J\t\u0010N\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0018\"\u0004\b \u0010\u001aR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0018\"\u0004\b\"\u0010\u001aR\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0018\"\u0004\b$\u0010\u001aR\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0018\"\u0004\b&\u0010\u001aR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0018\"\u0004\b(\u0010\u001aR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0018\"\u0004\b*\u0010\u001aR\u001a\u0010\f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0018\"\u0004\b,\u0010\u001aR\u001a\u0010\r\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0018\"\u0004\b.\u0010\u001aR\u001a\u0010\u000e\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0018\"\u0004\b0\u0010\u001aR\u001a\u0010\u000f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0018\"\u0004\b2\u0010\u001aR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u001c\"\u0004\b3\u0010\u001eR\u001a\u0010\u0011\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u0018\"\u0004\b5\u0010\u001aR\u001e\u0010\u0012\u001a\u00060\u0013j\u0002`\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109¨\u0006O"}, d2 = {"Lcom/paytmbank/walletnew/utilitycommon/common/model/SendMoneyRequestModel;", "", "walletSsoToken", "", "twoFaRequired", "", SDKConstants.PASSCODE_TOKEN, "addMoneyTxnId", "mIsToVerify", "mIsLimitApplicable", "mPayeeSSOID", "mPhoneNumber", "mEmail", "mThemeId", "mSendMoneyAmount", "mComment", "isPcFailed", "mMode", SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "Lcom/paytmbank/networkmodule/PBCommonNetworkCall$VerticalId;", "Lcom/paytmbank/walletnew/walletlibalias/WalletCJRCommonNetworkCallVerticalId;", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lcom/paytmbank/networkmodule/PBCommonNetworkCall$VerticalId;)V", "getWalletSsoToken", "()Ljava/lang/String;", "setWalletSsoToken", "(Ljava/lang/String;)V", "getTwoFaRequired", "()Z", "setTwoFaRequired", "(Z)V", "getPassCodeToken", "setPassCodeToken", "getAddMoneyTxnId", "setAddMoneyTxnId", "getMIsToVerify", "setMIsToVerify", "getMIsLimitApplicable", "setMIsLimitApplicable", "getMPayeeSSOID", "setMPayeeSSOID", "getMPhoneNumber", "setMPhoneNumber", "getMEmail", "setMEmail", "getMThemeId", "setMThemeId", "getMSendMoneyAmount", "setMSendMoneyAmount", "getMComment", "setMComment", "setPcFailed", "getMMode", "setMMode", "getVerticalId", "()Lcom/paytmbank/networkmodule/PBCommonNetworkCall$VerticalId;", "setVerticalId", "(Lcom/paytmbank/networkmodule/PBCommonNetworkCall$VerticalId;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SendMoneyRequestModel {
    private String addMoneyTxnId;
    private boolean isPcFailed;
    private String mComment;
    private String mEmail;
    private String mIsLimitApplicable;
    private String mIsToVerify;
    private String mMode;
    private String mPayeeSSOID;
    private String mPhoneNumber;
    private String mSendMoneyAmount;
    private String mThemeId;
    private String passCodeToken;
    private boolean twoFaRequired;
    private PBCommonNetworkCall.VerticalId verticalId;
    private String walletSsoToken;

    public SendMoneyRequestModel(String walletSsoToken, boolean z10, String str, String str2, String mIsToVerify, String mIsLimitApplicable, String str3, String str4, String mEmail, String mThemeId, String mSendMoneyAmount, String mComment, boolean z11, String mMode, PBCommonNetworkCall.VerticalId verticalId) {
        Intrinsics.checkNotNullParameter(walletSsoToken, "walletSsoToken");
        Intrinsics.checkNotNullParameter(mIsToVerify, "mIsToVerify");
        Intrinsics.checkNotNullParameter(mIsLimitApplicable, "mIsLimitApplicable");
        Intrinsics.checkNotNullParameter(mEmail, "mEmail");
        Intrinsics.checkNotNullParameter(mThemeId, "mThemeId");
        Intrinsics.checkNotNullParameter(mSendMoneyAmount, "mSendMoneyAmount");
        Intrinsics.checkNotNullParameter(mComment, "mComment");
        Intrinsics.checkNotNullParameter(mMode, "mMode");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        this.walletSsoToken = walletSsoToken;
        this.twoFaRequired = z10;
        this.passCodeToken = str;
        this.addMoneyTxnId = str2;
        this.mIsToVerify = mIsToVerify;
        this.mIsLimitApplicable = mIsLimitApplicable;
        this.mPayeeSSOID = str3;
        this.mPhoneNumber = str4;
        this.mEmail = mEmail;
        this.mThemeId = mThemeId;
        this.mSendMoneyAmount = mSendMoneyAmount;
        this.mComment = mComment;
        this.isPcFailed = z11;
        this.mMode = mMode;
        this.verticalId = verticalId;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getWalletSsoToken() {
        return this.walletSsoToken;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getMThemeId() {
        return this.mThemeId;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getMSendMoneyAmount() {
        return this.mSendMoneyAmount;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getMComment() {
        return this.mComment;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getIsPcFailed() {
        return this.isPcFailed;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getMMode() {
        return this.mMode;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final PBCommonNetworkCall.VerticalId getVerticalId() {
        return this.verticalId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getTwoFaRequired() {
        return this.twoFaRequired;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPassCodeToken() {
        return this.passCodeToken;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAddMoneyTxnId() {
        return this.addMoneyTxnId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMIsToVerify() {
        return this.mIsToVerify;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMIsLimitApplicable() {
        return this.mIsLimitApplicable;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getMPayeeSSOID() {
        return this.mPayeeSSOID;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getMPhoneNumber() {
        return this.mPhoneNumber;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getMEmail() {
        return this.mEmail;
    }

    public final SendMoneyRequestModel copy(String walletSsoToken, boolean twoFaRequired, String passCodeToken, String addMoneyTxnId, String mIsToVerify, String mIsLimitApplicable, String mPayeeSSOID, String mPhoneNumber, String mEmail, String mThemeId, String mSendMoneyAmount, String mComment, boolean isPcFailed, String mMode, PBCommonNetworkCall.VerticalId verticalId) {
        Intrinsics.checkNotNullParameter(walletSsoToken, "walletSsoToken");
        Intrinsics.checkNotNullParameter(mIsToVerify, "mIsToVerify");
        Intrinsics.checkNotNullParameter(mIsLimitApplicable, "mIsLimitApplicable");
        Intrinsics.checkNotNullParameter(mEmail, "mEmail");
        Intrinsics.checkNotNullParameter(mThemeId, "mThemeId");
        Intrinsics.checkNotNullParameter(mSendMoneyAmount, "mSendMoneyAmount");
        Intrinsics.checkNotNullParameter(mComment, "mComment");
        Intrinsics.checkNotNullParameter(mMode, "mMode");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        return new SendMoneyRequestModel(walletSsoToken, twoFaRequired, passCodeToken, addMoneyTxnId, mIsToVerify, mIsLimitApplicable, mPayeeSSOID, mPhoneNumber, mEmail, mThemeId, mSendMoneyAmount, mComment, isPcFailed, mMode, verticalId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SendMoneyRequestModel)) {
            return false;
        }
        SendMoneyRequestModel sendMoneyRequestModel = (SendMoneyRequestModel) other;
        return Intrinsics.areEqual(this.walletSsoToken, sendMoneyRequestModel.walletSsoToken) && this.twoFaRequired == sendMoneyRequestModel.twoFaRequired && Intrinsics.areEqual(this.passCodeToken, sendMoneyRequestModel.passCodeToken) && Intrinsics.areEqual(this.addMoneyTxnId, sendMoneyRequestModel.addMoneyTxnId) && Intrinsics.areEqual(this.mIsToVerify, sendMoneyRequestModel.mIsToVerify) && Intrinsics.areEqual(this.mIsLimitApplicable, sendMoneyRequestModel.mIsLimitApplicable) && Intrinsics.areEqual(this.mPayeeSSOID, sendMoneyRequestModel.mPayeeSSOID) && Intrinsics.areEqual(this.mPhoneNumber, sendMoneyRequestModel.mPhoneNumber) && Intrinsics.areEqual(this.mEmail, sendMoneyRequestModel.mEmail) && Intrinsics.areEqual(this.mThemeId, sendMoneyRequestModel.mThemeId) && Intrinsics.areEqual(this.mSendMoneyAmount, sendMoneyRequestModel.mSendMoneyAmount) && Intrinsics.areEqual(this.mComment, sendMoneyRequestModel.mComment) && this.isPcFailed == sendMoneyRequestModel.isPcFailed && Intrinsics.areEqual(this.mMode, sendMoneyRequestModel.mMode) && this.verticalId == sendMoneyRequestModel.verticalId;
    }

    public final String getAddMoneyTxnId() {
        return this.addMoneyTxnId;
    }

    public final String getMComment() {
        return this.mComment;
    }

    public final String getMEmail() {
        return this.mEmail;
    }

    public final String getMIsLimitApplicable() {
        return this.mIsLimitApplicable;
    }

    public final String getMIsToVerify() {
        return this.mIsToVerify;
    }

    public final String getMMode() {
        return this.mMode;
    }

    public final String getMPayeeSSOID() {
        return this.mPayeeSSOID;
    }

    public final String getMPhoneNumber() {
        return this.mPhoneNumber;
    }

    public final String getMSendMoneyAmount() {
        return this.mSendMoneyAmount;
    }

    public final String getMThemeId() {
        return this.mThemeId;
    }

    public final String getPassCodeToken() {
        return this.passCodeToken;
    }

    public final boolean getTwoFaRequired() {
        return this.twoFaRequired;
    }

    public final PBCommonNetworkCall.VerticalId getVerticalId() {
        return this.verticalId;
    }

    public final String getWalletSsoToken() {
        return this.walletSsoToken;
    }

    public int hashCode() {
        int iHashCode = ((this.walletSsoToken.hashCode() * 31) + Boolean.hashCode(this.twoFaRequired)) * 31;
        String str = this.passCodeToken;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.addMoneyTxnId;
        int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.mIsToVerify.hashCode()) * 31) + this.mIsLimitApplicable.hashCode()) * 31;
        String str3 = this.mPayeeSSOID;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.mPhoneNumber;
        return ((((((((((((((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.mEmail.hashCode()) * 31) + this.mThemeId.hashCode()) * 31) + this.mSendMoneyAmount.hashCode()) * 31) + this.mComment.hashCode()) * 31) + Boolean.hashCode(this.isPcFailed)) * 31) + this.mMode.hashCode()) * 31) + this.verticalId.hashCode();
    }

    public final boolean isPcFailed() {
        return this.isPcFailed;
    }

    public final void setAddMoneyTxnId(String str) {
        this.addMoneyTxnId = str;
    }

    public final void setMComment(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mComment = str;
    }

    public final void setMEmail(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mEmail = str;
    }

    public final void setMIsLimitApplicable(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mIsLimitApplicable = str;
    }

    public final void setMIsToVerify(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mIsToVerify = str;
    }

    public final void setMMode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mMode = str;
    }

    public final void setMPayeeSSOID(String str) {
        this.mPayeeSSOID = str;
    }

    public final void setMPhoneNumber(String str) {
        this.mPhoneNumber = str;
    }

    public final void setMSendMoneyAmount(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mSendMoneyAmount = str;
    }

    public final void setMThemeId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mThemeId = str;
    }

    public final void setPassCodeToken(String str) {
        this.passCodeToken = str;
    }

    public final void setPcFailed(boolean z10) {
        this.isPcFailed = z10;
    }

    public final void setTwoFaRequired(boolean z10) {
        this.twoFaRequired = z10;
    }

    public final void setVerticalId(PBCommonNetworkCall.VerticalId verticalId) {
        Intrinsics.checkNotNullParameter(verticalId, "<set-?>");
        this.verticalId = verticalId;
    }

    public final void setWalletSsoToken(String str) {
        Intrinsics.checkNotNullParameter(str, tqdchUKWAvwgVj.iBidYnkUdNJgKb);
        this.walletSsoToken = str;
    }

    public String toString() {
        return "SendMoneyRequestModel(walletSsoToken=" + this.walletSsoToken + ", twoFaRequired=" + this.twoFaRequired + ", passCodeToken=" + this.passCodeToken + cGjUweLtXwkulA.LRqpWDh + this.addMoneyTxnId + ", mIsToVerify=" + this.mIsToVerify + ", mIsLimitApplicable=" + this.mIsLimitApplicable + ", mPayeeSSOID=" + this.mPayeeSSOID + ", mPhoneNumber=" + this.mPhoneNumber + ", mEmail=" + this.mEmail + ", mThemeId=" + this.mThemeId + ", mSendMoneyAmount=" + this.mSendMoneyAmount + ", mComment=" + this.mComment + ", isPcFailed=" + this.isPcFailed + ", mMode=" + this.mMode + ", verticalId=" + this.verticalId + ")";
    }

    public /* synthetic */ SendMoneyRequestModel(String str, boolean z10, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, boolean z11, String str12, PBCommonNetworkCall.VerticalId verticalId, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z10, str2, str3, str4, str5, (i10 & 64) != 0 ? null : str6, (i10 & 128) != 0 ? null : str7, str8, str9, str10, str11, z11, str12, verticalId);
    }
}
