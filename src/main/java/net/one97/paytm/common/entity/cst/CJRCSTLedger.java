package net.one97.paytm.common.entity.cst;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import net.one97.paytm.common.entity.CJRTransaction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRCSTLedger extends CJRCSTDataModelItem {
    private static final long serialVersionUID = 1;
    private String ledgerTag = "";
    private long mLastUpdateTime;

    @SerializedName("mMetadata")
    private String mMetadata;

    @SerializedName("orderId")
    private String mOrderId;

    @SerializedName("requestGuid")
    private String mRequestFGuid;

    @SerializedName("statusCode")
    private String mStatusCode;

    @SerializedName("statusMessage")
    private String mStatusMessage;

    @SerializedName("response")
    public ArrayList<CJRTransaction> mTransactionList;

    public long getLastUpdateTime() {
        return this.mLastUpdateTime;
    }

    public String getLedgerTag() {
        return this.ledgerTag;
    }

    public String getMetadata() {
        return this.mMetadata;
    }

    @Override // net.one97.paytm.common.entity.cst.CJRCSTDataModelItem
    public String getName() {
        return null;
    }

    public String getOrderId() {
        return this.mOrderId;
    }

    public String getRequestFGuid() {
        return this.mRequestFGuid;
    }

    public String getStatusCode() {
        return this.mStatusCode;
    }

    public String getStatusMessage() {
        return this.mStatusMessage;
    }

    public ArrayList<CJRTransaction> getTransactionList() {
        return this.mTransactionList;
    }

    public void setLastUpdateTime(long j10) {
        this.mLastUpdateTime = j10;
    }

    public void setLedgerTag(String str) {
        this.ledgerTag = str;
    }
}
