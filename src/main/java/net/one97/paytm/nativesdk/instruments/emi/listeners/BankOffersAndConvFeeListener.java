package net.one97.paytm.nativesdk.instruments.emi.listeners;

import java.util.ArrayList;
import net.one97.paytm.nativesdk.common.model.PaymentIntent;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public interface BankOffersAndConvFeeListener {
    void getBankOffers(String str, String str2, String str3);

    void getConvenienceFee(ArrayList<PaymentIntent> arrayList);
}
