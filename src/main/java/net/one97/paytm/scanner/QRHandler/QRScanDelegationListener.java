package net.one97.paytm.scanner.QRHandler;

import net.one97.paytm.scanner.models.networkmodels.CJRExtendedInfoData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public interface QRScanDelegationListener {
    void callLoginActivity(String str);

    void enableResultHandling();

    void hideProgressDialogInFragment();

    void invokePaymentFlow(String str, boolean z10, boolean z11);

    void onDeepLinkServiceReceived(CJRExtendedInfoData cJRExtendedInfoData);

    void onNetworkSpeedDetected(boolean z10);

    void onTimeOut();

    void restartCamera();

    void showErrorDialogInFragment(String str);

    void showProgressDialogInFragment();
}
