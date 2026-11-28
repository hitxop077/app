package net.one97.paytm.common.entity.wallet;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import net.one97.paytm.common.entity.CJRDataModelItem;
import net.one97.paytm.common.entity.CJRTransaction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRLedger extends CJRDataModelItem {
    private static final long serialVersionUID = 1;

    @SerializedName("ledgerTag")
    private String ledgerTag = "";

    @SerializedName("mLastUpdateTime")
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

    @Override // net.one97.paytm.common.entity.CJRDataModelItem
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

    @Override // com.paytm.network.model.IJRPaytmDataModel
    public IJRPaytmDataModel parseResponse(String str, Gson gson) throws Exception {
        IJRPaytmDataModel iJRPaytmDataModel = (IJRPaytmDataModel) gson.fromJson(str, (Class) getClass());
        if (!TextUtils.isEmpty(getLedgerTag())) {
            ((CJRLedger) iJRPaytmDataModel).setLedgerTag(getLedgerTag());
        }
        return iJRPaytmDataModel;
    }

    public void setLastUpdateTime(long j10) {
        this.mLastUpdateTime = j10;
    }

    public void setLedgerTag(String str) {
        this.ledgerTag = str;
    }
}
