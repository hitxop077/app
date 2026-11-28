package net.one97.paytm.common.entity.recharge;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.CJRError;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRRechargeConfigurationV2 implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName(AddMoneyConstants.THIRD_PARTY_ERROR)
    private CJRError mError;

    @SerializedName("status")
    private String mStatus;

    public CJRError getError() {
        return this.mError;
    }

    public String getStatus() {
        return this.mStatus;
    }
}
