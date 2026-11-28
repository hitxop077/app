package net.one97.paytm.common.entity.p2p;

import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J\b\u0010\u000e\u001a\u00020\u0003H&J\b\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0003H&J\b\u0010\u0011\u001a\u00020\u0003H&¨\u0006\u0012"}, d2 = {"Lnet/one97/paytm/common/entity/p2p/WalletPaymentCallbackListener;", "", "onAddMoneyFailure", "", "title", "", "message", "onAddMoneyStart", "handleAddMoneyUIChanges", "onAddMoneyCancelled", "onPaymentSuccess", "onWalletNotAvailableUseOtherPaymodes", "onBeneficiaryAdditionFailure", "onBeneficiaryAdditionSuccess", "onPaymentFailure", "onNetworkTimeOutForWalletLimitsAPI", "onAddMoneySuccess", "onWalletPaymentDoneForInvokeFlow", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface WalletPaymentCallbackListener {
    void handleAddMoneyUIChanges();

    void onAddMoneyCancelled();

    void onAddMoneyFailure(String title, String message);

    void onAddMoneyStart();

    void onAddMoneySuccess();

    void onBeneficiaryAdditionFailure();

    void onBeneficiaryAdditionSuccess();

    void onNetworkTimeOutForWalletLimitsAPI();

    void onPaymentFailure();

    void onPaymentSuccess();

    void onWalletNotAvailableUseOtherPaymodes(String message);

    void onWalletPaymentDoneForInvokeFlow();
}
