package net.one97.paytm.common.entity.wallet;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRIMPSInitiateDataModel extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("amount")
    protected String amount;

    @SerializedName("cst_ifsc")
    protected String cst_ifsc;

    @SerializedName("externalTransactionId")
    protected String externalTransactionId;

    @SerializedName("extra_info")
    private CJRIMPSInitiateExtraInfoDataModel extraInfoDataModel;

    @SerializedName("status")
    protected String mStatus;

    @SerializedName("message")
    protected String message;

    @SerializedName("mw_txn_id")
    protected String mw_txn_id;

    @SerializedName("response_code")
    protected int response_code;

    @SerializedName("resume_id")
    protected int resume_id;

    @SerializedName("rrn")
    protected String rrn;

    @SerializedName("target_account")
    protected String target_account;

    @SerializedName(TxnTagBottomSheetV3.TRANSACTION_DATE)
    protected String transactionDate;

    @SerializedName(SFMiYa.TYPE_DIGITAL_GOLD_KEY_TXN_ID)
    protected String txn_id;

    public String getAmount() {
        return this.amount;
    }

    public String getExternalTransactionId() {
        return this.externalTransactionId;
    }

    public CJRIMPSInitiateExtraInfoDataModel getExtraInfoDataModel() {
        return this.extraInfoDataModel;
    }

    public String getIFSC() {
        return this.cst_ifsc;
    }

    public String getMessage() {
        return this.message;
    }

    public String getMwTxnId() {
        return this.mw_txn_id;
    }

    public int getResponse_code() {
        return this.response_code;
    }

    public int getResume_id() {
        return this.resume_id;
    }

    public String getRrn() {
        return this.rrn;
    }

    public String getTargetAccount() {
        return this.target_account;
    }

    public String getTransactionDate() {
        return this.transactionDate;
    }

    public String getTxn_id() {
        return this.txn_id;
    }

    public String getmStatus() {
        return this.mStatus;
    }

    public void setExternalTransactionId(String str) {
        this.externalTransactionId = str;
    }

    public void setExtraInfoDataModel(CJRIMPSInitiateExtraInfoDataModel cJRIMPSInitiateExtraInfoDataModel) {
        this.extraInfoDataModel = cJRIMPSInitiateExtraInfoDataModel;
    }

    public void setIFSC(String str) {
        this.cst_ifsc = str;
    }
}
