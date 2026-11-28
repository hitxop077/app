package net.one97.paytm.common.entity.wallet;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.CJRDataModelItem;
import net.one97.storefront.utils.ViewHolderFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRSendMoneyToMerchantResponse extends CJRDataModelItem {
    private static final long serialVersionUID = 1;

    @SerializedName("cashBackMessage")
    private String mCashBackMessage;

    @SerializedName("cashBackStatus")
    private String mCashBackStatus;

    @SerializedName("comment")
    private String mComment;

    @SerializedName(ViewHolderFactory.TYPE_TEXT_HEADER)
    private String mHeading;

    @SerializedName("state")
    private String mState;

    @SerializedName("timestamp")
    private String mTimestamp;

    @SerializedName("txnAmount")
    private String mTxnAmount;

    @SerializedName("userGuid")
    private String mUserGuid;

    @SerializedName("walletSystemTxnId")
    private String mWalletSystemTxnId;

    @SerializedName("pccCode")
    private String pccCode;

    public String getCashBackMessage() {
        return this.mCashBackMessage;
    }

    public String getCashBackStatus() {
        return this.mCashBackStatus;
    }

    public String getHeading() {
        return this.mHeading;
    }

    @Override // net.one97.paytm.common.entity.CJRDataModelItem
    public String getName() {
        return null;
    }

    public String getPccCode() {
        return this.pccCode;
    }

    public String getState() {
        return this.mState;
    }

    public String getTimestamp() {
        return this.mTimestamp;
    }

    public String getTxnAmount() {
        return this.mTxnAmount;
    }

    public String getUserGuid() {
        return this.mUserGuid;
    }

    public String getWalletSystemTxnId() {
        return this.mWalletSystemTxnId;
    }

    public String getmComment() {
        return this.mComment;
    }

    public void setmComment(String str) {
        this.mComment = str;
    }

    public String toString() {
        return "CJRSendMoneyToMerchantResponse{mUserGuid='" + this.mUserGuid + "', mWalletSystemTxnId='" + this.mWalletSystemTxnId + "', mTimestamp='" + this.mTimestamp + "', mCashBackStatus='" + this.mCashBackStatus + "', mCashBackMessage='" + this.mCashBackMessage + "', mState='" + this.mState + "', pccCode='" + this.pccCode + "', mHeading='" + this.mHeading + "'}";
    }
}
