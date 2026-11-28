package net.one97.paytm.common.entity.wallet;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.CJRDataModelItem;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRLedgerResponse extends CJRDataModelItem {
    private static final long serialVersionUID = 1;

    @SerializedName("displayMessage")
    private String mDisplayMessage;

    @SerializedName("txnGuid")
    private String mStatusCode;

    @SerializedName("statusMessage")
    private String mStatusMessage;

    @SerializedName("txnMessage")
    private String mTxnMessage;

    @SerializedName("txnStatus")
    private String mTxnStatus;

    public String getDisplayMessage() {
        return this.mDisplayMessage;
    }

    @Override // net.one97.paytm.common.entity.CJRDataModelItem
    public String getName() {
        return null;
    }

    public String getStatusCode() {
        return this.mStatusCode;
    }

    public String getStatusMessage() {
        return this.mStatusMessage;
    }

    public String getTxnMessage() {
        return this.mTxnMessage;
    }

    public String getTxnStatus() {
        return this.mTxnStatus;
    }
}
