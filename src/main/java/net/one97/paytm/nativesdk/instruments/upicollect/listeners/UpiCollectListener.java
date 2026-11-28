package net.one97.paytm.nativesdk.instruments.upicollect.listeners;

import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.listeners.BaseViewActions;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public interface UpiCollectListener extends BaseViewActions {
    void changeArrowIcon(boolean z10);

    void changeVpaEditTextUi(boolean z10, String str);

    void clearVpaAddress();

    void closeKeyboard();

    TransactionProcessor getTransactionProcessor();

    void hideFetchDeeplinkDialog();

    void hideLoaderOnPayButton();

    boolean isUpiCollectSelected();

    void onIntentFlowComplete();

    void selectView();

    void showLoaderOnPayButton();

    void showUpiIntent();
}
