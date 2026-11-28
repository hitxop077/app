package net.one97.paytm.nativesdk.instruments.netbanking.listeners;

import java.util.List;
import net.one97.paytm.nativesdk.common.listeners.NetworkUnavailable;
import net.one97.paytm.nativesdk.instruments.netbanking.modal.NbPayOption;
import net.one97.paytm.nativesdk.instruments.netbanking.modal.SectionWrapper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public interface NetBankingProviderListner extends NetworkUnavailable {
    void onEmptyList(boolean z10);

    void onListUpdate(List<SectionWrapper> list);

    void onNetBankingListReceived(NbPayOption nbPayOption);

    void onNonEmptyList();
}
