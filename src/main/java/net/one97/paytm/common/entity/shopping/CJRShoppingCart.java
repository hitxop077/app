package net.one97.paytm.common.entity.shopping;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRShoppingCart extends IJRPaytmDataModel implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("errorCode")
    private String errorCode;

    @SerializedName("address")
    private CJRAddressList mAddress;

    @SerializedName("cart")
    private CJRCart mCart;

    @SerializedName(AddMoneyConstants.THIRD_PARTY_ERROR)
    private String mError;

    @SerializedName("status")
    private CJRCartStatus mStatus;

    @SerializedName("code")
    private int mStatusCode;

    public CJRAddressList getAddress() {
        return this.mAddress;
    }

    public CJRCart getCart() {
        return this.mCart;
    }

    public String getErrorCode() {
        return this.errorCode;
    }

    public CJRCartStatus getStatus() {
        return this.mStatus;
    }

    public int getStatusCode() {
        return this.mStatusCode;
    }

    public String getmError() {
        return this.mError;
    }
}
