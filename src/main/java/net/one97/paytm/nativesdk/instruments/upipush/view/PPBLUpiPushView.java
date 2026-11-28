package net.one97.paytm.nativesdk.instruments.upipush.view;

import android.app.Activity;
import android.content.Context;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.Utils.ViewKeyboardUtils;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.instruments.Instruments;
import net.one97.paytm.nativesdk.instruments.PaytmBaseView;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;
import net.one97.paytm.nativesdk.instruments.upipush.viewmodel.UpiPushViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class PPBLUpiPushView extends UpiPushView {
    private VpaBankAccountDetail vpaBankAccountDetail;

    public PPBLUpiPushView(Context context, VpaBankAccountDetail vpaBankAccountDetail, PaymentModes paymentModes, Instruments instruments) {
        super(context, vpaBankAccountDetail, paymentModes, instruments, null);
        this.vpaBankAccountDetail = vpaBankAccountDetail;
        this.context = context;
    }

    private void hideCheckBalanceLoader() {
        ViewKeyboardUtils.stopAnimation(this.singleVpaLayoutBinding.ltvLoadingCheckbalance);
        this.singleVpaLayoutBinding.ltvLoadingCheckbalance.setVisibility(8);
        this.singleVpaLayoutBinding.tvCheckBalance.setVisibility(0);
    }

    private void showCheckBalanceLoader() {
        ViewKeyboardUtils.startAnimation(this.singleVpaLayoutBinding.ltvLoadingCheckbalance);
        this.singleVpaLayoutBinding.ltvLoadingCheckbalance.setVisibility(0);
        this.singleVpaLayoutBinding.tvCheckBalance.setVisibility(8);
    }

    @Override // net.one97.paytm.nativesdk.instruments.upipush.view.UpiPushView
    public void getBalance() {
        if (this.singleVpaLayoutBinding.tvFetchingBalance.getVisibility() == 0 || PaytmSDK.getUpiCallBackListener() == null) {
            return;
        }
        PaytmSDK.getUpiCallBackListener().checkBalance((Activity) this.context, this.vpaBankAccountDetail.getAccRefId(), 233, this, "PG", !this.model.isBioAuthApplicable);
    }

    @Override // net.one97.paytm.nativesdk.instruments.upipush.view.UpiPushView
    public PaytmBaseView getUpiPushView() {
        return super.getUpiPushView();
    }

    @Override // net.one97.paytm.nativesdk.instruments.upipush.view.UpiPushView, net.one97.paytm.nativesdk.app.UpiPushCallbackListener.CheckBalanceListener
    public void onFetchBalanceSuccess(String str) {
        if (this.context == null) {
            return;
        }
        hideCheckBalanceLoader();
        try {
            UpiPushViewModel upiPushViewModel = this.model;
            upiPushViewModel.isBalanceFetchHit = true;
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.GA_CHECK_BALANCE_ACTION, this.vpaBankAccountDetail.getBank(), "UPI", "success", upiPushViewModel.checkIfAmountSufficient(str) ? this.context.getString(R.string.pg_native_sufficent_balance) : this.context.getString(R.string.pg_native_insufficent_balance), "", ""));
            this.availableBalance = Double.parseDouble(str);
            updateCheckBalanceLayout();
        } catch (Exception e10) {
            LogUtility.e(PPBLUpiPushView.class.getSimpleName(), e10.getLocalizedMessage());
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.upipush.view.UpiPushView, net.one97.paytm.nativesdk.app.UpiPushCallbackListener.CheckBalanceListener
    public void onRequestEnd() {
        hideCheckBalanceLoader();
    }

    @Override // net.one97.paytm.nativesdk.instruments.upipush.view.UpiPushView, net.one97.paytm.nativesdk.app.UpiPushCallbackListener.CheckBalanceListener
    public void onRequestStart() {
        showCheckBalanceLoader();
    }

    @Override // net.one97.paytm.nativesdk.instruments.upipush.view.UpiPushView, net.one97.paytm.nativesdk.instruments.PGBaseView, net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void refreshLayout() {
        super.refreshLayout();
        this.model.setPaySecurelyText();
        updateCheckBalanceLayout();
    }

    @Override // net.one97.paytm.nativesdk.instruments.upipush.view.UpiPushView, net.one97.paytm.nativesdk.instruments.upipush.callbacks.SetOnUpiPushListener
    public void selectedView() {
        super.selectedView();
    }
}
