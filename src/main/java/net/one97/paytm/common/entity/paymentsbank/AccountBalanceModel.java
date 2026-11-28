package net.one97.paytm.common.entity.paymentsbank;

import com.google.gson.annotations.SerializedName;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.wallet.CJRSubWallet;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class AccountBalanceModel extends CJRSubWallet implements IJRDataModel {

    @SerializedName("effectiveBalance")
    private double mEffectiveBalance;

    @SerializedName(AddMoneyConstants.EXTRA_SLFD_BALANCE)
    private double mSlfdBalance;

    @SerializedName("status")
    private String status;

    public double getEffectiveBalance() {
        return this.mEffectiveBalance;
    }

    public double getSlfdBalance() {
        return this.mSlfdBalance;
    }

    public String getStatus() {
        return this.status;
    }

    public void setStatus(String str) {
        this.status = str;
    }

    public void setmEffectiveBalance(double d10) {
        this.mEffectiveBalance = d10;
    }

    public void setmSlfdBalance(double d10) {
        this.mSlfdBalance = d10;
    }
}
