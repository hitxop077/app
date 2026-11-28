package com.paytmbank.walletnew.utilitycommon.common.model;

import com.google.gson.annotations.SerializedName;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import net.one97.storefront.utils.ViewHolderFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class CJRSendMoneyResponseV2 extends PBNetworkDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("coolingOffTime")
    private Object coolingOffTime;

    @SerializedName("isBeneficiaryAdded")
    private boolean isBeneficiaryAdded;

    @SerializedName("bankTransactionId")
    private String mBankTransactionId;

    @SerializedName(ViewHolderFactory.TYPE_TEXT_HEADER)
    private String mHeading;

    @SerializedName("displayName")
    private String mName;

    @SerializedName("state")
    private String mState;

    @SerializedName("payeeSsoId")
    private String payeeSsoId;

    @SerializedName("timestamp")
    private Long timestamp;

    @SerializedName("walletSysTransactionId")
    private String walletSysTransactionID;

    public String getBankTransactionId() {
        return this.mBankTransactionId;
    }

    public Object getCoolingOffTime() {
        return this.coolingOffTime;
    }

    public String getHeading() {
        return this.mHeading;
    }

    public String getName() {
        return this.mName;
    }

    public String getState() {
        return this.mState;
    }

    public Long getTimestamp() {
        return this.timestamp;
    }

    public String getWalletSysTransactionID() {
        return this.walletSysTransactionID;
    }

    public String getmBankTransactionId() {
        return this.mBankTransactionId;
    }

    public String getpayeeSsoId() {
        return this.payeeSsoId;
    }

    public String getwalletSysTransactionID() {
        return this.walletSysTransactionID;
    }

    public boolean isBeneficiaryAdded() {
        return this.isBeneficiaryAdded;
    }

    public void setBeneficiaryAdded(boolean z10) {
        this.isBeneficiaryAdded = z10;
    }

    public void setTimestamp(Long l10) {
        this.timestamp = l10;
    }

    public void setWalletSysTransactionID(String str) {
        this.walletSysTransactionID = str;
    }

    public void setmBankTransactionId(String str) {
        this.mBankTransactionId = str;
    }
}
