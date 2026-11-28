package net.one97.paytm.common.entity.wallet;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRP2BStatusResponse extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("displayMsg")
    private String displayMessage;

    @SerializedName("feeDescriptionText")
    private String feeDescriptionText;

    @SerializedName("validForTxn")
    private boolean isValidForTxn;

    @SerializedName("txnWiseResponse")
    private CJRP2BStatusTxnWiseResponse mStatusTxnWiseResponse;

    @SerializedName("txnWiseMessages")
    private ArrayList<String> mTxnWiseMessages;

    @SerializedName("commissionMetaObject")
    private P2BCommissionMetaObject p2BCommissionMetaObject;

    public String getDisplayMessage() {
        return this.displayMessage;
    }

    public String getFeeDescriptionText() {
        return this.feeDescriptionText;
    }

    public P2BCommissionMetaObject getP2BCommissionMetaObject() {
        return this.p2BCommissionMetaObject;
    }

    public CJRP2BStatusTxnWiseResponse getStatusTxnWiseResponse() {
        return this.mStatusTxnWiseResponse;
    }

    public ArrayList<String> getTxnWiseMessages() {
        return this.mTxnWiseMessages;
    }

    public boolean isValidForTxn() {
        return this.isValidForTxn;
    }

    public void setDisplayMessage(String str) {
        this.displayMessage = str;
    }

    public void setFeeDescriptionText(String str) {
        this.feeDescriptionText = str;
    }

    public void setP2BCommissionMetaObject(P2BCommissionMetaObject p2BCommissionMetaObject) {
        this.p2BCommissionMetaObject = p2BCommissionMetaObject;
    }
}
