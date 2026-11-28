package net.one97.paytm.common.entity.wallet;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import java.util.List;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRCashWalletResponse extends IJRPaytmDataModel implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("addableAmount")
    private double mAddableAmount;

    @SerializedName("amount")
    private double mAmount;

    @SerializedName("otherSubWalletBalance")
    private double mOtherSubWalletBalance;

    @SerializedName("paytmWalletBalance")
    private double mPaytmWalletBalance;

    @SerializedName("subWalletDetailsList")
    private List<CJRSubWallet> mSubWalletDetailList = new ArrayList();

    @SerializedName("totalBalance")
    private double mTotalBalance;

    @SerializedName("walletGrade")
    private String mWalletGrade;

    @SerializedName("twoFaDetails")
    private TwoFADetails twoFaDetails;

    @SerializedName("userWalletFreezeDetails")
    private UserWalletFreezeDetails userWalletFreezeDetails;

    public double getAddableAmount() {
        return this.mAddableAmount;
    }

    public double getAmount() {
        return this.mAmount;
    }

    public double getOtherSubWalletBalance() {
        return this.mOtherSubWalletBalance;
    }

    public double getPaytmWalletBalance() {
        return this.mPaytmWalletBalance;
    }

    public List<CJRSubWallet> getSubWalletDetailList() {
        return this.mSubWalletDetailList;
    }

    public double getTotalBalance() {
        return this.mTotalBalance;
    }

    public TwoFADetails getTwoFaDetails() {
        return this.twoFaDetails;
    }

    public UserWalletFreezeDetails getUserWalletFreezeDetails() {
        return this.userWalletFreezeDetails;
    }

    public String getWalletGrade() {
        return this.mWalletGrade;
    }

    public void setAddableAmount(double d10) {
        this.mAddableAmount = d10;
    }

    public void setAmount(double d10) {
        this.mAmount = d10;
    }

    public void setOtherSubWalletBalance(double d10) {
        this.mOtherSubWalletBalance = d10;
    }

    public void setPaytmWalletBalance(double d10) {
        this.mPaytmWalletBalance = d10;
    }

    public void setSubWalletDetailList(List<CJRSubWallet> list) {
        this.mSubWalletDetailList = list;
    }

    public void setTotalBalance(double d10) {
        this.mTotalBalance = d10;
    }

    public void setTwoFaDetails(TwoFADetails twoFADetails) {
        this.twoFaDetails = twoFADetails;
    }

    public void setUserWalletFreezeDetails(UserWalletFreezeDetails userWalletFreezeDetails) {
        this.userWalletFreezeDetails = userWalletFreezeDetails;
    }

    public void setWalletGrade(String str) {
        this.mWalletGrade = str;
    }
}
