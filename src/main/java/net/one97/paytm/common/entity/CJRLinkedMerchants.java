package net.one97.paytm.common.entity;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRLinkedMerchants extends IJRPaytmDataModel {

    @SerializedName("clients")
    private List<CJRMerchantEntity> mClients;

    @SerializedName(AddMoneyConstants.THIRD_PARTY_ERROR)
    private String mError;

    @SerializedName("error_description")
    private String mErrorDescription;

    public List<CJRMerchantEntity> getClients() {
        return this.mClients;
    }

    public String getError() {
        return this.mError;
    }

    public String getErrorDescription() {
        return this.mErrorDescription;
    }

    @Override // com.paytm.network.model.IJRPaytmDataModel
    public IJRPaytmDataModel parseResponse(String str, Gson gson) throws Exception {
        return TextUtils.isEmpty(str) ? this : super.parseResponse(str, gson);
    }

    public void setClients(List<CJRMerchantEntity> list) {
        this.mClients = list;
    }

    public void setError(String str) {
        this.mError = str;
    }

    public void setErrorDescription(String str) {
        this.mErrorDescription = str;
    }
}
