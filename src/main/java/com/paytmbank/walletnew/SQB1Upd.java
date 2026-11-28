package com.paytmbank.walletnew;

import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.walletnew.coreModel.PBRechargeCart;
import com.paytmbank.walletnew.utilitycommon.common.paymethodresponse.CJPayMethodResponse;
import net.one97.paytm.common.entity.shopping.CJRCart;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public interface SQB1Upd extends J9DzB {
    void checkPromoStatus(CJRCart cJRCart);

    boolean containsError(PBRechargeCart pBRechargeCart);

    double getAmountInDouble();

    double getBhimMaxAmount();

    double getBhimMinAmount();

    double getDebitCardLimit();

    String getMerchantId();

    String getPaymentMethodOrderForPpb();

    String getPaymentMethodOrderForWallet();

    String getPromoFromEdittext();

    String getSSOToken();

    String getUserAmount();

    void handleFDClickedDeeplink(String str);

    void handleLimitError(String str, String str2);

    boolean isNetworkAvailable();

    void notifyAdapter();

    void notifyItemChanged(int i10);

    void openBhimUpiFragment(String str, String str2, String str3);

    void openWalletFragment(String str, String str2, String str3);

    void resetAndFinishPromoDialog();

    void scrollToItem(int i10);

    void sendValidationBroadcast(boolean z10, int i10);

    void setAvailableBalanceOnHeader(String str);

    void setPayOptions(CJPayMethodResponse cJPayMethodResponse);

    void showCustomErrorDialog(String str, String str2, String str3);

    void showEditTextError(YjkkZ6uJ yjkkZ6uJ);

    void showEditTextError(String str, String str2, JL24N4 jl24n4);

    void showError(PBNetworkCustomError pBNetworkCustomError);

    void showErrorDialog(String str);

    void showFetchingInstrumentLoader();

    void showNoNetworkError();

    void showProgressLoading(boolean z10);

    void showSessionTimeoutAlert();

    void showToast(YjkkZ6uJ yjkkZ6uJ);
}
