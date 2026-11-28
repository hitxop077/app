package net.one97.paytm.nativesdk.instruments.emi.listeners;

import net.one97.paytm.nativesdk.common.model.CardDetails;
import net.one97.paytm.nativesdk.common.model.FetchCardDetailsResponse;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.model.BinResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public interface FetchCardDetailsListener {
    void onCardDetailsFetched(FetchCardDetailsResponse fetchCardDetailsResponse, BinResponse binResponse, CardDetails cardDetails);
}
