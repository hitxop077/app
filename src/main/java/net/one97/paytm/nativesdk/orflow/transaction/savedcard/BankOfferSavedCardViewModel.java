package net.one97.paytm.nativesdk.orflow.transaction.savedcard;

import androidx.databinding.ObservableInt;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.ViewKeyboardUtils;
import net.one97.paytm.nativesdk.common.model.SavedInstruments;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class BankOfferSavedCardViewModel extends androidx.databinding.MY3jR {
    public final String bankName;
    public final String cardNumber;
    public final String cardTypeName;
    private final SavedInstruments savedInstruments;
    public final ObservableInt lowSuccess = new ObservableInt(8);
    public final ObservableInt coFTVisibility = new ObservableInt(8);
    public final ObservableInt coFTNoteVisibility = new ObservableInt(8);
    public final ObservableInt coFTDetailVisibility = new ObservableInt(8);
    private boolean isEmiEnabled = false;
    private boolean isSelected = false;

    public BankOfferSavedCardViewModel(String str, SavedInstruments savedInstruments) {
        this.savedInstruments = savedInstruments;
        this.cardNumber = "XX" + savedInstruments.getCardDetails().getLastFourDigit();
        this.bankName = savedInstruments.getBankNameRegional();
        this.cardTypeName = str;
    }

    private void isCoFTVisible(boolean z10) {
        this.coFTVisibility.set(ViewKeyboardUtils.setViewVisible(!z10));
        this.coFTDetailVisibility.set(ViewKeyboardUtils.setViewVisible(z10));
    }

    public String getAmount() {
        return MerchantBL.getMerchantInstance().getWithoutDoubleAmount(PaymentCalcUtils.getDiffAmount());
    }

    public boolean isEmiEnabled() {
        return this.isEmiEnabled;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public void setEmiEnabled(boolean z10) {
        this.isEmiEnabled = z10;
    }

    public void setSelected(boolean z10) {
        this.isSelected = z10;
    }

    public void updateCoFTView() {
        if (!this.savedInstruments.isCardCoFT() && this.savedInstruments.isEligibleForCoFT()) {
            isCoFTVisible(this.isSelected);
        } else {
            if (!this.savedInstruments.isCardCoFT() || this.savedInstruments.isCoFTPaymentSupported()) {
                return;
            }
            this.coFTNoteVisibility.set(ViewKeyboardUtils.setViewVisible(this.isSelected));
        }
    }
}
