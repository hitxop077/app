package com.paytmbank.walletnew.walletlanding.model;

import com.google.gson.annotations.SerializedName;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.walletwrapper.WalletIJRDataModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.wallet.TwoFADetails;
import net.one97.paytm.common.entity.wallet.UserWalletFreezeDetails;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u001c\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u001c\u001a\n\u0018\u00010\u0017j\u0004\u0018\u0001`\u0018J\u0016\u0010\u001d\u001a\u00020\u001e2\u000e\u0010\u0016\u001a\n\u0018\u00010\u0017j\u0004\u0018\u0001`\u0018J\u000e\u0010\u001f\u001a\n\u0018\u00010\u0014j\u0004\u0018\u0001`\u0015J\u0016\u0010 \u001a\u00020\u001e2\u000e\u0010\u0013\u001a\n\u0018\u00010\u0014j\u0004\u0018\u0001`\u0015J\b\u0010!\u001a\u0004\u0018\u00010\fJ\u0010\u0010\"\u001a\u00020\u001e2\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ\u0006\u0010#\u001a\u00020\tJ\u000e\u0010$\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020\tJ\u0006\u0010&\u001a\u00020\tJ\u000e\u0010'\u001a\u00020\u001e2\u0006\u0010(\u001a\u00020\tJ\u0006\u0010)\u001a\u00020\tJ\u000e\u0010*\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020\tJ\u0006\u0010,\u001a\u00020\tJ\u000e\u0010-\u001a\u00020\u001e2\u0006\u0010.\u001a\u00020\tJ\u000e\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011J\u0014\u00100\u001a\u00020\u001e2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011J\u0006\u00102\u001a\u00020\tJ\u000e\u00103\u001a\u00020\u001e2\u0006\u0010\n\u001a\u00020\tJ\u0006\u00104\u001a\u00020\u0007J\u000e\u00105\u001a\u00020\u001e2\u0006\u00106\u001a\u00020\u0007J\u0006\u00107\u001a\u00020\u001bJ\u000e\u00108\u001a\u00020\u001e2\u0006\u00109\u001a\u00020\u001bR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u00020\t8\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u00020\t8\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000e\u001a\u00020\t8\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u00020\t8\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\n\u0018\u00010\u0014j\u0004\u0018\u0001`\u00158\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\n\u0018\u00010\u0017j\u0004\u0018\u0001`\u00188\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0019\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001a\u001a\u00020\u001b8\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/paytmbank/walletnew/walletlanding/model/AMCashWalletResponse;", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/walletnew/walletlibalias/WalletIJRPaytmBankDataModel;", "Lcom/paytmbank/walletnew/walletwrapper/WalletIJRDataModel;", "<init>", "()V", "serialVersionUID", "", "mAmount", "", "mAddableAmount", "mWalletGrade", "", "mTotalBalance", "mPaytmBankWalletBalance", "mOtherSubWalletBalance", "mSubWalletDetailList", "", "Lcom/paytmbank/walletnew/walletlanding/model/AMSubWallet;", "userWalletFreezeDetails", "Lnet/one97/paytm/common/entity/wallet/UserWalletFreezeDetails;", "Lcom/paytmbank/walletnew/walletlibalias/BaseUserWalletFreezeDetails;", "twoFaDetails", "Lnet/one97/paytm/common/entity/wallet/TwoFADetails;", "Lcom/paytmbank/walletnew/walletlibalias/WalletTwoFADetails;", "minKycCashLoadingExpiryDate", "minKycCashLoadingExpired", "", "getTwoFaDetails", "setTwoFaDetails", "", "getUserWalletFreezeDetails", "setUserWalletFreezeDetails", "getWalletGrade", "setWalletGrade", "getAmount", "setAmount", "amount", "getTotalBalance", "setTotalBalance", "totalBalance", "getPaytmBankWalletBalance", "setPaytmBankWalletBalance", "paytmWalletBalance", "getOtherSubWalletBalance", "setOtherSubWalletBalance", "otherSubWalletBalance", "getSubWalletDetailList", "setSubWalletDetailList", "subWalletDetailList", "getAddableAmount", "setAddableAmount", "getMinKycCashLoadingExpiryDate", "setMinKycCashLoadingExpiryDate", SFMiYa.AUTOMATIC_EXPIRY_DATE, "isMinKycCashLoadingExpired", "setMinKycCashLoadingExpired", "expired", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AMCashWalletResponse extends PBNetworkDataModel implements WalletIJRDataModel {

    @SerializedName("addableAmount")
    private double mAddableAmount;

    @SerializedName("amount")
    private double mAmount;

    @SerializedName("otherSubWalletBalance")
    private double mOtherSubWalletBalance;

    @SerializedName("paytmWalletBalance")
    private double mPaytmBankWalletBalance;

    @SerializedName("totalBalance")
    private double mTotalBalance;

    @SerializedName("walletGrade")
    private String mWalletGrade;

    @SerializedName("minKycCashLoadingExpired")
    private boolean minKycCashLoadingExpired;

    @SerializedName("minKycCashLoadingExpiryDate")
    private long minKycCashLoadingExpiryDate;

    @SerializedName("twoFaDetails")
    private TwoFADetails twoFaDetails;

    @SerializedName("userWalletFreezeDetails")
    private UserWalletFreezeDetails userWalletFreezeDetails;
    private final long serialVersionUID = 1;

    @SerializedName("subWalletDetailsList")
    private List<AMSubWallet> mSubWalletDetailList = new ArrayList();

    /* JADX INFO: renamed from: getAddableAmount, reason: from getter */
    public final double getMAddableAmount() {
        return this.mAddableAmount;
    }

    /* JADX INFO: renamed from: getAmount, reason: from getter */
    public final double getMAmount() {
        return this.mAmount;
    }

    public final long getMinKycCashLoadingExpiryDate() {
        return this.minKycCashLoadingExpiryDate;
    }

    /* JADX INFO: renamed from: getOtherSubWalletBalance, reason: from getter */
    public final double getMOtherSubWalletBalance() {
        return this.mOtherSubWalletBalance;
    }

    /* JADX INFO: renamed from: getPaytmBankWalletBalance, reason: from getter */
    public final double getMPaytmBankWalletBalance() {
        return this.mPaytmBankWalletBalance;
    }

    public final List<AMSubWallet> getSubWalletDetailList() {
        return this.mSubWalletDetailList;
    }

    /* JADX INFO: renamed from: getTotalBalance, reason: from getter */
    public final double getMTotalBalance() {
        return this.mTotalBalance;
    }

    public final TwoFADetails getTwoFaDetails() {
        return this.twoFaDetails;
    }

    public final UserWalletFreezeDetails getUserWalletFreezeDetails() {
        return this.userWalletFreezeDetails;
    }

    /* JADX INFO: renamed from: getWalletGrade, reason: from getter */
    public final String getMWalletGrade() {
        return this.mWalletGrade;
    }

    /* JADX INFO: renamed from: isMinKycCashLoadingExpired, reason: from getter */
    public final boolean getMinKycCashLoadingExpired() {
        return this.minKycCashLoadingExpired;
    }

    public final void setAddableAmount(double mAddableAmount) {
        this.mAddableAmount = mAddableAmount;
    }

    public final void setAmount(double amount) {
        this.mAmount = amount;
    }

    public final void setMinKycCashLoadingExpired(boolean expired) {
        this.minKycCashLoadingExpired = expired;
    }

    public final void setMinKycCashLoadingExpiryDate(long expiryDate) {
        this.minKycCashLoadingExpiryDate = expiryDate;
    }

    public final void setOtherSubWalletBalance(double otherSubWalletBalance) {
        this.mOtherSubWalletBalance = otherSubWalletBalance;
    }

    public final void setPaytmBankWalletBalance(double paytmWalletBalance) {
        this.mPaytmBankWalletBalance = paytmWalletBalance;
    }

    public final void setSubWalletDetailList(List<AMSubWallet> subWalletDetailList) {
        Intrinsics.checkNotNullParameter(subWalletDetailList, "subWalletDetailList");
        this.mSubWalletDetailList = subWalletDetailList;
    }

    public final void setTotalBalance(double totalBalance) {
        this.mTotalBalance = totalBalance;
    }

    public final void setTwoFaDetails(TwoFADetails twoFaDetails) {
        this.twoFaDetails = twoFaDetails;
    }

    public final void setUserWalletFreezeDetails(UserWalletFreezeDetails userWalletFreezeDetails) {
        this.userWalletFreezeDetails = userWalletFreezeDetails;
    }

    public final void setWalletGrade(String mWalletGrade) {
        this.mWalletGrade = mWalletGrade;
    }
}
