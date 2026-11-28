package net.one97.paytm.nativesdk.instruments.emi.listeners;

import net.one97.paytm.nativesdk.emiSubvention.models.BankData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public interface EMIBankSelectionListener {
    void onBankSelected(BankData bankData, Boolean bool);

    void setBottomSheetTitleNBProvider(String str);
}
