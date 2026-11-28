package net.one97.paytm.nativesdk.orflow.transaction;

import android.view.View;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\n\u0010\t\u001a\u0004\u0018\u00010\nH&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/transaction/TransactionDialogListener;", "", "updatePaySecurelyText", "", "amount", "", "emiEffectivePrice", "emiCashback", "", "getTransactionDialogView", "Landroid/view/View;", "showPaymentLoading", "hidePaymentLoading", "enableDisableProceedButton", "enable", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface TransactionDialogListener {
    void enableDisableProceedButton(boolean enable);

    View getTransactionDialogView();

    void hidePaymentLoading();

    void showPaymentLoading();

    void updatePaySecurelyText(String amount);

    void updatePaySecurelyText(String amount, String emiEffectivePrice, double emiCashback);
}
