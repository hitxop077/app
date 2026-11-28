package net.one97.paytm.nativesdk.instruments;

import android.content.Context;
import android.view.ViewGroup;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.VaiTyLF;
import java.util.ArrayList;
import java.util.List;
import net.one97.paytm.nativesdk.Utils.UpiUtils;
import net.one97.paytm.nativesdk.bank_mandate.dataModel.SavedMandateBanksItem;
import net.one97.paytm.nativesdk.bank_mandate.view.BankMandateInstrumentSheetView;
import net.one97.paytm.nativesdk.bank_mandate.view.BankMandateView;
import net.one97.paytm.nativesdk.bank_mandate.view.SavedBankMandateView;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.common.model.SavedInstruments;
import net.one97.paytm.nativesdk.instruments.aoa_wallet.view.AOAWalletView;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.view.DebitCreditCreditCardsView;
import net.one97.paytm.nativesdk.instruments.emi.view.EmiInstrumentSheetView;
import net.one97.paytm.nativesdk.instruments.emi.view.EmiView;
import net.one97.paytm.nativesdk.instruments.giftVoucher.GiftVoucherView;
import net.one97.paytm.nativesdk.instruments.netbanking.view.NetBankingView;
import net.one97.paytm.nativesdk.instruments.paytmIntent.view.PaytmIntentView;
import net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.view.PaytmPaymentsBankView;
import net.one97.paytm.nativesdk.instruments.savedCard.view.SavedCardView;
import net.one97.paytm.nativesdk.instruments.upi_wallet.view.UpiWalletView;
import net.one97.paytm.nativesdk.instruments.upicircle.view.UpiCircleView;
import net.one97.paytm.nativesdk.instruments.upicollect.view.UpiCollectViewNew;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;
import net.one97.paytm.nativesdk.instruments.upipush.view.PPBLUpiPushView;
import net.one97.paytm.nativesdk.instruments.upipush.view.UpiPushView;
import net.one97.paytm.nativesdk.instruments.wallet.view.WalletView;
import net.one97.paytm.nativesdk.instruments.wallet_tp.view.ThirdPartyWalletView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class Instruments {
    private InstrumentListeneres instrumentListeneres;

    public Instruments(InstrumentListeneres instrumentListeneres) {
        this.instrumentListeneres = instrumentListeneres;
    }

    public void closeCashierSheet() {
        InstrumentListeneres instrumentListeneres = this.instrumentListeneres;
        if (instrumentListeneres != null) {
            instrumentListeneres.closeCashier();
        }
    }

    public void destroyInstrument() {
        this.instrumentListeneres = null;
    }

    public PaytmBaseView getAoaWalletView(Context context) {
        return new AOAWalletView(context, this).getAoaWalletView();
    }

    public PaytmBaseView getBankMandateInstrumentSheetView(Context context) {
        return new BankMandateInstrumentSheetView(context, this).getBankMandateInstrumentSheetView();
    }

    public PaytmBaseView getBankMandateView(Context context, FragmentManager fragmentManager) {
        return new BankMandateView(context, this, fragmentManager).getBankMandateView();
    }

    public PaytmBaseView getEmiIntrumentSheetView(Context context) {
        return new EmiInstrumentSheetView(context, this).getEmiInstrumentSheetView();
    }

    public PaytmBaseView getEmiView(Context context, PaymentModes paymentModes, FragmentManager fragmentManager) {
        return new EmiView(context, this, fragmentManager).getEmiView();
    }

    public <T extends VaiTyLF> PaytmBaseView getGiftVoucherView(T t10, Context context, PaymentModes paymentModes, Boolean bool) {
        return new GiftVoucherView(t10, context, this, paymentModes, bool.booleanValue());
    }

    public PaytmBaseView getNetBankingView(Context context, boolean z10, boolean z11, FragmentManager fragmentManager) {
        return new NetBankingView(context, this, fragmentManager).getNetbankingView();
    }

    public PaytmBaseView getPaytmIntentView(Context context, PaymentModes paymentModes) {
        return new PaytmIntentView(context, this, paymentModes).getPaytmIntentView();
    }

    public PaytmBaseView getPaytmPaymentsBankView(Context context, PaymentModes paymentModes, boolean z10, boolean z11) {
        return new PaytmPaymentsBankView(context, this, z10).getBankView(paymentModes, z11);
    }

    public PaytmBaseView getPgOnlyCreditCardsView(Context context, CJPayMethodResponse cJPayMethodResponse) {
        ArrayList arrayList = new ArrayList();
        if (cJPayMethodResponse != null && cJPayMethodResponse.getBody() != null && cJPayMethodResponse.getBody().getMerchantPayOption() != null && cJPayMethodResponse.getBody().getMerchantPayOption().getSavedInstruments() != null && cJPayMethodResponse.getBody().getMerchantPayOption().getSavedInstruments().size() > 0) {
            ArrayList<SavedInstruments> savedInstruments = cJPayMethodResponse.getBody().getMerchantPayOption().getSavedInstruments();
            for (int i10 = 0; i10 < savedInstruments.size(); i10++) {
                if (savedInstruments.get(i10).getCardDetails() != null && savedInstruments.get(i10).getCardDetails().getCardType().contains("CREDIT_CARD")) {
                    arrayList.add(savedInstruments.get(i10));
                }
            }
        }
        return getPgOnlyCreditCardsView(context, arrayList);
    }

    public PaytmBaseView getPgOnlyDebitCardsView(Context context, CJPayMethodResponse cJPayMethodResponse) {
        ArrayList arrayList = new ArrayList();
        if (cJPayMethodResponse != null && cJPayMethodResponse.getBody() != null && cJPayMethodResponse.getBody().getMerchantPayOption() != null && cJPayMethodResponse.getBody().getMerchantPayOption().getSavedInstruments() != null && cJPayMethodResponse.getBody().getMerchantPayOption().getSavedInstruments().size() > 0) {
            ArrayList<SavedInstruments> savedInstruments = cJPayMethodResponse.getBody().getMerchantPayOption().getSavedInstruments();
            for (int i10 = 0; i10 < savedInstruments.size(); i10++) {
                if (savedInstruments.get(i10).getCardDetails() != null && savedInstruments.get(i10).getCardDetails().getCardType().contains("DEBIT_CARD")) {
                    arrayList.add(savedInstruments.get(i10));
                }
            }
        }
        return getPgOnlyDebitCardsView(context, arrayList);
    }

    public PaytmBaseView getSavedCardView(Context context, SavedInstruments savedInstruments, boolean z10, ViewGroup viewGroup) {
        return new SavedCardView(context, savedInstruments, this, z10, viewGroup).getSavedCardView();
    }

    public PaytmBaseView getSavedMandateView(Context context, PaymentModes paymentModes, SavedMandateBanksItem savedMandateBanksItem, ViewGroup viewGroup) {
        return new SavedBankMandateView(context, savedMandateBanksItem, paymentModes, this, viewGroup).getSavedMandateView();
    }

    public NestedScrollView getScrollView() {
        InstrumentListeneres instrumentListeneres = this.instrumentListeneres;
        if (instrumentListeneres != null) {
            return instrumentListeneres.getScrollView();
        }
        return null;
    }

    public PaytmBaseView getThirdPartyWalletView(Context context, FragmentManager fragmentManager) {
        return new ThirdPartyWalletView(context, this, fragmentManager).getThirdPartyWalletView();
    }

    public PaytmBaseView getUPICircleView(Context context, PaymentModes paymentModes, VpaBankAccountDetail vpaBankAccountDetail) {
        return new UpiCircleView(context, this, vpaBankAccountDetail).getUpiCircleView(paymentModes);
    }

    public PaytmBaseView getUPIWalletView(Context context, PaymentModes paymentModes) {
        return new UpiWalletView(context, this).getUpiWalletView(paymentModes);
    }

    public PaytmBaseView getUpiCollectViewNew(Context context, PaymentModes paymentModes) {
        return new UpiCollectViewNew(context, this, paymentModes).getUpiCollectView();
    }

    public PaytmBaseView getUpiPushViewSingle(Context context, VpaBankAccountDetail vpaBankAccountDetail, PaymentModes paymentModes, ViewGroup viewGroup) {
        return UpiUtils.isPPBLVpa(vpaBankAccountDetail) ? new PPBLUpiPushView(context, vpaBankAccountDetail, paymentModes, this).getUpiPushView() : new UpiPushView(context, vpaBankAccountDetail, paymentModes, this, viewGroup).getUpiPushView();
    }

    public PaytmBaseView getWalletView(Context context, PaymentModes paymentModes, boolean z10, InstrumentsSelectionManager instrumentsSelectionManager) {
        return new WalletView(context, this, z10).getWalletView(paymentModes, instrumentsSelectionManager);
    }

    public void loadInstruments(boolean z10) {
        InstrumentListeneres instrumentListeneres = this.instrumentListeneres;
        if (instrumentListeneres != null) {
            instrumentListeneres.loadInstruments(z10);
        }
    }

    public Instruments() {
    }

    public PaytmBaseView getPgOnlyCreditCardsView(Context context, List<SavedInstruments> list) {
        return new DebitCreditCreditCardsView(context, true, false, this, null).getDebitCreditCardsView();
    }

    public PaytmBaseView getPgOnlyDebitCardsView(Context context, List<SavedInstruments> list) {
        return new DebitCreditCreditCardsView(context, false, false, this, null).getDebitCreditCardsView();
    }
}
