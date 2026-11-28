package net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.listeners;

import android.view.View;
import net.one97.paytm.nativesdk.common.listeners.BaseViewActions;
import net.one97.paytm.nativesdk.paymethods.model.fetchBalance.CJRFetchBalanceResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public interface PaytmPaymentsBankListener extends BaseViewActions {
    void addOnBoardingData(CJRFetchBalanceResponse cJRFetchBalanceResponse);

    void closeCachierSheet();

    void deselectView();

    void disablePostPaid();

    void disableView(boolean z10);

    Boolean getIsLayoutClickedManually();

    PostpaidLocationListner getPostpaidLocationListner();

    void hidePaymentProgressbar(View view);

    void markViewSelected();

    void onFetchBalance(Boolean bool);

    void setIsLayoutClickedManually(boolean z10);

    void setTSecondaryTextColor();

    void setViewDeselected();

    void setViewSelected();

    void showAnimation();

    void showPaymentProgressbar(View view);

    void showPostpaidPaymentTextOnPayButton(String str);

    void toggleProceed(boolean z10);
}
