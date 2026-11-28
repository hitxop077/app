package net.one97.paytm.nativesdk.orflow.transaction;

import android.content.Intent;
import android.view.View;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.listeners.PayWithOtherInstrumentListener;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public interface BankOfferCardView {
    void onActivityResult(int i10, int i11, Intent intent);

    void onProceedClick(View view, Double d10);

    void setPayWithOtherPayModeListener(PayWithOtherInstrumentListener payWithOtherInstrumentListener);

    void setTransactionDialogListener(TransactionDialogListener transactionDialogListener);
}
