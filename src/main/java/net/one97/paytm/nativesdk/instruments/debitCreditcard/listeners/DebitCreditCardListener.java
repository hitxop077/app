package net.one97.paytm.nativesdk.instruments.debitCreditcard.listeners;

import android.os.Bundle;
import android.view.View;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.listeners.BaseViewActions;
import net.one97.paytm.nativesdk.common.model.DownTimeBankInfo;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public interface DebitCreditCardListener extends BaseViewActions {
    void atmRadioChecked(boolean z10);

    void cardClicked();

    void changeArrowIcon(boolean z10);

    void changeCardUi(boolean z10, int i10);

    void changeCvvFieldLength(int i10);

    void changeCvvRequiredNotRequired(boolean z10);

    void changeExpiryRequiredNotRequired(boolean z10);

    void changePromoCodeBg(boolean z10);

    void clearNewCardInfo(boolean z10);

    void clearRadioGroup();

    void closeCachierSheet();

    void closeKeyboard();

    void cvvEditTextFocus();

    void enableDisableCvv(boolean z10);

    void enableDisableExpiry(boolean z10);

    Bundle getCardShortcutBundle();

    void hideCvvKeyBoard();

    void hideNewCardAnimation();

    boolean isCardShortcutFlow();

    void monthEditTextFocus();

    void openCoftConsent(TransactionProcessor transactionProcessor, String str, String str2);

    void payWithOtherInstrumentForBankOfferCards();

    void scrollTo(int i10);

    void scrollTo(View view);

    void showCoftError(String str);

    void showDowntimeMessage(DownTimeBankInfo downTimeBankInfo);

    void showHideAnimation(View view, boolean z10);

    void showHideProgressDialog(boolean z10);

    void showNewCardAnimation();

    void showRiskConvenienceFeeInfo(String str, String str2, String str3);

    void updateNewCardImage(int i10);

    void updateNewCardImage(String str);
}
